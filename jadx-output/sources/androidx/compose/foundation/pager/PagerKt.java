package androidx.compose.foundation.pager;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001aâ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e21\u0010\u001f\u001a-\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00010 ¢\u0006\u0002\b#¢\u0006\u0002\b$H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001aâ\u0001\u0010'\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e21\u0010\u001f\u001a-\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00010 ¢\u0006\u0002\b#¢\u0006\u0002\b$H\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010,\u001a\u00020\u00012\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0082\b\u001aL\u00100\u001a\u00020\u000b*\u00020\u001e2\u0006\u00101\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u000bH\u0000\u001a,\u00109\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u00132\u0006\u0010;\u001a\u00020<2\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006="}, d2 = {"HorizontalPager", "", "state", "Landroidx/compose/foundation/pager/PagerState;", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "pageSize", "Landroidx/compose/foundation/pager/PageSize;", "beyondViewportPageCount", "", "pageSpacing", "Landroidx/compose/ui/unit/Dp;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "flingBehavior", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "userScrollEnabled", "", "reverseLayout", "key", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "index", "", "pageNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "pageContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/PagerScope;", "page", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "HorizontalPager-oI3XNZo", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/TargetedFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "VerticalPager", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "VerticalPager-oI3XNZo", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/TargetedFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "debugLog", "generateMsg", "Lkotlin/Function0;", "", "currentPageOffset", "layoutSize", "spaceBetweenPages", "beforeContentPadding", "afterContentPadding", "currentPage", "currentPageOffsetFraction", "", "pageCount", "pagerSemantics", "isVertical", "scope", "Lkotlinx/coroutines/CoroutineScope;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PagerKt {
    /* JADX INFO: renamed from: HorizontalPager-oI3XNZo, reason: not valid java name */
    public static final void m907HorizontalPageroI3XNZo(final PagerState state, Modifier modifier, PaddingValues contentPadding, PageSize pageSize, int beyondViewportPageCount, float pageSpacing, Alignment.Vertical verticalAlignment, TargetedFlingBehavior flingBehavior, boolean userScrollEnabled, boolean reverseLayout, Function1<? super Integer, ? extends Object> function1, NestedScrollConnection pageNestedScrollConnection, SnapPosition snapPosition, final Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, Unit> function4, Composer $composer, final int $changed, final int $changed1, final int i) {
        Modifier modifier2;
        PaddingValues paddingValues;
        PageSize pageSize2;
        int beyondViewportPageCount2;
        float pageSpacing2;
        Alignment.Vertical verticalAlignment2;
        TargetedFlingBehavior targetedFlingBehavior;
        int $dirty;
        int $dirty1;
        int $dirty2;
        PagerState pagerState;
        int $dirty3;
        TargetedFlingBehavior flingBehavior2;
        boolean reverseLayout2;
        NestedScrollConnection pageNestedScrollConnection2;
        final Function1<? super Integer, ? extends Object> function2;
        NestedScrollConnection pageNestedScrollConnection3;
        int $dirty4;
        PageSize pageSize3;
        int $dirty5;
        TargetedFlingBehavior flingBehavior3;
        Modifier modifier3;
        Alignment.Vertical verticalAlignment3;
        boolean userScrollEnabled2;
        PaddingValues contentPadding2;
        SnapPosition snapPosition2;
        final PageSize pageSize4;
        final NestedScrollConnection pageNestedScrollConnection4;
        final boolean reverseLayout3;
        final boolean userScrollEnabled3;
        final float pageSpacing3;
        final PaddingValues contentPadding3;
        final TargetedFlingBehavior flingBehavior4;
        final int beyondViewportPageCount3;
        final Alignment.Vertical verticalAlignment4;
        final SnapPosition snapPosition3;
        final Modifier modifier4;
        Composer $composer2 = $composer.startRestartGroup(1870896258);
        ComposerKt.sourceInformation($composer2, "C(HorizontalPager)P(11,4,1,7!1,8:c#ui.unit.Dp,13!1,12,9!1,6,10)114@6534L28,118@6750L79,125@6952L661:Pager.kt#g6yjnt");
        int $dirty6 = $changed;
        if ((i & 1) != 0) {
            $dirty6 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty6 |= $composer2.changed(state) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty6 |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty6 |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty6 |= 384;
            paddingValues = contentPadding;
        } else if (($changed & 384) == 0) {
            paddingValues = contentPadding;
            $dirty6 |= $composer2.changed(paddingValues) ? 256 : 128;
        } else {
            paddingValues = contentPadding;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty6 |= 3072;
            pageSize2 = pageSize;
        } else if (($changed & 3072) == 0) {
            pageSize2 = pageSize;
            $dirty6 |= $composer2.changed(pageSize2) ? 2048 : 1024;
        } else {
            pageSize2 = pageSize;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty6 |= 24576;
            beyondViewportPageCount2 = beyondViewportPageCount;
        } else if (($changed & 24576) == 0) {
            beyondViewportPageCount2 = beyondViewportPageCount;
            $dirty6 |= $composer2.changed(beyondViewportPageCount2) ? 16384 : 8192;
        } else {
            beyondViewportPageCount2 = beyondViewportPageCount;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            pageSpacing2 = pageSpacing;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            pageSpacing2 = pageSpacing;
            $dirty6 |= $composer2.changed(pageSpacing2) ? 131072 : 65536;
        } else {
            pageSpacing2 = pageSpacing;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty6 |= 1572864;
            verticalAlignment2 = verticalAlignment;
        } else if (($changed & 1572864) == 0) {
            verticalAlignment2 = verticalAlignment;
            $dirty6 |= $composer2.changed(verticalAlignment2) ? 1048576 : 524288;
        } else {
            verticalAlignment2 = verticalAlignment;
        }
        if (($changed & 12582912) == 0) {
            if ((i & 128) == 0) {
                targetedFlingBehavior = flingBehavior;
                int i8 = $composer2.changed(targetedFlingBehavior) ? 8388608 : 4194304;
                $dirty6 |= i8;
            } else {
                targetedFlingBehavior = flingBehavior;
            }
            $dirty6 |= i8;
        } else {
            targetedFlingBehavior = flingBehavior;
        }
        int $dirty7 = i & 256;
        if ($dirty7 != 0) {
            $dirty6 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty6 |= $composer2.changed(userScrollEnabled) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i9 = i & 512;
        if (i9 != 0) {
            $dirty = $dirty6 | 805306368;
            i9 = i9;
        } else {
            if (($changed & 805306368) == 0) {
                $dirty6 |= $composer2.changed(reverseLayout) ? 536870912 : 268435456;
            }
            $dirty = $dirty6;
        }
        int $dirty8 = i & 1024;
        if ($dirty8 != 0) {
            $dirty1 = $changed1 | 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 = $changed1 | ($composer2.changedInstance(function1) ? 4 : 2);
        } else {
            $dirty1 = $changed1;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= ((i & 2048) == 0 && $composer2.changedInstance(pageNestedScrollConnection)) ? 32 : 16;
        }
        int $dirty9 = $dirty1;
        int i10 = i & 4096;
        if (i10 != 0) {
            $dirty2 = $dirty9 | 384;
        } else if (($changed1 & 384) == 0) {
            $dirty2 = $dirty9 | ($composer2.changed(snapPosition) ? 256 : 128);
        } else {
            $dirty2 = $dirty9;
        }
        if ((i & 8192) != 0) {
            $dirty2 |= 3072;
        } else if (($changed1 & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(function4) ? 2048 : 1024;
        }
        if (($dirty & 306783379) == 306783378 && ($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            userScrollEnabled3 = userScrollEnabled;
            reverseLayout3 = reverseLayout;
            function2 = function1;
            contentPadding3 = paddingValues;
            pageSize4 = pageSize2;
            beyondViewportPageCount3 = beyondViewportPageCount2;
            pageSpacing3 = pageSpacing2;
            flingBehavior4 = targetedFlingBehavior;
            modifier4 = modifier2;
            verticalAlignment4 = verticalAlignment2;
            pageNestedScrollConnection4 = pageNestedScrollConnection;
            snapPosition3 = snapPosition;
        } else {
            $composer2.startDefaults();
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                if (i2 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                PaddingValues contentPadding4 = i3 != 0 ? PaddingKt.m663PaddingValues0680j_4(Dp.m6622constructorimpl(0)) : paddingValues;
                PageSize pageSize5 = i4 != 0 ? PageSize.Fill.INSTANCE : pageSize2;
                int beyondViewportPageCount4 = i5 != 0 ? 0 : beyondViewportPageCount2;
                float pageSpacing4 = i6 != 0 ? Dp.m6622constructorimpl(0) : pageSpacing2;
                if (i7 != 0) {
                    verticalAlignment2 = Alignment.INSTANCE.getCenterVertically();
                }
                if ((i & 128) != 0) {
                    $dirty3 = $dirty2;
                    pagerState = state;
                    flingBehavior2 = PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, 0.0f, $composer2, ($dirty & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                    $dirty &= -29360129;
                } else {
                    pagerState = state;
                    $dirty3 = $dirty2;
                    flingBehavior2 = targetedFlingBehavior;
                }
                boolean userScrollEnabled4 = $dirty7 != 0 ? true : userScrollEnabled;
                reverseLayout2 = i9 != 0 ? false : reverseLayout;
                Function1<? super Integer, ? extends Object> function3 = $dirty8 != 0 ? null : function1;
                if ((i & 2048) != 0) {
                    pageNestedScrollConnection2 = PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, Orientation.Horizontal, $composer2, ($dirty & 14) | 432);
                    $dirty3 &= -113;
                } else {
                    pageNestedScrollConnection2 = pageNestedScrollConnection;
                }
                if (i10 != 0) {
                    function2 = function3;
                    pageNestedScrollConnection3 = pageNestedScrollConnection2;
                    $dirty4 = $dirty3;
                    pageSize3 = pageSize5;
                    pageSpacing2 = pageSpacing4;
                    $dirty5 = $dirty;
                    flingBehavior3 = flingBehavior2;
                    modifier3 = modifier2;
                    verticalAlignment3 = verticalAlignment2;
                    userScrollEnabled2 = userScrollEnabled4;
                    contentPadding2 = contentPadding4;
                    snapPosition2 = SnapPosition.Start.INSTANCE;
                    beyondViewportPageCount2 = beyondViewportPageCount4;
                } else {
                    function2 = function3;
                    pageNestedScrollConnection3 = pageNestedScrollConnection2;
                    $dirty4 = $dirty3;
                    pageSize3 = pageSize5;
                    beyondViewportPageCount2 = beyondViewportPageCount4;
                    pageSpacing2 = pageSpacing4;
                    $dirty5 = $dirty;
                    flingBehavior3 = flingBehavior2;
                    modifier3 = modifier2;
                    verticalAlignment3 = verticalAlignment2;
                    userScrollEnabled2 = userScrollEnabled4;
                    contentPadding2 = contentPadding4;
                    snapPosition2 = snapPosition;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 128) != 0) {
                    $dirty &= -29360129;
                }
                if ((i & 2048) != 0) {
                    $dirty2 &= -113;
                }
                pagerState = state;
                reverseLayout2 = reverseLayout;
                function2 = function1;
                pageNestedScrollConnection3 = pageNestedScrollConnection;
                snapPosition2 = snapPosition;
                contentPadding2 = paddingValues;
                pageSize3 = pageSize2;
                flingBehavior3 = targetedFlingBehavior;
                $dirty5 = $dirty;
                userScrollEnabled2 = userScrollEnabled;
                $dirty4 = $dirty2;
                modifier3 = modifier2;
                verticalAlignment3 = verticalAlignment2;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1870896258, $dirty5, $dirty4, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)");
            }
            int $dirty10 = $dirty4;
            int i11 = (($dirty10 >> 3) & 14) | 384 | (($dirty10 << 3) & 112) | (($dirty5 >> 9) & 7168) | (($dirty10 << 6) & 57344) | (($dirty10 << 6) & 458752);
            Modifier modifier5 = modifier3;
            LazyLayoutPagerKt.m903PageruYRUAWA(modifier5, pagerState, contentPadding2, reverseLayout2, Orientation.Horizontal, flingBehavior3, userScrollEnabled2, beyondViewportPageCount2, pageSpacing2, pageSize3, pageNestedScrollConnection3, function2, Alignment.INSTANCE.getCenterHorizontally(), verticalAlignment3, snapPosition2, function4, $composer2, (($dirty5 >> 3) & 14) | 24576 | (($dirty5 << 3) & 112) | ($dirty5 & 896) | (($dirty5 >> 18) & 7168) | (($dirty5 >> 6) & 458752) | (($dirty5 >> 6) & 3670016) | (($dirty5 << 9) & 29360128) | (($dirty5 << 9) & 234881024) | (($dirty5 << 18) & 1879048192), i11, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            pageSize4 = pageSize3;
            pageNestedScrollConnection4 = pageNestedScrollConnection3;
            reverseLayout3 = reverseLayout2;
            userScrollEnabled3 = userScrollEnabled2;
            pageSpacing3 = pageSpacing2;
            contentPadding3 = contentPadding2;
            flingBehavior4 = flingBehavior3;
            beyondViewportPageCount3 = beyondViewportPageCount2;
            verticalAlignment4 = verticalAlignment3;
            snapPosition3 = snapPosition2;
            modifier4 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$HorizontalPager$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i12) {
                    PagerKt.m907HorizontalPageroI3XNZo(state, modifier4, contentPadding3, pageSize4, beyondViewportPageCount3, pageSpacing3, verticalAlignment4, flingBehavior4, userScrollEnabled3, reverseLayout3, function2, pageNestedScrollConnection4, snapPosition3, function4, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i);
                }
            });
        }
    }

    /* JADX INFO: renamed from: VerticalPager-oI3XNZo, reason: not valid java name */
    public static final void m908VerticalPageroI3XNZo(final PagerState state, Modifier modifier, PaddingValues contentPadding, PageSize pageSize, int beyondViewportPageCount, float pageSpacing, Alignment.Horizontal horizontalAlignment, TargetedFlingBehavior flingBehavior, boolean userScrollEnabled, boolean reverseLayout, Function1<? super Integer, ? extends Object> function1, NestedScrollConnection pageNestedScrollConnection, SnapPosition snapPosition, final Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, Unit> function4, Composer $composer, final int $changed, final int $changed1, final int i) {
        Modifier modifier2;
        PaddingValues paddingValues;
        PageSize pageSize2;
        int beyondViewportPageCount2;
        float pageSpacing2;
        Alignment.Horizontal horizontalAlignment2;
        TargetedFlingBehavior targetedFlingBehavior;
        int $dirty;
        int $dirty1;
        int $dirty2;
        PagerState pagerState;
        int $dirty3;
        TargetedFlingBehavior flingBehavior2;
        boolean reverseLayout2;
        NestedScrollConnection pageNestedScrollConnection2;
        final Function1<? super Integer, ? extends Object> function2;
        NestedScrollConnection pageNestedScrollConnection3;
        Alignment.Horizontal horizontalAlignment3;
        int $dirty4;
        PageSize pageSize3;
        TargetedFlingBehavior flingBehavior3;
        Modifier modifier3;
        int $dirty5;
        boolean userScrollEnabled2;
        PaddingValues contentPadding2;
        SnapPosition snapPosition2;
        final PageSize pageSize4;
        final SnapPosition snapPosition3;
        final boolean userScrollEnabled3;
        final float pageSpacing3;
        final TargetedFlingBehavior flingBehavior4;
        final int beyondViewportPageCount3;
        final Alignment.Horizontal horizontalAlignment4;
        final NestedScrollConnection pageNestedScrollConnection4;
        final boolean reverseLayout3;
        final PaddingValues contentPadding3;
        final Modifier modifier4;
        Composer $composer2 = $composer.startRestartGroup(909160706);
        ComposerKt.sourceInformation($composer2, "C(VerticalPager)P(12,5,1,8!1,9:c#ui.unit.Dp,3!1,13,10!1,7,11)201@11541L28,205@11757L77,212@11957L659:Pager.kt#g6yjnt");
        int $dirty6 = $changed;
        if ((i & 1) != 0) {
            $dirty6 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty6 |= $composer2.changed(state) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty6 |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty6 |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty6 |= 384;
            paddingValues = contentPadding;
        } else if (($changed & 384) == 0) {
            paddingValues = contentPadding;
            $dirty6 |= $composer2.changed(paddingValues) ? 256 : 128;
        } else {
            paddingValues = contentPadding;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty6 |= 3072;
            pageSize2 = pageSize;
        } else if (($changed & 3072) == 0) {
            pageSize2 = pageSize;
            $dirty6 |= $composer2.changed(pageSize2) ? 2048 : 1024;
        } else {
            pageSize2 = pageSize;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty6 |= 24576;
            beyondViewportPageCount2 = beyondViewportPageCount;
        } else if (($changed & 24576) == 0) {
            beyondViewportPageCount2 = beyondViewportPageCount;
            $dirty6 |= $composer2.changed(beyondViewportPageCount2) ? 16384 : 8192;
        } else {
            beyondViewportPageCount2 = beyondViewportPageCount;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            pageSpacing2 = pageSpacing;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            pageSpacing2 = pageSpacing;
            $dirty6 |= $composer2.changed(pageSpacing2) ? 131072 : 65536;
        } else {
            pageSpacing2 = pageSpacing;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty6 |= 1572864;
            horizontalAlignment2 = horizontalAlignment;
        } else if (($changed & 1572864) == 0) {
            horizontalAlignment2 = horizontalAlignment;
            $dirty6 |= $composer2.changed(horizontalAlignment2) ? 1048576 : 524288;
        } else {
            horizontalAlignment2 = horizontalAlignment;
        }
        if (($changed & 12582912) == 0) {
            if ((i & 128) == 0) {
                targetedFlingBehavior = flingBehavior;
                int i8 = $composer2.changed(targetedFlingBehavior) ? 8388608 : 4194304;
                $dirty6 |= i8;
            } else {
                targetedFlingBehavior = flingBehavior;
            }
            $dirty6 |= i8;
        } else {
            targetedFlingBehavior = flingBehavior;
        }
        int $dirty7 = i & 256;
        if ($dirty7 != 0) {
            $dirty6 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty6 |= $composer2.changed(userScrollEnabled) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i9 = i & 512;
        if (i9 != 0) {
            $dirty = $dirty6 | 805306368;
            i9 = i9;
        } else {
            if (($changed & 805306368) == 0) {
                $dirty6 |= $composer2.changed(reverseLayout) ? 536870912 : 268435456;
            }
            $dirty = $dirty6;
        }
        int $dirty8 = i & 1024;
        if ($dirty8 != 0) {
            $dirty1 = $changed1 | 6;
        } else if (($changed1 & 6) == 0) {
            $dirty1 = $changed1 | ($composer2.changedInstance(function1) ? 4 : 2);
        } else {
            $dirty1 = $changed1;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= ((i & 2048) == 0 && $composer2.changedInstance(pageNestedScrollConnection)) ? 32 : 16;
        }
        int $dirty9 = $dirty1;
        int i10 = i & 4096;
        if (i10 != 0) {
            $dirty2 = $dirty9 | 384;
        } else if (($changed1 & 384) == 0) {
            $dirty2 = $dirty9 | ($composer2.changed(snapPosition) ? 256 : 128);
        } else {
            $dirty2 = $dirty9;
        }
        if ((i & 8192) != 0) {
            $dirty2 |= 3072;
        } else if (($changed1 & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(function4) ? 2048 : 1024;
        }
        if (($dirty & 306783379) == 306783378 && ($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            userScrollEnabled3 = userScrollEnabled;
            reverseLayout3 = reverseLayout;
            function2 = function1;
            contentPadding3 = paddingValues;
            pageSize4 = pageSize2;
            beyondViewportPageCount3 = beyondViewportPageCount2;
            pageSpacing3 = pageSpacing2;
            flingBehavior4 = targetedFlingBehavior;
            modifier4 = modifier2;
            horizontalAlignment4 = horizontalAlignment2;
            pageNestedScrollConnection4 = pageNestedScrollConnection;
            snapPosition3 = snapPosition;
        } else {
            $composer2.startDefaults();
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                if (i2 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                PaddingValues contentPadding4 = i3 != 0 ? PaddingKt.m663PaddingValues0680j_4(Dp.m6622constructorimpl(0)) : paddingValues;
                PageSize pageSize5 = i4 != 0 ? PageSize.Fill.INSTANCE : pageSize2;
                int beyondViewportPageCount4 = i5 != 0 ? 0 : beyondViewportPageCount2;
                float pageSpacing4 = i6 != 0 ? Dp.m6622constructorimpl(0) : pageSpacing2;
                if (i7 != 0) {
                    horizontalAlignment2 = Alignment.INSTANCE.getCenterHorizontally();
                }
                if ((i & 128) != 0) {
                    $dirty3 = $dirty2;
                    pagerState = state;
                    flingBehavior2 = PagerDefaults.INSTANCE.flingBehavior(pagerState, null, null, null, 0.0f, $composer2, ($dirty & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                    $dirty &= -29360129;
                } else {
                    pagerState = state;
                    $dirty3 = $dirty2;
                    flingBehavior2 = targetedFlingBehavior;
                }
                boolean userScrollEnabled4 = $dirty7 != 0 ? true : userScrollEnabled;
                reverseLayout2 = i9 != 0 ? false : reverseLayout;
                Function1<? super Integer, ? extends Object> function3 = $dirty8 != 0 ? null : function1;
                if ((i & 2048) != 0) {
                    pageNestedScrollConnection2 = PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState, Orientation.Vertical, $composer2, ($dirty & 14) | 432);
                    $dirty3 &= -113;
                } else {
                    pageNestedScrollConnection2 = pageNestedScrollConnection;
                }
                if (i10 != 0) {
                    function2 = function3;
                    pageNestedScrollConnection3 = pageNestedScrollConnection2;
                    horizontalAlignment3 = horizontalAlignment2;
                    $dirty4 = $dirty3;
                    pageSize3 = pageSize5;
                    pageSpacing2 = pageSpacing4;
                    flingBehavior3 = flingBehavior2;
                    modifier3 = modifier2;
                    $dirty5 = $dirty;
                    userScrollEnabled2 = userScrollEnabled4;
                    contentPadding2 = contentPadding4;
                    snapPosition2 = SnapPosition.Start.INSTANCE;
                    beyondViewportPageCount2 = beyondViewportPageCount4;
                } else {
                    function2 = function3;
                    pageNestedScrollConnection3 = pageNestedScrollConnection2;
                    horizontalAlignment3 = horizontalAlignment2;
                    $dirty4 = $dirty3;
                    pageSize3 = pageSize5;
                    beyondViewportPageCount2 = beyondViewportPageCount4;
                    pageSpacing2 = pageSpacing4;
                    flingBehavior3 = flingBehavior2;
                    modifier3 = modifier2;
                    $dirty5 = $dirty;
                    userScrollEnabled2 = userScrollEnabled4;
                    contentPadding2 = contentPadding4;
                    snapPosition2 = snapPosition;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 128) != 0) {
                    $dirty &= -29360129;
                }
                if ((i & 2048) != 0) {
                    $dirty2 &= -113;
                }
                pagerState = state;
                reverseLayout2 = reverseLayout;
                function2 = function1;
                pageNestedScrollConnection3 = pageNestedScrollConnection;
                snapPosition2 = snapPosition;
                contentPadding2 = paddingValues;
                pageSize3 = pageSize2;
                flingBehavior3 = targetedFlingBehavior;
                horizontalAlignment3 = horizontalAlignment2;
                userScrollEnabled2 = userScrollEnabled;
                $dirty4 = $dirty2;
                modifier3 = modifier2;
                $dirty5 = $dirty;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(909160706, $dirty5, $dirty4, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:211)");
            }
            int $dirty10 = $dirty4;
            int i11 = (($dirty10 >> 3) & 14) | 3072 | (($dirty10 << 3) & 112) | (($dirty5 >> 12) & 896) | (($dirty10 << 6) & 57344) | (($dirty10 << 6) & 458752);
            Modifier modifier5 = modifier3;
            LazyLayoutPagerKt.m903PageruYRUAWA(modifier5, pagerState, contentPadding2, reverseLayout2, Orientation.Vertical, flingBehavior3, userScrollEnabled2, beyondViewportPageCount2, pageSpacing2, pageSize3, pageNestedScrollConnection3, function2, horizontalAlignment3, Alignment.INSTANCE.getCenterVertically(), snapPosition2, function4, $composer2, (($dirty5 >> 3) & 14) | 24576 | (($dirty5 << 3) & 112) | ($dirty5 & 896) | (($dirty5 >> 18) & 7168) | (($dirty5 >> 6) & 458752) | (($dirty5 >> 6) & 3670016) | (($dirty5 << 9) & 29360128) | (($dirty5 << 9) & 234881024) | (($dirty5 << 18) & 1879048192), i11, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            pageSize4 = pageSize3;
            snapPosition3 = snapPosition2;
            userScrollEnabled3 = userScrollEnabled2;
            pageSpacing3 = pageSpacing2;
            flingBehavior4 = flingBehavior3;
            beyondViewportPageCount3 = beyondViewportPageCount2;
            horizontalAlignment4 = horizontalAlignment3;
            pageNestedScrollConnection4 = pageNestedScrollConnection3;
            reverseLayout3 = reverseLayout2;
            contentPadding3 = contentPadding2;
            modifier4 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.pager.PagerKt$VerticalPager$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i12) {
                    PagerKt.m908VerticalPageroI3XNZo(state, modifier4, contentPadding3, pageSize4, beyondViewportPageCount3, pageSpacing3, horizontalAlignment4, flingBehavior4, userScrollEnabled3, reverseLayout3, function2, pageNestedScrollConnection4, snapPosition3, function4, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), RecomposeScopeImplKt.updateChangedFlags($changed1), i);
                }
            });
        }
    }

    public static final int currentPageOffset(SnapPosition $this$currentPageOffset, int layoutSize, int pageSize, int spaceBetweenPages, int beforeContentPadding, int afterContentPadding, int currentPage, float currentPageOffsetFraction, int pageCount) {
        int snapOffset = $this$currentPageOffset.position(layoutSize, pageSize, beforeContentPadding, afterContentPadding, currentPage, pageCount);
        return MathKt.roundToInt(snapOffset - ((pageSize + spaceBetweenPages) * currentPageOffsetFraction));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pagerSemantics$performForwardPaging(PagerState $state, CoroutineScope $scope) {
        if (!$state.getCanScrollForward()) {
            return false;
        }
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new PagerKt$pagerSemantics$performForwardPaging$1($state, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pagerSemantics$performBackwardPaging(PagerState $state, CoroutineScope $scope) {
        if (!$state.getCanScrollBackward()) {
            return false;
        }
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new PagerKt$pagerSemantics$performBackwardPaging$1($state, null), 3, null);
        return true;
    }

    public static final Modifier pagerSemantics(Modifier $this$pagerSemantics, final PagerState state, final boolean isVertical, final CoroutineScope scope, boolean userScrollEnabled) {
        if (userScrollEnabled) {
            return $this$pagerSemantics.then(SemanticsModifierKt.semantics$default(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    invoke2(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SemanticsPropertyReceiver $this$semantics) {
                    if (isVertical) {
                        final PagerState pagerState = state;
                        final CoroutineScope coroutineScope = scope;
                        SemanticsPropertiesKt.pageUp$default($this$semantics, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.valueOf(PagerKt.pagerSemantics$performBackwardPaging(pagerState, coroutineScope));
                            }
                        }, 1, null);
                        final PagerState pagerState2 = state;
                        final CoroutineScope coroutineScope2 = scope;
                        SemanticsPropertiesKt.pageDown$default($this$semantics, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.valueOf(PagerKt.pagerSemantics$performForwardPaging(pagerState2, coroutineScope2));
                            }
                        }, 1, null);
                        return;
                    }
                    final PagerState pagerState3 = state;
                    final CoroutineScope coroutineScope3 = scope;
                    SemanticsPropertiesKt.pageLeft$default($this$semantics, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(PagerKt.pagerSemantics$performBackwardPaging(pagerState3, coroutineScope3));
                        }
                    }, 1, null);
                    final PagerState pagerState4 = state;
                    final CoroutineScope coroutineScope4 = scope;
                    SemanticsPropertiesKt.pageRight$default($this$semantics, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt.pagerSemantics.1.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(PagerKt.pagerSemantics$performForwardPaging(pagerState4, coroutineScope4));
                        }
                    }, 1, null);
                }
            }, 1, null));
        }
        return $this$pagerSemantics.then(Modifier.INSTANCE);
    }

    private static final void debugLog(Function0<String> function0) {
    }
}
