package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidPopup.android.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aU\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u0012H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001aD\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0017\u001a(\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u0012H\u0001¢\u0006\u0002\u0010\u001a\u001a+\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0013\b\b\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u0012H\u0083\b¢\u0006\u0002\u0010\u001e\u001a \u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020!H\u0002\u001a\u001c\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0002H\u0007\u001a\u0014\u0010)\u001a\u00020\u0006*\u00020\u00102\u0006\u0010*\u001a\u00020!H\u0002\u001a\f\u0010+\u001a\u00020!*\u00020'H\u0000\u001a\f\u0010,\u001a\u00020-*\u00020.H\u0002\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006/²\u0006\u0015\u00100\u001a\r\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u0012X\u008a\u0084\u0002"}, d2 = {"LocalPopupTestTag", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalPopupTestTag", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "PopupPropertiesBaseFlags", "", "Popup", "", "alignment", "Landroidx/compose/ui/Alignment;", "offset", "Landroidx/compose/ui/unit/IntOffset;", "onDismissRequest", "Lkotlin/Function0;", "properties", "Landroidx/compose/ui/window/PopupProperties;", "content", "Landroidx/compose/runtime/Composable;", "Popup-K5zGePQ", "(Landroidx/compose/ui/Alignment;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "popupPositionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "PopupTestTag", "tag", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SimpleStack", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "createFlags", "focusable", "", "securePolicy", "Landroidx/compose/ui/window/SecureFlagPolicy;", "clippingEnabled", "isPopupLayout", "view", "Landroid/view/View;", "testTag", "flagsWithSecureFlagInherited", "isParentFlagSecureEnabled", "isFlagSecureEnabled", "toIntBounds", "Landroidx/compose/ui/unit/IntRect;", "Landroid/graphics/Rect;", "ui_release", "currentContent"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidPopup_androidKt {
    private static final ProvidableCompositionLocal<String> LocalPopupTestTag = CompositionLocalKt.compositionLocalOf$default(null, new Function0<String>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$LocalPopupTestTag$1
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "DEFAULT_TEST_TAG";
        }
    }, 1, null);
    private static final int PopupPropertiesBaseFlags = 262144;

    /* JADX INFO: renamed from: Popup-K5zGePQ, reason: not valid java name */
    public static final void m6877PopupK5zGePQ(Alignment alignment, long offset, Function0<Unit> function0, PopupProperties properties, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        Alignment alignment2;
        long offset2;
        Function0<Unit> function1;
        PopupProperties popupProperties;
        Function2<? super Composer, ? super Integer, Unit> function3;
        Alignment alignment3;
        PopupProperties properties2;
        Object value$iv;
        final Function0<Unit> function4;
        final PopupProperties properties3;
        Composer $composer2 = $composer.startRestartGroup(295309329);
        ComposerKt.sourceInformation($composer2, "C(Popup)P(!1,2:c#ui.unit.IntOffset,3,4)269@12290L128,276@12424L165:AndroidPopup.android.kt#2oxthz");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            alignment2 = alignment;
        } else if (($changed & 6) == 0) {
            alignment2 = alignment;
            $dirty |= $composer2.changed(alignment2) ? 4 : 2;
        } else {
            alignment2 = alignment;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            offset2 = offset;
        } else if (($changed & 48) == 0) {
            offset2 = offset;
            $dirty |= $composer2.changed(offset2) ? 32 : 16;
        } else {
            offset2 = offset;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        int i5 = i & 8;
        if (i5 != 0) {
            $dirty |= 3072;
            popupProperties = properties;
        } else if (($changed & 3072) == 0) {
            popupProperties = properties;
            $dirty |= $composer2.changed(popupProperties) ? 2048 : 1024;
        } else {
            popupProperties = properties;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
            function3 = function2;
        } else if (($changed & 24576) == 0) {
            function3 = function2;
            $dirty |= $composer2.changedInstance(function3) ? 16384 : 8192;
        } else {
            function3 = function2;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            alignment3 = alignment2;
            function4 = function1;
            properties3 = popupProperties;
        } else {
            alignment3 = i2 != 0 ? Alignment.INSTANCE.getTopStart() : alignment2;
            long offset3 = i3 != 0 ? IntOffsetKt.IntOffset(0, 0) : offset2;
            Function0<Unit> function5 = i4 != 0 ? null : function1;
            if (i5 != 0) {
                properties2 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
            } else {
                properties2 = popupProperties;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(295309329, $dirty, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, -1370836537, "CC(remember):AndroidPopup.android.kt#9igjgp");
            boolean invalid$iv = (($dirty & 14) == 4) | (($dirty & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new AlignmentOffsetPositionProvider(alignment3, offset3, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            AlignmentOffsetPositionProvider popupPositioner = (AlignmentOffsetPositionProvider) value$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Popup(popupPositioner, function5, properties2, function3, $composer2, (($dirty >> 3) & 112) | (($dirty >> 3) & 896) | (($dirty >> 3) & 7168), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = offset3;
            function4 = function5;
            offset2 = j;
            properties3 = properties2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final long offset4 = offset2;
            final Alignment alignment4 = alignment3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt.Popup.1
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

                public final void invoke(Composer composer, int i6) {
                    AndroidPopup_androidKt.m6877PopupK5zGePQ(alignment4, offset4, function4, properties3, function2, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:105:0x02d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0307  */
    /* JADX WARN: Code duplicated, block: B:113:0x0314  */
    /* JADX WARN: Code duplicated, block: B:116:0x0349  */
    /* JADX WARN: Code duplicated, block: B:120:0x0356 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x038a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0395  */
    /* JADX WARN: Code duplicated, block: B:128:0x0397  */
    /* JADX WARN: Code duplicated, block: B:132:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:135:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:136:0x0402  */
    /* JADX WARN: Code duplicated, block: B:139:0x0433  */
    /* JADX WARN: Code duplicated, block: B:143:0x0449 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x0490  */
    /* JADX WARN: Code duplicated, block: B:81:0x024f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0251  */
    /* JADX WARN: Code duplicated, block: B:85:0x0259  */
    /* JADX WARN: Code duplicated, block: B:86:0x025b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0271  */
    /* JADX WARN: Code duplicated, block: B:92:0x027c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0282  */
    /* JADX WARN: Code duplicated, block: B:97:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:98:0x02bb  */
    public static final void Popup(final PopupPositionProvider popupPositionProvider, Function0<Unit> function0, PopupProperties properties, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function1;
        PopupProperties popupProperties;
        final PopupProperties properties2;
        boolean z;
        final LayoutDirection layoutDirection;
        String testTag;
        String str;
        View view;
        Object value$iv;
        Composer $composer2;
        final PopupLayout popupLayout;
        PopupLayout popupLayout2;
        Object value$iv2;
        boolean z2;
        boolean z3;
        boolean invalid$iv;
        Object it$iv;
        final PopupLayout popupLayout3;
        final PopupLayout popupLayout4;
        Object value$iv3;
        boolean z4;
        boolean invalid$iv2;
        Object value$iv4;
        boolean invalid$iv3;
        AndroidPopup_androidKt$Popup$5$1 value$iv5;
        boolean invalid$iv4;
        Object value$iv6;
        Modifier modifierOnGloballyPositioned;
        boolean invalid$iv5;
        Object it$iv2;
        Modifier modifier;
        MeasurePolicy value$iv7;
        int compositeKeyHash$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv;
        final Function0<Unit> function4;
        final PopupProperties properties3;
        final PopupPositionProvider popupPositionProvider2 = popupPositionProvider;
        Composer $composer3 = $composer.startRestartGroup(-830247068);
        ComposerKt.sourceInformation($composer3, "C(Popup)P(2,1,3)303@13293L7,304@13332L7,305@13376L7,306@13431L7,307@13467L28,308@13522L29,309@13570L38,310@13631L944,338@14611L387,338@14581L417,353@15015L218,353@15004L229,362@15279L126,362@15239L166,374@15996L147,374@15968L175,387@16413L573,395@16993L99,384@16321L771:AndroidPopup.android.kt#2oxthz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(popupPositionProvider2) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            function1 = function0;
        } else if (($changed & 48) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            popupProperties = properties;
        } else if (($changed & 384) == 0) {
            popupProperties = properties;
            $dirty |= $composer3.changed(popupProperties) ? 256 : 128;
        } else {
            popupProperties = properties;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function4 = function1;
            $composer2 = $composer3;
            properties3 = popupProperties;
        } else {
            final Function0<Unit> function5 = i2 != 0 ? null : function1;
            if (i3 != 0) {
                properties2 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
            } else {
                properties2 = popupProperties;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-830247068, $dirty2, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:302)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            View view2 = (View) objConsume;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density density = (Density) objConsume2;
            ProvidableCompositionLocal<String> providableCompositionLocal = LocalPopupTestTag;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(providableCompositionLocal);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            String testTag2 = (String) objConsume3;
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume4 = $composer3.consume(localLayoutDirection);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            LayoutDirection layoutDirection2 = (LayoutDirection) objConsume4;
            CompositionContext parentComposition = ComposablesKt.rememberCompositionContext($composer3, 0);
            final State currentContent$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer3, ($dirty2 >> 9) & 14);
            UUID popupId = (UUID) RememberSaveableKt.m3745rememberSaveable(new Object[0], (Saver) null, (String) null, (Function0) new Function0<UUID>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                @Override // kotlin.jvm.functions.Function0
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, $composer3, 3072, 6);
            ComposerKt.sourceInformationMarkerStart($composer3, -1370792809, "CC(remember):AndroidPopup.android.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                view = view2;
                Function0<Unit> function6 = function5;
                PopupProperties properties4 = properties2;
                str = "CC(remember):AndroidPopup.android.kt#9igjgp";
                testTag = testTag2;
                z = true;
                final PopupLayout $this$Popup_u24lambda_u243_u24lambda_u242 = new PopupLayout(function6, properties4, testTag, view, density, popupPositionProvider2, popupId, null, 128, null);
                function5 = function6;
                popupPositionProvider2 = popupPositionProvider2;
                layoutDirection = layoutDirection2;
                properties2 = properties4;
                $this$Popup_u24lambda_u243_u24lambda_u242.setContent(parentComposition, ComposableLambdaKt.composableLambdaInstance(1302892335, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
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

                    public final void invoke(Composer $composer4, int $changed2) {
                        Object value$iv8;
                        ComposerKt.sourceInformation($composer4, "C325@14200L122,331@14489L56,321@14012L533:AndroidPopup.android.kt#2oxthz");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1302892335, $changed2, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:321)");
                            }
                            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(SemanticsPropertyReceiver $this$semantics) {
                                    SemanticsPropertiesKt.popup($this$semantics);
                                }
                            }, 1, null);
                            ComposerKt.sourceInformationMarkerStart($composer4, -382903426, "CC(remember):AndroidPopup.android.kt#9igjgp");
                            boolean invalid$iv6 = $composer4.changedInstance($this$Popup_u24lambda_u243_u24lambda_u242);
                            final PopupLayout popupLayout5 = $this$Popup_u24lambda_u243_u24lambda_u242;
                            Object it$iv4 = $composer4.rememberedValue();
                            if (invalid$iv6 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                value$iv8 = (Function1) new Function1<IntSize, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$2$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(IntSize intSize) {
                                        m6878invokeozmzZPI(intSize.getPackedValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                    public final void m6878invokeozmzZPI(long it) {
                                        popupLayout5.m6882setPopupContentSizefhxjrPA(IntSize.m6784boximpl(it));
                                        popupLayout5.updatePosition();
                                    }
                                };
                                $composer4.updateRememberedValue(value$iv8);
                            } else {
                                value$iv8 = it$iv4;
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            Modifier modifier$iv = AlphaKt.alpha(OnRemeasuredModifierKt.onSizeChanged(modifierSemantics$default, (Function1) value$iv8), $this$Popup_u24lambda_u243_u24lambda_u242.getCanCalculatePosition() ? 1.0f : 0.0f);
                            final State<Function2<Composer, Integer, Unit>> state = currentContent$delegate;
                            Function2 content$iv = ComposableLambdaKt.rememberComposableLambda(606497925, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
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

                                public final void invoke(Composer $composer5, int $changed3) {
                                    ComposerKt.sourceInformation($composer5, "C332@14511L16:AndroidPopup.android.kt#2oxthz");
                                    if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(606497925, $changed3, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:332)");
                                        }
                                        AndroidPopup_androidKt.Popup$lambda$1(state).invoke($composer5, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54);
                            ComposerKt.sourceInformationMarkerStart($composer4, 1406149896, "CC(SimpleStack)P(1)437@18427L979:AndroidPopup.android.kt#2oxthz");
                            MeasurePolicy measurePolicy$iv$iv = AndroidPopup_androidKt.C06461.INSTANCE;
                            int $changed$iv$iv = ((48 >> 3) & 14) | 384 | ((48 << 3) & 112);
                            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer4.startReusableNode();
                            if ($composer4.getInserting()) {
                                $composer4.createNode(constructor2);
                            } else {
                                $composer4.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3652constructorimpl($composer4);
                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            content$iv.invoke($composer4, Integer.valueOf(($changed$iv$iv$iv >> 6) & 14));
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }));
                value$iv = $this$Popup_u24lambda_u243_u24lambda_u242;
                $composer3.updateRememberedValue(value$iv);
            } else {
                z = true;
                layoutDirection = layoutDirection2;
                testTag = testTag2;
                str = "CC(remember):AndroidPopup.android.kt#9igjgp";
                view = view2;
                value$iv = it$iv3;
            }
            PopupLayout popupLayout5 = (PopupLayout) value$iv;
            ComposerKt.sourceInformationMarkerEnd(r3);
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer2, -1370762006, str);
            boolean invalid$iv6 = $composer2.changedInstance(popupLayout5) | (($dirty2 & 112) == 32 ? z : false) | (($dirty2 & 896) == 256 ? z : false) | $composer2.changed(testTag) | $composer2.changed(layoutDirection);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv6) {
                popupLayout = popupLayout5;
            } else {
                popupLayout = popupLayout5;
                if (it$iv4 != Composer.INSTANCE.getEmpty()) {
                    value$iv2 = it$iv4;
                    popupLayout2 = popupLayout;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.DisposableEffect(popupLayout2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv2, $composer2, 0);
                ComposerKt.sourceInformationMarkerStart($composer2, -1370749247, str);
                boolean zChangedInstance = $composer2.changedInstance(popupLayout2);
                if (($dirty2 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = zChangedInstance | z2;
                if (($dirty2 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z5 | z3 | $composer2.changed(testTag) | $composer2.changed(layoutDirection);
                it$iv = $composer2.rememberedValue();
                if (invalid$iv) {
                    popupLayout3 = popupLayout2;
                } else {
                    popupLayout3 = popupLayout2;
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = it$iv;
                        popupLayout4 = popupLayout3;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    EffectsKt.SideEffect((Function0) value$iv3, $composer2, 0);
                    ComposerKt.sourceInformationMarkerStart($composer2, -1370740891, str);
                    boolean zChangedInstance2 = $composer2.changedInstance(popupLayout4);
                    if (($dirty2 & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv2 = zChangedInstance2 | z4;
                    Object it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                                popupLayout4.setPositionProvider(popupPositionProvider2);
                                popupLayout4.updatePosition();
                                return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                    }
                                };
                            }
                        };
                        $composer2.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv5;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    EffectsKt.DisposableEffect(popupPositionProvider2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv4, $composer2, $dirty2 & 14);
                    ComposerKt.sourceInformationMarkerStart($composer2, -1370717926, str);
                    invalid$iv3 = $composer2.changedInstance(popupLayout4);
                    Object it$iv6 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                        value$iv5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout4, null);
                        $composer2.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv6;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    EffectsKt.LaunchedEffect(popupLayout4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv5, $composer2, 0);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1370704156, str);
                    invalid$iv4 = $composer2.changedInstance(popupLayout4);
                    Object it$iv7 = $composer2.rememberedValue();
                    if (!invalid$iv4 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                        value$iv6 = (Function1) new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                                invoke2(layoutCoordinates);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(LayoutCoordinates childCoordinates) {
                                LayoutCoordinates parentCoordinates = childCoordinates.getParentLayoutCoordinates();
                                Intrinsics.checkNotNull(parentCoordinates);
                                popupLayout4.updateParentLayoutCoordinates(parentCoordinates);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv6);
                    } else {
                        value$iv6 = it$iv7;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) value$iv6);
                    ComposerKt.sourceInformationMarkerStart($composer2, -1370686070, str);
                    invalid$iv5 = $composer2.changedInstance(popupLayout4) | $composer2.changed(layoutDirection);
                    it$iv2 = $composer2.rememberedValue();
                    if (invalid$iv5) {
                        modifier = modifierOnGloballyPositioned;
                    } else {
                        modifier = modifierOnGloballyPositioned;
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv7 = it$iv2;
                        }
                        MeasurePolicy measurePolicy$iv = (MeasurePolicy) value$iv7;
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        Modifier modifier$iv = modifier;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv = ((0 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function3 = constructor;
                            $composer2.createNode(function3);
                        } else {
                            function3 = constructor;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv = Updater.m3652constructorimpl($composer2);
                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, localMap$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv))) {
                            $this$Layout_u24lambda_u240$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv));
                            $this$Layout_u24lambda_u240$iv.apply(Integer.valueOf(compositeKeyHash$iv), setCompositeKeyHash);
                        }
                        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, materialized$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i4 = ($changed$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2112480445, "C:AndroidPopup.android.kt#2oxthz");
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function4 = function5;
                        properties3 = properties2;
                    }
                    value$iv7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$Layout, List<? extends Measurable> list, long j) {
                            popupLayout4.setParentLayoutDirection(layoutDirection);
                            return MeasureScope.layout$default($this$Layout, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Placeable.PlacementScope $this$layout) {
                                }
                            }, 4, null);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    MeasurePolicy measurePolicy$iv2 = (MeasurePolicy) value$iv7;
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Modifier modifier$iv2 = modifier;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv2 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv2 = ((0 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function3 = constructor;
                        $composer2.createNode(function3);
                    } else {
                        function3 = constructor;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, localMap$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv));
                    $this$Layout_u24lambda_u240$iv.apply(Integer.valueOf(compositeKeyHash$iv), setCompositeKeyHash2);
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, materialized$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2112480445, "C:AndroidPopup.android.kt#2oxthz");
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function4 = function5;
                    properties3 = properties2;
                }
                final String testTag3 = testTag;
                final LayoutDirection layoutDirection3 = layoutDirection;
                popupLayout4 = popupLayout3;
                Object value$iv8 = (Function0) new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        popupLayout3.updateParameters(function5, properties2, testTag3, layoutDirection3);
                    }
                };
                value$iv3 = value$iv8;
                $composer2.updateRememberedValue(value$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.SideEffect((Function0) value$iv3, $composer2, 0);
                ComposerKt.sourceInformationMarkerStart($composer2, -1370740891, str);
                boolean zChangedInstance3 = $composer2.changedInstance(popupLayout4);
                if (($dirty2 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = zChangedInstance3 | z4;
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv2) {
                }
                value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                        popupLayout4.setPositionProvider(popupPositionProvider2);
                        popupLayout4.updatePosition();
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                            }
                        };
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.DisposableEffect(popupPositionProvider2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv4, $composer2, $dirty2 & 14);
                ComposerKt.sourceInformationMarkerStart($composer2, -1370717926, str);
                invalid$iv3 = $composer2.changedInstance(popupLayout4);
                Object it$iv9 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    value$iv5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout4, null);
                    $composer2.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout4, null);
                    $composer2.updateRememberedValue(value$iv5);
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.LaunchedEffect(popupLayout4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv5, $composer2, 0);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1370704156, str);
                invalid$iv4 = $composer2.changedInstance(popupLayout4);
                Object it$iv10 = $composer2.rememberedValue();
                if (invalid$iv4) {
                }
                value$iv6 = (Function1) new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                        invoke2(layoutCoordinates);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(LayoutCoordinates childCoordinates) {
                        LayoutCoordinates parentCoordinates = childCoordinates.getParentLayoutCoordinates();
                        Intrinsics.checkNotNull(parentCoordinates);
                        popupLayout4.updateParentLayoutCoordinates(parentCoordinates);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (Function1) value$iv6);
                ComposerKt.sourceInformationMarkerStart($composer2, -1370686070, str);
                invalid$iv5 = $composer2.changedInstance(popupLayout4) | $composer2.changed(layoutDirection);
                it$iv2 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    modifier = modifierOnGloballyPositioned;
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv7 = it$iv2;
                    }
                    MeasurePolicy measurePolicy$iv3 = (MeasurePolicy) value$iv7;
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Modifier modifier$iv3 = modifier;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv3 = ((0 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function3 = constructor;
                        $composer2.createNode(function3);
                    } else {
                        function3 = constructor;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, localMap$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv));
                    $this$Layout_u24lambda_u240$iv.apply(Integer.valueOf(compositeKeyHash$iv), setCompositeKeyHash3);
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, materialized$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = ($changed$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2112480445, "C:AndroidPopup.android.kt#2oxthz");
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function4 = function5;
                    properties3 = properties2;
                } else {
                    modifier = modifierOnGloballyPositioned;
                }
                value$iv7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$Layout, List<? extends Measurable> list, long j) {
                        popupLayout4.setParentLayoutDirection(layoutDirection);
                        return MeasureScope.layout$default($this$Layout, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                invoke2(placementScope);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Placeable.PlacementScope $this$layout) {
                            }
                        }, 4, null);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                MeasurePolicy measurePolicy$iv4 = (MeasurePolicy) value$iv7;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifier$iv4 = modifier;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv4 = ((0 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, localMap$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv));
                $this$Layout_u24lambda_u240$iv.apply(Integer.valueOf(compositeKeyHash$iv), setCompositeKeyHash4);
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, materialized$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2112480445, "C:AndroidPopup.android.kt#2oxthz");
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function5;
                properties3 = properties2;
            }
            final String testTag4 = testTag;
            final LayoutDirection layoutDirection4 = layoutDirection;
            popupLayout2 = popupLayout;
            Object value$iv9 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                    popupLayout.show();
                    popupLayout.updateParameters(function5, properties2, testTag4, layoutDirection4);
                    final PopupLayout popupLayout6 = popupLayout;
                    return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                            popupLayout6.disposeComposition();
                            popupLayout6.dismiss();
                        }
                    };
                }
            };
            value$iv2 = value$iv9;
            $composer2.updateRememberedValue(value$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.DisposableEffect(popupLayout2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv2, $composer2, 0);
            ComposerKt.sourceInformationMarkerStart($composer2, -1370749247, str);
            boolean zChangedInstance4 = $composer2.changedInstance(popupLayout2);
            if (($dirty2 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = zChangedInstance4 | z2;
            if (($dirty2 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv = z6 | z3 | $composer2.changed(testTag) | $composer2.changed(layoutDirection);
            it$iv = $composer2.rememberedValue();
            if (invalid$iv) {
                popupLayout3 = popupLayout2;
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = it$iv;
                    popupLayout4 = popupLayout3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.SideEffect((Function0) value$iv3, $composer2, 0);
                ComposerKt.sourceInformationMarkerStart($composer2, -1370740891, str);
                boolean zChangedInstance5 = $composer2.changedInstance(popupLayout4);
                if (($dirty2 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = zChangedInstance5 | z4;
                Object it$iv11 = $composer2.rememberedValue();
                if (invalid$iv2) {
                }
                value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                        popupLayout4.setPositionProvider(popupPositionProvider2);
                        popupLayout4.updatePosition();
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                            }
                        };
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.DisposableEffect(popupPositionProvider2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv4, $composer2, $dirty2 & 14);
                ComposerKt.sourceInformationMarkerStart($composer2, -1370717926, str);
                invalid$iv3 = $composer2.changedInstance(popupLayout4);
                Object it$iv12 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    value$iv5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout4, null);
                    $composer2.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout4, null);
                    $composer2.updateRememberedValue(value$iv5);
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.LaunchedEffect(popupLayout4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv5, $composer2, 0);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1370704156, str);
                invalid$iv4 = $composer2.changedInstance(popupLayout4);
                Object it$iv13 = $composer2.rememberedValue();
                if (invalid$iv4) {
                }
                value$iv6 = (Function1) new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                        invoke2(layoutCoordinates);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(LayoutCoordinates childCoordinates) {
                        LayoutCoordinates parentCoordinates = childCoordinates.getParentLayoutCoordinates();
                        Intrinsics.checkNotNull(parentCoordinates);
                        popupLayout4.updateParentLayoutCoordinates(parentCoordinates);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(companion3, (Function1) value$iv6);
                ComposerKt.sourceInformationMarkerStart($composer2, -1370686070, str);
                invalid$iv5 = $composer2.changedInstance(popupLayout4) | $composer2.changed(layoutDirection);
                it$iv2 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    modifier = modifierOnGloballyPositioned;
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv7 = it$iv2;
                    }
                    MeasurePolicy measurePolicy$iv5 = (MeasurePolicy) value$iv7;
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Modifier modifier$iv5 = modifier;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv5 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv5 = ((0 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function3 = constructor;
                        $composer2.createNode(function3);
                    } else {
                        function3 = constructor;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv = Updater.m3652constructorimpl($composer2);
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, localMap$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv));
                    $this$Layout_u24lambda_u240$iv.apply(Integer.valueOf(compositeKeyHash$iv), setCompositeKeyHash5);
                    Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, materialized$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i8 = ($changed$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2112480445, "C:AndroidPopup.android.kt#2oxthz");
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function4 = function5;
                    properties3 = properties2;
                } else {
                    modifier = modifierOnGloballyPositioned;
                }
                value$iv7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo30measure3p2s80s(MeasureScope $this$Layout, List<? extends Measurable> list, long j) {
                        popupLayout4.setParentLayoutDirection(layoutDirection);
                        return MeasureScope.layout$default($this$Layout, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                invoke2(placementScope);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Placeable.PlacementScope $this$layout) {
                            }
                        }, 4, null);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                MeasurePolicy measurePolicy$iv6 = (MeasurePolicy) value$iv7;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifier$iv6 = modifier;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv6 = ((0 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, localMap$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv));
                $this$Layout_u24lambda_u240$iv.apply(Integer.valueOf(compositeKeyHash$iv), setCompositeKeyHash6);
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, materialized$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2112480445, "C:AndroidPopup.android.kt#2oxthz");
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function5;
                properties3 = properties2;
            } else {
                popupLayout3 = popupLayout2;
            }
            final String testTag5 = testTag;
            final LayoutDirection layoutDirection5 = layoutDirection;
            popupLayout4 = popupLayout3;
            Object value$iv10 = (Function0) new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    popupLayout3.updateParameters(function5, properties2, testTag5, layoutDirection5);
                }
            };
            value$iv3 = value$iv10;
            $composer2.updateRememberedValue(value$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.SideEffect((Function0) value$iv3, $composer2, 0);
            ComposerKt.sourceInformationMarkerStart($composer2, -1370740891, str);
            boolean zChangedInstance6 = $composer2.changedInstance(popupLayout4);
            if (($dirty2 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv2 = zChangedInstance6 | z4;
            Object it$iv14 = $composer2.rememberedValue();
            if (invalid$iv2) {
            }
            value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                    popupLayout4.setPositionProvider(popupPositionProvider2);
                    popupLayout4.updatePosition();
                    return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                        }
                    };
                }
            };
            $composer2.updateRememberedValue(value$iv4);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.DisposableEffect(popupPositionProvider2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv4, $composer2, $dirty2 & 14);
            ComposerKt.sourceInformationMarkerStart($composer2, -1370717926, str);
            invalid$iv3 = $composer2.changedInstance(popupLayout4);
            Object it$iv15 = $composer2.rememberedValue();
            if (invalid$iv3) {
                value$iv5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout4, null);
                $composer2.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout4, null);
                $composer2.updateRememberedValue(value$iv5);
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.LaunchedEffect(popupLayout4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv5, $composer2, 0);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1370704156, str);
            invalid$iv4 = $composer2.changedInstance(popupLayout4);
            Object it$iv16 = $composer2.rememberedValue();
            if (invalid$iv4) {
            }
            value$iv6 = (Function1) new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                    invoke2(layoutCoordinates);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(LayoutCoordinates childCoordinates) {
                    LayoutCoordinates parentCoordinates = childCoordinates.getParentLayoutCoordinates();
                    Intrinsics.checkNotNull(parentCoordinates);
                    popupLayout4.updateParentLayoutCoordinates(parentCoordinates);
                }
            };
            $composer2.updateRememberedValue(value$iv6);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(companion4, (Function1) value$iv6);
            ComposerKt.sourceInformationMarkerStart($composer2, -1370686070, str);
            invalid$iv5 = $composer2.changedInstance(popupLayout4) | $composer2.changed(layoutDirection);
            it$iv2 = $composer2.rememberedValue();
            if (invalid$iv5) {
                modifier = modifierOnGloballyPositioned;
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv7 = it$iv2;
                }
                MeasurePolicy measurePolicy$iv7 = (MeasurePolicy) value$iv7;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifier$iv7 = modifier;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                compositeKeyHash$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv7 = ((0 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv = Updater.m3652constructorimpl($composer2);
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, localMap$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv));
                $this$Layout_u24lambda_u240$iv.apply(Integer.valueOf(compositeKeyHash$iv), setCompositeKeyHash7);
                Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, materialized$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2112480445, "C:AndroidPopup.android.kt#2oxthz");
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function5;
                properties3 = properties2;
            } else {
                modifier = modifierOnGloballyPositioned;
            }
            value$iv7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: measure-3p2s80s */
                public final MeasureResult mo30measure3p2s80s(MeasureScope $this$Layout, List<? extends Measurable> list, long j) {
                    popupLayout4.setParentLayoutDirection(layoutDirection);
                    return MeasureScope.layout$default($this$Layout, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                            invoke2(placementScope);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Placeable.PlacementScope $this$layout) {
                        }
                    }, 4, null);
                }
            };
            $composer2.updateRememberedValue(value$iv7);
            MeasurePolicy measurePolicy$iv8 = (MeasurePolicy) value$iv7;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier$iv8 = modifier;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            compositeKeyHash$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv8 = ((0 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function3 = constructor;
                $composer2.createNode(function3);
            } else {
                function3 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, localMap$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv));
            $this$Layout_u24lambda_u240$iv.apply(Integer.valueOf(compositeKeyHash$iv), setCompositeKeyHash8);
            Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, materialized$iv8, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2112480445, "C:AndroidPopup.android.kt#2oxthz");
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function4 = function5;
            properties3 = properties2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt.Popup.9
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
                    AndroidPopup_androidKt.Popup(popupPositionProvider, function4, properties3, function2, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function2<Composer, Integer, Unit> Popup$lambda$1(State<? extends Function2<? super Composer, ? super Integer, Unit>> state) {
        Object thisObj$iv = state.getValue();
        return (Function2) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int createFlags(boolean focusable, SecureFlagPolicy securePolicy, boolean clippingEnabled) {
        int flags = 262144;
        if (!focusable) {
            flags = 262144 | 8;
        }
        if (securePolicy == SecureFlagPolicy.SecureOn) {
            flags |= 8192;
        }
        if (!clippingEnabled) {
            return flags | 512;
        }
        return flags;
    }

    public static final ProvidableCompositionLocal<String> getLocalPopupTestTag() {
        return LocalPopupTestTag;
    }

    public static final void PopupTestTag(final String tag, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-498879600);
        ComposerKt.sourceInformation($composer2, "C(PopupTestTag)P(1)429@18089L75:AndroidPopup.android.kt#2oxthz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(tag) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-498879600, $dirty, -1, "androidx.compose.ui.window.PopupTestTag (AndroidPopup.android.kt:428)");
            }
            CompositionLocalKt.CompositionLocalProvider(LocalPopupTestTag.provides(tag), function2, $composer2, ProvidedValue.$stable | ($dirty & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt.PopupTestTag.1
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

                public final void invoke(Composer composer, int i) {
                    AndroidPopup_androidKt.PopupTestTag(tag, function2, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1));
                }
            });
        }
    }

    private static final void SimpleStack(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 1406149896, "CC(SimpleStack)P(1)437@18427L979:AndroidPopup.android.kt#2oxthz");
        MeasurePolicy measurePolicy$iv = C06461.INSTANCE;
        int $changed$iv = (($changed >> 3) & 14) | 384 | (($changed << 3) & 112);
        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
        int compositeKeyHash$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
        CompositionLocalMap localMap$iv = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv = ComposedModifierKt.materializeModifier($composer, modifier);
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv = (($changed$iv << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            $composer.createNode(constructor);
        } else {
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv = Updater.m3652constructorimpl($composer);
        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, localMap$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if ($this$Layout_u24lambda_u240$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv))) {
            $this$Layout_u24lambda_u240$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv));
            $this$Layout_u24lambda_u240$iv.apply(Integer.valueOf(compositeKeyHash$iv), setCompositeKeyHash);
        }
        Updater.m3659setimpl($this$Layout_u24lambda_u240$iv, materialized$iv, ComposeUiNode.INSTANCE.getSetModifier());
        function2.invoke($composer, Integer.valueOf(($changed$iv$iv >> 6) & 14));
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C06461 implements MeasurePolicy {
        public static final C06461 INSTANCE = new C06461();

        @Override // androidx.compose.ui.layout.MeasurePolicy
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final MeasureResult mo30measure3p2s80s(MeasureScope $this$Layout, List<? extends Measurable> list, long constraints) {
            switch (list.size()) {
                case 0:
                    return MeasureScope.layout$default($this$Layout, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt.SimpleStack.1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                            invoke2(placementScope);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Placeable.PlacementScope $this$layout) {
                        }
                    }, 4, null);
                case 1:
                    final Placeable p = list.get(0).mo5487measureBRTryo0(constraints);
                    return MeasureScope.layout$default($this$Layout, p.getWidth(), p.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt.SimpleStack.1.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                            invoke2(placementScope);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Placeable.PlacementScope $this$layout) {
                            Placeable.PlacementScope.placeRelative$default($this$layout, p, 0, 0, 0.0f, 4, null);
                        }
                    }, 4, null);
                default:
                    List target$iv = new ArrayList(list.size());
                    int size = list.size();
                    for (int index$iv$iv = 0; index$iv$iv < size; index$iv$iv++) {
                        Object item$iv$iv = list.get(index$iv$iv);
                        Measurable it = (Measurable) item$iv$iv;
                        target$iv.add(it.mo5487measureBRTryo0(constraints));
                    }
                    final List placeables = target$iv;
                    int width = 0;
                    int height = 0;
                    int i = 0;
                    int lastIndex = CollectionsKt.getLastIndex(placeables);
                    if (0 <= lastIndex) {
                        while (true) {
                            Placeable p2 = (Placeable) placeables.get(i);
                            width = Math.max(width, p2.getWidth());
                            height = Math.max(height, p2.getHeight());
                            if (i != lastIndex) {
                                i++;
                            }
                        }
                    }
                    int i2 = height;
                    return MeasureScope.layout$default($this$Layout, width, i2, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt.SimpleStack.1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                            invoke2(placementScope);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Placeable.PlacementScope $this$layout) {
                            int i3 = 0;
                            int lastIndex2 = CollectionsKt.getLastIndex(placeables);
                            if (0 > lastIndex2) {
                                return;
                            }
                            while (true) {
                                Placeable p3 = placeables.get(i3);
                                Placeable.PlacementScope $this$layout2 = $this$layout;
                                Placeable.PlacementScope.placeRelative$default($this$layout2, p3, 0, 0, 0.0f, 4, null);
                                if (i3 == lastIndex2) {
                                    return;
                                }
                                i3++;
                                $this$layout = $this$layout2;
                            }
                        }
                    }, 4, null);
            }
        }
    }

    public static final boolean isFlagSecureEnabled(View $this$isFlagSecureEnabled) {
        ViewGroup.LayoutParams layoutParams = $this$isFlagSecureEnabled.getRootView().getLayoutParams();
        WindowManager.LayoutParams windowParams = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (windowParams == null || (windowParams.flags & 8192) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int flagsWithSecureFlagInherited(PopupProperties $this$flagsWithSecureFlagInherited, boolean isParentFlagSecureEnabled) {
        if ($this$flagsWithSecureFlagInherited.getInheritSecurePolicy() && isParentFlagSecureEnabled) {
            return $this$flagsWithSecureFlagInherited.getFlags() | 8192;
        }
        if ($this$flagsWithSecureFlagInherited.getInheritSecurePolicy() && !isParentFlagSecureEnabled) {
            return $this$flagsWithSecureFlagInherited.getFlags() & (-8193);
        }
        return $this$flagsWithSecureFlagInherited.getFlags();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntRect toIntBounds(Rect $this$toIntBounds) {
        return new IntRect($this$toIntBounds.left, $this$toIntBounds.top, $this$toIntBounds.right, $this$toIntBounds.bottom);
    }

    public static /* synthetic */ boolean isPopupLayout$default(View view, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return isPopupLayout(view, str);
    }

    public static final boolean isPopupLayout(View view, String testTag) {
        return (view instanceof PopupLayout) && (testTag == null || Intrinsics.areEqual(testTag, ((PopupLayout) view).getTestTag()));
    }
}
