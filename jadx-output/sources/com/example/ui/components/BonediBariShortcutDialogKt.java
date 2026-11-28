package com.example.ui.components;

import android.view.View;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.LocationCityKt;
import androidx.compose.material.icons.filled.PaletteKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.RippleKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BonediBariShortcutDialog.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\u001aE\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0007\u001aK\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0012\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0017X\u008a\u0084\u0002"}, d2 = {"BonediBariShortcutDialog", "", "onDismiss", "Lkotlin/Function0;", "onOpenKalyani", "onOpenThemePuja", "onOpenDeveloperCredit", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ShortcutItemRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "title", "", "subtitle", "tag", "isDark", "", "onClick", "testTag", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app", "isVisible", "dialogScale", "", "dialogAlpha"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BonediBariShortcutDialogKt {
    static final Unit BonediBariShortcutDialog$lambda$28(Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        BonediBariShortcutDialog(function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ShortcutItemRow$lambda$39(ImageVector imageVector, String str, String str2, String str3, boolean z, Function0 function0, String str4, int i, Composer composer, int i2) {
        ShortcutItemRow(imageVector, str, str2, str3, z, function0, str4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void BonediBariShortcutDialog(final Function0<Unit> onDismiss, final Function0<Unit> onOpenKalyani, final Function0<Unit> onOpenThemePuja, final Function0<Unit> onOpenDeveloperCredit, Composer $composer, final int $changed) {
        Object objMutableStateOf$default;
        BonediBariShortcutDialogKt$BonediBariShortcutDialog$1$1 bonediBariShortcutDialogKt$BonediBariShortcutDialog$1$1;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onOpenKalyani, "onOpenKalyani");
        Intrinsics.checkNotNullParameter(onOpenThemePuja, "onOpenThemePuja");
        Intrinsics.checkNotNullParameter(onOpenDeveloperCredit, "onOpenDeveloperCredit");
        Composer $composer2 = $composer.startRestartGroup(-1213072869);
        ComposerKt.sourceInformation($composer2, "C(BonediBariShortcutDialog)P(!1,2,3)80@3396L7,81@3425L34,83@3486L32,83@3465L53,87@3543L222,96@3790L248,108@4167L6292,105@4044L6415:BonediBariShortcutDialog.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onOpenKalyani) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onOpenThemePuja) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(onOpenDeveloperCredit) ? 2048 : 1024;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1213072869, $dirty, -1, "com.example.ui.components.BonediBariShortcutDialog (BonediBariShortcutDialog.kt:78)");
            }
            final boolean isDark = ColorKt.isAppDarkTheme();
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final View view = (View) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer2, -1826881507, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue;
            }
            MutableState isVisible$delegate = (MutableState) objMutableStateOf$default;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1826879557, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                bonediBariShortcutDialogKt$BonediBariShortcutDialog$1$1 = new BonediBariShortcutDialogKt$BonediBariShortcutDialog$1$1(isVisible$delegate, null);
                $composer2.updateRememberedValue(bonediBariShortcutDialogKt$BonediBariShortcutDialog$1$1);
            } else {
                bonediBariShortcutDialogKt$BonediBariShortcutDialog$1$1 = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) bonediBariShortcutDialogKt$BonediBariShortcutDialog$1$1, $composer2, 6);
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(BonediBariShortcutDialog$lambda$1(isVisible$delegate) ? 1.0f : 0.9f, AnimationSpecKt.spring$default(0.8f, 400.0f, null, 4, null), 0.0f, "bonedi_dialog_scale", null, $composer2, 3120, 20);
            final State<Float> stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(BonediBariShortcutDialog$lambda$1(isVisible$delegate) ? 1.0f : 0.0f, AnimationSpecKt.tween$default(ComposerKt.invocationKey, 0, new CubicBezierEasing(0.2f, 0.0f, 0.0f, 1.0f), 2, null), 0.0f, "bonedi_dialog_alpha", null, $composer2, 3120, 20);
            AndroidDialog_androidKt.Dialog(onDismiss, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-250794204, true, new Function2() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27(onDismiss, stateAnimateFloatAsState, stateAnimateFloatAsState2, isDark, view, onOpenKalyani, onOpenThemePuja, onOpenDeveloperCredit, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer2, 54), $composer2, ($dirty & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$28(onDismiss, onOpenKalyani, onOpenThemePuja, onOpenDeveloperCredit, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean BonediBariShortcutDialog$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BonediBariShortcutDialog$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final float BonediBariShortcutDialog$lambda$4(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float BonediBariShortcutDialog$lambda$5(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    static final Unit BonediBariShortcutDialog$lambda$27(final Function0 $onDismiss, final State $dialogScale$delegate, final State $dialogAlpha$delegate, final boolean $isDark, final View $view, final Function0 $onOpenKalyani, final Function0 $onOpenThemePuja, final Function0 $onOpenDeveloperCredit, Composer $composer, int $changed) {
        Object objMutableInteractionSource;
        Object obj;
        Object objMutableInteractionSource2;
        Object obj2;
        ComposerKt.sourceInformation($composer, "C114@4377L39,109@4177L6276:BonediBariShortcutDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-250794204, $changed, -1, "com.example.ui.components.BonediBariShortcutDialog.<anonymous> (BonediBariShortcutDialog.kt:109)");
            }
            Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(24), Dp.m6622constructorimpl(24));
            ComposerKt.sourceInformationMarkerStart($composer, -495054709, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableInteractionSource = InteractionSourceKt.MutableInteractionSource();
                $composer.updateRememberedValue(objMutableInteractionSource);
            } else {
                objMutableInteractionSource = objRememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifierM255clickableO2vRcR0 = ClickableKt.m255clickableO2vRcR0(modifierM671paddingVpY3zN4, (MutableInteractionSource) objMutableInteractionSource, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, $onDismiss);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM255clickableO2vRcR0);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            int i3 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1608989478, "C124@4747L157,136@5243L39,138@5361L2,143@5583L4860,120@4588L5855:BonediBariShortcutDialog.kt#qonjpd");
            Modifier modifierM722widthInVpY3zN4$default = SizeKt.m722widthInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6622constructorimpl(400), 1, null);
            ComposerKt.sourceInformationMarkerStart($composer, -1333571045, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            boolean zChanged = $composer.changed($dialogScale$delegate) | $composer.changed($dialogAlpha$delegate);
            Object objRememberedValue2 = $composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$8$lambda$7($dialogScale$delegate, $dialogAlpha$delegate, (GraphicsLayerScope) obj3);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifierM722widthInVpY3zN4$default, (Function1) obj), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(24))), Dp.m6622constructorimpl(1), $isDark ? ColorKt.getAutoControlBorder() : androidx.compose.ui.graphics.ColorKt.Color(4293060848L), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(24)));
            ComposerKt.sourceInformationMarkerStart($composer, -1333555291, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            Object objRememberedValue3 = $composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objMutableInteractionSource2 = InteractionSourceKt.MutableInteractionSource();
                $composer.updateRememberedValue(objMutableInteractionSource2);
            } else {
                objMutableInteractionSource2 = objRememberedValue3;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMutableInteractionSource2;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, -1333551552, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            Object objRememberedValue4 = $composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue4;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            SurfaceKt.m2543SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m255clickableO2vRcR0(modifierM236borderxT4_qwU, mutableInteractionSource, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) obj2), "bonedi_bari_shortcut_dialog"), null, $isDark ? ColorKt.getAutoCardMatteElevated() : androidx.compose.ui.graphics.ColorKt.Color(4294967295L), 0L, 0.0f, Dp.m6622constructorimpl(16), null, ComposableLambdaKt.rememberComposableLambda(-1666450653, true, new Function2() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25($isDark, $view, $onDismiss, $onOpenKalyani, $onOpenThemePuja, $onOpenDeveloperCredit, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 12779520, 90);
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

    static final Unit BonediBariShortcutDialog$lambda$27$lambda$26$lambda$8$lambda$7(State $dialogScale$delegate, State $dialogAlpha$delegate, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(BonediBariShortcutDialog$lambda$4($dialogScale$delegate));
        graphicsLayer.setScaleY(BonediBariShortcutDialog$lambda$4($dialogScale$delegate));
        graphicsLayer.setAlpha(BonediBariShortcutDialog$lambda$5($dialogAlpha$delegate));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0718  */
    /* JADX WARN: Code duplicated, block: B:101:0x071e  */
    /* JADX WARN: Code duplicated, block: B:104:0x074f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0762  */
    /* JADX WARN: Code duplicated, block: B:108:0x0765  */
    /* JADX WARN: Code duplicated, block: B:112:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:115:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:116:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:120:0x0837  */
    /* JADX WARN: Code duplicated, block: B:124:0x0843  */
    /* JADX WARN: Code duplicated, block: B:127:0x088f  */
    /* JADX WARN: Code duplicated, block: B:131:0x089c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:28:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:31:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:32:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:43:0x0301  */
    /* JADX WARN: Code duplicated, block: B:46:0x030d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0313  */
    /* JADX WARN: Code duplicated, block: B:58:0x03be  */
    /* JADX WARN: Code duplicated, block: B:59:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x0499  */
    /* JADX WARN: Code duplicated, block: B:63:0x049e  */
    /* JADX WARN: Code duplicated, block: B:74:0x055c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0568  */
    /* JADX WARN: Code duplicated, block: B:78:0x056e  */
    /* JADX WARN: Code duplicated, block: B:89:0x060f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0614  */
    /* JADX WARN: Code duplicated, block: B:93:0x067a  */
    /* JADX WARN: Code duplicated, block: B:94:0x067f  */
    /* JADX WARN: Code duplicated, block: B:97:0x070c  */
    static final Unit BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25(boolean $isDark, final View $view, final Function0 $onDismiss, final Function0 $onOpenKalyani, final Function0 $onOpenThemePuja, final Function0 $onOpenDeveloperCredit, Composer $composer, int $changed) {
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
        long jColor;
        long jColor2;
        boolean zChangedInstance;
        Object obj;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function3;
        Composer composerM3652constructorimpl3;
        long jColor3;
        long jColor4;
        int currentCompositeKeyHash4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function4;
        Composer composerM3652constructorimpl4;
        Composer composer3;
        Composer composer4;
        boolean zChanged;
        Object objRememberedValue;
        Composer composer5;
        Composer composer6;
        boolean zChanged2;
        Object objRememberedValue2;
        boolean zChanged3;
        Object obj2;
        ComposerKt.sourceInformation($composer, "C144@5601L4828:BonediBariShortcutDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1666450653, $changed, -1, "com.example.ui.components.BonediBariShortcutDialog.<anonymous>.<anonymous>.<anonymous> (BonediBariShortcutDialog.kt:144)");
            }
            Modifier modifierM670padding3ABfNKs = PaddingKt.m670padding3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(20));
            Arrangement.Vertical verticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(16));
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_4, Alignment.INSTANCE.getStart(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM670padding3ABfNKs);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor5;
                $composer.createNode(function0);
            } else {
                function0 = constructor5;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl5 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl5.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i2 = (i >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i3 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 772709776, "C149@5809L2257,195@8088L169,201@8374L2037:BonediBariShortcutDialog.kt#qonjpd");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i4 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i6 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 861958541, "C154@6067L908,178@7290L290,173@7001L1043:BonediBariShortcutDialog.kt#qonjpd");
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifier);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i7 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash3);
                }
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i9 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1774756157, "C157@6223L10,155@6104L482,166@6744L10,164@6615L334:BonediBariShortcutDialog.kt#qonjpd");
                TextStyle titleMedium = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium();
                FontWeight bold = FontWeight.INSTANCE.getBold();
                if ($isDark) {
                    jColor = ColorKt.getTextPrimary();
                } else {
                    jColor = androidx.compose.ui.graphics.ColorKt.Color(4280164390L);
                }
                TextKt.m2693Text4IGK_g("BONEDI BARI PUJO", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(titleMedium, jColor, TextUnitKt.getSp(17), bold, null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
                TextKt.m2693Text4IGK_g("Quick Navigation Shortcuts", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierClip = ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(32)), RoundedCornerShapeKt.getCircleShape());
                if ($isDark) {
                    jColor2 = ColorKt.getAutoControlMatte();
                } else {
                    jColor2 = androidx.compose.ui.graphics.ColorKt.Color(4294047225L);
                }
                Modifier modifierM225backgroundbw27NRU$default = BackgroundKt.m225backgroundbw27NRU$default(modifierClip, jColor2, null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, -110704769, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                zChangedInstance = composer2.changedInstance($view) | composer2.changed($onDismiss);
                Object objRememberedValue3 = composer2.rememberedValue();
                if (!zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    obj = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$16$lambda$14$lambda$13($view, $onDismiss);
                        }
                    };
                    composer2.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue3;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierM258clickableXHw0xAI$default = ClickableKt.m258clickableXHw0xAI$default(modifierM225backgroundbw27NRU$default, false, null, null, (Function0) obj, 7, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM258clickableXHw0xAI$default);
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
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash4);
                }
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = (i10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i12 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 2032001316, "C186@7702L316:BonediBariShortcutDialog.kt#qonjpd");
                ImageVector close = CloseKt.getClose(Icons.Filled.INSTANCE);
                if ($isDark) {
                    jColor3 = ColorKt.getTextSecondary();
                } else {
                    jColor3 = androidx.compose.ui.graphics.ColorKt.Color(4282865001L);
                }
                IconKt.m2150Iconww6aTOc(close, "Close", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), jColor3, composer2, 432, 0);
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
                float fM6622constructorimpl = Dp.m6622constructorimpl((float) 0.8d);
                if ($isDark) {
                    jColor4 = ColorKt.getAutoControlBorder();
                } else {
                    jColor4 = androidx.compose.ui.graphics.ColorKt.Color(4293060848L);
                }
                DividerKt.m2072HorizontalDivider9IZ8Weo(null, fM6622constructorimpl, jColor4, composer2, 48, 1);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Vertical verticalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i13 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl4.getInserting()) {
                    composer3 = composer2;
                } else {
                    composer3 = composer2;
                    if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    }
                    Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i14 = (i13 >> 6) & 14;
                    composer4 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer4, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i15 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, 435142649, "C212@8932L123,206@8602L537,226@9551L125,220@9214L552,240@10165L131,234@9839L550:BonediBariShortcutDialog.kt#qonjpd");
                    ImageVector locationCity = LocationCityKt.getLocationCity(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer4, -1648522230, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                    zChanged = composer4.changed($onDismiss) | composer4.changed($onOpenKalyani);
                    objRememberedValue = composer4.rememberedValue();
                    if (zChanged) {
                        composer5 = composer4;
                    } else {
                        composer5 = composer4;
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ShortcutItemRow(locationCity, "Kalyani", "Kalyani ITI & Nadia Special Pujas", "SPECIAL", $isDark, (Function0) objRememberedValue, "shortcut_kalyani", composer5, 1576368);
                        composer6 = composer5;
                        ImageVector palette = PaletteKt.getPalette(Icons.Filled.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer6, -1648502420, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                        zChanged2 = composer6.changed($onDismiss) | composer6.changed($onOpenThemePuja);
                        objRememberedValue2 = composer6.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                                }
                            };
                            composer6.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ShortcutItemRow(palette, "Kolkata Theme Puja", "2026 Exclusive Themes & Concepts", "THEME '26", $isDark, (Function0) objRememberedValue2, "shortcut_kolkata_theme", composer6, 1576368);
                        ImageVector person = PersonKt.getPerson(Icons.Filled.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer6, -1648482766, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                        zChanged3 = composer6.changed($onDismiss) | composer6.changed($onOpenDeveloperCredit);
                        Object objRememberedValue4 = composer6.rememberedValue();
                        if (!zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            obj2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21($onDismiss, $onOpenDeveloperCredit);
                                }
                            };
                            composer6.updateRememberedValue(obj2);
                        } else {
                            obj2 = objRememberedValue4;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ShortcutItemRow(person, "Developer Credit", "Crafted by Videsh Karmakar", "CREATOR", $isDark, (Function0) obj2, "shortcut_developer_credit", composer6, 1576368);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    objRememberedValue = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$18$lambda$17($onDismiss, $onOpenKalyani);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ShortcutItemRow(locationCity, "Kalyani", "Kalyani ITI & Nadia Special Pujas", "SPECIAL", $isDark, (Function0) objRememberedValue, "shortcut_kalyani", composer5, 1576368);
                    composer6 = composer5;
                    ImageVector palette2 = PaletteKt.getPalette(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer6, -1648502420, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                    zChanged2 = composer6.changed($onDismiss) | composer6.changed($onOpenThemePuja);
                    objRememberedValue2 = composer6.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                            }
                        };
                        composer6.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                            }
                        };
                        composer6.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ShortcutItemRow(palette2, "Kolkata Theme Puja", "2026 Exclusive Themes & Concepts", "THEME '26", $isDark, (Function0) objRememberedValue2, "shortcut_kolkata_theme", composer6, 1576368);
                    ImageVector person2 = PersonKt.getPerson(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer6, -1648482766, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                    zChanged3 = composer6.changed($onDismiss) | composer6.changed($onOpenDeveloperCredit);
                    Object objRememberedValue5 = composer6.rememberedValue();
                    if (zChanged3) {
                    }
                    obj2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21($onDismiss, $onOpenDeveloperCredit);
                        }
                    };
                    composer6.updateRememberedValue(obj2);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ShortcutItemRow(person2, "Developer Credit", "Crafted by Videsh Karmakar", "CREATOR", $isDark, (Function0) obj2, "shortcut_developer_credit", composer6, 1576368);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash5);
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i16 = (i13 >> 6) & 14;
                composer4 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer4, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i17 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, 435142649, "C212@8932L123,206@8602L537,226@9551L125,220@9214L552,240@10165L131,234@9839L550:BonediBariShortcutDialog.kt#qonjpd");
                ImageVector locationCity2 = LocationCityKt.getLocationCity(Icons.Filled.INSTANCE);
                ComposerKt.sourceInformationMarkerStart(composer4, -1648522230, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                zChanged = composer4.changed($onDismiss) | composer4.changed($onOpenKalyani);
                objRememberedValue = composer4.rememberedValue();
                if (zChanged) {
                    composer5 = composer4;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ShortcutItemRow(locationCity2, "Kalyani", "Kalyani ITI & Nadia Special Pujas", "SPECIAL", $isDark, (Function0) objRememberedValue, "shortcut_kalyani", composer5, 1576368);
                    composer6 = composer5;
                    ImageVector palette3 = PaletteKt.getPalette(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer6, -1648502420, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                    zChanged2 = composer6.changed($onDismiss) | composer6.changed($onOpenThemePuja);
                    objRememberedValue2 = composer6.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                            }
                        };
                        composer6.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                            }
                        };
                        composer6.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ShortcutItemRow(palette3, "Kolkata Theme Puja", "2026 Exclusive Themes & Concepts", "THEME '26", $isDark, (Function0) objRememberedValue2, "shortcut_kolkata_theme", composer6, 1576368);
                    ImageVector person3 = PersonKt.getPerson(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer6, -1648482766, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                    zChanged3 = composer6.changed($onDismiss) | composer6.changed($onOpenDeveloperCredit);
                    Object objRememberedValue6 = composer6.rememberedValue();
                    if (zChanged3) {
                    }
                    obj2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21($onDismiss, $onOpenDeveloperCredit);
                        }
                    };
                    composer6.updateRememberedValue(obj2);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ShortcutItemRow(person3, "Developer Credit", "Crafted by Videsh Karmakar", "CREATOR", $isDark, (Function0) obj2, "shortcut_developer_credit", composer6, 1576368);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5 = composer4;
                }
                objRememberedValue = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$18$lambda$17($onDismiss, $onOpenKalyani);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ShortcutItemRow(locationCity2, "Kalyani", "Kalyani ITI & Nadia Special Pujas", "SPECIAL", $isDark, (Function0) objRememberedValue, "shortcut_kalyani", composer5, 1576368);
                composer6 = composer5;
                ImageVector palette4 = PaletteKt.getPalette(Icons.Filled.INSTANCE);
                ComposerKt.sourceInformationMarkerStart(composer6, -1648502420, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                zChanged2 = composer6.changed($onDismiss) | composer6.changed($onOpenThemePuja);
                objRememberedValue2 = composer6.rememberedValue();
                if (zChanged2) {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ShortcutItemRow(palette4, "Kolkata Theme Puja", "2026 Exclusive Themes & Concepts", "THEME '26", $isDark, (Function0) objRememberedValue2, "shortcut_kolkata_theme", composer6, 1576368);
                ImageVector person4 = PersonKt.getPerson(Icons.Filled.INSTANCE);
                ComposerKt.sourceInformationMarkerStart(composer6, -1648482766, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                zChanged3 = composer6.changed($onDismiss) | composer6.changed($onOpenDeveloperCredit);
                Object objRememberedValue7 = composer6.rememberedValue();
                if (zChanged3) {
                }
                obj2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21($onDismiss, $onOpenDeveloperCredit);
                    }
                };
                composer6.updateRememberedValue(obj2);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ShortcutItemRow(person4, "Developer Credit", "Crafted by Videsh Karmakar", "CREATOR", $isDark, (Function0) obj2, "shortcut_developer_credit", composer6, 1576368);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
            composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash);
            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i18 = (i >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
            int i19 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 772709776, "C149@5809L2257,195@8088L169,201@8374L2037:BonediBariShortcutDialog.kt#qonjpd");
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i20 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash6);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            int i21 = (i20 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i22 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 861958541, "C154@6067L908,178@7290L290,173@7001L1043:BonediBariShortcutDialog.kt#qonjpd");
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer2, modifier2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i23 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash7);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            int i24 = (i23 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            int i25 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -1774756157, "C157@6223L10,155@6104L482,166@6744L10,164@6615L334:BonediBariShortcutDialog.kt#qonjpd");
            TextStyle titleMedium2 = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium();
            FontWeight bold2 = FontWeight.INSTANCE.getBold();
            if ($isDark) {
                jColor = ColorKt.getTextPrimary();
            } else {
                jColor = androidx.compose.ui.graphics.ColorKt.Color(4280164390L);
            }
            TextKt.m2693Text4IGK_g("BONEDI BARI PUJO", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(titleMedium2, jColor, TextUnitKt.getSp(17), bold2, null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 6, 0, 65534);
            TextKt.m2693Text4IGK_g("Quick Navigation Shortcuts", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer2, 6, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierClip2 = ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(32)), RoundedCornerShapeKt.getCircleShape());
            if ($isDark) {
                jColor2 = ColorKt.getAutoControlMatte();
            } else {
                jColor2 = androidx.compose.ui.graphics.ColorKt.Color(4294047225L);
            }
            Modifier modifierM225backgroundbw27NRU$default2 = BackgroundKt.m225backgroundbw27NRU$default(modifierClip2, jColor2, null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer2, -110704769, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            zChangedInstance = composer2.changedInstance($view) | composer2.changed($onDismiss);
            Object objRememberedValue8 = composer2.rememberedValue();
            if (zChangedInstance) {
            }
            obj = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$16$lambda$14$lambda$13($view, $onDismiss);
                }
            };
            composer2.updateRememberedValue(obj);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierM258clickableXHw0xAI$default2 = ClickableKt.m258clickableXHw0xAI$default(modifierM225backgroundbw27NRU$default2, false, null, null, (Function0) obj, 7, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap8 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer2, modifierM258clickableXHw0xAI$default2);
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
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl3.getInserting()) {
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash8);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            int i111 = (i110 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i112 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 2032001316, "C186@7702L316:BonediBariShortcutDialog.kt#qonjpd");
            ImageVector close2 = CloseKt.getClose(Icons.Filled.INSTANCE);
            if ($isDark) {
                jColor3 = ColorKt.getTextSecondary();
            } else {
                jColor3 = androidx.compose.ui.graphics.ColorKt.Color(4282865001L);
            }
            IconKt.m2150Iconww6aTOc(close2, "Close", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), jColor3, composer2, 432, 0);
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
            float fM6622constructorimpl2 = Dp.m6622constructorimpl((float) 0.8d);
            if ($isDark) {
                jColor4 = ColorKt.getAutoControlBorder();
            } else {
                jColor4 = androidx.compose.ui.graphics.ColorKt.Color(4293060848L);
            }
            DividerKt.m2072HorizontalDivider9IZ8Weo(null, fM6622constructorimpl2, jColor4, composer2, 48, 1);
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Vertical verticalM550spacedBy0680j_6 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_6, Alignment.INSTANCE.getStart(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap9 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default4);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i113 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl4.getInserting()) {
                composer3 = composer2;
                if (!Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                }
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                int i114 = (i113 >> 6) & 14;
                composer4 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer4, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                int i115 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, 435142649, "C212@8932L123,206@8602L537,226@9551L125,220@9214L552,240@10165L131,234@9839L550:BonediBariShortcutDialog.kt#qonjpd");
                ImageVector locationCity3 = LocationCityKt.getLocationCity(Icons.Filled.INSTANCE);
                ComposerKt.sourceInformationMarkerStart(composer4, -1648522230, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                zChanged = composer4.changed($onDismiss) | composer4.changed($onOpenKalyani);
                objRememberedValue = composer4.rememberedValue();
                if (zChanged) {
                    composer5 = composer4;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ShortcutItemRow(locationCity3, "Kalyani", "Kalyani ITI & Nadia Special Pujas", "SPECIAL", $isDark, (Function0) objRememberedValue, "shortcut_kalyani", composer5, 1576368);
                    composer6 = composer5;
                    ImageVector palette5 = PaletteKt.getPalette(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer6, -1648502420, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                    zChanged2 = composer6.changed($onDismiss) | composer6.changed($onOpenThemePuja);
                    objRememberedValue2 = composer6.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                            }
                        };
                        composer6.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                            }
                        };
                        composer6.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ShortcutItemRow(palette5, "Kolkata Theme Puja", "2026 Exclusive Themes & Concepts", "THEME '26", $isDark, (Function0) objRememberedValue2, "shortcut_kolkata_theme", composer6, 1576368);
                    ImageVector person5 = PersonKt.getPerson(Icons.Filled.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer6, -1648482766, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                    zChanged3 = composer6.changed($onDismiss) | composer6.changed($onOpenDeveloperCredit);
                    Object objRememberedValue9 = composer6.rememberedValue();
                    if (zChanged3) {
                    }
                    obj2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21($onDismiss, $onOpenDeveloperCredit);
                        }
                    };
                    composer6.updateRememberedValue(obj2);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ShortcutItemRow(person5, "Developer Credit", "Crafted by Videsh Karmakar", "CREATOR", $isDark, (Function0) obj2, "shortcut_developer_credit", composer6, 1576368);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5 = composer4;
                }
                objRememberedValue = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$18$lambda$17($onDismiss, $onOpenKalyani);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ShortcutItemRow(locationCity3, "Kalyani", "Kalyani ITI & Nadia Special Pujas", "SPECIAL", $isDark, (Function0) objRememberedValue, "shortcut_kalyani", composer5, 1576368);
                composer6 = composer5;
                ImageVector palette6 = PaletteKt.getPalette(Icons.Filled.INSTANCE);
                ComposerKt.sourceInformationMarkerStart(composer6, -1648502420, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                zChanged2 = composer6.changed($onDismiss) | composer6.changed($onOpenThemePuja);
                objRememberedValue2 = composer6.rememberedValue();
                if (zChanged2) {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ShortcutItemRow(palette6, "Kolkata Theme Puja", "2026 Exclusive Themes & Concepts", "THEME '26", $isDark, (Function0) objRememberedValue2, "shortcut_kolkata_theme", composer6, 1576368);
                ImageVector person6 = PersonKt.getPerson(Icons.Filled.INSTANCE);
                ComposerKt.sourceInformationMarkerStart(composer6, -1648482766, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                zChanged3 = composer6.changed($onDismiss) | composer6.changed($onOpenDeveloperCredit);
                Object objRememberedValue10 = composer6.rememberedValue();
                if (zChanged3) {
                }
                obj2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21($onDismiss, $onOpenDeveloperCredit);
                    }
                };
                composer6.updateRememberedValue(obj2);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ShortcutItemRow(person6, "Developer Credit", "Crafted by Videsh Karmakar", "CREATOR", $isDark, (Function0) obj2, "shortcut_developer_credit", composer6, 1576368);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer3 = composer2;
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash9);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
            int i116 = (i113 >> 6) & 14;
            composer4 = composer3;
            ComposerKt.sourceInformationMarkerStart(composer4, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
            int i117 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer4, 435142649, "C212@8932L123,206@8602L537,226@9551L125,220@9214L552,240@10165L131,234@9839L550:BonediBariShortcutDialog.kt#qonjpd");
            ImageVector locationCity4 = LocationCityKt.getLocationCity(Icons.Filled.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composer4, -1648522230, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            zChanged = composer4.changed($onDismiss) | composer4.changed($onOpenKalyani);
            objRememberedValue = composer4.rememberedValue();
            if (zChanged) {
                composer5 = composer4;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ShortcutItemRow(locationCity4, "Kalyani", "Kalyani ITI & Nadia Special Pujas", "SPECIAL", $isDark, (Function0) objRememberedValue, "shortcut_kalyani", composer5, 1576368);
                composer6 = composer5;
                ImageVector palette7 = PaletteKt.getPalette(Icons.Filled.INSTANCE);
                ComposerKt.sourceInformationMarkerStart(composer6, -1648502420, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                zChanged2 = composer6.changed($onDismiss) | composer6.changed($onOpenThemePuja);
                objRememberedValue2 = composer6.rememberedValue();
                if (zChanged2) {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ShortcutItemRow(palette7, "Kolkata Theme Puja", "2026 Exclusive Themes & Concepts", "THEME '26", $isDark, (Function0) objRememberedValue2, "shortcut_kolkata_theme", composer6, 1576368);
                ImageVector person7 = PersonKt.getPerson(Icons.Filled.INSTANCE);
                ComposerKt.sourceInformationMarkerStart(composer6, -1648482766, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
                zChanged3 = composer6.changed($onDismiss) | composer6.changed($onOpenDeveloperCredit);
                Object objRememberedValue11 = composer6.rememberedValue();
                if (zChanged3) {
                }
                obj2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21($onDismiss, $onOpenDeveloperCredit);
                    }
                };
                composer6.updateRememberedValue(obj2);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ShortcutItemRow(person7, "Developer Credit", "Crafted by Videsh Karmakar", "CREATOR", $isDark, (Function0) obj2, "shortcut_developer_credit", composer6, 1576368);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer5 = composer4;
            }
            objRememberedValue = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$18$lambda$17($onDismiss, $onOpenKalyani);
                }
            };
            composer4.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ShortcutItemRow(locationCity4, "Kalyani", "Kalyani ITI & Nadia Special Pujas", "SPECIAL", $isDark, (Function0) objRememberedValue, "shortcut_kalyani", composer5, 1576368);
            composer6 = composer5;
            ImageVector palette8 = PaletteKt.getPalette(Icons.Filled.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composer6, -1648502420, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            zChanged2 = composer6.changed($onDismiss) | composer6.changed($onOpenThemePuja);
            objRememberedValue2 = composer6.rememberedValue();
            if (zChanged2) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                    }
                };
                composer6.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19($onDismiss, $onOpenThemePuja);
                    }
                };
                composer6.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ShortcutItemRow(palette8, "Kolkata Theme Puja", "2026 Exclusive Themes & Concepts", "THEME '26", $isDark, (Function0) objRememberedValue2, "shortcut_kolkata_theme", composer6, 1576368);
            ImageVector person8 = PersonKt.getPerson(Icons.Filled.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composer6, -1648482766, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            zChanged3 = composer6.changed($onDismiss) | composer6.changed($onOpenDeveloperCredit);
            Object objRememberedValue12 = composer6.rememberedValue();
            if (zChanged3) {
            }
            obj2 = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BonediBariShortcutDialogKt.BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21($onDismiss, $onOpenDeveloperCredit);
                }
            };
            composer6.updateRememberedValue(obj2);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ShortcutItemRow(person8, "Developer Credit", "Crafted by Videsh Karmakar", "CREATOR", $isDark, (Function0) obj2, "shortcut_developer_credit", composer6, 1576368);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer2);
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

    static final Unit BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$16$lambda$14$lambda$13(View $view, Function0 $onDismiss) {
        try {
            $view.performHapticFeedback(4);
        } catch (Exception e) {
        }
        $onDismiss.invoke();
        return Unit.INSTANCE;
    }

    static final Unit BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$18$lambda$17(Function0 $onDismiss, Function0 $onOpenKalyani) {
        $onDismiss.invoke();
        $onOpenKalyani.invoke();
        return Unit.INSTANCE;
    }

    static final Unit BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19(Function0 $onDismiss, Function0 $onOpenThemePuja) {
        $onDismiss.invoke();
        $onOpenThemePuja.invoke();
        return Unit.INSTANCE;
    }

    static final Unit BonediBariShortcutDialog$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(Function0 $onDismiss, Function0 $onOpenDeveloperCredit) {
        $onDismiss.invoke();
        $onOpenDeveloperCredit.invoke();
        return Unit.INSTANCE;
    }

    private static final void ShortcutItemRow(final ImageVector icon, final String title, final String subtitle, final String tag, final boolean isDark, final Function0<Unit> function0, final String testTag, Composer $composer, final int $changed) {
        String str;
        String str2;
        Object objMutableInteractionSource;
        Object obj;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1799294285);
        ComposerKt.sourceInformation($composer3, "C(ShortcutItemRow)P(!1,6,3,4)263@10680L7,264@10716L39,279@11325L208,287@11584L3303,266@10761L4126:BonediBariShortcutDialog.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            str = subtitle;
            $dirty |= $composer3.changed(str) ? 256 : 128;
        } else {
            str = subtitle;
        }
        if (($changed & 3072) == 0) {
            str2 = tag;
            $dirty |= $composer3.changed(str2) ? 2048 : 1024;
        } else {
            str2 = tag;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changed(isDark) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer3.changed(testTag) ? 1048576 : 524288;
        }
        int $dirty2 = $dirty;
        if ((599187 & $dirty2) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1799294285, $dirty2, -1, "com.example.ui.components.ShortcutItemRow (BonediBariShortcutDialog.kt:262)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final View view = (View) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, -1750004268, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            Object objRememberedValue = $composer3.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableInteractionSource = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(objMutableInteractionSource);
            } else {
                objMutableInteractionSource = objRememberedValue;
            }
            MutableInteractionSource interactionSource = (MutableInteractionSource) objMutableInteractionSource;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16));
            long autoControlMatte = isDark ? ColorKt.getAutoControlMatte() : androidx.compose.ui.graphics.ColorKt.Color(4294507260L);
            BorderStroke borderStrokeM252BorderStrokecXLIe8U = BorderStrokeKt.m252BorderStrokecXLIe8U(Dp.m6622constructorimpl(1), isDark ? ColorKt.getAutoControlBorder() : androidx.compose.ui.graphics.ColorKt.Color(4293060848L));
            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(16)));
            long emberOrangePrimary = ColorKt.getEmberOrangePrimary();
            IndicationNodeFactory indicationNodeFactoryM2404rippleH2RKhps$default = RippleKt.m2404rippleH2RKhps$default(false, 0.0f, Color.m4157copywmQWz5c(emberOrangePrimary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangePrimary) : 0.2f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangePrimary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangePrimary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangePrimary) : 0.0f), 3, null);
            ComposerKt.sourceInformationMarkerStart($composer3, -1749984611, "CC(remember):BonediBariShortcutDialog.kt#9igjgp");
            boolean zChangedInstance = $composer3.changedInstance(view) | ((458752 & $dirty2) == 131072);
            Object objRememberedValue2 = $composer3.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BonediBariShortcutDialogKt.ShortcutItemRow$lambda$31$lambda$30(view, function0);
                    }
                };
                $composer3.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final String str3 = str;
            final String str4 = str2;
            $composer2 = $composer3;
            SurfaceKt.m2543SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m255clickableO2vRcR0(modifierClip, interactionSource, indicationNodeFactoryM2404rippleH2RKhps$default, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) obj), testTag), roundedCornerShapeM953RoundedCornerShape0680j_4, autoControlMatte, 0L, 0.0f, 0.0f, borderStrokeM252BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(654625128, true, new Function2() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return BonediBariShortcutDialogKt.ShortcutItemRow$lambda$38(icon, title, str3, isDark, str4, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer2, 12582912, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.BonediBariShortcutDialogKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return BonediBariShortcutDialogKt.ShortcutItemRow$lambda$39(icon, title, subtitle, tag, isDark, function0, testTag, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    static final Unit ShortcutItemRow$lambda$31$lambda$30(View $view, Function0 $onClick) {
        try {
            $view.performHapticFeedback(0);
        } catch (Exception e) {
        }
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0a2d  */
    static final Unit ShortcutItemRow$lambda$38(ImageVector $icon, String $title, String $subtitle, boolean $isDark, String $tag, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Function0<ComposeUiNode> function3;
        Function0<ComposeUiNode> function4;
        Function0<ComposeUiNode> function5;
        Composer composer;
        ComposerKt.sourceInformation($composer, "C288@11594L3287:BonediBariShortcutDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(654625128, $changed, -1, "com.example.ui.components.ShortcutItemRow.<anonymous> (BonediBariShortcutDialog.kt:288)");
            }
            Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(14), Dp.m6622constructorimpl(12));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierM671paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i3 = ((438 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1395328360, "C295@11872L2763,357@14649L222:BonediBariShortcutDialog.kt#qonjpd");
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal horizontalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_4, centerVertically2, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((432 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i6 = ((432 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1245260865, "C300@12089L663,316@12770L1851:BonediBariShortcutDialog.kt#qonjpd");
            Modifier modifierClip = ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(40)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)));
            long emberOrangePrimary = ColorKt.getEmberOrangePrimary();
            Modifier modifierM225backgroundbw27NRU$default = BackgroundKt.m225backgroundbw27NRU$default(modifierClip, Color.m4157copywmQWz5c(emberOrangePrimary, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangePrimary) : 0.15f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangePrimary) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangePrimary) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangePrimary) : 0.0f), null, 2, null);
            float fM6622constructorimpl = Dp.m6622constructorimpl(1);
            long emberOrangeBright = ColorKt.getEmberOrangeBright();
            Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(modifierM225backgroundbw27NRU$default, fM6622constructorimpl, Color.m4157copywmQWz5c(emberOrangeBright, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangeBright) : 0.35f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangeBright) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangeBright) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangeBright) : 0.0f), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierM236borderxT4_qwU);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i9 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 2095233380, "C308@12505L229:BonediBariShortcutDialog.kt#qonjpd");
            IconKt.m2150Iconww6aTOc($icon, $title, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(20)), ColorKt.getEmberOrangeBright(), $composer, 3456, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i12 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -710934355, "C317@12831L1425,346@14277L40,349@14431L10,347@14338L265:BonediBariShortcutDialog.kt#qonjpd");
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal horizontalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_5, centerVertically3, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i13 = ((((432 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = (i13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i15 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 637782442, "C323@13129L10,321@13031L382,329@13438L796:BonediBariShortcutDialog.kt#qonjpd");
            TextKt.m2693Text4IGK_g($title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $isDark ? ColorKt.getTextPrimary() : androidx.compose.ui.graphics.ColorKt.Color(4280164390L), TextUnitKt.getSp(14.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer, 0, 0, 65534);
            Modifier modifierClip2 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(4)));
            long emberOrangePrimary2 = ColorKt.getEmberOrangePrimary();
            Modifier modifierM671paddingVpY3zN5 = PaddingKt.m671paddingVpY3zN4(BackgroundKt.m225backgroundbw27NRU$default(modifierClip2, Color.m4157copywmQWz5c(emberOrangePrimary2, (14 & 1) != 0 ? Color.m4161getAlphaimpl(emberOrangePrimary2) : 0.15f, (14 & 2) != 0 ? Color.m4165getRedimpl(emberOrangePrimary2) : 0.0f, (14 & 4) != 0 ? Color.m4164getGreenimpl(emberOrangePrimary2) : 0.0f, (14 & 8) != 0 ? Color.m4162getBlueimpl(emberOrangePrimary2) : 0.0f), null, 2, null), Dp.m6622constructorimpl(5), Dp.m6622constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap6 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer, modifierM671paddingVpY3zN5);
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
            Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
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
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i18 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1679456207, "C337@13876L10,335@13772L436:BonediBariShortcutDialog.kt#qonjpd");
                TextKt.m2693Text4IGK_g($tag, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(9), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.4d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer2, 0, 0, 65534);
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
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(2)), $composer, 6);
                TextKt.m2693Text4IGK_g($subtitle, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), $composer, 0, 0, 65534);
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
                IconKt.m2150Iconww6aTOc(ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE), "Go", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangeBright(), $composer, 3504, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            int i110 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, 1679456207, "C337@13876L10,335@13772L436:BonediBariShortcutDialog.kt#qonjpd");
            TextKt.m2693Text4IGK_g($tag, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(9), FontWeight.INSTANCE.getBold(), null, null, null, null, TextUnitKt.getSp(0.4d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), composer3, 0, 0, 65534);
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
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(2)), $composer, 6);
            TextKt.m2693Text4IGK_g($subtitle, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(11.5d), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), $composer, 0, 0, 65534);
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
            IconKt.m2150Iconww6aTOc(ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE), "Go", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangeBright(), $composer, 3504, 0);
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
}
