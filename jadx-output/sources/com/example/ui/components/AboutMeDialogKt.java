package com.example.ui.components;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.LightbulbKt;
import androidx.compose.material.icons.filled.PersonKt;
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
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.profileinstaller.ProfileVerifier;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AboutMeDialog.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\u000bX\u008a\u0084\u0002"}, d2 = {"AboutMeDialog", "", "onDismiss", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "selectedTab", "", "isVisible", "", "dialogScale", "", "dialogAlpha"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AboutMeDialogKt {
    static final Unit AboutMeDialog$lambda$32(Function0 function0, int i, Composer composer, int i2) {
        AboutMeDialog(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AboutMeDialog(final Function0<Unit> onDismiss, Composer composer, final int i) {
        Object objMutableIntStateOf;
        int i2;
        Object objMutableStateOf$default;
        Object compositionScopedCoroutineScopeCanceller;
        Object obj;
        Object obj2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(-826428903);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AboutMeDialog)65@2790L33,66@2845L34,67@2905L24,69@2956L32,69@2935L53,81@3166L221,90@3412L251,100@3704L20,102@3803L7469,99@3669L7603:AboutMeDialog.kt#qonjpd");
        int i3 = i;
        if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDismiss) ? 4 : 2;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            function0 = onDismiss;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-826428903, i3, -1, "com.example.ui.components.AboutMeDialog (AboutMeDialog.kt:64)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 370776698, "CC(remember):AboutMeDialog.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objMutableIntStateOf);
            } else {
                objMutableIntStateOf = objRememberedValue;
            }
            final MutableIntState mutableIntState = (MutableIntState) objMutableIntStateOf;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 370778459, "CC(remember):AboutMeDialog.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                i2 = 0;
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                i2 = 0;
                objMutableStateOf$default = objRememberedValue2;
            }
            final MutableState mutableState = (MutableState) objMutableStateOf$default;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            } else {
                compositionScopedCoroutineScopeCanceller = objRememberedValue3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) compositionScopedCoroutineScopeCanceller).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 370782009, "CC(remember):AboutMeDialog.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                obj = (Function2) new AboutMeDialogKt$AboutMeDialog$1$1(mutableState, null);
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue4;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj, composerStartRestartGroup, 6);
            int i4 = i2;
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(AboutMeDialog$lambda$4(mutableState) ? 1.0f : 0.88f, AnimationSpecKt.spring$default(0.8f, 380.0f, null, 4, null), 0.0f, "about_dialog_scale", null, composerStartRestartGroup, 3120, 20);
            final State<Float> stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(AboutMeDialog$lambda$4(mutableState) ? 1.0f : 0.0f, AnimationSpecKt.tween$default(190, i4, new CubicBezierEasing(0.25f, 0.1f, 0.25f, 1.0f), 2, null), 0.0f, "about_dialog_alpha", null, composerStartRestartGroup, 3120, 20);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 370805933, "CC(remember):AboutMeDialog.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope);
            if ((i3 & 14) == 4) {
                i4 = 1;
            }
            int i5 = i4 | (zChangedInstance ? 1 : 0);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (i5 != 0 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AboutMeDialogKt.AboutMeDialog$lambda$10$lambda$9(coroutineScope, onDismiss, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue5;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DialogProperties dialogProperties = new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null);
            Function2 function2 = new Function2() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return AboutMeDialogKt.AboutMeDialog$lambda$31(stateAnimateFloatAsState, stateAnimateFloatAsState2, coroutineScope, onDismiss, mutableIntState, mutableState, (Composer) obj3, ((Integer) obj4).intValue());
                }
            };
            function0 = onDismiss;
            AndroidDialog_androidKt.Dialog((Function0) obj2, dialogProperties, ComposableLambdaKt.rememberComposableLambda(-666015326, true, function2, composerStartRestartGroup, 54), composerStartRestartGroup, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return AboutMeDialogKt.AboutMeDialog$lambda$32(function0, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final int AboutMeDialog$lambda$1(MutableIntState $selectedTab$delegate) {
        return $selectedTab$delegate.getIntValue();
    }

    private static final boolean AboutMeDialog$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AboutMeDialog$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void AboutMeDialog$animateDismiss(CoroutineScope coroutineScope, Function0<Unit> function0, MutableState<Boolean> mutableState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AboutMeDialogKt$AboutMeDialog$animateDismiss$1(function0, mutableState, null), 3, null);
    }

    private static final float AboutMeDialog$lambda$7(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float AboutMeDialog$lambda$8(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    static final Unit AboutMeDialog$lambda$10$lambda$9(CoroutineScope $coroutineScope, Function0 $onDismiss, MutableState $isVisible$delegate) {
        AboutMeDialog$animateDismiss($coroutineScope, $onDismiss, $isVisible$delegate);
        return Unit.INSTANCE;
    }

    static final Unit AboutMeDialog$lambda$31(final State $dialogScale$delegate, final State $dialogAlpha$delegate, final CoroutineScope $coroutineScope, final Function0 $onDismiss, final MutableIntState $selectedTab$delegate, final MutableState $isVisible$delegate, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C107@3960L141,114@4198L7068,103@3813L7453:AboutMeDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-666015326, $changed, -1, "com.example.ui.components.AboutMeDialog.<anonymous> (AboutMeDialog.kt:103)");
            }
            Modifier modifierFillMaxHeight = SizeKt.fillMaxHeight(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.94f), 0.88f);
            ComposerKt.sourceInformationMarkerStart($composer, -90596017, "CC(remember):AboutMeDialog.kt#9igjgp");
            boolean zChanged = $composer.changed($dialogScale$delegate) | $composer.changed($dialogAlpha$delegate);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$12$lambda$11($dialogScale$delegate, $dialogAlpha$delegate, (GraphicsLayerScope) obj2);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            SurfaceKt.m2543SurfaceT9BRK9s(GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxHeight, (Function1) obj), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18)), Color.INSTANCE.m4194getTransparent0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(868479655, true, new Function2() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30($coroutineScope, $onDismiss, $selectedTab$delegate, $isVisible$delegate, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 12583296, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AboutMeDialog$lambda$31$lambda$12$lambda$11(State $dialogScale$delegate, State $dialogAlpha$delegate, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(AboutMeDialog$lambda$7($dialogScale$delegate));
        graphicsLayer.setScaleY(AboutMeDialog$lambda$7($dialogScale$delegate));
        graphicsLayer.setAlpha(AboutMeDialog$lambda$8($dialogAlpha$delegate));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:103:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:104:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:115:0x088c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0891  */
    /* JADX WARN: Code duplicated, block: B:119:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:120:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:123:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:124:0x09be  */
    /* JADX WARN: Code duplicated, block: B:127:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:128:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:131:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0aaa  */
    /* JADX WARN: Code duplicated, block: B:138:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:139:0x0abc  */
    /* JADX WARN: Code duplicated, block: B:150:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:153:0x0bd4  */
    /* JADX WARN: Code duplicated, block: B:154:0x0bda  */
    /* JADX WARN: Code duplicated, block: B:165:0x0c7f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0c84  */
    /* JADX WARN: Code duplicated, block: B:169:0x0cd6  */
    /* JADX WARN: Code duplicated, block: B:170:0x0cdb  */
    /* JADX WARN: Code duplicated, block: B:173:0x0e51  */
    /* JADX WARN: Code duplicated, block: B:176:0x0e5d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0e63  */
    /* JADX WARN: Code duplicated, block: B:180:0x0e94  */
    /* JADX WARN: Code duplicated, block: B:183:0x0ea7  */
    /* JADX WARN: Code duplicated, block: B:184:0x0eaa  */
    /* JADX WARN: Code duplicated, block: B:188:0x0f03  */
    /* JADX WARN: Code duplicated, block: B:189:0x0f26  */
    /* JADX WARN: Code duplicated, block: B:191:0x0f5b  */
    /* JADX WARN: Code duplicated, block: B:192:0x0f69  */
    /* JADX WARN: Code duplicated, block: B:196:0x0fc7  */
    /* JADX WARN: Code duplicated, block: B:200:0x0fd4  */
    /* JADX WARN: Code duplicated, block: B:203:0x106d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0228  */
    /* JADX WARN: Code duplicated, block: B:31:0x0234  */
    /* JADX WARN: Code duplicated, block: B:32:0x023a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0368  */
    /* JADX WARN: Code duplicated, block: B:46:0x0374  */
    /* JADX WARN: Code duplicated, block: B:47:0x037a  */
    /* JADX WARN: Code duplicated, block: B:58:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:61:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:62:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:73:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:77:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x0605  */
    /* JADX WARN: Code duplicated, block: B:81:0x062d  */
    /* JADX WARN: Code duplicated, block: B:82:0x063b  */
    /* JADX WARN: Code duplicated, block: B:85:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:88:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:89:0x06ce  */
    static final Unit AboutMeDialog$lambda$31$lambda$30(final CoroutineScope $coroutineScope, final Function0 $onDismiss, final MutableIntState $selectedTab$delegate, final MutableState $isVisible$delegate, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Composer composer;
        Composer composer2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer composerM3652constructorimpl;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer composerM3652constructorimpl2;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function3;
        Composer composerM3652constructorimpl3;
        long jM4194getTransparent0d7_KjU;
        Modifier.Companion companionM236borderxT4_qwU;
        Object objRememberedValue;
        Object obj;
        int currentCompositeKeyHash4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function4;
        Composer composerM3652constructorimpl4;
        int currentCompositeKeyHash5;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function5;
        Composer composerM3652constructorimpl5;
        long textSecondary;
        long textSecondary2;
        long jM4194getTransparent0d7_KjU2;
        Composer composer3;
        Modifier.Companion companionM236borderxT4_qwU2;
        Object objRememberedValue2;
        Object obj2;
        int currentCompositeKeyHash6;
        Function0<ComposeUiNode> constructor6;
        Function0<ComposeUiNode> function6;
        Composer composerM3652constructorimpl6;
        int currentCompositeKeyHash7;
        Function0<ComposeUiNode> constructor7;
        Function0<ComposeUiNode> function7;
        Composer composerM3652constructorimpl7;
        long textSecondary3;
        long textSecondary4;
        int currentCompositeKeyHash8;
        Function0<ComposeUiNode> constructor8;
        Function0<ComposeUiNode> function8;
        Composer composerM3652constructorimpl8;
        Composer composer4;
        Composer composer5;
        Object objRememberedValue3;
        Composer composer6;
        boolean zChangedInstance;
        Object obj3;
        ComposerKt.sourceInformation($composer, "C115@4212L7044:AboutMeDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(868479655, $changed, -1, "com.example.ui.components.AboutMeDialog.<anonymous>.<anonymous> (AboutMeDialog.kt:115)");
            }
            Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18))), ColorKt.getAutoCarbonMid(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18)));
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM236borderxT4_qwU);
            Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor9;
                $composer.createNode(function0);
            } else {
                function0 = constructor9;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl9 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl9.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composerM3652constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i2 = (i >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int i3 = ((0 >> 6) & 112) | 6;
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1644326854, "C123@4538L5952,235@10582L20,234@10540L702:AboutMeDialog.kt#qonjpd");
                Modifier modifierM673paddingqDBjuR0 = PaddingKt.m673paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(18), Dp.m6622constructorimpl(18), Dp.m6622constructorimpl(18), Dp.m6622constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM673paddingqDBjuR0);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i4 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function1 = constructor;
                    composer2.createNode(function1);
                } else {
                    function1 = constructor;
                    composer2.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                int i6 = ((0 >> 6) & 112) | 6;
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -255716316, "C129@4812L4845,213@9679L41,219@9920L21,216@9784L688:AboutMeDialog.kt#qonjpd");
                Modifier modifierM674paddingqDBjuR0$default = PaddingKt.m674paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, Dp.m6622constructorimpl(42), 0.0f, 11, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM674paddingqDBjuR0$default);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i7 = ((((390 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function2 = constructor2;
                    composer2.createNode(function2);
                } else {
                    function2 = constructor2;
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
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i9 = ((390 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1153462726, "C136@5121L4514:AboutMeDialog.kt#qonjpd");
                Modifier modifierM670padding3ABfNKs = PaddingKt.m670padding3ABfNKs(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), Dp.m6622constructorimpl(4));
                Arrangement.Horizontal horizontalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM670padding3ABfNKs);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i10 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function3 = constructor3;
                    composer2.createNode(function3);
                } else {
                    function3 = constructor3;
                    composer2.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash4);
                }
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = (i10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i12 = ((48 >> 6) & 112) | 6;
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 248030129, "C155@6259L19,146@5666L1922,188@8270L19,179@7675L1934:AboutMeDialog.kt#qonjpd");
                Modifier modifierClip = ClipKt.clip(RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(9)));
                if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                    jM4194getTransparent0d7_KjU = ColorKt.getAutoCardMatte();
                } else {
                    jM4194getTransparent0d7_KjU = Color.INSTANCE.m4194getTransparent0d7_KjU();
                }
                Modifier modifierM225backgroundbw27NRU$default = BackgroundKt.m225backgroundbw27NRU$default(modifierClip, jM4194getTransparent0d7_KjU, null, 2, null);
                if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                    companionM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(Modifier.INSTANCE, Dp.m6622constructorimpl(1), ColorKt.getEmberOrangePrimary(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(9)));
                } else {
                    companionM236borderxT4_qwU = Modifier.INSTANCE;
                }
                Modifier modifierThen = modifierM225backgroundbw27NRU$default.then(companionM236borderxT4_qwU);
                ComposerKt.sourceInformationMarkerStart(composer2, -1931646626, "CC(remember):AboutMeDialog.kt#9igjgp");
                objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$26$lambda$22$lambda$21$lambda$14$lambda$13($selectedTab$delegate);
                        }
                    };
                    composer2.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierM672paddingVpY3zN4$default = PaddingKt.m672paddingVpY3zN4$default(ClickableKt.m258clickableXHw0xAI$default(modifierThen, false, null, null, (Function0) obj, 7, null), 0.0f, Dp.m6622constructorimpl(8), 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierM672paddingVpY3zN4$default);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i13 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function4 = constructor4;
                    composer2.createNode(function4);
                } else {
                    function4 = constructor4;
                    composer2.useNode();
                }
                composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash5);
                }
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = (i13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i15 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1673708406, "C159@6474L1084:AboutMeDialog.kt#qonjpd");
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifier);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i16 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function5 = constructor5;
                    composer2.createNode(function5);
                } else {
                    function5 = constructor5;
                    composer2.useNode();
                }
                composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash6);
                }
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = (i16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i18 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 178498830, "C160@6564L364,166@6965L38,169@7166L10,167@7040L484:AboutMeDialog.kt#qonjpd");
                ImageVector person = PersonKt.getPerson(Icons.Filled.INSTANCE);
                if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                    textSecondary = ColorKt.getEmberOrangeBright();
                } else {
                    textSecondary = ColorKt.getTextSecondary();
                }
                IconKt.m2150Iconww6aTOc(person, (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), textSecondary, composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(5)), composer2, 6);
                TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall();
                if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                    textSecondary2 = ColorKt.getEmberOrangeBright();
                } else {
                    textSecondary2 = ColorKt.getTextSecondary();
                }
                TextKt.m2693Text4IGK_g("Creator", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall, textSecondary2, TextUnitKt.getSp(12), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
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
                Modifier modifierClip2 = ClipKt.clip(RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.3f, false, 2, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(9)));
                if (AboutMeDialog$lambda$1($selectedTab$delegate) == 1) {
                    jM4194getTransparent0d7_KjU2 = ColorKt.getAutoCardMatte();
                } else {
                    jM4194getTransparent0d7_KjU2 = Color.INSTANCE.m4194getTransparent0d7_KjU();
                }
                Modifier modifierM225backgroundbw27NRU$default2 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip2, jM4194getTransparent0d7_KjU2, null, 2, null);
                if (AboutMeDialog$lambda$1($selectedTab$delegate) == 1) {
                    composer3 = composer2;
                    companionM236borderxT4_qwU2 = BorderKt.m236borderxT4_qwU(Modifier.INSTANCE, Dp.m6622constructorimpl(1), ColorKt.getEmberOrangePrimary(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(9)));
                } else {
                    composer3 = composer2;
                    companionM236borderxT4_qwU2 = Modifier.INSTANCE;
                }
                Modifier modifierThen2 = modifierM225backgroundbw27NRU$default2.then(companionM236borderxT4_qwU2);
                ComposerKt.sourceInformationMarkerStart(composer2, -1931582274, "CC(remember):AboutMeDialog.kt#9igjgp");
                objRememberedValue2 = composer2.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$26$lambda$22$lambda$21$lambda$18$lambda$17($selectedTab$delegate);
                        }
                    };
                    composer2.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierM672paddingVpY3zN4$default2 = PaddingKt.m672paddingVpY3zN4$default(ClickableKt.m258clickableXHw0xAI$default(modifierThen2, false, null, null, (Function0) obj2, 7, null), 0.0f, Dp.m6622constructorimpl(8), 1, null);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer2, modifierM672paddingVpY3zN4$default2);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i19 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function6 = constructor6;
                    composer2.createNode(function6);
                } else {
                    function6 = constructor6;
                    composer2.useNode();
                }
                composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash7);
                }
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                int i20 = (i19 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i21 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -776474923, "C192@8485L1094:AboutMeDialog.kt#qonjpd");
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap8 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer2, modifier2);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int i22 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function7 = constructor7;
                    composer2.createNode(function7);
                } else {
                    function7 = constructor7;
                    composer2.useNode();
                }
                composerM3652constructorimpl7 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                    composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                    composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash8);
                }
                Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                int i23 = (i22 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i24 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1141047661, "C193@8575L367,199@8979L38,202@9187L10,200@9054L491:AboutMeDialog.kt#qonjpd");
                ImageVector lightbulb = LightbulbKt.getLightbulb(Icons.Filled.INSTANCE);
                if (AboutMeDialog$lambda$1($selectedTab$delegate) == 1) {
                    textSecondary3 = ColorKt.getEmberOrangeBright();
                } else {
                    textSecondary3 = ColorKt.getTextSecondary();
                }
                IconKt.m2150Iconww6aTOc(lightbulb, (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), textSecondary3, composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(5)), composer2, 6);
                TextStyle labelSmall2 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall();
                if (AboutMeDialog$lambda$1($selectedTab$delegate) == 1) {
                    textSecondary4 = ColorKt.getEmberOrangeBright();
                } else {
                    textSecondary4 = ColorKt.getTextSecondary();
                }
                TextKt.m2693Text4IGK_g("Help & Improve", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall2, textSecondary4, TextUnitKt.getSp(12), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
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
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), composer2, 6);
                Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScope, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
                Arrangement.Vertical verticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(14));
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap9 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
                constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i25 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function8 = constructor8;
                    composer2.createNode(function8);
                } else {
                    function8 = constructor8;
                    composer2.useNode();
                }
                composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl8.getInserting()) {
                    composer4 = composer2;
                } else {
                    composer4 = composer2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i26 = (i25 >> 6) & 14;
                    composer5 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer5, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i27 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer5, 221009162, "C:AboutMeDialog.kt#qonjpd");
                    if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                        composer5.startReplaceGroup(221022367);
                        ComposerKt.sourceInformation(composer5, "223@10118L50");
                        AboutMeSectionKt.AboutMeSection(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer5, 6, 0);
                        composer5.endReplaceGroup();
                    } else {
                        composer5.startReplaceGroup(221137935);
                        ComposerKt.sourceInformation(composer5, "227@10375L19,225@10230L194");
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer5, 1392612172, "CC(remember):AboutMeDialog.kt#9igjgp");
                        objRememberedValue3 = composer5.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25$lambda$24$lambda$23($selectedTab$delegate);
                                }
                            };
                            composer5.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        HelpImprovementSectionKt.HelpImprovementSection(modifierFillMaxWidth$default, (Function0) objRememberedValue3, composer5, 54, 0);
                        composer5.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer6 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer6, -639507135, "CC(remember):AboutMeDialog.kt#9igjgp");
                    zChangedInstance = composer6.changedInstance($coroutineScope) | composer6.changed($onDismiss);
                    Object objRememberedValue4 = composer6.rememberedValue();
                    if (!zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        obj3 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27($coroutineScope, $onDismiss, $isVisible$delegate);
                            }
                        };
                        composer6.updateRememberedValue(obj3);
                    } else {
                        obj3 = objRememberedValue4;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    IconButtonKt.IconButton((Function0) obj3, BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(PaddingKt.m670padding3ABfNKs(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6622constructorimpl(14)), Dp.m6622constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), false, null, null, ComposableSingletons$AboutMeDialogKt.INSTANCE.getLambda$725248458$app(), composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash9);
                Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                int i28 = (i25 >> 6) & 14;
                composer5 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer5, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i29 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer5, 221009162, "C:AboutMeDialog.kt#qonjpd");
                if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                    composer5.startReplaceGroup(221022367);
                    ComposerKt.sourceInformation(composer5, "223@10118L50");
                    AboutMeSectionKt.AboutMeSection(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer5, 6, 0);
                    composer5.endReplaceGroup();
                } else {
                    composer5.startReplaceGroup(221137935);
                    ComposerKt.sourceInformation(composer5, "227@10375L19,225@10230L194");
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer5, 1392612172, "CC(remember):AboutMeDialog.kt#9igjgp");
                    objRememberedValue3 = composer5.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25$lambda$24$lambda$23($selectedTab$delegate);
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    HelpImprovementSectionKt.HelpImprovementSection(modifierFillMaxWidth$default2, (Function0) objRememberedValue3, composer5, 54, 0);
                    composer5.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer6 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer6, -639507135, "CC(remember):AboutMeDialog.kt#9igjgp");
                zChangedInstance = composer6.changedInstance($coroutineScope) | composer6.changed($onDismiss);
                Object objRememberedValue5 = composer6.rememberedValue();
                if (zChangedInstance) {
                    obj3 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27($coroutineScope, $onDismiss, $isVisible$delegate);
                        }
                    };
                    composer6.updateRememberedValue(obj3);
                } else {
                    obj3 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27($coroutineScope, $onDismiss, $isVisible$delegate);
                        }
                    };
                    composer6.updateRememberedValue(obj3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                IconButtonKt.IconButton((Function0) obj3, BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(PaddingKt.m670padding3ABfNKs(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6622constructorimpl(14)), Dp.m6622constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), false, null, null, ComposableSingletons$AboutMeDialogKt.INSTANCE.getLambda$725248458$app(), composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
            composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash);
            Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i30 = (i >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i31 = ((0 >> 6) & 112) | 6;
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1644326854, "C123@4538L5952,235@10582L20,234@10540L702:AboutMeDialog.kt#qonjpd");
            Modifier modifierM673paddingqDBjuR1 = PaddingKt.m673paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(18), Dp.m6622constructorimpl(18), Dp.m6622constructorimpl(18), Dp.m6622constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap10 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer2, modifierM673paddingqDBjuR1);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i32 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function1 = constructor;
                composer2.createNode(function1);
            } else {
                function1 = constructor;
                composer2.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash10);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
            int i33 = (i32 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            int i34 = ((0 >> 6) & 112) | 6;
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -255716316, "C129@4812L4845,213@9679L41,219@9920L21,216@9784L688:AboutMeDialog.kt#qonjpd");
            Modifier modifierM674paddingqDBjuR0$default2 = PaddingKt.m674paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, Dp.m6622constructorimpl(42), 0.0f, 11, null);
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap11 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer2, modifierM674paddingqDBjuR0$default2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i35 = ((((390 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function2 = constructor2;
                composer2.createNode(function2);
            } else {
                function2 = constructor2;
                composer2.useNode();
            }
            composerM3652constructorimpl2 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash11);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
            int i36 = (i35 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i37 = ((390 >> 6) & 112) | 6;
            RowScope rowScope3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1153462726, "C136@5121L4514:AboutMeDialog.kt#qonjpd");
            Modifier modifierM670padding3ABfNKs2 = PaddingKt.m670padding3ABfNKs(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.0f, false, 2, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), Dp.m6622constructorimpl(4));
            Arrangement.Horizontal horizontalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap12 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer2, modifierM670padding3ABfNKs2);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i110 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function3 = constructor3;
                composer2.createNode(function3);
            } else {
                function3 = constructor3;
                composer2.useNode();
            }
            composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl3.getInserting()) {
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash12);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
            int i111 = (i110 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i112 = ((48 >> 6) & 112) | 6;
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 248030129, "C155@6259L19,146@5666L1922,188@8270L19,179@7675L1934:AboutMeDialog.kt#qonjpd");
            Modifier modifierClip3 = ClipKt.clip(RowScope.weight$default(rowScope4, Modifier.INSTANCE, 1.0f, false, 2, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(9)));
            if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                jM4194getTransparent0d7_KjU = ColorKt.getAutoCardMatte();
            } else {
                jM4194getTransparent0d7_KjU = Color.INSTANCE.m4194getTransparent0d7_KjU();
            }
            Modifier modifierM225backgroundbw27NRU$default3 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip3, jM4194getTransparent0d7_KjU, null, 2, null);
            if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                companionM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(Modifier.INSTANCE, Dp.m6622constructorimpl(1), ColorKt.getEmberOrangePrimary(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(9)));
            } else {
                companionM236borderxT4_qwU = Modifier.INSTANCE;
            }
            Modifier modifierThen3 = modifierM225backgroundbw27NRU$default3.then(companionM236borderxT4_qwU);
            ComposerKt.sourceInformationMarkerStart(composer2, -1931646626, "CC(remember):AboutMeDialog.kt#9igjgp");
            objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$26$lambda$22$lambda$21$lambda$14$lambda$13($selectedTab$delegate);
                    }
                };
                composer2.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierM672paddingVpY3zN4$default3 = PaddingKt.m672paddingVpY3zN4$default(ClickableKt.m258clickableXHw0xAI$default(modifierThen3, false, null, null, (Function0) obj, 7, null), 0.0f, Dp.m6622constructorimpl(8), 1, null);
            Alignment center3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap13 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composer2, modifierM672paddingVpY3zN4$default3);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i113 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function4 = constructor4;
                composer2.createNode(function4);
            } else {
                function4 = constructor4;
                composer2.useNode();
            }
            composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl4.getInserting()) {
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash13);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
            int i114 = (i113 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            int i115 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1673708406, "C159@6474L1084:AboutMeDialog.kt#qonjpd");
            Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically5, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap14 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composer2, modifier3);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i116 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function5 = constructor5;
                composer2.createNode(function5);
            } else {
                function5 = constructor5;
                composer2.useNode();
            }
            composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl5.getInserting()) {
            }
            composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
            composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash14);
            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
            int i117 = (i116 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            int i118 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 178498830, "C160@6564L364,166@6965L38,169@7166L10,167@7040L484:AboutMeDialog.kt#qonjpd");
            ImageVector person2 = PersonKt.getPerson(Icons.Filled.INSTANCE);
            if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                textSecondary = ColorKt.getEmberOrangeBright();
            } else {
                textSecondary = ColorKt.getTextSecondary();
            }
            IconKt.m2150Iconww6aTOc(person2, (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), textSecondary, composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(5)), composer2, 6);
            TextStyle labelSmall3 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall();
            if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                textSecondary2 = ColorKt.getEmberOrangeBright();
            } else {
                textSecondary2 = ColorKt.getTextSecondary();
            }
            TextKt.m2693Text4IGK_g("Creator", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall3, textSecondary2, TextUnitKt.getSp(12), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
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
            Modifier modifierClip4 = ClipKt.clip(RowScope.weight$default(rowScope4, Modifier.INSTANCE, 1.3f, false, 2, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(9)));
            if (AboutMeDialog$lambda$1($selectedTab$delegate) == 1) {
                jM4194getTransparent0d7_KjU2 = ColorKt.getAutoCardMatte();
            } else {
                jM4194getTransparent0d7_KjU2 = Color.INSTANCE.m4194getTransparent0d7_KjU();
            }
            Modifier modifierM225backgroundbw27NRU$default4 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip4, jM4194getTransparent0d7_KjU2, null, 2, null);
            if (AboutMeDialog$lambda$1($selectedTab$delegate) == 1) {
                composer3 = composer2;
                companionM236borderxT4_qwU2 = BorderKt.m236borderxT4_qwU(Modifier.INSTANCE, Dp.m6622constructorimpl(1), ColorKt.getEmberOrangePrimary(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(9)));
            } else {
                composer3 = composer2;
                companionM236borderxT4_qwU2 = Modifier.INSTANCE;
            }
            Modifier modifierThen4 = modifierM225backgroundbw27NRU$default4.then(companionM236borderxT4_qwU2);
            ComposerKt.sourceInformationMarkerStart(composer2, -1931582274, "CC(remember):AboutMeDialog.kt#9igjgp");
            objRememberedValue2 = composer2.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$26$lambda$22$lambda$21$lambda$18$lambda$17($selectedTab$delegate);
                    }
                };
                composer2.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierM672paddingVpY3zN4$default4 = PaddingKt.m672paddingVpY3zN4$default(ClickableKt.m258clickableXHw0xAI$default(modifierThen4, false, null, null, (Function0) obj2, 7, null), 0.0f, Dp.m6622constructorimpl(8), 1, null);
            Alignment center4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap15 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer2, modifierM672paddingVpY3zN4$default4);
            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int i119 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function6 = constructor6;
                composer2.createNode(function6);
            } else {
                function6 = constructor6;
                composer2.useNode();
            }
            composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl6.getInserting()) {
            }
            composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
            composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash15);
            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
            int i210 = (i119 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i211 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -776474923, "C192@8485L1094:AboutMeDialog.kt#qonjpd");
            Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier4 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically6, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap16 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composer2, modifier4);
            constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int i212 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function7 = constructor7;
                composer2.createNode(function7);
            } else {
                function7 = constructor7;
                composer2.useNode();
            }
            composerM3652constructorimpl7 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl7.getInserting()) {
            }
            composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
            composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash16);
            Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
            int i213 = (i212 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            int i214 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1141047661, "C193@8575L367,199@8979L38,202@9187L10,200@9054L491:AboutMeDialog.kt#qonjpd");
            ImageVector lightbulb2 = LightbulbKt.getLightbulb(Icons.Filled.INSTANCE);
            if (AboutMeDialog$lambda$1($selectedTab$delegate) == 1) {
                textSecondary3 = ColorKt.getEmberOrangeBright();
            } else {
                textSecondary3 = ColorKt.getTextSecondary();
            }
            IconKt.m2150Iconww6aTOc(lightbulb2, (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), textSecondary3, composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(5)), composer2, 6);
            TextStyle labelSmall4 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall();
            if (AboutMeDialog$lambda$1($selectedTab$delegate) == 1) {
                textSecondary4 = ColorKt.getEmberOrangeBright();
            } else {
                textSecondary4 = ColorKt.getTextSecondary();
            }
            TextKt.m2693Text4IGK_g("Help & Improve", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(labelSmall4, textSecondary4, TextUnitKt.getSp(12), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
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
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), composer2, 6);
            Modifier modifierVerticalScroll$default2 = ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScope2, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Arrangement.Vertical verticalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap17 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default2);
            constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            int i215 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function8 = constructor8;
                composer2.createNode(function8);
            } else {
                function8 = constructor8;
                composer2.useNode();
            }
            composerM3652constructorimpl8 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl8.getInserting()) {
                composer4 = composer2;
                if (!Intrinsics.areEqual(composerM3652constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                int i216 = (i215 >> 6) & 14;
                composer5 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer5, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i217 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer5, 221009162, "C:AboutMeDialog.kt#qonjpd");
                if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                    composer5.startReplaceGroup(221022367);
                    ComposerKt.sourceInformation(composer5, "223@10118L50");
                    AboutMeSectionKt.AboutMeSection(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer5, 6, 0);
                    composer5.endReplaceGroup();
                } else {
                    composer5.startReplaceGroup(221137935);
                    ComposerKt.sourceInformation(composer5, "227@10375L19,225@10230L194");
                    Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer5, 1392612172, "CC(remember):AboutMeDialog.kt#9igjgp");
                    objRememberedValue3 = composer5.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25$lambda$24$lambda$23($selectedTab$delegate);
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    HelpImprovementSectionKt.HelpImprovementSection(modifierFillMaxWidth$default3, (Function0) objRememberedValue3, composer5, 54, 0);
                    composer5.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer6 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer6, -639507135, "CC(remember):AboutMeDialog.kt#9igjgp");
                zChangedInstance = composer6.changedInstance($coroutineScope) | composer6.changed($onDismiss);
                Object objRememberedValue6 = composer6.rememberedValue();
                if (zChangedInstance) {
                    obj3 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27($coroutineScope, $onDismiss, $isVisible$delegate);
                        }
                    };
                    composer6.updateRememberedValue(obj3);
                } else {
                    obj3 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27($coroutineScope, $onDismiss, $isVisible$delegate);
                        }
                    };
                    composer6.updateRememberedValue(obj3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                IconButtonKt.IconButton((Function0) obj3, BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(PaddingKt.m670padding3ABfNKs(boxScope2.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6622constructorimpl(14)), Dp.m6622constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), false, null, null, ComposableSingletons$AboutMeDialogKt.INSTANCE.getLambda$725248458$app(), composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer4 = composer2;
            }
            composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
            composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash17);
            Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
            int i218 = (i215 >> 6) & 14;
            composer5 = composer4;
            ComposerKt.sourceInformationMarkerStart(composer5, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i219 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, 221009162, "C:AboutMeDialog.kt#qonjpd");
            if (AboutMeDialog$lambda$1($selectedTab$delegate) == 0) {
                composer5.startReplaceGroup(221022367);
                ComposerKt.sourceInformation(composer5, "223@10118L50");
                AboutMeSectionKt.AboutMeSection(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer5, 6, 0);
                composer5.endReplaceGroup();
            } else {
                composer5.startReplaceGroup(221137935);
                ComposerKt.sourceInformation(composer5, "227@10375L19,225@10230L194");
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer5, 1392612172, "CC(remember):AboutMeDialog.kt#9igjgp");
                objRememberedValue3 = composer5.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25$lambda$24$lambda$23($selectedTab$delegate);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                HelpImprovementSectionKt.HelpImprovementSection(modifierFillMaxWidth$default4, (Function0) objRememberedValue3, composer5, 54, 0);
                composer5.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer6 = composer3;
            ComposerKt.sourceInformationMarkerStart(composer6, -639507135, "CC(remember):AboutMeDialog.kt#9igjgp");
            zChangedInstance = composer6.changedInstance($coroutineScope) | composer6.changed($onDismiss);
            Object objRememberedValue7 = composer6.rememberedValue();
            if (zChangedInstance) {
                obj3 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27($coroutineScope, $onDismiss, $isVisible$delegate);
                    }
                };
                composer6.updateRememberedValue(obj3);
            } else {
                obj3 = new Function0() { // from class: com.example.ui.components.AboutMeDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AboutMeDialogKt.AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27($coroutineScope, $onDismiss, $isVisible$delegate);
                    }
                };
                composer6.updateRememberedValue(obj3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer6);
            IconButtonKt.IconButton((Function0) obj3, BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(PaddingKt.m670padding3ABfNKs(boxScope2.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6622constructorimpl(14)), Dp.m6622constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), false, null, null, ComposableSingletons$AboutMeDialogKt.INSTANCE.getLambda$725248458$app(), composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$26$lambda$22$lambda$21$lambda$14$lambda$13(MutableIntState $selectedTab$delegate) {
        $selectedTab$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    static final Unit AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$26$lambda$22$lambda$21$lambda$18$lambda$17(MutableIntState $selectedTab$delegate) {
        $selectedTab$delegate.setIntValue(1);
        return Unit.INSTANCE;
    }

    static final Unit AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25$lambda$24$lambda$23(MutableIntState $selectedTab$delegate) {
        $selectedTab$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    static final Unit AboutMeDialog$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27(CoroutineScope $coroutineScope, Function0 $onDismiss, MutableState $isVisible$delegate) {
        AboutMeDialog$animateDismiss($coroutineScope, $onDismiss, $isVisible$delegate);
        return Unit.INSTANCE;
    }
}
