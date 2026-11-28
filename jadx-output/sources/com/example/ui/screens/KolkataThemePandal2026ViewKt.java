package com.example.ui.screens;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.PaletteKt;
import androidx.compose.material.icons.filled.PlaceKt;
import androidx.compose.material.icons.filled.SubwayKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.example.data.ThemePandalItem;
import com.example.data.ThemePandalRepository;
import com.example.ui.FilterStatus;
import com.example.ui.PandalUiState;
import com.example.ui.PandalViewModel;
import com.example.ui.theme.ColorKt;
import com.example.utils.IntentUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KolkataThemePandal2026View.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001aQ\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\rX\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002"}, d2 = {"KolkataThemePandal2026View", "", "uiState", "Lcom/example/ui/PandalUiState;", "viewModel", "Lcom/example/ui/PandalViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ThemePandalCardItem", "item", "Lcom/example/data/ThemePandalItem;", "isVisited", "", "onCardClick", "Lkotlin/Function0;", "onToggleVisited", "onOpenMap", "(Lcom/example/data/ThemePandalItem;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "isPressed", "cardScale", ""}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class KolkataThemePandal2026ViewKt {

    /* JADX INFO: compiled from: KolkataThemePandal2026View.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FilterStatus.values().length];
            try {
                iArr[FilterStatus.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[FilterStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[FilterStatus.VISITED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit KolkataThemePandal2026View$lambda$17(PandalUiState pandalUiState, PandalViewModel pandalViewModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        KolkataThemePandal2026View(pandalUiState, pandalViewModel, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ThemePandalCardItem$lambda$39(ThemePandalItem themePandalItem, boolean z, Function0 function0, Function0 function1, Function0 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ThemePandalCardItem(themePandalItem, z, function0, function1, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:74:0x0204  */
    /* JADX WARN: Code duplicated, block: B:75:0x0206  */
    /* JADX WARN: Code duplicated, block: B:76:0x0208  */
    /* JADX WARN: Code duplicated, block: B:81:0x0210  */
    /* JADX WARN: Code duplicated, block: B:83:0x0213  */
    public static final void KolkataThemePandal2026View(final PandalUiState uiState, final PandalViewModel viewModel, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Object obj;
        String query;
        boolean z;
        int i2;
        Object obj2;
        boolean z2;
        boolean z3;
        boolean zContains;
        boolean z4;
        Object obj3;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(-882205368);
        ComposerKt.sourceInformation($composer2, "C(KolkataThemePandal2026View)P(1,2)79@3436L7,82@3523L803,107@4616L4596,101@4332L4880:KolkataThemePandal2026View.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(uiState) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(viewModel) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i3 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-882205368, $dirty, -1, "com.example.ui.screens.KolkataThemePandal2026View (KolkataThemePandal2026View.kt:78)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            String query2 = StringsKt.trim((CharSequence) uiState.getSearchQuery()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(query2, "toLowerCase(...)");
            FilterStatus filterStatus = uiState.getFilterStatus();
            Object visitedIds = uiState.getVisitedIds();
            ComposerKt.sourceInformationMarkerStart($composer2, -1690792213, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
            boolean zChanged = $composer2.changed(filterStatus.ordinal()) | $composer2.changed(query2) | $composer2.changed(visitedIds);
            int i4 = 0;
            Object objRememberedValue = $composer2.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                int i5 = 0;
                Iterable themePandals2026 = ThemePandalRepository.INSTANCE.getThemePandals2026();
                Collection arrayList = new ArrayList();
                for (Object obj4 : themePandals2026) {
                    ThemePandalItem themePandalItem = (ThemePandalItem) obj4;
                    int i6 = i5;
                    if (query2.length() == 0) {
                        query = query2;
                        z = zChanged;
                        i2 = i4;
                        obj2 = objRememberedValue;
                        z2 = false;
                    } else {
                        query = query2;
                        String lowerCase = themePandalItem.getName().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        z = zChanged;
                        i2 = i4;
                        obj2 = objRememberedValue;
                        z2 = false;
                        if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) query, false, 2, (Object) null)) {
                            String lowerCase2 = themePandalItem.getTheme().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            if (!StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) query, false, 2, (Object) null)) {
                                String lowerCase3 = themePandalItem.getBengaliName().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                if (!StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) query, false, 2, (Object) null)) {
                                    String lowerCase4 = themePandalItem.getZone().toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                                    if (!StringsKt.contains$default((CharSequence) lowerCase4, (CharSequence) query, false, 2, (Object) null)) {
                                        String lowerCase5 = themePandalItem.getNearestMetro().toLowerCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                                        if (!StringsKt.contains$default((CharSequence) lowerCase5, (CharSequence) query, false, 2, (Object) null)) {
                                            z3 = false;
                                        }
                                    }
                                }
                            }
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[uiState.getFilterStatus().ordinal()]) {
                            case 1:
                                zContains = true;
                                break;
                            case 2:
                                if (uiState.getVisitedIds().contains(themePandalItem.getId())) {
                                    zContains = z2;
                                } else {
                                    zContains = true;
                                }
                                break;
                            case 3:
                                zContains = uiState.getVisitedIds().contains(themePandalItem.getId());
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        if (z3 || !zContains) {
                            z4 = z2;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            arrayList.add(obj4);
                        }
                        i4 = i2;
                        objRememberedValue = obj2;
                        i5 = i6;
                        query2 = query;
                        zChanged = z;
                    }
                    z3 = true;
                    switch (WhenMappings.$EnumSwitchMapping$0[uiState.getFilterStatus().ordinal()]) {
                        case 1:
                            zContains = true;
                            break;
                        case 2:
                            if (uiState.getVisitedIds().contains(themePandalItem.getId())) {
                                zContains = true;
                            } else {
                                zContains = z2;
                            }
                            break;
                        case 3:
                            zContains = uiState.getVisitedIds().contains(themePandalItem.getId());
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    if (z3) {
                        z4 = z2;
                    } else {
                        z4 = z2;
                    }
                    if (z4) {
                        arrayList.add(obj4);
                    }
                    i4 = i2;
                    objRememberedValue = obj2;
                    i5 = i6;
                    query2 = query;
                    zChanged = z;
                }
                obj = (List) arrayList;
                $composer2.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            final List filteredList = (List) obj;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier5 = TestTagKt.testTag(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), "kolkata_theme_pandal_2026_list");
            PaddingValues paddingValuesM666PaddingValuesa9UjIt4 = PaddingKt.m666PaddingValuesa9UjIt4(Dp.m6622constructorimpl(16), Dp.m6622constructorimpl(8), Dp.m6622constructorimpl(16), Dp.m6622constructorimpl(120));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart($composer2, -1690753444, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
            boolean zChangedInstance = $composer2.changedInstance(filteredList) | $composer2.changedInstance(uiState) | $composer2.changedInstance(viewModel) | $composer2.changedInstance(context);
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj3 = new Function1() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return KolkataThemePandal2026ViewKt.KolkataThemePandal2026View$lambda$16$lambda$15(filteredList, uiState, viewModel, context, (LazyListScope) obj5);
                    }
                };
                $composer2.updateRememberedValue(obj3);
            } else {
                obj3 = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier6 = modifier4;
            LazyDslKt.LazyColumn(modifier5, null, paddingValuesM666PaddingValuesa9UjIt4, false, horizontalOrVerticalM550spacedBy0680j_4, null, null, false, (Function1) obj3, $composer2, 24576, 234);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier6;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    return KolkataThemePandal2026ViewKt.KolkataThemePandal2026View$lambda$17(uiState, viewModel, modifier3, $changed, i, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    static final Unit KolkataThemePandal2026View$lambda$16$lambda$15(final List $filteredList, final PandalUiState $uiState, final PandalViewModel $viewModel, final Context $context, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1787669044, true, new Function3() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return KolkataThemePandal2026ViewKt.KolkataThemePandal2026View$lambda$16$lambda$15$lambda$9($filteredList, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KolkataThemePandal2026ViewKt.KolkataThemePandal2026View$lambda$16$lambda$15$lambda$10((ThemePandalItem) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$lambda$16$lambda$15$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((ThemePandalItem) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ThemePandalItem themePandalItem) {
                return null;
            }
        };
        LazyColumn.items($filteredList.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$lambda$16$lambda$15$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($filteredList.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$lambda$16$lambda$15$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke($filteredList.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$lambda$16$lambda$15$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                Object obj2;
                Object obj3;
                ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                int i = $dirty & 14;
                final ThemePandalItem themePandalItem = (ThemePandalItem) $filteredList.get(it);
                $composer.startReplaceGroup(-1346117156);
                ComposerKt.sourceInformation($composer, "C*195@8867L87,198@8990L72,201@9092L90,192@8721L475:KolkataThemePandal2026View.kt#2thlc2");
                boolean zContains = $uiState.getVisitedIds().contains(themePandalItem.getId());
                ComposerKt.sourceInformationMarkerStart($composer, 1203507139, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
                boolean zChangedInstance = $composer.changedInstance($viewModel) | ((((i & 112) ^ 48) > 32 && $composer.changed(themePandalItem)) || (i & 48) == 32);
                Object objRememberedValue = $composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final PandalViewModel pandalViewModel = $viewModel;
                    obj = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$1$1$3$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            pandalViewModel.openPandalDetail(themePandalItem.toPandalItem());
                        }
                    };
                    $composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                Function0 function0 = (Function0) obj;
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerStart($composer, 1203511060, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
                boolean zChangedInstance2 = $composer.changedInstance($viewModel) | ((((i & 112) ^ 48) > 32 && $composer.changed(themePandalItem)) || (i & 48) == 32);
                Object objRememberedValue2 = $composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    final PandalViewModel pandalViewModel2 = $viewModel;
                    obj2 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$1$1$3$2$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            pandalViewModel2.toggleVisited(themePandalItem.getId());
                        }
                    };
                    $composer.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue2;
                }
                Function0 function3 = (Function0) obj2;
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerStart($composer, 1203514342, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
                boolean zChangedInstance3 = $composer.changedInstance($context) | ((((i & 112) ^ 48) > 32 && $composer.changed(themePandalItem)) || (i & 48) == 32);
                Object objRememberedValue3 = $composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    final Context context = $context;
                    obj3 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$KolkataThemePandal2026View$1$1$3$3$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            IntentUtils.INSTANCE.openGoogleMaps(context, themePandalItem.getMapQuery());
                        }
                    };
                    $composer.updateRememberedValue(obj3);
                } else {
                    obj3 = objRememberedValue3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                KolkataThemePandal2026ViewKt.ThemePandalCardItem(themePandalItem, zContains, function0, function3, (Function0) obj3, null, $composer, (i >> 3) & 14, 32);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x09c5  */
    static final Unit KolkataThemePandal2026View$lambda$16$lambda$15$lambda$9(final List $filteredList, LazyItemScope item, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Function0<ComposeUiNode> function3;
        Function0<ComposeUiNode> function4;
        Function0<ComposeUiNode> function5;
        Composer composer;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C110@4668L3941:KolkataThemePandal2026View.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1787669044, $changed, -1, "com.example.ui.screens.KolkataThemePandal2026View.<anonymous>.<anonymous>.<anonymous> (KolkataThemePandal2026View.kt:110)");
            }
            Modifier modifierM670padding3ABfNKs = PaddingKt.m670padding3ABfNKs(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoCardMatteElevated(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), Dp.m6622constructorimpl(18));
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM670padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -2095696053, "C118@5001L3594:KolkataThemePandal2026View.kt#2thlc2");
            Arrangement.Vertical verticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1819611646, "C119@5080L3065,180@8357L10,178@8167L410:KolkataThemePandal2026View.kt#2thlc2");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor3;
                $composer.createNode(function2);
            } else {
                function2 = constructor3;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i9 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -942692690, "C124@5338L1973,165@7564L559,161@7337L786:KolkataThemePandal2026View.kt#2thlc2");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifier2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor4;
                $composer.createNode(function3);
            } else {
                function3 = constructor4;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl4 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i12 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1260062934, "C125@5420L816,140@6265L40,141@6334L951:KolkataThemePandal2026View.kt#2thlc2");
            Modifier modifierClip = ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape());
            long emberOrangePrimary = ColorKt.getEmberOrangePrimary();
            Modifier modifierM225backgroundbw27NRU$default = BackgroundKt.m225backgroundbw27NRU$default(modifierClip, Color.m4157copywmQWz5c(emberOrangePrimary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangePrimary) : 0.2f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangePrimary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangePrimary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangePrimary) : 0.0f), null, 2, null);
            float fM6622constructorimpl = Dp.m6622constructorimpl(1);
            long emberOrangeBright = ColorKt.getEmberOrangeBright();
            Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default, fM6622constructorimpl, Color.m4157copywmQWz5c(emberOrangeBright, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright) : 0.4f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright) : 0.0f), RoundedCornerShapeKt.getCircleShape());
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifierM236borderxT4_qwU);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i13 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function4 = constructor5;
                $composer.createNode(function4);
            } else {
                function4 = constructor5;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = (i13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i15 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1410676695, "C133@5902L304:KolkataThemePandal2026View.kt#2thlc2");
            IconKt.m2150Iconww6aTOc(PaletteKt.getPalette(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), ColorKt.getEmberOrangeBright(), $composer, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), $composer, 6);
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap6 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer, modifier3);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int i16 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function5 = constructor6;
                $composer.createNode(function5);
            } else {
                function5 = constructor6;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl6 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl6.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = (i16 >> 6) & 14;
                Composer composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i18 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1878313383, "C144@6509L10,142@6375L421,152@6967L10,150@6829L426:KolkataThemePandal2026View.kt#2thlc2");
                TextKt.m2693Text4IGK_g("2026 THEME PUJA SPECIAL", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
                TextKt.m2693Text4IGK_g("Kolkata Theme Pandal (2026)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(17), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SurfaceKt.m2543SurfaceT9BRK9s(null, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ColorKt.getAutoControlMatte(), 0L, 0.0f, 0.0f, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), ComposableLambdaKt.rememberComposableLambda(1073730969, true, new Function2() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return KolkataThemePandal2026ViewKt.KolkataThemePandal2026View$lambda$16$lambda$15$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5($filteredList, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, $composer, 54), $composer, 14156160, 57);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                TextKt.m2693Text4IGK_g("Official artistic themes for Durga Puja 2026 across premier clubs in North, South, and Central Kolkata.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(17), null, null, null, 0, 0, null, 16646140, null), $composer, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
            composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = (i16 >> 6) & 14;
            Composer composer3 = composer;
            ComposerKt.sourceInformationMarkerStart(composer3, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            int i110 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -1878313383, "C144@6509L10,142@6375L421,152@6967L10,150@6829L426:KolkataThemePandal2026View.kt#2thlc2");
            TextKt.m2693Text4IGK_g("2026 THEME PUJA SPECIAL", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer3, 6, 0, 65534);
            TextKt.m2693Text4IGK_g("Kolkata Theme Pandal (2026)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(17), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer3, 6, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SurfaceKt.m2543SurfaceT9BRK9s(null, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ColorKt.getAutoControlMatte(), 0L, 0.0f, 0.0f, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), ComposableLambdaKt.rememberComposableLambda(1073730969, true, new Function2() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return KolkataThemePandal2026ViewKt.KolkataThemePandal2026View$lambda$16$lambda$15$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5($filteredList, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 14156160, 57);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            TextKt.m2693Text4IGK_g("Official artistic themes for Durga Puja 2026 across premier clubs in North, South, and Central Kolkata.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(17), null, null, null, 0, 0, null, 16646140, null), $composer, 6, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit KolkataThemePandal2026View$lambda$16$lambda$15$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(List $filteredList, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C169@7822L10,166@7594L503:KolkataThemePandal2026View.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1073730969, $changed, -1, "com.example.ui.screens.KolkataThemePandal2026View.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (KolkataThemePandal2026View.kt:166)");
            }
            TextKt.m2693Text4IGK_g($filteredList.size() + " Pandals", PaddingKt.m671paddingVpY3zN4(Modifier.INSTANCE, Dp.m6622constructorimpl(9), Dp.m6622constructorimpl(4)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Object KolkataThemePandal2026View$lambda$16$lambda$15$lambda$10(ThemePandalItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:110:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:111:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:114:0x042c  */
    /* JADX WARN: Code duplicated, block: B:117:0x043f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0442  */
    /* JADX WARN: Code duplicated, block: B:122:0x050a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0516  */
    /* JADX WARN: Code duplicated, block: B:126:0x051c  */
    /* JADX WARN: Code duplicated, block: B:129:0x054f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0565 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0638  */
    /* JADX WARN: Code duplicated, block: B:140:0x0644  */
    /* JADX WARN: Code duplicated, block: B:141:0x064a  */
    /* JADX WARN: Code duplicated, block: B:144:0x067d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0693 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:153:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:156:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:160:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:163:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:164:0x0815  */
    /* JADX WARN: Code duplicated, block: B:167:0x082e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0833  */
    /* JADX WARN: Code duplicated, block: B:171:0x093e  */
    /* JADX WARN: Code duplicated, block: B:174:0x094a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0950  */
    /* JADX WARN: Code duplicated, block: B:178:0x0983  */
    /* JADX WARN: Code duplicated, block: B:181:0x0996  */
    /* JADX WARN: Code duplicated, block: B:182:0x0999  */
    /* JADX WARN: Code duplicated, block: B:186:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:189:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:190:0x0a6a  */
    /* JADX WARN: Code duplicated, block: B:193:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0ab3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x0bb8  */
    /* JADX WARN: Code duplicated, block: B:204:0x0bc4  */
    /* JADX WARN: Code duplicated, block: B:205:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:208:0x0bfd  */
    /* JADX WARN: Code duplicated, block: B:212:0x0c13 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:216:0x0ddd  */
    /* JADX WARN: Code duplicated, block: B:219:0x0de9  */
    /* JADX WARN: Code duplicated, block: B:220:0x0def  */
    /* JADX WARN: Code duplicated, block: B:223:0x0e22  */
    /* JADX WARN: Code duplicated, block: B:226:0x0e35  */
    /* JADX WARN: Code duplicated, block: B:227:0x0e38  */
    /* JADX WARN: Code duplicated, block: B:231:0x0f08  */
    /* JADX WARN: Code duplicated, block: B:234:0x0f14  */
    /* JADX WARN: Code duplicated, block: B:235:0x0f1a  */
    /* JADX WARN: Code duplicated, block: B:238:0x0f4d  */
    /* JADX WARN: Code duplicated, block: B:242:0x0f63 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:246:0x1101  */
    /* JADX WARN: Code duplicated, block: B:249:0x110d  */
    /* JADX WARN: Code duplicated, block: B:250:0x1113  */
    /* JADX WARN: Code duplicated, block: B:253:0x1146  */
    /* JADX WARN: Code duplicated, block: B:257:0x115c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:261:0x1393  */
    /* JADX WARN: Code duplicated, block: B:264:0x139f  */
    /* JADX WARN: Code duplicated, block: B:265:0x13a3  */
    /* JADX WARN: Code duplicated, block: B:268:0x13cd  */
    /* JADX WARN: Code duplicated, block: B:271:0x13e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:275:0x1558  */
    public static final void ThemePandalCardItem(final ThemePandalItem item, final boolean isVisited, final Function0<Unit> onCardClick, final Function0<Unit> onToggleVisited, final Function0<Unit> onOpenMap, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Object objMutableInteractionSource;
        Object obj;
        long autoControlBorder;
        int i2;
        Object obj2;
        Function0<ComposeUiNode> function0;
        Composer composer;
        Composer composer2;
        MeasurePolicy measurePolicyColumnMeasurePolicy;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3652constructorimpl;
        MeasurePolicy measurePolicy;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function1;
        Composer composerM3652constructorimpl2;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function2;
        Composer composerM3652constructorimpl3;
        boolean z;
        boolean z2;
        Object obj3;
        long autoControlMatte;
        long autoControlBorder2;
        int currentCompositeKeyHash4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function3;
        Composer composerM3652constructorimpl4;
        int $dirty;
        int currentCompositeKeyHash5;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function4;
        Composer composerM3652constructorimpl5;
        int currentCompositeKeyHash6;
        Function0<ComposeUiNode> constructor6;
        Function0<ComposeUiNode> function5;
        Composer composerM3652constructorimpl6;
        int currentCompositeKeyHash7;
        Function0<ComposeUiNode> constructor7;
        Function0<ComposeUiNode> function6;
        Composer composerM3652constructorimpl7;
        Composer composer3;
        Composer composer4;
        int currentCompositeKeyHash8;
        Function0<ComposeUiNode> constructor8;
        Function0<ComposeUiNode> function7;
        Composer composerM3652constructorimpl8;
        int currentCompositeKeyHash9;
        Function0<ComposeUiNode> constructor9;
        Function0<ComposeUiNode> function8;
        Composer composerM3652constructorimpl9;
        int currentCompositeKeyHash10;
        Function0<ComposeUiNode> constructor10;
        Composer composerM3652constructorimpl10;
        Composer $composer2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
        Intrinsics.checkNotNullParameter(onToggleVisited, "onToggleVisited");
        Intrinsics.checkNotNullParameter(onOpenMap, "onOpenMap");
        Composer $composer3 = $composer.startRestartGroup(-717338416);
        ComposerKt.sourceInformation($composer3, "C(ThemePandalCardItem)P(1!1,3,5,4)218@9456L7,219@9492L39,220@9571L25,222@9619L220,234@9933L85,248@10437L138,231@9845L8893:KolkataThemePandal2026View.kt#2thlc2");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(isVisited) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changedInstance(onCardClick) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changedInstance(onToggleVisited) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changedInstance(onOpenMap) ? 16384 : 8192;
        }
        int i3 = i & 32;
        if (i3 != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            modifier2 = modifier;
        } else if ((196608 & $changed) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer3.changed(modifier2) ? 131072 : 65536;
        } else {
            modifier2 = modifier;
        }
        if ((74899 & $dirty2) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            $composer2 = $composer3;
        } else {
            Modifier modifier4 = i3 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-717338416, $dirty2, -1, "com.example.ui.screens.ThemePandalCardItem (KolkataThemePandal2026View.kt:217)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final View view = (View) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 2127525751, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
            Object objRememberedValue = $composer3.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableInteractionSource = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(objMutableInteractionSource);
            } else {
                objMutableInteractionSource = objRememberedValue;
            }
            MutableInteractionSource interactionSource = (MutableInteractionSource) objMutableInteractionSource;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(ThemePandalCardItem$lambda$19(PressInteractionKt.collectIsPressedAsState(interactionSource, $composer3, 6)) ? 0.975f : 1.0f, AnimationSpecKt.spring$default(0.78f, 380.0f, null, 4, null), 0.0f, "theme_card_scale", null, $composer3, 3120, 20);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 2127539909, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
            boolean zChanged = $composer3.changed(stateAnimateFloatAsState);
            Object objRememberedValue2 = $composer3.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$22$lambda$21(stateAnimateFloatAsState, (GraphicsLayerScope) obj4);
                    }
                };
                $composer3.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifierM225backgroundbw27NRU$default = BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxWidth$default, (Function1) obj), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18))), ColorKt.getAutoCardMatteElevated(), null, 2, null);
            float fM6622constructorimpl = Dp.m6622constructorimpl(1);
            if (isVisited) {
                long visitedGreen = ColorKt.getVisitedGreen();
                autoControlBorder = Color.m4157copywmQWz5c(visitedGreen, (14 & 1) != 0 ? Color.m4161getAlphaimpl(visitedGreen) : 0.6f, (14 & 2) != 0 ? Color.m4165getRedimpl(visitedGreen) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(visitedGreen) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(visitedGreen) : 0.0f);
            } else {
                autoControlBorder = ColorKt.getAutoControlBorder();
            }
            Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default, fM6622constructorimpl, autoControlBorder, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18)));
            ComposerKt.sourceInformationMarkerStart($composer3, 2127556090, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
            boolean zChangedInstance = $composer3.changedInstance(view) | (($dirty2 & 896) == 256);
            Object objRememberedValue3 = $composer3.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                i2 = 0;
                obj2 = new Function0() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$24$lambda$23(view, onCardClick);
                    }
                };
                $composer3.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue3;
                i2 = 0;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m670padding3ABfNKs(ClickableKt.m255clickableO2vRcR0(modifierM236borderxT4_qwU, interactionSource, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) obj2), Dp.m6622constructorimpl(16)), "theme_pandal_card_" + item.getId());
            int i4 = i2;
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash($composer3, i2);
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer3, modifierTestTag);
            Function0<ComposeUiNode> constructor11 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((i4 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor11;
                $composer3.createNode(function0);
            } else {
                function0 = constructor11;
                $composer3.useNode();
            }
            Composer composerM3652constructorimpl11 = Updater.m3652constructorimpl($composer3);
            Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl11.getInserting()) {
                composer = $composer3;
            } else {
                composer = $composer3;
                if (!Intrinsics.areEqual(composerM3652constructorimpl11.rememberedValue(), Integer.valueOf(currentCompositeKeyHash11))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = (i5 >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i7 = ((i4 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1389332320, "C256@10687L8045:KolkataThemePandal2026View.kt#2thlc2");
                Arrangement.Vertical verticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier5 = Modifier.INSTANCE;
                measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifier5);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i8 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl.getInserting()) {
                    measurePolicy = measurePolicyColumnMeasurePolicy;
                } else {
                    measurePolicy = measurePolicyColumnMeasurePolicy;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = (i8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i10 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1993532820, "C258@10807L2129,311@12984L1752,354@14790L1860,406@16784L10,404@16701L281,414@17047L1675:KolkataThemePandal2026View.kt#2thlc2");
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    Modifier modifier6 = modifier4;
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i11 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function1 = constructor2;
                        composer2.createNode(function1);
                    } else {
                        function1 = constructor2;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl2 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash3);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i12 = (i11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i13 = ((438 >> 6) & 112) | 6;
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1404829002, "C263@11025L746,284@11872L154,300@12568L354,283@11830L1092:KolkataThemePandal2026View.kt#2thlc2");
                    Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int i14 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function2 = constructor3;
                        composer2.createNode(function2);
                    } else {
                        function2 = constructor3;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash4);
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = (i14 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i16 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -835834206, "C266@11180L10,264@11086L324,274@11525L10,272@11431L322:KolkataThemePandal2026View.kt#2thlc2");
                    TextKt.m2693Text4IGK_g(item.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(15.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                    TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 599531754, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
                    boolean zChangedInstance2 = $composer3.changedInstance(view);
                    if (($dirty2 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = zChangedInstance2 | z;
                    Object objRememberedValue4 = composer2.rememberedValue();
                    if (!z2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        obj3 = new Function0() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$27$lambda$26(view, onToggleVisited);
                            }
                        };
                        composer2.updateRememberedValue(obj3);
                    } else {
                        obj3 = objRememberedValue4;
                    }
                    Function0 function9 = (Function0) obj3;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierClip = ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape());
                    if (isVisited) {
                        long visitedGreen2 = ColorKt.getVisitedGreen();
                        autoControlMatte = Color.m4157copywmQWz5c(visitedGreen2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(visitedGreen2) : 0.25f, (14 & 2) != 0 ? Color.m4165getRedimpl(visitedGreen2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(visitedGreen2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(visitedGreen2) : 0.0f);
                    } else {
                        autoControlMatte = ColorKt.getAutoControlMatte();
                    }
                    Modifier modifierM225backgroundbw27NRU$default2 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip, autoControlMatte, null, 2, null);
                    float fM6622constructorimpl2 = Dp.m6622constructorimpl(1);
                    if (isVisited) {
                        autoControlBorder2 = ColorKt.getVisitedGreen();
                    } else {
                        autoControlBorder2 = ColorKt.getAutoControlBorder();
                    }
                    IconButtonKt.IconButton(function9, BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default2, fM6622constructorimpl2, autoControlBorder2, RoundedCornerShapeKt.getCircleShape()), false, null, null, ComposableLambdaKt.rememberComposableLambda(-300402803, true, new Function2() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$28(isVisited, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierM225backgroundbw27NRU$default3 = BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null);
                    float fM6622constructorimpl3 = Dp.m6622constructorimpl(1);
                    long emberOrangePrimary = ColorKt.getEmberOrangePrimary();
                    Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default3, fM6622constructorimpl3, Color.m4157copywmQWz5c(emberOrangePrimary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangePrimary) : 0.4f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangePrimary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangePrimary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangePrimary) : 0.0f), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), Dp.m6622constructorimpl(12), Dp.m6622constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierM671paddingVpY3zN4);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int i17 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function3 = constructor4;
                        composer2.createNode(function3);
                    } else {
                        function3 = constructor4;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl4.getInserting()) {
                        $dirty = $dirty2;
                    } else {
                        $dirty = $dirty2;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i18 = (i17 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i19 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, 231668095, "C323@13456L1266:KolkataThemePandal2026View.kt#2thlc2");
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        Modifier modifier7 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifier7);
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int i20 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            function4 = constructor5;
                            composer2.createNode(function4);
                        } else {
                            function4 = constructor5;
                            composer2.useNode();
                        }
                        composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                            composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                            composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash6);
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i21 = (i20 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i22 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1384443145, "C324@13530L247,330@13798L39,331@13858L846:KolkataThemePandal2026View.kt#2thlc2");
                        IconKt.m2150Iconww6aTOc(PaletteKt.getPalette(Icons.Filled.INSTANCE), "Theme", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangeBright(), composer2, 3504, 0);
                        SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                        Modifier modifier8 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer2, modifier8);
                        constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        int i23 = ((((0 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            function5 = constructor6;
                            composer2.createNode(function5);
                        } else {
                            function5 = constructor6;
                            composer2.useNode();
                        }
                        composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                            composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                            composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash7);
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                        int i24 = (i23 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        int i25 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, 973166944, "C334@13996L10,332@13891L414,343@14433L10,341@14330L352:KolkataThemePandal2026View.kt#2thlc2");
                        TextKt.m2693Text4IGK_g("THEME 2026", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
                        TextKt.m2693Text4IGK_g(item.getTheme(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap8 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default3);
                        constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                        int i26 = ((((54 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            function6 = constructor7;
                            composer2.createNode(function6);
                        } else {
                            function6 = constructor7;
                            composer2.useNode();
                        }
                        composerM3652constructorimpl7 = Updater.m3652constructorimpl(composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3652constructorimpl7.getInserting()) {
                            composer3 = composer2;
                        } else {
                            composer3 = composer2;
                            if (!Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                            }
                            Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                            int i27 = (i26 >> 6) & 14;
                            composer4 = composer3;
                            ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                            int i28 = ((54 >> 6) & 112) | 6;
                            RowScope rowScope2 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                            Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null);
                            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                            CompositionLocalMap currentCompositionLocalMap9 = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default2);
                            constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                            int i29 = ((((384 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                function7 = constructor8;
                                composer4.createNode(function7);
                            } else {
                                function7 = constructor8;
                                composer4.useNode();
                            }
                            composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                            Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3652constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                                composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                                composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash9);
                            }
                            Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                            int i30 = (i29 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            int i31 = ((384 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                            IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                            TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            Modifier modifierWeight$default3 = RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null);
                            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                            CompositionLocalMap currentCompositionLocalMap10 = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default3);
                            constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                            int i32 = ((((384 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                function8 = constructor9;
                                composer4.createNode(function8);
                            } else {
                                function8 = constructor9;
                                composer4.useNode();
                            }
                            composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                            Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3652constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                                composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                                composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash10);
                            }
                            Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                            int i33 = (i32 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                            int i34 = ((384 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                            IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                            TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            String highlight = item.getHighlight();
                            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                            long textPrimary = ColorKt.getTextPrimary();
                            TextKt.m2693Text4IGK_g(highlight, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall, Color.m4157copywmQWz5c(textPrimary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.Horizontal horizontalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap11 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default4);
                            constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                            int i35 = ((((54 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor10);
                            } else {
                                composer2.useNode();
                            }
                            composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                            Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3652constructorimpl10.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl10.rememberedValue(), Integer.valueOf(currentCompositeKeyHash10))) {
                                composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                                composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash11);
                            }
                            Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                            int i36 = (i35 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                            int i37 = ((54 >> 6) & 112) | 6;
                            RowScope rowScope3 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                            Composer composer5 = composer;
                            $composer2 = $composer3;
                            ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                            ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer5.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier6;
                        }
                        composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                        composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash8);
                        Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                        int i210 = (i26 >> 6) & 14;
                        composer4 = composer3;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i211 = ((54 >> 6) & 112) | 6;
                        RowScope rowScope4 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                        Modifier modifierWeight$default4 = RowScope.weight$default(rowScope4, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically5, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap12 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default4);
                        constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                        int i212 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            function7 = constructor8;
                            composer4.createNode(function7);
                        } else {
                            function7 = constructor8;
                            composer4.useNode();
                        }
                        composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                        Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl8.getInserting()) {
                        }
                        composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                        composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash12);
                        Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                        int i38 = (i212 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                        int i39 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                        IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                        SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                        TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierWeight$default5 = RowScope.weight$default(rowScope4, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically6, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap13 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default5);
                        constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                        int i310 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            function8 = constructor9;
                            composer4.createNode(function8);
                        } else {
                            function8 = constructor9;
                            composer4.useNode();
                        }
                        composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                        Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl9.getInserting()) {
                        }
                        composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                        composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash13);
                        Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                        int i311 = (i310 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                        int i312 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                        IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                        SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                        TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        String highlight2 = item.getHighlight();
                        TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                        long textPrimary2 = ColorKt.getTextPrimary();
                        TextKt.m2693Text4IGK_g(highlight2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall2, Color.m4157copywmQWz5c(textPrimary2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary2) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary2) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                        Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalM550spacedBy0680j_6 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap14 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default5);
                        constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                        int i313 = ((((54 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor10);
                        } else {
                            composer2.useNode();
                        }
                        composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl10.getInserting()) {
                        }
                        composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                        composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash14);
                        Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                        int i314 = (i313 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i315 = ((54 >> 6) & 112) | 6;
                        RowScope rowScope5 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                        Composer composer6 = composer;
                        $composer2 = $composer3;
                        ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope5, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                        ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope5, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer6.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier6;
                    }
                    composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash5);
                    Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i110 = (i17 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 231668095, "C323@13456L1266:KolkataThemePandal2026View.kt#2thlc2");
                    Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier9 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically7, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap15 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer2, modifier9);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int i213 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function4 = constructor5;
                        composer2.createNode(function4);
                    } else {
                        function4 = constructor5;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl5.getInserting()) {
                    }
                    composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash15);
                    Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                    int i214 = (i213 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                    int i215 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1384443145, "C324@13530L247,330@13798L39,331@13858L846:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(PaletteKt.getPalette(Icons.Filled.INSTANCE), "Theme", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangeBright(), composer2, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Modifier modifier10 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap16 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composer2, modifier10);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int i216 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function5 = constructor6;
                        composer2.createNode(function5);
                    } else {
                        function5 = constructor6;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl6.getInserting()) {
                    }
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash16);
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                    int i217 = (i216 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    int i218 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 973166944, "C334@13996L10,332@13891L414,343@14433L10,341@14330L352:KolkataThemePandal2026View.kt#2thlc2");
                    TextKt.m2693Text4IGK_g("THEME 2026", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
                    TextKt.m2693Text4IGK_g(item.getTheme(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_7 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap17 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default6);
                    constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                    int i219 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function6 = constructor7;
                        composer2.createNode(function6);
                    } else {
                        function6 = constructor7;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl7 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyRowMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl7.getInserting()) {
                        composer3 = composer2;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                        int i2110 = (i219 >> 6) & 14;
                        composer4 = composer3;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i2111 = ((54 >> 6) & 112) | 6;
                        RowScope rowScope6 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                        Modifier modifierWeight$default6 = RowScope.weight$default(rowScope6, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically8, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap18 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default6);
                        constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                        int i2112 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            function7 = constructor8;
                            composer4.createNode(function7);
                        } else {
                            function7 = constructor8;
                            composer4.useNode();
                        }
                        composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                        Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl8.getInserting()) {
                        }
                        composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                        composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash18);
                        Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                        int i316 = (i2112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                        int i317 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                        IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                        SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                        TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierWeight$default7 = RowScope.weight$default(rowScope6, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy13 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically9, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap19 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default7);
                        constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                        int i318 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            function8 = constructor9;
                            composer4.createNode(function8);
                        } else {
                            function8 = constructor9;
                            composer4.useNode();
                        }
                        composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                        Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl9.getInserting()) {
                        }
                        composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                        composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash19);
                        Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                        int i319 = (i318 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                        int i3110 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                        IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                        SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                        TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        String highlight3 = item.getHighlight();
                        TextStyle bodySmall3 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                        long textPrimary3 = ColorKt.getTextPrimary();
                        TextKt.m2693Text4IGK_g(highlight3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall3, Color.m4157copywmQWz5c(textPrimary3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary3) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary3) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                        Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalM550spacedBy0680j_8 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy14 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_8, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap110 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default7);
                        constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                        int i3111 = ((((54 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor10);
                        } else {
                            composer2.useNode();
                        }
                        composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl10.getInserting()) {
                        }
                        composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                        composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash110);
                        Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3112 = (i3111 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i3113 = ((54 >> 6) & 112) | 6;
                        RowScope rowScope7 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                        Composer composer7 = composer;
                        $composer2 = $composer3;
                        ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope7, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                        ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope7, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer7.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier6;
                    } else {
                        composer3 = composer2;
                    }
                    composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                    composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash17);
                    Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2113 = (i219 >> 6) & 14;
                    composer4 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i2114 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope8 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                    Modifier modifierWeight$default8 = RowScope.weight$default(rowScope8, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically10 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy15 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically10, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap111 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default8);
                    constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    int i2115 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function7 = constructor8;
                        composer4.createNode(function7);
                    } else {
                        function7 = constructor8;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl8.getInserting()) {
                    }
                    composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                    composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash111);
                    Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3114 = (i2115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                    int i3115 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Modifier modifierWeight$default9 = RowScope.weight$default(rowScope8, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically11 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy16 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically11, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap112 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default9);
                    constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                    int i3116 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function8 = constructor9;
                        composer4.createNode(function8);
                    } else {
                        function8 = constructor9;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl9.getInserting()) {
                    }
                    composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                    composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash112);
                    Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3117 = (i3116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                    int i3118 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    String highlight4 = item.getHighlight();
                    TextStyle bodySmall4 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                    long textPrimary4 = ColorKt.getTextPrimary();
                    TextKt.m2693Text4IGK_g(highlight4, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall4, Color.m4157copywmQWz5c(textPrimary4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary4) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary4) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                    Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_9 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy17 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_9, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap113 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default8);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int i3119 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor10);
                    } else {
                        composer2.useNode();
                    }
                    composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl10.getInserting()) {
                    }
                    composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                    composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash113);
                    Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i31110 = (i3119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i31111 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope9 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                    Composer composer8 = composer;
                    $composer2 = $composer3;
                    ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope9, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                    ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope9, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier6;
                }
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i40 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i112 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1993532820, "C258@10807L2129,311@12984L1752,354@14790L1860,406@16784L10,404@16701L281,414@17047L1675:KolkataThemePandal2026View.kt#2thlc2");
                Modifier modifierFillMaxWidth$default9 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically12 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                Modifier modifier11 = modifier4;
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy18 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically12, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap20 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier20 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default9);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i113 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function1 = constructor2;
                    composer2.createNode(function1);
                } else {
                    function1 = constructor2;
                    composer2.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap20, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash20 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting()) {
                }
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash20);
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier20, ComposeUiNode.INSTANCE.getSetModifier());
                int i114 = (i113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i115 = ((438 >> 6) & 112) | 6;
                RowScope rowScope10 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1404829002, "C263@11025L746,284@11872L154,300@12568L354,283@11830L1092:KolkataThemePandal2026View.kt#2thlc2");
                Modifier modifierWeight$default10 = RowScope.weight$default(rowScope10, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap21 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier21 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default10);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i116 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function2 = constructor3;
                    composer2.createNode(function2);
                } else {
                    function2 = constructor3;
                    composer2.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap21, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash21 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting()) {
                }
                composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash21);
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier21, ComposeUiNode.INSTANCE.getSetModifier());
                int i117 = (i116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i118 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -835834206, "C266@11180L10,264@11086L324,274@11525L10,272@11431L322:KolkataThemePandal2026View.kt#2thlc2");
                TextKt.m2693Text4IGK_g(item.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(15.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 599531754, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
                boolean zChangedInstance3 = $composer3.changedInstance(view);
                if (($dirty2 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zChangedInstance3 | z;
                Object objRememberedValue5 = composer2.rememberedValue();
                if (z2) {
                    obj3 = new Function0() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$27$lambda$26(view, onToggleVisited);
                        }
                    };
                    composer2.updateRememberedValue(obj3);
                } else {
                    obj3 = new Function0() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$27$lambda$26(view, onToggleVisited);
                        }
                    };
                    composer2.updateRememberedValue(obj3);
                }
                Function0 function10 = (Function0) obj3;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierClip2 = ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape());
                if (isVisited) {
                    long visitedGreen3 = ColorKt.getVisitedGreen();
                    autoControlMatte = Color.m4157copywmQWz5c(visitedGreen3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(visitedGreen3) : 0.25f, (14 & 2) != 0 ? Color.m4165getRedimpl(visitedGreen3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(visitedGreen3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(visitedGreen3) : 0.0f);
                } else {
                    autoControlMatte = ColorKt.getAutoControlMatte();
                }
                Modifier modifierM225backgroundbw27NRU$default4 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip2, autoControlMatte, null, 2, null);
                float fM6622constructorimpl4 = Dp.m6622constructorimpl(1);
                if (isVisited) {
                    autoControlBorder2 = ColorKt.getVisitedGreen();
                } else {
                    autoControlBorder2 = ColorKt.getAutoControlBorder();
                }
                IconButtonKt.IconButton(function10, BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default4, fM6622constructorimpl4, autoControlBorder2, RoundedCornerShapeKt.getCircleShape()), false, null, null, ComposableLambdaKt.rememberComposableLambda(-300402803, true, new Function2() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$28(isVisited, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierM225backgroundbw27NRU$default5 = BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null);
                float fM6622constructorimpl5 = Dp.m6622constructorimpl(1);
                long emberOrangePrimary2 = ColorKt.getEmberOrangePrimary();
                Modifier modifierM671paddingVpY3zN5 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default5, fM6622constructorimpl5, Color.m4157copywmQWz5c(emberOrangePrimary2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangePrimary2) : 0.4f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangePrimary2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangePrimary2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangePrimary2) : 0.0f), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), Dp.m6622constructorimpl(12), Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier22 = ComposedModifierKt.materializeModifier(composer2, modifierM671paddingVpY3zN5);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i119 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function3 = constructor4;
                    composer2.createNode(function3);
                } else {
                    function3 = constructor4;
                    composer2.useNode();
                }
                composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash22 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl4.getInserting()) {
                    $dirty = $dirty2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1110 = (i119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    int i1111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 231668095, "C323@13456L1266:KolkataThemePandal2026View.kt#2thlc2");
                    Alignment.Vertical centerVertically13 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier12 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy19 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically13, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap114 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composer2, modifier12);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int i2116 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function4 = constructor5;
                        composer2.createNode(function4);
                    } else {
                        function4 = constructor5;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl5.getInserting()) {
                    }
                    composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash114);
                    Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2117 = (i2116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                    int i2118 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1384443145, "C324@13530L247,330@13798L39,331@13858L846:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(PaletteKt.getPalette(Icons.Filled.INSTANCE), "Theme", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangeBright(), composer2, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Modifier modifier13 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap115 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composer2, modifier13);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int i2119 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function5 = constructor6;
                        composer2.createNode(function5);
                    } else {
                        function5 = constructor6;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl6.getInserting()) {
                    }
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash115);
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2120 = (i2119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                    int i2121 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 973166944, "C334@13996L10,332@13891L414,343@14433L10,341@14330L352:KolkataThemePandal2026View.kt#2thlc2");
                    TextKt.m2693Text4IGK_g("THEME 2026", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
                    TextKt.m2693Text4IGK_g(item.getTheme(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierFillMaxWidth$default10 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_10 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy110 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_10, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap116 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default10);
                    constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                    int i2122 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function6 = constructor7;
                        composer2.createNode(function6);
                    } else {
                        function6 = constructor7;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl7 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyRowMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl7.getInserting()) {
                        composer3 = composer2;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                        int i21110 = (i2122 >> 6) & 14;
                        composer4 = composer3;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i21111 = ((54 >> 6) & 112) | 6;
                        RowScope rowScope11 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                        Modifier modifierWeight$default11 = RowScope.weight$default(rowScope11, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Alignment.Vertical centerVertically14 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy111 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically14, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap117 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default11);
                        constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                        int i21112 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            function7 = constructor8;
                            composer4.createNode(function7);
                        } else {
                            function7 = constructor8;
                            composer4.useNode();
                        }
                        composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                        Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl8.getInserting()) {
                        }
                        composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                        composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash117);
                        Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                        int i31112 = (i21112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                        int i31113 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                        IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                        SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                        TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierWeight$default12 = RowScope.weight$default(rowScope11, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Alignment.Vertical centerVertically15 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy112 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically15, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap118 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default12);
                        constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                        int i31114 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            function8 = constructor9;
                            composer4.createNode(function8);
                        } else {
                            function8 = constructor9;
                            composer4.useNode();
                        }
                        composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                        Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl9.getInserting()) {
                        }
                        composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                        composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash118);
                        Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                        int i31115 = (i31114 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                        int i31116 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                        IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                        SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                        TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        String highlight5 = item.getHighlight();
                        TextStyle bodySmall5 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                        long textPrimary5 = ColorKt.getTextPrimary();
                        TextKt.m2693Text4IGK_g(highlight5, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall5, Color.m4157copywmQWz5c(textPrimary5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary5) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary5) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                        Modifier modifierFillMaxWidth$default11 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalM550spacedBy0680j_11 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy113 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_11, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap119 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default11);
                        constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                        int i31117 = ((((54 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor10);
                        } else {
                            composer2.useNode();
                        }
                        composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl10.getInserting()) {
                        }
                        composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                        composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash119);
                        Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                        int i31118 = (i31117 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i31119 = ((54 >> 6) & 112) | 6;
                        RowScope rowScope12 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                        Composer composer9 = composer;
                        $composer2 = $composer3;
                        ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope12, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                        ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope12, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer9.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        ComposerKt.sourceInformationMarkerEnd(composer9);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier11;
                    } else {
                        composer3 = composer2;
                    }
                    composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                    composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash116);
                    Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21113 = (i2122 >> 6) & 14;
                    composer4 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i21114 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope13 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                    Modifier modifierWeight$default13 = RowScope.weight$default(rowScope13, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically16 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy114 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically16, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap1110 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default13);
                    constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    int i21115 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function7 = constructor8;
                        composer4.createNode(function7);
                    } else {
                        function7 = constructor8;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl8.getInserting()) {
                    }
                    composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                    composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash1110);
                    Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                    int i311110 = (i21115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
                    int i311111 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Modifier modifierWeight$default14 = RowScope.weight$default(rowScope13, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically17 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy115 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically17, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap1111 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default14);
                    constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                    int i311112 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function8 = constructor9;
                        composer4.createNode(function8);
                    } else {
                        function8 = constructor9;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl9.getInserting()) {
                    }
                    composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                    composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash1111);
                    Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i311113 = (i311112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
                    int i311114 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    String highlight6 = item.getHighlight();
                    TextStyle bodySmall6 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                    long textPrimary6 = ColorKt.getTextPrimary();
                    TextKt.m2693Text4IGK_g(highlight6, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall6, Color.m4157copywmQWz5c(textPrimary6, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary6) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary6) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary6) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary6) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                    Modifier modifierFillMaxWidth$default12 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_12 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy116 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_12, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap1112 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default12);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int i311115 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor10);
                    } else {
                        composer2.useNode();
                    }
                    composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl10.getInserting()) {
                    }
                    composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                    composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash1112);
                    Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i311116 = (i311115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i311117 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope14 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                    Composer composer10 = composer;
                    $composer2 = $composer3;
                    ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope14, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                    ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope14, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer10.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier11;
                } else {
                    $dirty = $dirty2;
                }
                composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash22);
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
                int i1112 = (i119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                int i1113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 231668095, "C323@13456L1266:KolkataThemePandal2026View.kt#2thlc2");
                Alignment.Vertical centerVertically18 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier14 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy117 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically18, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1113 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier(composer2, modifier14);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i21116 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function4 = constructor5;
                    composer2.createNode(function4);
                } else {
                    function4 = constructor5;
                    composer2.useNode();
                }
                composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl5.getInserting()) {
                }
                composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash1113);
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
                int i21117 = (i21116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance16 = RowScopeInstance.INSTANCE;
                int i21118 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1384443145, "C324@13530L247,330@13798L39,331@13858L846:KolkataThemePandal2026View.kt#2thlc2");
                IconKt.m2150Iconww6aTOc(PaletteKt.getPalette(Icons.Filled.INSTANCE), "Theme", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangeBright(), composer2, 3504, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier15 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1114 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier(composer2, modifier15);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i21119 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function5 = constructor6;
                    composer2.createNode(function5);
                } else {
                    function5 = constructor6;
                    composer2.useNode();
                }
                composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl6.getInserting()) {
                }
                composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash1114);
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier1114, ComposeUiNode.INSTANCE.getSetModifier());
                int i2123 = (i21119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                int i2124 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 973166944, "C334@13996L10,332@13891L414,343@14433L10,341@14330L352:KolkataThemePandal2026View.kt#2thlc2");
                TextKt.m2693Text4IGK_g("THEME 2026", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
                TextKt.m2693Text4IGK_g(item.getTheme(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierFillMaxWidth$default13 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalM550spacedBy0680j_13 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy118 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_13, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1115 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default13);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int i2125 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function6 = constructor7;
                    composer2.createNode(function6);
                } else {
                    function6 = constructor7;
                    composer2.useNode();
                }
                composerM3652constructorimpl7 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyRowMeasurePolicy118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl7.getInserting()) {
                    composer3 = composer2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211110 = (i2125 >> 6) & 14;
                    composer4 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i211111 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope15 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                    Modifier modifierWeight$default15 = RowScope.weight$default(rowScope15, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically19 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy119 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically19, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap1116 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1116 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default15);
                    constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    int i211112 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function7 = constructor8;
                        composer4.createNode(function7);
                    } else {
                        function7 = constructor8;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl8.getInserting()) {
                    }
                    composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                    composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash1116);
                    Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier1116, ComposeUiNode.INSTANCE.getSetModifier());
                    int i311118 = (i211112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance17 = RowScopeInstance.INSTANCE;
                    int i311119 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Modifier modifierWeight$default16 = RowScope.weight$default(rowScope15, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically110 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy1110 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically110, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap1117 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1117 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default16);
                    constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                    int i3111110 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function8 = constructor9;
                        composer4.createNode(function8);
                    } else {
                        function8 = constructor9;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl9.getInserting()) {
                    }
                    composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                    composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash1117);
                    Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier1117, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3111111 = (i3111110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance18 = RowScopeInstance.INSTANCE;
                    int i3111112 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    String highlight7 = item.getHighlight();
                    TextStyle bodySmall7 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                    long textPrimary7 = ColorKt.getTextPrimary();
                    TextKt.m2693Text4IGK_g(highlight7, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall7, Color.m4157copywmQWz5c(textPrimary7, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary7) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary7) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary7) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary7) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                    Modifier modifierFillMaxWidth$default14 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_14 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy1111 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_14, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap1118 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1118 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default14);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int i3111113 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor10);
                    } else {
                        composer2.useNode();
                    }
                    composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl10.getInserting()) {
                    }
                    composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                    composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash1118);
                    Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier1118, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3111114 = (i3111113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i3111115 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope16 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                    Composer composer11 = composer;
                    $composer2 = $composer3;
                    ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope16, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                    ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope16, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer11.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier11;
                } else {
                    composer3 = composer2;
                }
                composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash1115);
                Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
                int i211113 = (i2125 >> 6) & 14;
                composer4 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i211114 = ((54 >> 6) & 112) | 6;
                RowScope rowScope17 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                Modifier modifierWeight$default17 = RowScope.weight$default(rowScope17, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment.Vertical centerVertically111 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy1112 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically111, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                CompositionLocalMap currentCompositionLocalMap1119 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1119 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default17);
                constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i211115 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    function7 = constructor8;
                    composer4.createNode(function7);
                } else {
                    function7 = constructor8;
                    composer4.useNode();
                }
                composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl8.getInserting()) {
                }
                composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash1119);
                Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier1119, ComposeUiNode.INSTANCE.getSetModifier());
                int i3111116 = (i211115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance19 = RowScopeInstance.INSTANCE;
                int i3111117 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                Modifier modifierWeight$default18 = RowScope.weight$default(rowScope17, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment.Vertical centerVertically112 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy1113 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically112, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                CompositionLocalMap currentCompositionLocalMap11110 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11110 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default18);
                constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int i3111118 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    function8 = constructor9;
                    composer4.createNode(function8);
                } else {
                    function8 = constructor9;
                    composer4.useNode();
                }
                composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy1113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl9.getInserting()) {
                }
                composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash11110);
                Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier11110, ComposeUiNode.INSTANCE.getSetModifier());
                int i3111119 = (i3111118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance110 = RowScopeInstance.INSTANCE;
                int i31111110 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                String highlight8 = item.getHighlight();
                TextStyle bodySmall8 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                long textPrimary8 = ColorKt.getTextPrimary();
                TextKt.m2693Text4IGK_g(highlight8, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall8, Color.m4157copywmQWz5c(textPrimary8, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary8) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary8) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary8) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary8) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                Modifier modifierFillMaxWidth$default15 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalM550spacedBy0680j_15 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy1114 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_15, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap11111 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11111 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default15);
                constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int i31111111 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor10);
                } else {
                    composer2.useNode();
                }
                composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy1114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl10.getInserting()) {
                }
                composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash11111);
                Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier11111, ComposeUiNode.INSTANCE.getSetModifier());
                int i31111112 = (i31111111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i31111113 = ((54 >> 6) & 112) | 6;
                RowScope rowScope18 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                Composer composer12 = composer;
                $composer2 = $composer3;
                ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope18, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope18, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer12.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer12);
                ComposerKt.sourceInformationMarkerEnd(composer12);
                ComposerKt.sourceInformationMarkerEnd(composer12);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier11;
            }
            composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
            composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash);
            Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i41 = (i5 >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
            int i42 = ((i4 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1389332320, "C256@10687L8045:KolkataThemePandal2026View.kt#2thlc2");
            Arrangement.Vertical verticalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier16 = Modifier.INSTANCE;
            measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap23 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier23 = ComposedModifierKt.materializeModifier(composer2, modifier16);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i43 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap23, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash23 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl.getInserting()) {
                measurePolicy = measurePolicyColumnMeasurePolicy;
                if (!Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier23, ComposeUiNode.INSTANCE.getSetModifier());
                int i44 = (i43 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                int i1114 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1993532820, "C258@10807L2129,311@12984L1752,354@14790L1860,406@16784L10,404@16701L281,414@17047L1675:KolkataThemePandal2026View.kt#2thlc2");
                Modifier modifierFillMaxWidth$default16 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically113 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.Horizontal spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
                Modifier modifier17 = modifier4;
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy120 = RowKt.rowMeasurePolicy(spaceBetween3, centerVertically113, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap24 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier24 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default16);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i1115 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function1 = constructor2;
                    composer2.createNode(function1);
                } else {
                    function1 = constructor2;
                    composer2.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy120, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap24, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash24 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting()) {
                }
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash24);
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier24, ComposeUiNode.INSTANCE.getSetModifier());
                int i1116 = (i1115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i1117 = ((438 >> 6) & 112) | 6;
                RowScope rowScope19 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1404829002, "C263@11025L746,284@11872L154,300@12568L354,283@11830L1092:KolkataThemePandal2026View.kt#2thlc2");
                Modifier modifierWeight$default19 = RowScope.weight$default(rowScope19, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap25 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier25 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default19);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i1118 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function2 = constructor3;
                    composer2.createNode(function2);
                } else {
                    function2 = constructor3;
                    composer2.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap25, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash25 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting()) {
                }
                composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash25);
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier25, ComposeUiNode.INSTANCE.getSetModifier());
                int i1119 = (i1118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                int i1120 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -835834206, "C266@11180L10,264@11086L324,274@11525L10,272@11431L322:KolkataThemePandal2026View.kt#2thlc2");
                TextKt.m2693Text4IGK_g(item.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(15.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 599531754, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
                boolean zChangedInstance4 = $composer3.changedInstance(view);
                if (($dirty2 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zChangedInstance4 | z;
                Object objRememberedValue6 = composer2.rememberedValue();
                if (z2) {
                    obj3 = new Function0() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$27$lambda$26(view, onToggleVisited);
                        }
                    };
                    composer2.updateRememberedValue(obj3);
                } else {
                    obj3 = new Function0() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$27$lambda$26(view, onToggleVisited);
                        }
                    };
                    composer2.updateRememberedValue(obj3);
                }
                Function0 function11 = (Function0) obj3;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierClip3 = ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape());
                if (isVisited) {
                    long visitedGreen4 = ColorKt.getVisitedGreen();
                    autoControlMatte = Color.m4157copywmQWz5c(visitedGreen4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(visitedGreen4) : 0.25f, (14 & 2) != 0 ? Color.m4165getRedimpl(visitedGreen4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(visitedGreen4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(visitedGreen4) : 0.0f);
                } else {
                    autoControlMatte = ColorKt.getAutoControlMatte();
                }
                Modifier modifierM225backgroundbw27NRU$default6 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip3, autoControlMatte, null, 2, null);
                float fM6622constructorimpl6 = Dp.m6622constructorimpl(1);
                if (isVisited) {
                    autoControlBorder2 = ColorKt.getVisitedGreen();
                } else {
                    autoControlBorder2 = ColorKt.getAutoControlBorder();
                }
                IconButtonKt.IconButton(function11, BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default6, fM6622constructorimpl6, autoControlBorder2, RoundedCornerShapeKt.getCircleShape()), false, null, null, ComposableLambdaKt.rememberComposableLambda(-300402803, true, new Function2() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$28(isVisited, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierM225backgroundbw27NRU$default7 = BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null);
                float fM6622constructorimpl7 = Dp.m6622constructorimpl(1);
                long emberOrangePrimary3 = ColorKt.getEmberOrangePrimary();
                Modifier modifierM671paddingVpY3zN6 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default7, fM6622constructorimpl7, Color.m4157copywmQWz5c(emberOrangePrimary3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangePrimary3) : 0.4f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangePrimary3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangePrimary3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangePrimary3) : 0.0f), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), Dp.m6622constructorimpl(12), Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap26 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier26 = ComposedModifierKt.materializeModifier(composer2, modifierM671paddingVpY3zN6);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i1121 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function3 = constructor4;
                    composer2.createNode(function3);
                } else {
                    function3 = constructor4;
                    composer2.useNode();
                }
                composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap26, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash26 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl4.getInserting()) {
                    $dirty = $dirty2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier26, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11110 = (i1121 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    int i11111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 231668095, "C323@13456L1266:KolkataThemePandal2026View.kt#2thlc2");
                    Alignment.Vertical centerVertically114 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    Modifier modifier18 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy1115 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically114, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap11112 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11112 = ComposedModifierKt.materializeModifier(composer2, modifier18);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int i211116 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function4 = constructor5;
                        composer2.createNode(function4);
                    } else {
                        function4 = constructor5;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy1115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl5.getInserting()) {
                    }
                    composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash11112);
                    Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier11112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211117 = (i211116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance111 = RowScopeInstance.INSTANCE;
                    int i211118 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1384443145, "C324@13530L247,330@13798L39,331@13858L846:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(PaletteKt.getPalette(Icons.Filled.INSTANCE), "Theme", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangeBright(), composer2, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    Modifier modifier19 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap11113 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11113 = ComposedModifierKt.materializeModifier(composer2, modifier19);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    int i211119 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function5 = constructor6;
                        composer2.createNode(function5);
                    } else {
                        function5 = constructor6;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap11113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl6.getInserting()) {
                    }
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash11113);
                    Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier11113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2126 = (i211119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
                    int i2127 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 973166944, "C334@13996L10,332@13891L414,343@14433L10,341@14330L352:KolkataThemePandal2026View.kt#2thlc2");
                    TextKt.m2693Text4IGK_g("THEME 2026", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
                    TextKt.m2693Text4IGK_g(item.getTheme(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierFillMaxWidth$default17 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_16 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy1116 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_16, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap11114 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11114 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default17);
                    constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                    int i2128 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function6 = constructor7;
                        composer2.createNode(function6);
                    } else {
                        function6 = constructor7;
                        composer2.useNode();
                    }
                    composerM3652constructorimpl7 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyRowMeasurePolicy1116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3652constructorimpl7.getInserting()) {
                        composer3 = composer2;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier11114, ComposeUiNode.INSTANCE.getSetModifier());
                        int i2111110 = (i2128 >> 6) & 14;
                        composer4 = composer3;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i2111111 = ((54 >> 6) & 112) | 6;
                        RowScope rowScope110 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                        Modifier modifierWeight$default110 = RowScope.weight$default(rowScope110, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Alignment.Vertical centerVertically115 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy1117 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically115, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap11115 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11115 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default110);
                        constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                        int i2111112 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            function7 = constructor8;
                            composer4.createNode(function7);
                        } else {
                            function7 = constructor8;
                            composer4.useNode();
                        }
                        composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                        Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy1117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap11115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl8.getInserting()) {
                        }
                        composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                        composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash11115);
                        Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier11115, ComposeUiNode.INSTANCE.getSetModifier());
                        int i31111114 = (i2111112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance112 = RowScopeInstance.INSTANCE;
                        int i31111115 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                        IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                        SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                        TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierWeight$default111 = RowScope.weight$default(rowScope110, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Alignment.Vertical centerVertically116 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy1118 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically116, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap11116 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11116 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default111);
                        constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                        int i31111116 = ((((384 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            function8 = constructor9;
                            composer4.createNode(function8);
                        } else {
                            function8 = constructor9;
                            composer4.useNode();
                        }
                        composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                        Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy1118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap11116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl9.getInserting()) {
                        }
                        composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                        composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash11116);
                        Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier11116, ComposeUiNode.INSTANCE.getSetModifier());
                        int i31111117 = (i31111116 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance113 = RowScopeInstance.INSTANCE;
                        int i31111118 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                        IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                        SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                        TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        String highlight9 = item.getHighlight();
                        TextStyle bodySmall9 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                        long textPrimary9 = ColorKt.getTextPrimary();
                        TextKt.m2693Text4IGK_g(highlight9, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall9, Color.m4157copywmQWz5c(textPrimary9, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary9) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary9) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary9) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary9) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                        Modifier modifierFillMaxWidth$default18 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalM550spacedBy0680j_17 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy1119 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_17, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap11117 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11117 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default18);
                        constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                        int i31111119 = ((((54 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor10);
                        } else {
                            composer2.useNode();
                        }
                        composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                        Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy1119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap11117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3652constructorimpl10.getInserting()) {
                        }
                        composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                        composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash11117);
                        Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier11117, ComposeUiNode.INSTANCE.getSetModifier());
                        int i311111110 = (i31111119 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                        int i311111111 = ((54 >> 6) & 112) | 6;
                        RowScope rowScope111 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                        Composer composer13 = composer;
                        $composer2 = $composer3;
                        ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope111, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                        ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope111, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer13.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        ComposerKt.sourceInformationMarkerEnd(composer13);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier17;
                    } else {
                        composer3 = composer2;
                    }
                    composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                    composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash11114);
                    Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier11114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2111113 = (i2128 >> 6) & 14;
                    composer4 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i2111114 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope112 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                    Modifier modifierWeight$default112 = RowScope.weight$default(rowScope112, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically117 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11110 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically117, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap11118 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11118 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default112);
                    constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    int i2111115 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function7 = constructor8;
                        composer4.createNode(function7);
                    } else {
                        function7 = constructor8;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy11110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap11118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl8.getInserting()) {
                    }
                    composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                    composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash11118);
                    Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier11118, ComposeUiNode.INSTANCE.getSetModifier());
                    int i311111112 = (i2111115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance114 = RowScopeInstance.INSTANCE;
                    int i311111113 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Modifier modifierWeight$default113 = RowScope.weight$default(rowScope112, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically118 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11111 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically118, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap11119 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11119 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default113);
                    constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                    int i311111114 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function8 = constructor9;
                        composer4.createNode(function8);
                    } else {
                        function8 = constructor9;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy11111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap11119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl9.getInserting()) {
                    }
                    composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                    composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash11119);
                    Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier11119, ComposeUiNode.INSTANCE.getSetModifier());
                    int i311111115 = (i311111114 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance115 = RowScopeInstance.INSTANCE;
                    int i311111116 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    String highlight10 = item.getHighlight();
                    TextStyle bodySmall10 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                    long textPrimary10 = ColorKt.getTextPrimary();
                    TextKt.m2693Text4IGK_g(highlight10, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall10, Color.m4157copywmQWz5c(textPrimary10, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary10) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary10) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary10) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary10) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                    Modifier modifierFillMaxWidth$default19 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_18 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11112 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_18, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap111110 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111110 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default19);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int i311111117 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor10);
                    } else {
                        composer2.useNode();
                    }
                    composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy11112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl10.getInserting()) {
                    }
                    composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                    composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash111110);
                    Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier111110, ComposeUiNode.INSTANCE.getSetModifier());
                    int i311111118 = (i311111117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i311111119 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope113 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                    Composer composer14 = composer;
                    $composer2 = $composer3;
                    ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope113, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                    ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope113, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer14.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer14);
                    ComposerKt.sourceInformationMarkerEnd(composer14);
                    ComposerKt.sourceInformationMarkerEnd(composer14);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier17;
                } else {
                    $dirty = $dirty2;
                }
                composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash26);
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier26, ComposeUiNode.INSTANCE.getSetModifier());
                int i11112 = (i1121 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                int i11113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 231668095, "C323@13456L1266:KolkataThemePandal2026View.kt#2thlc2");
                Alignment.Vertical centerVertically119 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier110 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy11113 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically119, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap111111 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111111 = ComposedModifierKt.materializeModifier(composer2, modifier110);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i2111116 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function4 = constructor5;
                    composer2.createNode(function4);
                } else {
                    function4 = constructor5;
                    composer2.useNode();
                }
                composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy11113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl5.getInserting()) {
                }
                composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash111111);
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier111111, ComposeUiNode.INSTANCE.getSetModifier());
                int i2111117 = (i2111116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance116 = RowScopeInstance.INSTANCE;
                int i2111118 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1384443145, "C324@13530L247,330@13798L39,331@13858L846:KolkataThemePandal2026View.kt#2thlc2");
                IconKt.m2150Iconww6aTOc(PaletteKt.getPalette(Icons.Filled.INSTANCE), "Theme", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangeBright(), composer2, 3504, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier111 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy10 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap111112 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111112 = ComposedModifierKt.materializeModifier(composer2, modifier111);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i2111119 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function5 = constructor6;
                    composer2.createNode(function5);
                } else {
                    function5 = constructor6;
                    composer2.useNode();
                }
                composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl6.getInserting()) {
                }
                composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash111112);
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier111112, ComposeUiNode.INSTANCE.getSetModifier());
                int i2129 = (i2111119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
                int i21210 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 973166944, "C334@13996L10,332@13891L414,343@14433L10,341@14330L352:KolkataThemePandal2026View.kt#2thlc2");
                TextKt.m2693Text4IGK_g("THEME 2026", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
                TextKt.m2693Text4IGK_g(item.getTheme(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierFillMaxWidth$default110 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalM550spacedBy0680j_19 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy11114 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_19, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap111113 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111113 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default110);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int i21211 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function6 = constructor7;
                    composer2.createNode(function6);
                } else {
                    function6 = constructor7;
                    composer2.useNode();
                }
                composerM3652constructorimpl7 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyRowMeasurePolicy11114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl7.getInserting()) {
                    composer3 = composer2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier111113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21111110 = (i21211 >> 6) & 14;
                    composer4 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i21111111 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope114 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                    Modifier modifierWeight$default114 = RowScope.weight$default(rowScope114, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically1110 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11115 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically1110, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap111114 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111114 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default114);
                    constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    int i21111112 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function7 = constructor8;
                        composer4.createNode(function7);
                    } else {
                        function7 = constructor8;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy11115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl8.getInserting()) {
                    }
                    composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                    composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash111114);
                    Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier111114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3111111110 = (i21111112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance117 = RowScopeInstance.INSTANCE;
                    int i3111111111 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Modifier modifierWeight$default115 = RowScope.weight$default(rowScope114, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically1111 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11116 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically1111, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap111115 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111115 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default115);
                    constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                    int i3111111112 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function8 = constructor9;
                        composer4.createNode(function8);
                    } else {
                        function8 = constructor9;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy11116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl9.getInserting()) {
                    }
                    composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                    composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash111115);
                    Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier111115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3111111113 = (i3111111112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance118 = RowScopeInstance.INSTANCE;
                    int i3111111114 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    String highlight11 = item.getHighlight();
                    TextStyle bodySmall11 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                    long textPrimary11 = ColorKt.getTextPrimary();
                    TextKt.m2693Text4IGK_g(highlight11, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall11, Color.m4157copywmQWz5c(textPrimary11, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary11) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary11) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary11) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary11) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                    Modifier modifierFillMaxWidth$default111 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_110 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11117 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_110, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap111116 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111116 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default111);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int i3111111115 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor10);
                    } else {
                        composer2.useNode();
                    }
                    composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy11117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl10.getInserting()) {
                    }
                    composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                    composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash111116);
                    Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier111116, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3111111116 = (i3111111115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i3111111117 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope115 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                    Composer composer15 = composer;
                    $composer2 = $composer3;
                    ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope115, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                    ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope115, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer15.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    ComposerKt.sourceInformationMarkerEnd(composer15);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier17;
                } else {
                    composer3 = composer2;
                }
                composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash111113);
                Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier111113, ComposeUiNode.INSTANCE.getSetModifier());
                int i21111113 = (i21211 >> 6) & 14;
                composer4 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i21111114 = ((54 >> 6) & 112) | 6;
                RowScope rowScope116 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                Modifier modifierWeight$default116 = RowScope.weight$default(rowScope116, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment.Vertical centerVertically1112 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy11118 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically1112, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                CompositionLocalMap currentCompositionLocalMap111117 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111117 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default116);
                constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i21111115 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    function7 = constructor8;
                    composer4.createNode(function7);
                } else {
                    function7 = constructor8;
                    composer4.useNode();
                }
                composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy11118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl8.getInserting()) {
                }
                composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash111117);
                Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier111117, ComposeUiNode.INSTANCE.getSetModifier());
                int i3111111118 = (i21111115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance119 = RowScopeInstance.INSTANCE;
                int i3111111119 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                Modifier modifierWeight$default117 = RowScope.weight$default(rowScope116, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment.Vertical centerVertically1113 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy11119 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically1113, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                CompositionLocalMap currentCompositionLocalMap111118 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111118 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default117);
                constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int i31111111110 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    function8 = constructor9;
                    composer4.createNode(function8);
                } else {
                    function8 = constructor9;
                    composer4.useNode();
                }
                composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy11119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl9.getInserting()) {
                }
                composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash111118);
                Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier111118, ComposeUiNode.INSTANCE.getSetModifier());
                int i31111111111 = (i31111111110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance1110 = RowScopeInstance.INSTANCE;
                int i31111111112 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                String highlight12 = item.getHighlight();
                TextStyle bodySmall12 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                long textPrimary12 = ColorKt.getTextPrimary();
                TextKt.m2693Text4IGK_g(highlight12, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall12, Color.m4157copywmQWz5c(textPrimary12, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary12) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary12) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary12) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary12) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                Modifier modifierFillMaxWidth$default112 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalM550spacedBy0680j_111 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy111110 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_111, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap111119 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111119 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default112);
                constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int i31111111113 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor10);
                } else {
                    composer2.useNode();
                }
                composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl10.getInserting()) {
                }
                composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash111119);
                Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier111119, ComposeUiNode.INSTANCE.getSetModifier());
                int i31111111114 = (i31111111113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i31111111115 = ((54 >> 6) & 112) | 6;
                RowScope rowScope117 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                Composer composer16 = composer;
                $composer2 = $composer3;
                ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope117, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope117, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer16.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer16);
                ComposerKt.sourceInformationMarkerEnd(composer16);
                ComposerKt.sourceInformationMarkerEnd(composer16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier17;
            } else {
                measurePolicy = measurePolicyColumnMeasurePolicy;
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash23);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier23, ComposeUiNode.INSTANCE.getSetModifier());
            int i45 = (i43 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
            int i11114 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -1993532820, "C258@10807L2129,311@12984L1752,354@14790L1860,406@16784L10,404@16701L281,414@17047L1675:KolkataThemePandal2026View.kt#2thlc2");
            Modifier modifierFillMaxWidth$default113 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically1114 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal spaceBetween4 = Arrangement.INSTANCE.getSpaceBetween();
            Modifier modifier112 = modifier4;
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy121 = RowKt.rowMeasurePolicy(spaceBetween4, centerVertically1114, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap27 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier27 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default113);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i11115 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function1 = constructor2;
                composer2.createNode(function1);
            } else {
                function1 = constructor2;
                composer2.useNode();
            }
            composerM3652constructorimpl2 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy121, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap27, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash27 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash27);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier27, ComposeUiNode.INSTANCE.getSetModifier());
            int i11116 = (i11115 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i11117 = ((438 >> 6) & 112) | 6;
            RowScope rowScope118 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1404829002, "C263@11025L746,284@11872L154,300@12568L354,283@11830L1092:KolkataThemePandal2026View.kt#2thlc2");
            Modifier modifierWeight$default118 = RowScope.weight$default(rowScope118, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy11 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap28 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier28 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default118);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i11118 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function2 = constructor3;
                composer2.createNode(function2);
            } else {
                function2 = constructor3;
                composer2.useNode();
            }
            composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyColumnMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap28, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash28 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl3.getInserting()) {
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash28);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier28, ComposeUiNode.INSTANCE.getSetModifier());
            int i11119 = (i11118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
            int i1122 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -835834206, "C266@11180L10,264@11086L324,274@11525L10,272@11431L322:KolkataThemePandal2026View.kt#2thlc2");
            TextKt.m2693Text4IGK_g(item.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(15.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
            TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerStart(composer2, 599531754, "CC(remember):KolkataThemePandal2026View.kt#9igjgp");
            boolean zChangedInstance5 = $composer3.changedInstance(view);
            if (($dirty2 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            z2 = zChangedInstance5 | z;
            Object objRememberedValue7 = composer2.rememberedValue();
            if (z2) {
                obj3 = new Function0() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$27$lambda$26(view, onToggleVisited);
                    }
                };
                composer2.updateRememberedValue(obj3);
            } else {
                obj3 = new Function0() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$27$lambda$26(view, onToggleVisited);
                    }
                };
                composer2.updateRememberedValue(obj3);
            }
            Function0 function12 = (Function0) obj3;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierClip4 = ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape());
            if (isVisited) {
                long visitedGreen5 = ColorKt.getVisitedGreen();
                autoControlMatte = Color.m4157copywmQWz5c(visitedGreen5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(visitedGreen5) : 0.25f, (14 & 2) != 0 ? Color.m4165getRedimpl(visitedGreen5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(visitedGreen5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(visitedGreen5) : 0.0f);
            } else {
                autoControlMatte = ColorKt.getAutoControlMatte();
            }
            Modifier modifierM225backgroundbw27NRU$default8 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip4, autoControlMatte, null, 2, null);
            float fM6622constructorimpl8 = Dp.m6622constructorimpl(1);
            if (isVisited) {
                autoControlBorder2 = ColorKt.getVisitedGreen();
            } else {
                autoControlBorder2 = ColorKt.getAutoControlBorder();
            }
            IconButtonKt.IconButton(function12, BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default8, fM6622constructorimpl8, autoControlBorder2, RoundedCornerShapeKt.getCircleShape()), false, null, null, ComposableLambdaKt.rememberComposableLambda(-300402803, true, new Function2() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$28(isVisited, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierM225backgroundbw27NRU$default9 = BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null);
            float fM6622constructorimpl9 = Dp.m6622constructorimpl(1);
            long emberOrangePrimary4 = ColorKt.getEmberOrangePrimary();
            Modifier modifierM671paddingVpY3zN7 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default9, fM6622constructorimpl9, Color.m4157copywmQWz5c(emberOrangePrimary4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangePrimary4) : 0.4f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangePrimary4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangePrimary4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangePrimary4) : 0.0f), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), Dp.m6622constructorimpl(12), Dp.m6622constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap29 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier29 = ComposedModifierKt.materializeModifier(composer2, modifierM671paddingVpY3zN7);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i1123 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function3 = constructor4;
                composer2.createNode(function3);
            } else {
                function3 = constructor4;
                composer2.useNode();
            }
            composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap29, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash29 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl4.getInserting()) {
                $dirty = $dirty2;
                if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier29, ComposeUiNode.INSTANCE.getSetModifier());
                int i111110 = (i1123 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                int i111111 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 231668095, "C323@13456L1266:KolkataThemePandal2026View.kt#2thlc2");
                Alignment.Vertical centerVertically1115 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier113 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy111111 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically1115, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1111110 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111110 = ComposedModifierKt.materializeModifier(composer2, modifier113);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i21111116 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function4 = constructor5;
                    composer2.createNode(function4);
                } else {
                    function4 = constructor5;
                    composer2.useNode();
                }
                composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap1111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl5.getInserting()) {
                }
                composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash1111110);
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier1111110, ComposeUiNode.INSTANCE.getSetModifier());
                int i21111117 = (i21111116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance1111 = RowScopeInstance.INSTANCE;
                int i21111118 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1384443145, "C324@13530L247,330@13798L39,331@13858L846:KolkataThemePandal2026View.kt#2thlc2");
                IconKt.m2150Iconww6aTOc(PaletteKt.getPalette(Icons.Filled.INSTANCE), "Theme", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangeBright(), composer2, 3504, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier114 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy12 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1111111 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111111 = ComposedModifierKt.materializeModifier(composer2, modifier114);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i21111119 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function5 = constructor6;
                    composer2.createNode(function5);
                } else {
                    function5 = constructor6;
                    composer2.useNode();
                }
                composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap1111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl6.getInserting()) {
                }
                composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash1111111);
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier1111111, ComposeUiNode.INSTANCE.getSetModifier());
                int i21212 = (i21111119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
                int i21213 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 973166944, "C334@13996L10,332@13891L414,343@14433L10,341@14330L352:KolkataThemePandal2026View.kt#2thlc2");
                TextKt.m2693Text4IGK_g("THEME 2026", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
                TextKt.m2693Text4IGK_g(item.getTheme(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierFillMaxWidth$default114 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalM550spacedBy0680j_112 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy111112 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_112, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1111112 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111112 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default114);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int i21214 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function6 = constructor7;
                    composer2.createNode(function6);
                } else {
                    function6 = constructor7;
                    composer2.useNode();
                }
                composerM3652constructorimpl7 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyRowMeasurePolicy111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap1111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl7.getInserting()) {
                    composer3 = composer2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier1111112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i211111110 = (i21214 >> 6) & 14;
                    composer4 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i211111111 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope119 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                    Modifier modifierWeight$default119 = RowScope.weight$default(rowScope119, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically1116 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy111113 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically1116, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap1111113 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111113 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default119);
                    constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    int i211111112 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function7 = constructor8;
                        composer4.createNode(function7);
                    } else {
                        function7 = constructor8;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap1111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl8.getInserting()) {
                    }
                    composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                    composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash1111113);
                    Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier1111113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i31111111116 = (i211111112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance1112 = RowScopeInstance.INSTANCE;
                    int i31111111117 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Modifier modifierWeight$default1110 = RowScope.weight$default(rowScope119, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment.Vertical centerVertically1117 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy111114 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically1117, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                    CompositionLocalMap currentCompositionLocalMap1111114 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111114 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default1110);
                    constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                    int i31111111118 = ((((384 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function8 = constructor9;
                        composer4.createNode(function8);
                    } else {
                        function8 = constructor9;
                        composer4.useNode();
                    }
                    composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                    Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap1111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl9.getInserting()) {
                    }
                    composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                    composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash1111114);
                    Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier1111114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i31111111119 = (i31111111118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance1113 = RowScopeInstance.INSTANCE;
                    int i311111111110 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                    IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                    TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    String highlight13 = item.getHighlight();
                    TextStyle bodySmall13 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                    long textPrimary13 = ColorKt.getTextPrimary();
                    TextKt.m2693Text4IGK_g(highlight13, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall13, Color.m4157copywmQWz5c(textPrimary13, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary13) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary13) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary13) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary13) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                    Modifier modifierFillMaxWidth$default115 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalM550spacedBy0680j_113 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy111115 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_113, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap1111115 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111115 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default115);
                    constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                    int i311111111111 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor10);
                    } else {
                        composer2.useNode();
                    }
                    composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                    Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap1111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl10.getInserting()) {
                    }
                    composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                    composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash1111115);
                    Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier1111115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i311111111112 = (i311111111111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i311111111113 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope1110 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                    Composer composer17 = composer;
                    $composer2 = $composer3;
                    ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope1110, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                    ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope1110, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer17.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer17);
                    ComposerKt.sourceInformationMarkerEnd(composer17);
                    ComposerKt.sourceInformationMarkerEnd(composer17);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier112;
                } else {
                    composer3 = composer2;
                }
                composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash1111112);
                Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier1111112, ComposeUiNode.INSTANCE.getSetModifier());
                int i211111113 = (i21214 >> 6) & 14;
                composer4 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i211111114 = ((54 >> 6) & 112) | 6;
                RowScope rowScope1111 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                Modifier modifierWeight$default1111 = RowScope.weight$default(rowScope1111, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment.Vertical centerVertically1118 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy111116 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically1118, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                CompositionLocalMap currentCompositionLocalMap1111116 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111116 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default1111);
                constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i211111115 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    function7 = constructor8;
                    composer4.createNode(function7);
                } else {
                    function7 = constructor8;
                    composer4.useNode();
                }
                composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap1111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl8.getInserting()) {
                }
                composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash1111116);
                Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier1111116, ComposeUiNode.INSTANCE.getSetModifier());
                int i311111111114 = (i211111115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance1114 = RowScopeInstance.INSTANCE;
                int i311111111115 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                Modifier modifierWeight$default1112 = RowScope.weight$default(rowScope1111, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment.Vertical centerVertically1119 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy111117 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically1119, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                CompositionLocalMap currentCompositionLocalMap1111117 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111117 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default1112);
                constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int i311111111116 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    function8 = constructor9;
                    composer4.createNode(function8);
                } else {
                    function8 = constructor9;
                    composer4.useNode();
                }
                composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap1111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl9.getInserting()) {
                }
                composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash1111117);
                Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier1111117, ComposeUiNode.INSTANCE.getSetModifier());
                int i311111111117 = (i311111111116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance1115 = RowScopeInstance.INSTANCE;
                int i311111111118 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                String highlight14 = item.getHighlight();
                TextStyle bodySmall14 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                long textPrimary14 = ColorKt.getTextPrimary();
                TextKt.m2693Text4IGK_g(highlight14, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall14, Color.m4157copywmQWz5c(textPrimary14, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary14) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary14) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary14) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary14) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                Modifier modifierFillMaxWidth$default116 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalM550spacedBy0680j_114 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy111118 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_114, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap1111118 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111118 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default116);
                constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int i311111111119 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor10);
                } else {
                    composer2.useNode();
                }
                composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap1111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl10.getInserting()) {
                }
                composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash1111118);
                Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier1111118, ComposeUiNode.INSTANCE.getSetModifier());
                int i3111111111110 = (i311111111119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i3111111111111 = ((54 >> 6) & 112) | 6;
                RowScope rowScope1112 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                Composer composer18 = composer;
                $composer2 = $composer3;
                ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope1112, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope1112, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer18.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer18);
                ComposerKt.sourceInformationMarkerEnd(composer18);
                ComposerKt.sourceInformationMarkerEnd(composer18);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier112;
            } else {
                $dirty = $dirty2;
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash29);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier29, ComposeUiNode.INSTANCE.getSetModifier());
            int i111112 = (i1123 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
            int i111113 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 231668095, "C323@13456L1266:KolkataThemePandal2026View.kt#2thlc2");
            Alignment.Vertical centerVertically11110 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier115 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy111119 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically11110, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap1111119 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111119 = ComposedModifierKt.materializeModifier(composer2, modifier115);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i211111116 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function4 = constructor5;
                composer2.createNode(function4);
            } else {
                function4 = constructor5;
                composer2.useNode();
            }
            composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap1111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl5.getInserting()) {
            }
            composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
            composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash1111119);
            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier1111119, ComposeUiNode.INSTANCE.getSetModifier());
            int i211111117 = (i211111116 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance1116 = RowScopeInstance.INSTANCE;
            int i211111118 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -1384443145, "C324@13530L247,330@13798L39,331@13858L846:KolkataThemePandal2026View.kt#2thlc2");
            IconKt.m2150Iconww6aTOc(PaletteKt.getPalette(Icons.Filled.INSTANCE), "Theme", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangeBright(), composer2, 3504, 0);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier116 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy13 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap11111110 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11111110 = ComposedModifierKt.materializeModifier(composer2, modifier116);
            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int i211111119 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function5 = constructor6;
                composer2.createNode(function5);
            } else {
                function5 = constructor6;
                composer2.useNode();
            }
            composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyColumnMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap11111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl6.getInserting()) {
            }
            composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
            composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash11111110);
            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier11111110, ComposeUiNode.INSTANCE.getSetModifier());
            int i21215 = (i211111119 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance16 = ColumnScopeInstance.INSTANCE;
            int i21216 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 973166944, "C334@13996L10,332@13891L414,343@14433L10,341@14330L352:KolkataThemePandal2026View.kt#2thlc2");
            TextKt.m2693Text4IGK_g("THEME 2026", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.8d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
            TextKt.m2693Text4IGK_g(item.getTheme(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierFillMaxWidth$default117 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalM550spacedBy0680j_115 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy1111110 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_115, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap11111111 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11111111 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default117);
            constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int i21217 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function6 = constructor7;
                composer2.createNode(function6);
            } else {
                function6 = constructor7;
                composer2.useNode();
            }
            composerM3652constructorimpl7 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyRowMeasurePolicy1111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap11111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl7.getInserting()) {
                composer3 = composer2;
                if (!Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier11111111, ComposeUiNode.INSTANCE.getSetModifier());
                int i2111111110 = (i21217 >> 6) & 14;
                composer4 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i2111111111 = ((54 >> 6) & 112) | 6;
                RowScope rowScope1113 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
                Modifier modifierWeight$default1113 = RowScope.weight$default(rowScope1113, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment.Vertical centerVertically11111 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy1111111 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically11111, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                CompositionLocalMap currentCompositionLocalMap11111112 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11111112 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default1113);
                constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i2111111112 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    function7 = constructor8;
                    composer4.createNode(function7);
                } else {
                    function7 = constructor8;
                    composer4.useNode();
                }
                composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
                Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy1111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap11111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl8.getInserting()) {
                }
                composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash11111112);
                Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier11111112, ComposeUiNode.INSTANCE.getSetModifier());
                int i3111111111112 = (i2111111112 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance1117 = RowScopeInstance.INSTANCE;
                int i3111111111113 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
                IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                Modifier modifierWeight$default1114 = RowScope.weight$default(rowScope1113, Modifier.INSTANCE, 1.0f, false, 2, null);
                Alignment.Vertical centerVertically11112 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy1111112 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically11112, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                CompositionLocalMap currentCompositionLocalMap11111113 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11111113 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default1114);
                constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int i3111111111114 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    function8 = constructor9;
                    composer4.createNode(function8);
                } else {
                    function8 = constructor9;
                    composer4.useNode();
                }
                composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
                Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy1111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap11111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl9.getInserting()) {
                }
                composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash11111113);
                Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier11111113, ComposeUiNode.INSTANCE.getSetModifier());
                int i3111111111115 = (i3111111111114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance1118 = RowScopeInstance.INSTANCE;
                int i3111111111116 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
                IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
                TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                String highlight15 = item.getHighlight();
                TextStyle bodySmall15 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                long textPrimary15 = ColorKt.getTextPrimary();
                TextKt.m2693Text4IGK_g(highlight15, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall15, Color.m4157copywmQWz5c(textPrimary15, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary15) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary15) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary15) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary15) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                Modifier modifierFillMaxWidth$default118 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalM550spacedBy0680j_116 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy1111113 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_116, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap11111114 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11111114 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default118);
                constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int i3111111111117 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor10);
                } else {
                    composer2.useNode();
                }
                composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy1111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap11111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl10.getInserting()) {
                }
                composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash11111114);
                Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier11111114, ComposeUiNode.INSTANCE.getSetModifier());
                int i3111111111118 = (i3111111111117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i3111111111119 = ((54 >> 6) & 112) | 6;
                RowScope rowScope1114 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
                Composer composer19 = composer;
                $composer2 = $composer3;
                ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope1114, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
                ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope1114, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer19.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer19);
                ComposerKt.sourceInformationMarkerEnd(composer19);
                ComposerKt.sourceInformationMarkerEnd(composer19);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier112;
            } else {
                composer3 = composer2;
            }
            composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
            composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash11111111);
            Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier11111111, ComposeUiNode.INSTANCE.getSetModifier());
            int i2111111113 = (i21217 >> 6) & 14;
            composer4 = composer3;
            ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i2111111114 = ((54 >> 6) & 112) | 6;
            RowScope rowScope1115 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, 152763642, "C359@14970L805,381@15818L818:KolkataThemePandal2026View.kt#2thlc2");
            Modifier modifierWeight$default1115 = RowScope.weight$default(rowScope1115, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Vertical centerVertically11113 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy1111114 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically11113, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
            CompositionLocalMap currentCompositionLocalMap11111115 = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11111115 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default1115);
            constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            int i2111111115 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                function7 = constructor8;
                composer4.createNode(function7);
            } else {
                function7 = constructor8;
                composer4.useNode();
            }
            composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer4);
            Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyRowMeasurePolicy1111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap11111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl8.getInserting()) {
            }
            composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
            composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash11111115);
            Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier11111115, ComposeUiNode.INSTANCE.getSetModifier());
            int i31111111111110 = (i2111111115 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance1119 = RowScopeInstance.INSTANCE;
            int i31111111111111 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer4, 1846898505, "C363@15134L238,369@15393L39,372@15547L10,370@15453L304:KolkataThemePandal2026View.kt#2thlc2");
            IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getTextSecondary(), composer4, 432, 0);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
            TextKt.m2693Text4IGK_g(item.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            Modifier modifierWeight$default1116 = RowScope.weight$default(rowScope1115, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Vertical centerVertically11114 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy1111115 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically11114, composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
            CompositionLocalMap currentCompositionLocalMap11111116 = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11111116 = ComposedModifierKt.materializeModifier(composer4, modifierWeight$default1116);
            constructor9 = ComposeUiNode.INSTANCE.getConstructor();
            int i31111111111112 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                function8 = constructor9;
                composer4.createNode(function8);
            } else {
                function8 = constructor9;
                composer4.useNode();
            }
            composerM3652constructorimpl9 = Updater.m3652constructorimpl(composer4);
            Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy1111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap11111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl9.getInserting()) {
            }
            composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
            composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash11111116);
            Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier11111116, ComposeUiNode.INSTANCE.getSetModifier());
            int i31111111111113 = (i31111111111112 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer4, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance11110 = RowScopeInstance.INSTANCE;
            int i31111111111114 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer4, -2120820347, "C385@15982L243,391@16246L39,394@16408L10,392@16306L312:KolkataThemePandal2026View.kt#2thlc2");
            IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(13)), ColorKt.getEmberOrangeBright(), composer4, 3504, 0);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), composer4, 6);
            TextKt.m2693Text4IGK_g(item.getNearestMetro(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, 0, 3072, 57342);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            String highlight16 = item.getHighlight();
            TextStyle bodySmall16 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
            long textPrimary16 = ColorKt.getTextPrimary();
            TextKt.m2693Text4IGK_g(highlight16, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall16, Color.m4157copywmQWz5c(textPrimary16, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textPrimary16) : 0.88f, (14 & 2) != 0 ? Color.m4165getRedimpl(textPrimary16) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textPrimary16) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textPrimary16) : 0.0f), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(16.5d), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
            Modifier modifierFillMaxWidth$default119 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalM550spacedBy0680j_117 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy1111116 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_117, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap11111117 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11111117 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default119);
            constructor10 = ComposeUiNode.INSTANCE.getConstructor();
            int i31111111111115 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor10);
            } else {
                composer2.useNode();
            }
            composerM3652constructorimpl10 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy1111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap11111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl10.getInserting()) {
            }
            composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
            composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash11111117);
            Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier11111117, ComposeUiNode.INSTANCE.getSetModifier());
            int i31111111111116 = (i31111111111115 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i31111111111117 = ((54 >> 6) & 112) | 6;
            RowScope rowScope1116 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -414177190, "C421@17359L94,418@17203L915,444@18286L95,441@18136L572:KolkataThemePandal2026View.kt#2thlc2");
            Composer composer110 = composer;
            $composer2 = $composer3;
            ButtonKt.OutlinedButton(onOpenMap, RowScope.weight$default(rowScope1116, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextPrimary(), 0L, 0L, composer2, ButtonDefaults.$stable << 12, 13), null, BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder()), null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7002getLambda$625106534$app(), composer2, (($dirty >> 12) & 14) | 806879232, 420);
            ButtonKt.Button(onCardClick, RowScope.weight$default(rowScope1116, Modifier.INSTANCE, 1.3f, false, 2, null), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$KolkataThemePandal2026ViewKt.INSTANCE.m7001getLambda$500310376$app(), composer2, (($dirty >> 6) & 14) | 805306368, 484);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer110.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer110);
            ComposerKt.sourceInformationMarkerEnd(composer110);
            ComposerKt.sourceInformationMarkerEnd(composer110);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier112;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.KolkataThemePandal2026ViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return KolkataThemePandal2026ViewKt.ThemePandalCardItem$lambda$39(item, isVisited, onCardClick, onToggleVisited, onOpenMap, modifier3, $changed, i, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    private static final boolean ThemePandalCardItem$lambda$19(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final float ThemePandalCardItem$lambda$20(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    static final Unit ThemePandalCardItem$lambda$22$lambda$21(State $cardScale$delegate, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(ThemePandalCardItem$lambda$20($cardScale$delegate));
        graphicsLayer.setScaleY(ThemePandalCardItem$lambda$20($cardScale$delegate));
        return Unit.INSTANCE;
    }

    static final Unit ThemePandalCardItem$lambda$24$lambda$23(View $view, Function0 $onCardClick) {
        $view.performHapticFeedback(3);
        $onCardClick.invoke();
        return Unit.INSTANCE;
    }

    static final Unit ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$27$lambda$26(View $view, Function0 $onToggleVisited) {
        $view.performHapticFeedback(3);
        $onToggleVisited.invoke();
        return Unit.INSTANCE;
    }

    static final Unit ThemePandalCardItem$lambda$38$lambda$37$lambda$29$lambda$28(boolean $isVisited, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C301@12590L314:KolkataThemePandal2026View.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-300402803, $changed, -1, "com.example.ui.screens.ThemePandalCardItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (KolkataThemePandal2026View.kt:301)");
            }
            IconKt.m2150Iconww6aTOc(CheckKt.getCheck(Icons.Filled.INSTANCE), $isVisited ? "Visited" : "Mark as visited", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(17)), $isVisited ? ColorKt.getVisitedGreen() : ColorKt.getTextSecondary(), $composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
