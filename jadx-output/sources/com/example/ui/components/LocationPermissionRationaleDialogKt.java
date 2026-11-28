package com.example.ui.components;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material.icons.filled.MapKt;
import androidx.compose.material.icons.filled.NavigationKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LocationPermissionRationaleDialog.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a3\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a%\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"LocationPermissionRationaleDialog", "", "onProceed", "Lkotlin/Function0;", "onDismiss", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "RationaleFeatureItem", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "title", "", "description", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app", "isVisible", "", "dialogScale", "", "dialogAlpha"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LocationPermissionRationaleDialogKt {
    static final Unit LocationPermissionRationaleDialog$lambda$21(Function0 function0, Function0 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        LocationPermissionRationaleDialog(function0, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit RationaleFeatureItem$lambda$25(ImageVector imageVector, String str, String str2, int i, Composer composer, int i2) {
        RationaleFeatureItem(imageVector, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void LocationPermissionRationaleDialog(final Function0<Unit> onProceed, final Function0<Unit> onDismiss, Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        Modifier.Companion companion;
        int i3;
        Object objMutableStateOf$default;
        Object compositionScopedCoroutineScopeCanceller;
        Object obj;
        Object obj2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(onProceed, "onProceed");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(-527498656);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LocationPermissionRationaleDialog)P(2,1)70@2997L34,71@3057L24,73@3108L32,73@3087L53,85@3331L224,94@3580L254,104@3875L27,110@4085L6858,103@3840L7103:LocationPermissionRationaleDialog.kt#qonjpd");
        int i4 = i;
        if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onProceed) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 |= 384;
            modifier2 = modifier;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i4 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i5 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-527498656, i4, -1, "com.example.ui.components.LocationPermissionRationaleDialog (LocationPermissionRationaleDialog.kt:69)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -120062206, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                i3 = 0;
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                i3 = 0;
                objMutableStateOf$default = objRememberedValue;
            }
            final MutableState mutableState = (MutableState) objMutableStateOf$default;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            } else {
                compositionScopedCoroutineScopeCanceller = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) compositionScopedCoroutineScopeCanceller).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -120058656, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                obj = (Function2) new LocationPermissionRationaleDialogKt$LocationPermissionRationaleDialog$1$1(mutableState, null);
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj, composerStartRestartGroup, 6);
            int i6 = i3;
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(LocationPermissionRationaleDialog$lambda$1(mutableState) ? 1.0f : 0.88f, AnimationSpecKt.spring$default(0.8f, 380.0f, null, 4, null), 0.0f, "location_dialog_scale", null, composerStartRestartGroup, 3120, 20);
            final State<Float> stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(LocationPermissionRationaleDialog$lambda$1(mutableState) ? 1.0f : 0.0f, AnimationSpecKt.tween$default(190, i6, new CubicBezierEasing(0.25f, 0.1f, 0.25f, 1.0f), 2, null), 0.0f, "location_dialog_alpha", null, composerStartRestartGroup, 3120, 20);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -120034117, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
            int i7 = (composerStartRestartGroup.changedInstance(coroutineScope) ? 1 : 0) | ((i4 & 112) == 32 ? 1 : i6);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (i7 != 0 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$7$lambda$6(onDismiss, coroutineScope, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue4;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Modifier modifier4 = companion;
            AndroidDialog_androidKt.Dialog((Function0) obj2, new DialogProperties(true, false, false), ComposableLambdaKt.rememberComposableLambda(-1073168073, true, new Function2() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20(modifier4, stateAnimateFloatAsState, stateAnimateFloatAsState2, coroutineScope, onDismiss, onProceed, mutableState, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$21(onProceed, onDismiss, modifier3, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final boolean LocationPermissionRationaleDialog$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LocationPermissionRationaleDialog$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void LocationPermissionRationaleDialog$animateClose(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Function0<Unit> function0) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LocationPermissionRationaleDialogKt$LocationPermissionRationaleDialog$animateClose$1(function0, mutableState, null), 3, null);
    }

    private static final float LocationPermissionRationaleDialog$lambda$4(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float LocationPermissionRationaleDialog$lambda$5(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    static final Unit LocationPermissionRationaleDialog$lambda$7$lambda$6(Function0 $onDismiss, CoroutineScope $coroutineScope, MutableState $isVisible$delegate) {
        LocationPermissionRationaleDialog$animateClose($coroutineScope, $isVisible$delegate, $onDismiss);
        return Unit.INSTANCE;
    }

    static final Unit LocationPermissionRationaleDialog$lambda$20(Modifier $modifier, final State $dialogScale$delegate, final State $dialogAlpha$delegate, final CoroutineScope $coroutineScope, final Function0 $onDismiss, final Function0 $onProceed, final MutableState $isVisible$delegate, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C119@4456L141,125@4673L6264,111@4095L6842:LocationPermissionRationaleDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1073168073, $changed, -1, "com.example.ui.components.LocationPermissionRationaleDialog.<anonymous> (LocationPermissionRationaleDialog.kt:111)");
            }
            RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(26));
            long autoCardMatte = ColorKt.getAutoCardMatte();
            BorderStroke borderStrokeM252BorderStrokecXLIe8U = BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl((float) 1.2d), ColorKt.getAutoControlBorder());
            float fM6622constructorimpl = Dp.m6622constructorimpl(18);
            Modifier modifierM672paddingVpY3zN4$default = PaddingKt.m672paddingVpY3zN4$default(SizeKt.fillMaxWidth($modifier, 0.92f), 0.0f, Dp.m6622constructorimpl(20), 1, null);
            ComposerKt.sourceInformationMarkerStart($composer, -522355100, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
            boolean zChanged = $composer.changed($dialogScale$delegate) | $composer.changed($dialogAlpha$delegate);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$9$lambda$8($dialogScale$delegate, $dialogAlpha$delegate, (GraphicsLayerScope) obj2);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            SurfaceKt.m2543SurfaceT9BRK9s(TestTagKt.testTag(GraphicsLayerModifierKt.graphicsLayer(modifierM672paddingVpY3zN4$default, (Function1) obj), "location_permission_rationale_dialog"), roundedCornerShapeM953RoundedCornerShape0680j_4, autoCardMatte, 0L, 0.0f, fM6622constructorimpl, borderStrokeM252BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(1757122834, true, new Function2() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19($coroutineScope, $onDismiss, $onProceed, $isVisible$delegate, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 14352768, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit LocationPermissionRationaleDialog$lambda$20$lambda$9$lambda$8(State $dialogScale$delegate, State $dialogAlpha$delegate, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(LocationPermissionRationaleDialog$lambda$4($dialogScale$delegate));
        graphicsLayer.setScaleY(LocationPermissionRationaleDialog$lambda$4($dialogScale$delegate));
        graphicsLayer.setAlpha(LocationPermissionRationaleDialog$lambda$5($dialogAlpha$delegate));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0972 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x0a39  */
    /* JADX WARN: Code duplicated, block: B:73:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x07df  */
    /* JADX WARN: Code duplicated, block: B:80:0x0810  */
    /* JADX WARN: Code duplicated, block: B:83:0x0823  */
    /* JADX WARN: Code duplicated, block: B:84:0x0826  */
    /* JADX WARN: Code duplicated, block: B:88:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x0904  */
    /* JADX WARN: Code duplicated, block: B:92:0x0907  */
    /* JADX WARN: Code duplicated, block: B:96:0x0962  */
    static final Unit LocationPermissionRationaleDialog$lambda$20$lambda$19(final CoroutineScope $coroutineScope, final Function0 $onDismiss, final Function0 $onProceed, final MutableState $isVisible$delegate, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Function0<ComposeUiNode> function3;
        int i;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function4;
        Composer composerM3652constructorimpl;
        Composer composer;
        Composer composer2;
        Composer composer3;
        boolean zChangedInstance;
        Object objRememberedValue;
        Composer composer4;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        ComposerKt.sourceInformation($composer, "C126@4687L6240:LocationPermissionRationaleDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1757122834, $changed, -1, "com.example.ui.components.LocationPermissionRationaleDialog.<anonymous>.<anonymous> (LocationPermissionRationaleDialog.kt:126)");
            }
            Modifier modifierM670padding3ABfNKs = PaddingKt.m670padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(22));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM670padding3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((390 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor2;
                $composer.createNode(function0);
            } else {
                function0 = constructor2;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash);
            }
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 80082899, "C133@4941L631,149@5590L41,154@5781L10,152@5674L365,164@6177L10,162@6057L381,172@6456L41,175@6567L986,195@7571L41,198@7668L695,214@8381L41,217@8474L2439:LocationPermissionRationaleDialog.kt#qonjpd");
            Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(62)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoCardMatteElevated(), null, 2, null), Dp.m6622constructorimpl((float) 1.5d), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierM236borderxT4_qwU);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor3;
                $composer.createNode(function1);
            } else {
                function1 = constructor3;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash2);
            }
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i7 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1574750487, "C141@5294L260:LocationPermissionRationaleDialog.kt#qonjpd");
            IconKt.m2150Iconww6aTOc(LocationOnKt.getLocationOn(Icons.Filled.INSTANCE), "Location Access", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(32)), ColorKt.getEmberOrangeBright(), $composer, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), $composer, 6);
            TextKt.m2693Text4IGK_g("Location Permission Required", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(19), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer, 6, 0, 65022);
            TextKt.m2693Text4IGK_g("Google Maps Live Positioning & Navigation", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6489getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer, 6, 0, 65022);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), $composer, 6);
            Modifier modifierM670padding3ABfNKs2 = PaddingKt.m670padding3ABfNKs(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16))), Dp.m6622constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierM670padding3ABfNKs2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i8 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor4;
                $composer.createNode(function2);
            } else {
                function2 = constructor4;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl4 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash3);
            }
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = (i8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i10 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1627291039, "C185@7203L10,183@6924L611:LocationPermissionRationaleDialog.kt#qonjpd");
            TextKt.m2693Text4IGK_g("“শারদ ভ্রমণ uses your device GPS/Location access to show your real-time position on Google Maps. Location permission is required for accurate interactive navigation and nearby pandal routing.”", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6482boximpl(TextAlign.INSTANCE.m6494getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13.5d), FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(20), null, null, null, 0, 0, null, 16646136, null), $composer, 6, 0, 65022);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), $composer, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Vertical verticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i11 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor5;
                $composer.createNode(function3);
            } else {
                function3 = constructor5;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl5.getInserting()) {
                i = 54;
            } else {
                i = 54;
                if (!Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = (i11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i13 = ((i >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1014512869, "C202@7841L239,207@8101L244:LocationPermissionRationaleDialog.kt#qonjpd");
                RationaleFeatureItem(NavigationKt.getNavigation(Icons.Filled.INSTANCE), "Live Position", "Display your live blue dot position on Google Maps", $composer, 432);
                RationaleFeatureItem(MapKt.getMap(Icons.Filled.INSTANCE), "Puja Route & Directions", "Direct routing to nearest pandals and metro stations", $composer, 432);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(20)), $composer, 6);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_4, Alignment.INSTANCE.getTop(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i14 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor;
                    $composer.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl($composer);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl.getInserting()) {
                    composer = $composer;
                    composer2 = $composer;
                } else {
                    composer = $composer;
                    composer2 = $composer;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = (i14 >> 6) & 14;
                    composer3 = composer;
                    ComposerKt.sourceInformationMarkerStart(composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                    int i16 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1386929533, "C229@9136L104,222@8697L27,221@8647L850,241@9561L27,247@9900L159,240@9519L1376:LocationPermissionRationaleDialog.kt#qonjpd");
                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_dismiss_button");
                    RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14));
                    BorderStroke borderStrokeM252BorderStrokecXLIe8U = BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder());
                    ButtonColors buttonColorsM1819outlinedButtonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextSecondary(), 0L, 0L, composer3, ButtonDefaults.$stable << 12, 13);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1707308269, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
                    zChangedInstance = composer3.changedInstance($coroutineScope) | composer3.changed($onDismiss);
                    objRememberedValue = composer3.rememberedValue();
                    if (zChangedInstance) {
                        composer4 = composer3;
                    } else {
                        composer4 = composer3;
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Composer composer5 = composer4;
                        ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierTestTag, false, roundedCornerShapeM953RoundedCornerShape0680j_4, buttonColorsM1819outlinedButtonColorsro_MJ88, null, borderStrokeM252BorderStrokecXLIe8U, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1824276678$app(), composer5, 806879232, 420);
                        ComposerKt.sourceInformationMarkerStart(composer5, -1707280621, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
                        zChangedInstance2 = composer5.changedInstance($coroutineScope) | composer5.changed($onProceed);
                        objRememberedValue2 = composer5.rememberedValue();
                        if (!zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15($onProceed, $coroutineScope, $isVisible$delegate);
                                }
                            };
                            composer5.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ButtonKt.Button((Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.3f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_allow_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer5, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1851016712$app(), composer5, 805306368, 484);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    objRememberedValue = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$14$lambda$13($onDismiss, $coroutineScope, $isVisible$delegate);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Composer composer6 = composer4;
                    ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierTestTag, false, roundedCornerShapeM953RoundedCornerShape0680j_4, buttonColorsM1819outlinedButtonColorsro_MJ88, null, borderStrokeM252BorderStrokecXLIe8U, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1824276678$app(), composer6, 806879232, 420);
                    ComposerKt.sourceInformationMarkerStart(composer6, -1707280621, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
                    zChangedInstance2 = composer6.changedInstance($coroutineScope) | composer6.changed($onProceed);
                    objRememberedValue2 = composer6.rememberedValue();
                    if (!zChangedInstance2) {
                    }
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15($onProceed, $coroutineScope, $isVisible$delegate);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue2);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ButtonKt.Button((Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.3f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_allow_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer6, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1851016712$app(), composer6, 805306368, 484);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash5);
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = (i14 >> 6) & 14;
                composer3 = composer;
                ComposerKt.sourceInformationMarkerStart(composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i18 = ((54 >> 6) & 112) | 6;
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1386929533, "C229@9136L104,222@8697L27,221@8647L850,241@9561L27,247@9900L159,240@9519L1376:LocationPermissionRationaleDialog.kt#qonjpd");
                Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_dismiss_button");
                RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14));
                BorderStroke borderStrokeM252BorderStrokecXLIe8U2 = BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder());
                ButtonColors buttonColorsM1819outlinedButtonColorsro_MJ89 = ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextSecondary(), 0L, 0L, composer3, ButtonDefaults.$stable << 12, 13);
                ComposerKt.sourceInformationMarkerStart(composer3, -1707308269, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
                zChangedInstance = composer3.changedInstance($coroutineScope) | composer3.changed($onDismiss);
                objRememberedValue = composer3.rememberedValue();
                if (zChangedInstance) {
                    composer4 = composer3;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Composer composer7 = composer4;
                    ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierTestTag2, false, roundedCornerShapeM953RoundedCornerShape0680j_5, buttonColorsM1819outlinedButtonColorsro_MJ89, null, borderStrokeM252BorderStrokecXLIe8U2, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1824276678$app(), composer7, 806879232, 420);
                    ComposerKt.sourceInformationMarkerStart(composer7, -1707280621, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
                    zChangedInstance2 = composer7.changedInstance($coroutineScope) | composer7.changed($onProceed);
                    objRememberedValue2 = composer7.rememberedValue();
                    if (!zChangedInstance2) {
                    }
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15($onProceed, $coroutineScope, $isVisible$delegate);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue2);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ButtonKt.Button((Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.3f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_allow_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer7, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1851016712$app(), composer7, 805306368, 484);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4 = composer3;
                }
                objRememberedValue = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$14$lambda$13($onDismiss, $coroutineScope, $isVisible$delegate);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                Composer composer8 = composer4;
                ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierTestTag2, false, roundedCornerShapeM953RoundedCornerShape0680j_5, buttonColorsM1819outlinedButtonColorsro_MJ89, null, borderStrokeM252BorderStrokecXLIe8U2, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1824276678$app(), composer8, 806879232, 420);
                ComposerKt.sourceInformationMarkerStart(composer8, -1707280621, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
                zChangedInstance2 = composer8.changedInstance($coroutineScope) | composer8.changed($onProceed);
                objRememberedValue2 = composer8.rememberedValue();
                if (!zChangedInstance2) {
                }
                objRememberedValue2 = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15($onProceed, $coroutineScope, $isVisible$delegate);
                    }
                };
                composer8.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ButtonKt.Button((Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.3f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_allow_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer8, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1851016712$app(), composer8, 805306368, 484);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
            composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash4);
            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = (i11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            int i110 = ((i >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1014512869, "C202@7841L239,207@8101L244:LocationPermissionRationaleDialog.kt#qonjpd");
            RationaleFeatureItem(NavigationKt.getNavigation(Icons.Filled.INSTANCE), "Live Position", "Display your live blue dot position on Google Maps", $composer, 432);
            RationaleFeatureItem(MapKt.getMap(Icons.Filled.INSTANCE), "Puja Route & Directions", "Direct routing to nearest pandals and metro stations", $composer, 432);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(20)), $composer, 6);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_5, Alignment.INSTANCE.getTop(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap6 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i111 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function4 = constructor;
                $composer.createNode(function4);
            } else {
                function4 = constructor;
                $composer.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl.getInserting()) {
                composer = $composer;
                composer2 = $composer;
                if (!Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i112 = (i111 >> 6) & 14;
                composer3 = composer;
                ComposerKt.sourceInformationMarkerStart(composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i113 = ((54 >> 6) & 112) | 6;
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1386929533, "C229@9136L104,222@8697L27,221@8647L850,241@9561L27,247@9900L159,240@9519L1376:LocationPermissionRationaleDialog.kt#qonjpd");
                Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_dismiss_button");
                RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14));
                BorderStroke borderStrokeM252BorderStrokecXLIe8U3 = BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder());
                ButtonColors buttonColorsM1819outlinedButtonColorsro_MJ810 = ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextSecondary(), 0L, 0L, composer3, ButtonDefaults.$stable << 12, 13);
                ComposerKt.sourceInformationMarkerStart(composer3, -1707308269, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
                zChangedInstance = composer3.changedInstance($coroutineScope) | composer3.changed($onDismiss);
                objRememberedValue = composer3.rememberedValue();
                if (zChangedInstance) {
                    composer4 = composer3;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Composer composer9 = composer4;
                    ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierTestTag3, false, roundedCornerShapeM953RoundedCornerShape0680j_6, buttonColorsM1819outlinedButtonColorsro_MJ810, null, borderStrokeM252BorderStrokecXLIe8U3, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1824276678$app(), composer9, 806879232, 420);
                    ComposerKt.sourceInformationMarkerStart(composer9, -1707280621, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
                    zChangedInstance2 = composer9.changedInstance($coroutineScope) | composer9.changed($onProceed);
                    objRememberedValue2 = composer9.rememberedValue();
                    if (!zChangedInstance2) {
                    }
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15($onProceed, $coroutineScope, $isVisible$delegate);
                        }
                    };
                    composer9.updateRememberedValue(objRememberedValue2);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ButtonKt.Button((Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.3f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_allow_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer9, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1851016712$app(), composer9, 805306368, 484);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4 = composer3;
                }
                objRememberedValue = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$14$lambda$13($onDismiss, $coroutineScope, $isVisible$delegate);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                Composer composer10 = composer4;
                ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierTestTag3, false, roundedCornerShapeM953RoundedCornerShape0680j_6, buttonColorsM1819outlinedButtonColorsro_MJ810, null, borderStrokeM252BorderStrokecXLIe8U3, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1824276678$app(), composer10, 806879232, 420);
                ComposerKt.sourceInformationMarkerStart(composer10, -1707280621, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
                zChangedInstance2 = composer10.changedInstance($coroutineScope) | composer10.changed($onProceed);
                objRememberedValue2 = composer10.rememberedValue();
                if (!zChangedInstance2) {
                }
                objRememberedValue2 = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15($onProceed, $coroutineScope, $isVisible$delegate);
                    }
                };
                composer10.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ButtonKt.Button((Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.3f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_allow_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer10, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1851016712$app(), composer10, 805306368, 484);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer;
                composer2 = $composer;
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash6);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            int i114 = (i111 >> 6) & 14;
            composer3 = composer;
            ComposerKt.sourceInformationMarkerStart(composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i115 = ((54 >> 6) & 112) | 6;
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -1386929533, "C229@9136L104,222@8697L27,221@8647L850,241@9561L27,247@9900L159,240@9519L1376:LocationPermissionRationaleDialog.kt#qonjpd");
            Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope4, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_dismiss_button");
            RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_7 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14));
            BorderStroke borderStrokeM252BorderStrokecXLIe8U4 = BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder());
            ButtonColors buttonColorsM1819outlinedButtonColorsro_MJ811 = ButtonDefaults.INSTANCE.m1819outlinedButtonColorsro_MJ88(0L, ColorKt.getTextSecondary(), 0L, 0L, composer3, ButtonDefaults.$stable << 12, 13);
            ComposerKt.sourceInformationMarkerStart(composer3, -1707308269, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
            zChangedInstance = composer3.changedInstance($coroutineScope) | composer3.changed($onDismiss);
            objRememberedValue = composer3.rememberedValue();
            if (zChangedInstance) {
                composer4 = composer3;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                Composer composer11 = composer4;
                ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierTestTag4, false, roundedCornerShapeM953RoundedCornerShape0680j_7, buttonColorsM1819outlinedButtonColorsro_MJ811, null, borderStrokeM252BorderStrokecXLIe8U4, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1824276678$app(), composer11, 806879232, 420);
                ComposerKt.sourceInformationMarkerStart(composer11, -1707280621, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
                zChangedInstance2 = composer11.changedInstance($coroutineScope) | composer11.changed($onProceed);
                objRememberedValue2 = composer11.rememberedValue();
                if (!zChangedInstance2) {
                }
                objRememberedValue2 = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15($onProceed, $coroutineScope, $isVisible$delegate);
                    }
                };
                composer11.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer11);
                ButtonKt.Button((Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope4, Modifier.INSTANCE, 1.3f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_allow_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer11, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1851016712$app(), composer11, 805306368, 484);
                ComposerKt.sourceInformationMarkerEnd(composer11);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer4 = composer3;
            }
            objRememberedValue = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$14$lambda$13($onDismiss, $coroutineScope, $isVisible$delegate);
                }
            };
            composer3.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            Composer composer12 = composer4;
            ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierTestTag4, false, roundedCornerShapeM953RoundedCornerShape0680j_7, buttonColorsM1819outlinedButtonColorsro_MJ811, null, borderStrokeM252BorderStrokecXLIe8U4, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1824276678$app(), composer12, 806879232, 420);
            ComposerKt.sourceInformationMarkerStart(composer12, -1707280621, "CC(remember):LocationPermissionRationaleDialog.kt#9igjgp");
            zChangedInstance2 = composer12.changedInstance($coroutineScope) | composer12.changed($onProceed);
            objRememberedValue2 = composer12.rememberedValue();
            if (!zChangedInstance2) {
            }
            objRememberedValue2 = new Function0() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LocationPermissionRationaleDialogKt.LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15($onProceed, $coroutineScope, $isVisible$delegate);
                }
            };
            composer12.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer12);
            ButtonKt.Button((Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope4, Modifier.INSTANCE, 1.3f, false, 2, null), Dp.m6622constructorimpl(48)), "location_permission_allow_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(14)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer12, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$LocationPermissionRationaleDialogKt.INSTANCE.getLambda$1851016712$app(), composer12, 805306368, 484);
            ComposerKt.sourceInformationMarkerEnd(composer12);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer2);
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

    static final Unit LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$14$lambda$13(Function0 $onDismiss, CoroutineScope $coroutineScope, MutableState $isVisible$delegate) {
        LocationPermissionRationaleDialog$animateClose($coroutineScope, $isVisible$delegate, $onDismiss);
        return Unit.INSTANCE;
    }

    static final Unit LocationPermissionRationaleDialog$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(Function0 $onProceed, CoroutineScope $coroutineScope, MutableState $isVisible$delegate) {
        LocationPermissionRationaleDialog$animateClose($coroutineScope, $isVisible$delegate, $onProceed);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x023b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0247  */
    /* JADX WARN: Code duplicated, block: B:53:0x024b  */
    /* JADX WARN: Code duplicated, block: B:56:0x027a  */
    /* JADX WARN: Code duplicated, block: B:59:0x028d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0290  */
    /* JADX WARN: Code duplicated, block: B:64:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x0405  */
    /* JADX WARN: Code duplicated, block: B:75:0x0408  */
    /* JADX WARN: Code duplicated, block: B:79:0x05a4  */
    private static final void RationaleFeatureItem(final ImageVector icon, final String title, String description, Composer $composer, final int $changed) {
        MeasurePolicy measurePolicy;
        Function0<ComposeUiNode> function0;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3652constructorimpl;
        String str;
        Modifier modifier;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3652constructorimpl2;
        Composer composer;
        Modifier modifier2;
        Composer $composer2;
        final String str2;
        Composer $composer3 = $composer.startRestartGroup(-1987293340);
        ComposerKt.sourceInformation($composer3, "C(RationaleFeatureItem)P(1,2)281@11103L1316:LocationPermissionRationaleDialog.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(description) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            str2 = description;
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1987293340, $dirty2, -1, "com.example.ui.components.RationaleFeatureItem (LocationPermissionRationaleDialog.kt:280)");
            }
            Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(10), Dp.m6622constructorimpl(7));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer3, modifierM671paddingVpY3zN4);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor3);
            } else {
                $composer3.useNode();
            }
            Composer composerM3652constructorimpl3 = Updater.m3652constructorimpl($composer3);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl3.getInserting()) {
                measurePolicy = measurePolicyRowMeasurePolicy;
                function0 = constructor3;
            } else {
                measurePolicy = measurePolicyRowMeasurePolicy;
                function0 = constructor3;
                if (!Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i2 = (i >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i3 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1172102669, "C289@11381L423,304@11814L40,306@11864L549:LocationPermissionRationaleDialog.kt#qonjpd");
                Modifier modifierM225backgroundbw27NRU$default = BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoCardMatteElevated(), null, 2, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap currentCompositionLocalMap2 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer3, modifierM225backgroundbw27NRU$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i4 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor);
                } else {
                    $composer3.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl($composer3);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl.getInserting()) {
                    str = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                } else {
                    str = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    if (!Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = (i4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i6 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -699254919, "C296@11606L188:LocationPermissionRationaleDialog.kt#qonjpd");
                    IconKt.m2150Iconww6aTOc(icon, (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), ColorKt.getEmberOrangeBright(), $composer3, ($dirty2 & 14) | 3504, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), $composer3, 6);
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                    modifier = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer3, modifier);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i7 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor2);
                    } else {
                        $composer3.useNode();
                    }
                    composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer3);
                    Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3652constructorimpl2.getInserting()) {
                        composer = $composer3;
                        modifier2 = modifier;
                        if (!Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        }
                        Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i8 = (i7 >> 6) & 14;
                        Composer composer2 = composer;
                        ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i9 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer2, -170928897, "C309@11959L10,307@11885L268,317@12246L10,315@12166L237:LocationPermissionRationaleDialog.kt#qonjpd");
                        Composer composer3 = composer;
                        $composer2 = $composer3;
                        TextKt.m2693Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, ($dirty2 >> 3) & 14, 0, 65534);
                        TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall();
                        long textSecondary = ColorKt.getTextSecondary();
                        str2 = description;
                        TextKt.m2693Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall, Color.m4157copywmQWz5c(textSecondary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer2, ($dirty2 >> 6) & 14, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer = $composer3;
                        modifier2 = modifier;
                    }
                    composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash3);
                    Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i10 = (i7 >> 6) & 14;
                    Composer composer4 = composer;
                    ComposerKt.sourceInformationMarkerStart(composer4, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i11 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -170928897, "C309@11959L10,307@11885L268,317@12246L10,315@12166L237:LocationPermissionRationaleDialog.kt#qonjpd");
                    Composer composer5 = composer;
                    $composer2 = $composer3;
                    TextKt.m2693Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getLabelMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer4, ($dirty2 >> 3) & 14, 0, 65534);
                    TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall();
                    long textSecondary2 = ColorKt.getTextSecondary();
                    str2 = description;
                    TextKt.m2693Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall2, Color.m4157copywmQWz5c(textSecondary2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary2) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary2) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer4, ($dirty2 >> 6) & 14, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = (i4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i13 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -699254919, "C296@11606L188:LocationPermissionRationaleDialog.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(icon, (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), ColorKt.getEmberOrangeBright(), $composer3, ($dirty2 & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), $composer3, 6);
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                modifier = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap currentCompositionLocalMap4 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer3, modifier);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i14 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor2);
                } else {
                    $composer3.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer3);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting()) {
                    composer = $composer3;
                    modifier2 = modifier;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = (i14 >> 6) & 14;
                    Composer composer6 = composer;
                    ComposerKt.sourceInformationMarkerStart(composer6, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i16 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer6, -170928897, "C309@11959L10,307@11885L268,317@12246L10,315@12166L237:LocationPermissionRationaleDialog.kt#qonjpd");
                    Composer composer7 = composer;
                    $composer2 = $composer3;
                    TextKt.m2693Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getLabelMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer6, ($dirty2 >> 3) & 14, 0, 65534);
                    TextStyle bodySmall3 = MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getBodySmall();
                    long textSecondary3 = ColorKt.getTextSecondary();
                    str2 = description;
                    TextKt.m2693Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall3, Color.m4157copywmQWz5c(textSecondary3, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary3) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary3) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary3) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary3) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer6, ($dirty2 >> 6) & 14, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    composer7.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer = $composer3;
                    modifier2 = modifier;
                }
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash4);
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = (i14 >> 6) & 14;
                Composer composer8 = composer;
                ComposerKt.sourceInformationMarkerStart(composer8, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i18 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer8, -170928897, "C309@11959L10,307@11885L268,317@12246L10,315@12166L237:LocationPermissionRationaleDialog.kt#qonjpd");
                Composer composer9 = composer;
                $composer2 = $composer3;
                TextKt.m2693Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getLabelMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer8, ($dirty2 >> 3) & 14, 0, 65534);
                TextStyle bodySmall4 = MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getBodySmall();
                long textSecondary4 = ColorKt.getTextSecondary();
                str2 = description;
                TextKt.m2693Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall4, Color.m4157copywmQWz5c(textSecondary4, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary4) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary4) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary4) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary4) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer8, ($dirty2 >> 6) & 14, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                composer9.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i20 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1172102669, "C289@11381L423,304@11814L40,306@11864L549:LocationPermissionRationaleDialog.kt#qonjpd");
            Modifier modifierM225backgroundbw27NRU$default2 = BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(26)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoCardMatteElevated(), null, 2, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap currentCompositionLocalMap5 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer3, modifierM225backgroundbw27NRU$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i21 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl($composer3);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl.getInserting()) {
                str = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                if (!Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i110 = (i21 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                int i111 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -699254919, "C296@11606L188:LocationPermissionRationaleDialog.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(icon, (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), ColorKt.getEmberOrangeBright(), $composer3, ($dirty2 & 14) | 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), $composer3, 6);
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                modifier = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap currentCompositionLocalMap6 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer3, modifier);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i112 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor2);
                } else {
                    $composer3.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer3);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting()) {
                    composer = $composer3;
                    modifier2 = modifier;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i113 = (i112 >> 6) & 14;
                    Composer composer10 = composer;
                    ComposerKt.sourceInformationMarkerStart(composer10, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                    int i114 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer10, -170928897, "C309@11959L10,307@11885L268,317@12246L10,315@12166L237:LocationPermissionRationaleDialog.kt#qonjpd");
                    Composer composer11 = composer;
                    $composer2 = $composer3;
                    TextKt.m2693Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer10, MaterialTheme.$stable).getLabelMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer10, ($dirty2 >> 3) & 14, 0, 65534);
                    TextStyle bodySmall5 = MaterialTheme.INSTANCE.getTypography(composer10, MaterialTheme.$stable).getBodySmall();
                    long textSecondary5 = ColorKt.getTextSecondary();
                    str2 = description;
                    TextKt.m2693Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall5, Color.m4157copywmQWz5c(textSecondary5, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary5) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary5) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary5) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary5) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer10, ($dirty2 >> 6) & 14, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    composer11.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    ComposerKt.sourceInformationMarkerEnd(composer11);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer = $composer3;
                    modifier2 = modifier;
                }
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash6);
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                int i115 = (i112 >> 6) & 14;
                Composer composer12 = composer;
                ComposerKt.sourceInformationMarkerStart(composer12, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i116 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer12, -170928897, "C309@11959L10,307@11885L268,317@12246L10,315@12166L237:LocationPermissionRationaleDialog.kt#qonjpd");
                Composer composer13 = composer;
                $composer2 = $composer3;
                TextKt.m2693Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer12, MaterialTheme.$stable).getLabelMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer12, ($dirty2 >> 3) & 14, 0, 65534);
                TextStyle bodySmall6 = MaterialTheme.INSTANCE.getTypography(composer12, MaterialTheme.$stable).getBodySmall();
                long textSecondary6 = ColorKt.getTextSecondary();
                str2 = description;
                TextKt.m2693Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall6, Color.m4157copywmQWz5c(textSecondary6, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary6) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary6) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary6) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary6) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer12, ($dirty2 >> 6) & 14, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer12);
                ComposerKt.sourceInformationMarkerEnd(composer12);
                composer13.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer13);
                ComposerKt.sourceInformationMarkerEnd(composer13);
                ComposerKt.sourceInformationMarkerEnd(composer13);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                str = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash5);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i117 = (i21 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i118 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -699254919, "C296@11606L188:LocationPermissionRationaleDialog.kt#qonjpd");
            IconKt.m2150Iconww6aTOc(icon, (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), ColorKt.getEmberOrangeBright(), $composer3, ($dirty2 & 14) | 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), $composer3, 6);
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            modifier = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap currentCompositionLocalMap7 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer3, modifier);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i119 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str);
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor2);
            } else {
                $composer3.useNode();
            }
            composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer3);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
                composer = $composer3;
                modifier2 = modifier;
                if (!Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                int i1110 = (i119 >> 6) & 14;
                Composer composer14 = composer;
                ComposerKt.sourceInformationMarkerStart(composer14, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                int i1111 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer14, -170928897, "C309@11959L10,307@11885L268,317@12246L10,315@12166L237:LocationPermissionRationaleDialog.kt#qonjpd");
                Composer composer15 = composer;
                $composer2 = $composer3;
                TextKt.m2693Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer14, MaterialTheme.$stable).getLabelMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer14, ($dirty2 >> 3) & 14, 0, 65534);
                TextStyle bodySmall7 = MaterialTheme.INSTANCE.getTypography(composer14, MaterialTheme.$stable).getBodySmall();
                long textSecondary7 = ColorKt.getTextSecondary();
                str2 = description;
                TextKt.m2693Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall7, Color.m4157copywmQWz5c(textSecondary7, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary7) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary7) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary7) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary7) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer14, ($dirty2 >> 6) & 14, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer14);
                ComposerKt.sourceInformationMarkerEnd(composer14);
                composer15.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer15);
                ComposerKt.sourceInformationMarkerEnd(composer15);
                ComposerKt.sourceInformationMarkerEnd(composer15);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer3;
                modifier2 = modifier;
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash7);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            int i1112 = (i119 >> 6) & 14;
            Composer composer16 = composer;
            ComposerKt.sourceInformationMarkerStart(composer16, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
            int i1113 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer16, -170928897, "C309@11959L10,307@11885L268,317@12246L10,315@12166L237:LocationPermissionRationaleDialog.kt#qonjpd");
            Composer composer17 = composer;
            $composer2 = $composer3;
            TextKt.m2693Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer16, MaterialTheme.$stable).getLabelMedium(), ColorKt.getTextPrimary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer16, ($dirty2 >> 3) & 14, 0, 65534);
            TextStyle bodySmall8 = MaterialTheme.INSTANCE.getTypography(composer16, MaterialTheme.$stable).getBodySmall();
            long textSecondary8 = ColorKt.getTextSecondary();
            str2 = description;
            TextKt.m2693Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(bodySmall8, Color.m4157copywmQWz5c(textSecondary8, (14 & 1) != 0 ? Color.m4161getAlphaimpl(textSecondary8) : 0.8f, (14 & 2) != 0 ? Color.m4165getRedimpl(textSecondary8) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(textSecondary8) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(textSecondary8) : 0.0f), TextUnitKt.getSp(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer16, ($dirty2 >> 6) & 14, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer16);
            ComposerKt.sourceInformationMarkerEnd(composer16);
            composer17.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer17);
            ComposerKt.sourceInformationMarkerEnd(composer17);
            ComposerKt.sourceInformationMarkerEnd(composer17);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.LocationPermissionRationaleDialogKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocationPermissionRationaleDialogKt.RationaleFeatureItem$lambda$25(icon, title, str2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
