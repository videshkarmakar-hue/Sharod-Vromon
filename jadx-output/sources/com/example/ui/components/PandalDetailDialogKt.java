package com.example.ui.components;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.DirectionsKt;
import androidx.compose.material.icons.filled.PlaceKt;
import androidx.compose.material.icons.filled.RestaurantKt;
import androidx.compose.material.icons.filled.StarKt;
import androidx.compose.material.icons.filled.SubwayKt;
import androidx.compose.material.icons.filled.TempleHinduKt;
import androidx.compose.material.icons.filled.WcKt;
import androidx.compose.material3.ButtonColors;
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
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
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
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.profileinstaller.ProfileVerifier;
import com.example.data.PandalItem;
import com.example.ui.theme.ColorKt;
import com.example.utils.IntentUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PandalDetailDialog.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aa\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\f\u001a/\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001cX\u008a\u0084\u0002"}, d2 = {"PandalDetailDialog", "", "pandal", "Lcom/example/data/PandalItem;", "isVisited", "", "isInItinerary", "onToggleVisited", "Lkotlin/Function0;", "onToggleItinerary", "onOpenLiveMap", "onDismiss", "(Lcom/example/data/PandalItem;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DetailSpecSquircle", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "value", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "isDialogVisible", "dialogScale", "", "dialogAlpha", "visitedButtonBg", "Landroidx/compose/ui/graphics/Color;", "itineraryButtonBg"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PandalDetailDialogKt {
    static final Unit DetailSpecSquircle$lambda$60(ImageVector imageVector, String str, String str2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        DetailSpecSquircle(imageVector, str, str2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PandalDetailDialog$lambda$57(PandalItem pandalItem, boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, int i2, Composer composer, int i3) {
        PandalDetailDialog(pandalItem, z, z2, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x037c  */
    public static final void PandalDetailDialog(final PandalItem pandal, final boolean isVisited, final boolean isInItinerary, final Function0<Unit> onToggleVisited, final Function0<Unit> onToggleItinerary, Function0<Unit> function0, final Function0<Unit> onDismiss, Composer $composer, final int $changed, final int i) {
        final Function0<Unit> function1;
        Object compositionScopedCoroutineScopeCanceller;
        Object objAnimatable$default;
        Object objMutableStateOf$default;
        PandalDetailDialogKt$PandalDetailDialog$1$1 pandalDetailDialogKt$PandalDetailDialog$1$1;
        Composer $composer2;
        Object obj;
        Composer $composer3;
        final Function0<Unit> function2;
        Intrinsics.checkNotNullParameter(pandal, "pandal");
        Intrinsics.checkNotNullParameter(onToggleVisited, "onToggleVisited");
        Intrinsics.checkNotNullParameter(onToggleItinerary, "onToggleItinerary");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer4 = $composer.startRestartGroup(1438631306);
        ComposerKt.sourceInformation($composer4, "C(PandalDetailDialog)P(6,1!1,5,4,3)112@5035L7,113@5068L7,114@5107L7,115@5140L24,116@5187L27,119@5303L34,120@5363L38,120@5342L59,132@5585L228,141@5838L258,150@6125L176,156@6332L188,163@6561L20,165@6660L32251,162@6526L32385:PandalDetailDialog.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changed(pandal) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changed(isVisited) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer4.changed(isInItinerary) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer4.changedInstance(onToggleVisited) ? 2048 : 1024;
        }
        int i2 = i & 32;
        if (i2 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function1 = function0;
        } else if ((196608 & $changed) == 0) {
            function1 = function0;
            $dirty |= $composer4.changedInstance(function1) ? 131072 : 65536;
        } else {
            function1 = function0;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer4.changedInstance(onDismiss) ? 1048576 : 524288;
        }
        if ((590995 & $dirty) == 590994 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            $composer3 = $composer4;
            function2 = function1;
        } else {
            if (i2 != 0) {
                function1 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1438631306, $dirty, -1, "com.example.ui.components.PandalDetailDialog (PandalDetailDialog.kt:111)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer4.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final Context context = (Context) objConsume;
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer4.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final View view = (View) objConsume2;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer4.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Density density = (Density) objConsume3;
            ComposerKt.sourceInformationMarkerStart($composer4, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer4, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = $composer4.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer4));
                $composer4.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            } else {
                compositionScopedCoroutineScopeCanceller = objRememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) compositionScopedCoroutineScopeCanceller).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerStart($composer4, -454770331, "CC(remember):PandalDetailDialog.kt#9igjgp");
            Object objRememberedValue2 = $composer4.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objAnimatable$default = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                $composer4.updateRememberedValue(objAnimatable$default);
            } else {
                objAnimatable$default = objRememberedValue2;
            }
            final Animatable dragOffsetY = (Animatable) objAnimatable$default;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final float dismissThresholdPx = density.mo362toPx0680j_4(Dp.m6622constructorimpl(90));
            ComposerKt.sourceInformationMarkerStart($composer4, -454766612, "CC(remember):PandalDetailDialog.kt#9igjgp");
            Object objRememberedValue3 = $composer4.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer4.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue3;
            }
            final MutableState isDialogVisible$delegate = (MutableState) objMutableStateOf$default;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, -454764688, "CC(remember):PandalDetailDialog.kt#9igjgp");
            Object objRememberedValue4 = $composer4.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                pandalDetailDialogKt$PandalDetailDialog$1$1 = new PandalDetailDialogKt$PandalDetailDialog$1$1(isDialogVisible$delegate, null);
                $composer4.updateRememberedValue(pandalDetailDialogKt$PandalDetailDialog$1$1);
            } else {
                pandalDetailDialogKt$PandalDetailDialog$1$1 = objRememberedValue4;
            }
            ComposerKt.sourceInformationMarkerEnd($composer4);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) pandalDetailDialogKt$PandalDetailDialog$1$1, $composer4, 6);
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(PandalDetailDialog$lambda$3(isDialogVisible$delegate) ? 1.0f : 0.88f, AnimationSpecKt.spring$default(0.82f, 340.0f, null, 4, null), 0.0f, "pandal_dialog_scale", null, $composer4, 3120, 20);
            final State<Float> stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(PandalDetailDialog$lambda$3(isDialogVisible$delegate) ? 1.0f : 0.0f, AnimationSpecKt.tween$default(190, 0, new CubicBezierEasing(0.25f, 0.1f, 0.25f, 1.0f), 2, null), 0.0f, "pandal_dialog_alpha", null, $composer4, 3120, 20);
            final State<Color> stateM104animateColorAsStateeuL9pac = SingleValueAnimationKt.m104animateColorAsStateeuL9pac(isVisited ? ColorKt.getVisitedGreen() : ColorKt.getAutoCardMatteElevated(), AnimationSpecKt.tween$default(150, 0, null, 6, null), "visited_btn_color", null, $composer4, 432, 8);
            SingleValueAnimationKt.m104animateColorAsStateeuL9pac(isInItinerary ? ColorKt.getEmberOrangePrimary() : ColorKt.getAutoCardMatteElevated(), AnimationSpecKt.tween$default(150, 0, null, 6, null), "itinerary_btn_color", null, $composer4, 432, 8);
            ComposerKt.sourceInformationMarkerStart($composer4, -454726370, "CC(remember):PandalDetailDialog.kt#9igjgp");
            boolean zChangedInstance = $composer4.changedInstance(coroutineScope) | (($dirty & 3670016) == 1048576);
            Object objRememberedValue5 = $composer4.rememberedValue();
            if (!zChangedInstance) {
                $composer2 = $composer4;
                if (objRememberedValue5 != Composer.INSTANCE.getEmpty()) {
                    obj = objRememberedValue5;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Composer $composer5 = $composer2;
                AndroidDialog_androidKt.Dialog((Function0) obj, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-65749663, true, new Function2() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return PandalDetailDialogKt.PandalDetailDialog$lambda$56(dragOffsetY, stateAnimateFloatAsState, stateAnimateFloatAsState2, dismissThresholdPx, coroutineScope, view, onDismiss, isDialogVisible$delegate, pandal, function1, isVisited, context, onToggleVisited, stateM104animateColorAsStateeuL9pac, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer5, 54), $composer5, 432, 0);
                $composer3 = $composer5;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function1;
            } else {
                $composer2 = $composer4;
            }
            obj = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PandalDetailDialogKt.PandalDetailDialog$lambda$11$lambda$10(coroutineScope, onDismiss, isDialogVisible$delegate);
                }
            };
            $composer4.updateRememberedValue(obj);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Composer $composer6 = $composer2;
            AndroidDialog_androidKt.Dialog((Function0) obj, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-65749663, true, new Function2() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PandalDetailDialogKt.PandalDetailDialog$lambda$56(dragOffsetY, stateAnimateFloatAsState, stateAnimateFloatAsState2, dismissThresholdPx, coroutineScope, view, onDismiss, isDialogVisible$delegate, pandal, function1, isVisited, context, onToggleVisited, stateM104animateColorAsStateeuL9pac, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer6, 54), $composer6, 432, 0);
            $composer3 = $composer6;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function1;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PandalDetailDialogKt.PandalDetailDialog$lambda$57(pandal, isVisited, isInItinerary, onToggleVisited, onToggleItinerary, function2, onDismiss, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean PandalDetailDialog$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PandalDetailDialog$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PandalDetailDialog$animateDismiss(CoroutineScope coroutineScope, Function0<Unit> function0, MutableState<Boolean> mutableState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PandalDetailDialogKt$PandalDetailDialog$animateDismiss$1(function0, mutableState, null), 3, null);
    }

    private static final float PandalDetailDialog$lambda$6(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float PandalDetailDialog$lambda$7(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final long PandalDetailDialog$lambda$8(State<Color> state) {
        return ((Color) state.getValue()).m4169unboximpl();
    }

    static final Unit PandalDetailDialog$lambda$11$lambda$10(CoroutineScope $coroutineScope, Function0 $onDismiss, MutableState $isDialogVisible$delegate) {
        PandalDetailDialog$animateDismiss($coroutineScope, $onDismiss, $isDialogVisible$delegate);
        return Unit.INSTANCE;
    }

    static final Unit PandalDetailDialog$lambda$56(final Animatable $dragOffsetY, final State $dialogScale$delegate, final State $dialogAlpha$delegate, float $dismissThresholdPx, final CoroutineScope $coroutineScope, View $view, final Function0 $onDismiss, final MutableState $isDialogVisible$delegate, final PandalItem $pandal, final Function0 $onOpenLiveMap, final boolean $isVisited, final Context $context, final Function0 $onToggleVisited, final State $visitedButtonBg$delegate, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        ComposerKt.sourceInformation($composer, "C170@6809L65,171@6906L194,176@7137L2365,225@9599L29306,166@6670L32235:PandalDetailDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-65749663, $changed, -1, "com.example.ui.components.PandalDetailDialog.<anonymous> (PandalDetailDialog.kt:166)");
            }
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), null, false, 3, null);
            ComposerKt.sourceInformationMarkerStart($composer, 1239088130, "CC(remember):PandalDetailDialog.kt#9igjgp");
            boolean zChangedInstance = $composer.changedInstance($dragOffsetY);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$13$lambda$12($dragOffsetY, (Density) obj3);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifierOffset = OffsetKt.offset(modifierWrapContentHeight$default, (Function1) obj);
            ComposerKt.sourceInformationMarkerStart($composer, 1239091363, "CC(remember):PandalDetailDialog.kt#9igjgp");
            boolean zChanged = $composer.changed($dialogScale$delegate) | $composer.changed($dialogAlpha$delegate) | $composer.changedInstance($dragOffsetY);
            Object objRememberedValue2 = $composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function1() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$15$lambda$14($dragOffsetY, $dialogScale$delegate, $dialogAlpha$delegate, (GraphicsLayerScope) obj3);
                    }
                };
                $composer.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierOffset, (Function1) obj2);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1239100926, "CC(remember):PandalDetailDialog.kt#9igjgp");
            boolean zChangedInstance2 = $composer.changedInstance($dragOffsetY) | $composer.changed($dismissThresholdPx) | $composer.changedInstance($coroutineScope) | $composer.changedInstance($view) | $composer.changed($onDismiss);
            PandalDetailDialogKt$PandalDetailDialog$3$3$1 pandalDetailDialogKt$PandalDetailDialog$3$3$1RememberedValue = $composer.rememberedValue();
            if (zChangedInstance2 || pandalDetailDialogKt$PandalDetailDialog$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                pandalDetailDialogKt$PandalDetailDialog$3$3$1RememberedValue = new PandalDetailDialogKt$PandalDetailDialog$3$3$1($dragOffsetY, $dismissThresholdPx, $coroutineScope, $view, $onDismiss, $isDialogVisible$delegate, null);
                $composer.updateRememberedValue(pandalDetailDialogKt$PandalDetailDialog$3$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            SurfaceKt.m2543SurfaceT9BRK9s(SuspendingPointerInputFilterKt.pointerInput(modifierGraphicsLayer, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) pandalDetailDialogKt$PandalDetailDialog$3$3$1RememberedValue), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18)), Color.INSTANCE.m4194getTransparent0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-15498692, true, new Function2() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55($pandal, $onOpenLiveMap, $coroutineScope, $onDismiss, $isVisited, $isDialogVisible$delegate, $context, $onToggleVisited, $visitedButtonBg$delegate, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 12583296, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final IntOffset PandalDetailDialog$lambda$56$lambda$13$lambda$12(Animatable $dragOffsetY, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m6741boximpl(IntOffsetKt.IntOffset(0, RangesKt.coerceAtLeast(MathKt.roundToInt(((Number) $dragOffsetY.getValue()).floatValue()), 0)));
    }

    static final Unit PandalDetailDialog$lambda$56$lambda$15$lambda$14(Animatable $dragOffsetY, State $dialogScale$delegate, State $dialogAlpha$delegate, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(PandalDetailDialog$lambda$6($dialogScale$delegate));
        graphicsLayer.setScaleY(PandalDetailDialog$lambda$6($dialogScale$delegate));
        graphicsLayer.setAlpha(PandalDetailDialog$lambda$7($dialogAlpha$delegate) * RangesKt.coerceIn(1.0f - (((Number) $dragOffsetY.getValue()).floatValue() / 420.0f), 0.0f, 1.0f));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:354:0x2341  */
    /* JADX WARN: Code duplicated, block: B:357:0x234d  */
    /* JADX WARN: Code duplicated, block: B:358:0x2353  */
    /* JADX WARN: Code duplicated, block: B:369:0x246c  */
    /* JADX WARN: Code duplicated, block: B:372:0x2478  */
    /* JADX WARN: Code duplicated, block: B:373:0x247e  */
    /* JADX WARN: Code duplicated, block: B:384:0x258e  */
    /* JADX WARN: Code duplicated, block: B:387:0x259a  */
    /* JADX WARN: Code duplicated, block: B:388:0x25a0  */
    /* JADX WARN: Code duplicated, block: B:399:0x26d9  */
    /* JADX WARN: Code duplicated, block: B:402:0x26e5  */
    /* JADX WARN: Code duplicated, block: B:403:0x26eb  */
    /* JADX WARN: Code duplicated, block: B:418:0x296c  */
    /* JADX WARN: Code duplicated, block: B:421:0x2a5e  */
    /* JADX WARN: Code duplicated, block: B:424:0x2a6a  */
    /* JADX WARN: Code duplicated, block: B:425:0x2a70  */
    /* JADX WARN: Code duplicated, block: B:436:0x2b30  */
    /* JADX WARN: Code duplicated, block: B:437:0x2b35  */
    /* JADX WARN: Code duplicated, block: B:440:0x2b62  */
    /* JADX WARN: Code duplicated, block: B:441:0x2b6c  */
    /* JADX WARN: Code duplicated, block: B:448:0x2c50  */
    /* JADX WARN: Code duplicated, block: B:451:0x2cb3  */
    /* JADX WARN: Code duplicated, block: B:452:0x2d43  */
    /* JADX WARN: Code duplicated, block: B:455:0x2dc7  */
    /* JADX WARN: Code duplicated, block: B:458:0x2dd3  */
    /* JADX WARN: Code duplicated, block: B:459:0x2dd9  */
    /* JADX WARN: Code duplicated, block: B:486:0x3065  */
    static final Unit PandalDetailDialog$lambda$56$lambda$55(final PandalItem $pandal, Function0 $onOpenLiveMap, final CoroutineScope $coroutineScope, final Function0 $onDismiss, final boolean $isVisited, final MutableState $isDialogVisible$delegate, final Context $context, Function0 $onToggleVisited, State $visitedButtonBg$delegate, Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Function0<ComposeUiNode> function3;
        Function0<ComposeUiNode> function4;
        Function0<ComposeUiNode> function5;
        Function0<ComposeUiNode> function6;
        Object obj;
        Function0<ComposeUiNode> function7;
        String strReplace$default;
        Function0<ComposeUiNode> function8;
        Function0<ComposeUiNode> function9;
        Function0<ComposeUiNode> function10;
        Function0<ComposeUiNode> function11;
        Function0<ComposeUiNode> function12;
        Function0<ComposeUiNode> function13;
        Function0<ComposeUiNode> function14;
        Function0<ComposeUiNode> function15;
        Modifier modifier;
        Object obj2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function16;
        Composer composerM3652constructorimpl;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function17;
        Composer composerM3652constructorimpl2;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function18;
        Composer composerM3652constructorimpl3;
        int currentCompositeKeyHash4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function19;
        Composer composerM3652constructorimpl4;
        boolean zChangedInstance;
        Object obj3;
        int currentCompositeKeyHash5;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function20;
        Composer composerM3652constructorimpl5;
        long autoControlBorder;
        long textPrimary;
        boolean zChangedInstance2;
        Object objRememberedValue;
        Composer composer;
        int currentCompositeKeyHash6;
        Function0<ComposeUiNode> constructor6;
        Function0<ComposeUiNode> function21;
        Composer composerM3652constructorimpl6;
        boolean zChangedInstance3;
        Object objRememberedValue2;
        boolean zChangedInstance4;
        Object obj4;
        Function0<ComposeUiNode> function22;
        Function0<ComposeUiNode> function23;
        Function0<ComposeUiNode> function24;
        ComposerKt.sourceInformation($composer, "C226@9613L29282:PandalDetailDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-15498692, $changed, -1, "com.example.ui.components.PandalDetailDialog.<anonymous>.<anonymous> (PandalDetailDialog.kt:226)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m670padding3ABfNKs(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m703heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6622constructorimpl(680), 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18))), ColorKt.getAutoCardMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(18))), Dp.m6622constructorimpl(20)), "pandal_detail_dialog");
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierTestTag);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int i = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor7;
                $composer.createNode(function0);
            } else {
                function0 = constructor7;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl7 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl7, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                composerM3652constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM3652constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash);
            }
            Updater.m3659setimpl(composerM3652constructorimpl7, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 812095135, "C239@10163L21,236@10035L28846:PandalDetailDialog.kt#qonjpd");
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierVerticalScroll$default);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor8;
                $composer.createNode(function1);
            } else {
                function1 = constructor8;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl8 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl8, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl8, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                composerM3652constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                composerM3652constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash2);
            }
            Updater.m3659setimpl(composerM3652constructorimpl8, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            int i6 = ((0 >> 6) & 112) | 6;
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1346522333, "C242@10313L370,251@10705L41,254@10834L5747,354@16603L41,359@16797L10,357@16701L374,388@18131L41,391@18262L1385,421@19669L41,424@19786L2416,470@22224L41,473@22349L4245,550@26616L41,553@26754L4265,630@31041L41,633@31187L3398,700@34607L41,733@36148L2715:PandalDetailDialog.kt#qonjpd");
            BoxKt.Box(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m701height3ABfNKs(SizeKt.m720width3ABfNKs(columnScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), Dp.m6622constructorimpl(38)), Dp.m6622constructorimpl((float) 4.5d)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(ColorKt.isAppDarkTheme() ? 4283127139L : 4291548641L), null, 2, null), $composer, 0);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), $composer, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash9 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor9;
                $composer.createNode(function2);
            } else {
                function2 = constructor9;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl9 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl9, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl9, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl9.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl9.rememberedValue(), Integer.valueOf(currentCompositeKeyHash9))) {
                composerM3652constructorimpl9.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash9));
                composerM3652constructorimpl9.apply(Integer.valueOf(currentCompositeKeyHash9), setCompositeKeyHash3);
            }
            Updater.m3659setimpl(composerM3652constructorimpl9, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i9 = ((438 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1600512404, "C259@11092L4645,337@15813L20,336@15763L796:PandalDetailDialog.kt#qonjpd");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash10 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
            Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor10;
                $composer.createNode(function3);
            } else {
                function3 = constructor10;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl10 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl10, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl10, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl10.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl10.rememberedValue(), Integer.valueOf(currentCompositeKeyHash10))) {
                composerM3652constructorimpl10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash10));
                composerM3652constructorimpl10.apply(Integer.valueOf(currentCompositeKeyHash10), setCompositeKeyHash4);
            }
            Updater.m3659setimpl(composerM3652constructorimpl10, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i12 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -781705500, "C263@11288L855,279@12173L40,281@12243L3468:PandalDetailDialog.kt#qonjpd");
            Modifier modifierM236borderxT4_qwU = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(42)), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoCardMatteElevated(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash11 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifierM236borderxT4_qwU);
            Function0<ComposeUiNode> constructor11 = ComposeUiNode.INSTANCE.getConstructor();
            int i13 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function4 = constructor11;
                $composer.createNode(function4);
            } else {
                function4 = constructor11;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl11 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl11, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl11, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl11.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl11.rememberedValue(), Integer.valueOf(currentCompositeKeyHash11))) {
                composerM3652constructorimpl11.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash11));
                composerM3652constructorimpl11.apply(Integer.valueOf(currentCompositeKeyHash11), setCompositeKeyHash5);
            }
            Updater.m3659setimpl(composerM3652constructorimpl11, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = (i13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i15 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 443417139, "C271@11763L350:PandalDetailDialog.kt#qonjpd");
            IconKt.m2150Iconww6aTOc(TempleHinduKt.getTempleHindu(Icons.Filled.INSTANCE), "Puja Pandal", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(22)), $isVisited ? ColorKt.getVisitedGreen() : ColorKt.getEmberOrangeBright(), $composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(12)), $composer, 6);
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash12 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap6 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer, modifier2);
            Function0<ComposeUiNode> constructor12 = ComposeUiNode.INSTANCE.getConstructor();
            int i16 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function5 = constructor12;
                $composer.createNode(function5);
            } else {
                function5 = constructor12;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl12 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl12, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl12, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl12.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl12.rememberedValue(), Integer.valueOf(currentCompositeKeyHash12))) {
                composerM3652constructorimpl12.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash12));
                composerM3652constructorimpl12.apply(Integer.valueOf(currentCompositeKeyHash12), setCompositeKeyHash6);
            }
            Updater.m3659setimpl(composerM3652constructorimpl12, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            int i17 = (i16 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i18 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1202593692, "C282@12284L2998,328@15462L10,326@15315L366:PandalDetailDialog.kt#qonjpd");
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash13 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap7 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer, modifier3);
            Function0<ComposeUiNode> constructor13 = ComposeUiNode.INSTANCE.getConstructor();
            int i19 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function6 = constructor13;
                $composer.createNode(function6);
            } else {
                function6 = constructor13;
                $composer.useNode();
            }
            Composer composerM3652constructorimpl13 = Updater.m3652constructorimpl($composer);
            Updater.m3659setimpl(composerM3652constructorimpl13, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl13, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl13.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl13.rememberedValue(), Integer.valueOf(currentCompositeKeyHash13))) {
                composerM3652constructorimpl13.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash13));
                composerM3652constructorimpl13.apply(Integer.valueOf(currentCompositeKeyHash13), setCompositeKeyHash7);
            }
            Updater.m3659setimpl(composerM3652constructorimpl13, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = (i19 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i21 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 333866539, "C285@12502L10,283@12374L513:PandalDetailDialog.kt#qonjpd");
            TextKt.m2693Text4IGK_g($pandal.getZone(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), ColorKt.getEmberOrangeBright(), TextUnitKt.getSp(12), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, TextUnitKt.getSp(0.5d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777080, null), $composer, 0, 0, 65534);
            if ($pandal.isHighlyRated()) {
                $composer.startReplaceGroup(334421035);
                ComposerKt.sourceInformation($composer, "294@12993L39,295@13073L2137");
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(6)), $composer, 6);
                Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6))), androidx.compose.ui.graphics.ColorKt.Color(ColorKt.isAppDarkTheme() ? 872396547 : 618231558), null, 2, null), Dp.m6622constructorimpl(1), androidx.compose.ui.graphics.ColorKt.Color(ColorKt.isAppDarkTheme() ? 1728034563 : 1087993606), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(6))), Dp.m6622constructorimpl(6), Dp.m6622constructorimpl(2));
                ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash14 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap currentCompositionLocalMap8 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier($composer, modifierM671paddingVpY3zN4);
                Function0<ComposeUiNode> constructor14 = ComposeUiNode.INSTANCE.getConstructor();
                int i22 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function23 = constructor14;
                    $composer.createNode(function23);
                } else {
                    function23 = constructor14;
                    $composer.useNode();
                }
                Composer composerM3652constructorimpl14 = Updater.m3652constructorimpl($composer);
                Updater.m3659setimpl(composerM3652constructorimpl14, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl14, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl14.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl14.rememberedValue(), Integer.valueOf(currentCompositeKeyHash14))) {
                    composerM3652constructorimpl14.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash14));
                    composerM3652constructorimpl14.apply(Integer.valueOf(currentCompositeKeyHash14), setCompositeKeyHash8);
                }
                Updater.m3659setimpl(composerM3652constructorimpl14, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                int i23 = (i22 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                int i24 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -675188961, "C306@13881L1287:PandalDetailDialog.kt#qonjpd");
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier4 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash15 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap currentCompositionLocalMap9 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier($composer, modifier4);
                Function0<ComposeUiNode> constructor15 = ComposeUiNode.INSTANCE.getConstructor();
                int i25 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function24 = constructor15;
                    $composer.createNode(function24);
                } else {
                    function24 = constructor15;
                    $composer.useNode();
                }
                Composer composerM3652constructorimpl15 = Updater.m3652constructorimpl($composer);
                Updater.m3659setimpl(composerM3652constructorimpl15, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl15, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl15.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl15.rememberedValue(), Integer.valueOf(currentCompositeKeyHash15))) {
                    composerM3652constructorimpl15.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash15));
                    composerM3652constructorimpl15.apply(Integer.valueOf(currentCompositeKeyHash15), setCompositeKeyHash9);
                }
                Updater.m3659setimpl(composerM3652constructorimpl15, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                int i26 = (i25 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i27 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -2059085801, "C307@13983L432,313@14464L39,316@14705L10,314@14552L570:PandalDetailDialog.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(StarKt.getStar(Icons.Filled.INSTANCE), "Must Visit", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), androidx.compose.ui.graphics.ColorKt.Color(ColorKt.isAppDarkTheme() ? 4294948611L : 4290796032L), $composer, 432, 0);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(3)), $composer, 6);
                TextKt.m2693Text4IGK_g("Must Visit", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), androidx.compose.ui.graphics.ColorKt.Color(ColorKt.isAppDarkTheme() ? 4294948611L : 4290007817L), TextUnitKt.getSp(9.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer, 6, 0, 65534);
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
            } else {
                $composer.startReplaceGroup(321501444);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            TextKt.m2693Text4IGK_g("DURGA PUJA " + $pandal.getTrailType().getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(10), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), $composer, 0, 0, 65534);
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
            ComposerKt.sourceInformationMarkerStart($composer, -605673136, "CC(remember):PandalDetailDialog.kt#9igjgp");
            boolean zChangedInstance5 = $composer.changedInstance($coroutineScope) | $composer.changed($onDismiss);
            Object objRememberedValue3 = $composer.rememberedValue();
            if (zChangedInstance5 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$25$lambda$24$lambda$23($coroutineScope, $onDismiss, $isDialogVisible$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            IconButtonKt.IconButton((Function0) obj, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoCardMatteElevated(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape()), "close_pandal_detail_button"), false, null, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.getLambda$1719798239$app(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Composer composer2 = $composer;
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), composer2, 6);
            TextKt.m2693Text4IGK_g($pandal.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineSmall(), ColorKt.getTextPrimary(), TextUnitKt.getSp(20), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(26), null, null, null, 0, 0, null, 16646136, null), composer2, 0, 0, 65534);
            if ($pandal.getHighlight() != null) {
                composer2.startReplaceGroup(1352476223);
                ComposerKt.sourceInformation(composer2, "369@17204L40,370@17269L818");
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
                Modifier modifierM671paddingVpY3zN5 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), androidx.compose.ui.graphics.ColorKt.Color(584677126), null, 2, null), Dp.m6622constructorimpl(1), androidx.compose.ui.graphics.ColorKt.Color(869889798), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(8))), Dp.m6622constructorimpl(10), Dp.m6622constructorimpl(5));
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash16 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap10 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer2, modifierM671paddingVpY3zN5);
                Function0<ComposeUiNode> constructor16 = ComposeUiNode.INSTANCE.getConstructor();
                int i28 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function22 = constructor16;
                    composer2.createNode(function22);
                } else {
                    function22 = constructor16;
                    composer2.useNode();
                }
                Composer composerM3652constructorimpl16 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl16, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl16, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3652constructorimpl16.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl16.rememberedValue(), Integer.valueOf(currentCompositeKeyHash16))) {
                    composerM3652constructorimpl16.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash16));
                    composerM3652constructorimpl16.apply(Integer.valueOf(currentCompositeKeyHash16), setCompositeKeyHash10);
                }
                Updater.m3659setimpl(composerM3652constructorimpl16, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                int i29 = (i28 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                int i30 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1402206655, "C379@17791L10,377@17674L387:PandalDetailDialog.kt#qonjpd");
                TextKt.m2693Text4IGK_g($pandal.getHighlight(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getFestiveGold(), TextUnitKt.getSp(11.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            } else {
                composer2.startReplaceGroup(1335405794);
            }
            composer2.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), composer2, 6);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash17 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap11 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
            Function0<ComposeUiNode> constructor17 = ComposeUiNode.INSTANCE.getConstructor();
            int i31 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function7 = constructor17;
                composer2.createNode(function7);
            } else {
                function7 = constructor17;
                composer2.useNode();
            }
            Composer composerM3652constructorimpl17 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl17, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl17, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl17.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl17.rememberedValue(), Integer.valueOf(currentCompositeKeyHash17))) {
                composerM3652constructorimpl17.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash17));
                composerM3652constructorimpl17.apply(Integer.valueOf(currentCompositeKeyHash17), setCompositeKeyHash11);
            }
            Updater.m3659setimpl(composerM3652constructorimpl17, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
            int i32 = (i31 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i33 = ((54 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -557590297, "C395@18450L252,401@18727L294,407@19046L295,413@19366L259:PandalDetailDialog.kt#qonjpd");
            DetailSpecSquircle(PlaceKt.getPlace(Icons.Filled.INSTANCE), "Zone", $pandal.getZone(), RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 48, 0);
            ImageVector subway = SubwayKt.getSubway(Icons.Filled.INSTANCE);
            String metroNear = $pandal.getMetroNear();
            if (metroNear == null || (strReplace$default = StringsKt.replace$default(metroNear, " Metro", "", false, 4, (Object) null)) == null) {
                strReplace$default = "Direct";
            }
            DetailSpecSquircle(subway, "Metro", strReplace$default, RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 48, 0);
            DetailSpecSquircle(StarKt.getStar(Icons.Filled.INSTANCE), "Status", $pandal.isHighlyRated() ? "Must Visit" : "Popular", RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 48, 0);
            DetailSpecSquircle(TempleHinduKt.getTempleHindu(Icons.Filled.INSTANCE), "Entry", "Free Pass", RowScope.weight$default(rowScope2, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(14)), composer2, 6);
            Modifier modifierM670padding3ABfNKs = PaddingKt.m670padding3ABfNKs(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), Dp.m6622constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash18 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap12 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer2, modifierM670padding3ABfNKs);
            Function0<ComposeUiNode> constructor18 = ComposeUiNode.INSTANCE.getConstructor();
            int i34 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function8 = constructor18;
                composer2.createNode(function8);
            } else {
                function8 = constructor18;
                composer2.useNode();
            }
            Composer composerM3652constructorimpl18 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl18, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl18, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl18.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl18.rememberedValue(), Integer.valueOf(currentCompositeKeyHash18))) {
                composerM3652constructorimpl18.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash18));
                composerM3652constructorimpl18.apply(Integer.valueOf(currentCompositeKeyHash18), setCompositeKeyHash12);
            }
            Updater.m3659setimpl(composerM3652constructorimpl18, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
            int i35 = (i34 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
            int i36 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -60197842, "C432@20178L2002:PandalDetailDialog.kt#qonjpd");
            Arrangement.Vertical verticalM550spacedBy0680j_4 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier5 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash19 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap13 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composer2, modifier5);
            Function0<ComposeUiNode> constructor19 = ComposeUiNode.INSTANCE.getConstructor();
            int i37 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function9 = constructor19;
                composer2.createNode(function9);
            } else {
                function9 = constructor19;
                composer2.useNode();
            }
            Composer composerM3652constructorimpl19 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl19, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl19, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl19.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl19.rememberedValue(), Integer.valueOf(currentCompositeKeyHash19))) {
                composerM3652constructorimpl19.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash19));
                composerM3652constructorimpl19.apply(Integer.valueOf(currentCompositeKeyHash19), setCompositeKeyHash13);
            }
            Updater.m3659setimpl(composerM3652constructorimpl19, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
            int i38 = (i37 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i39 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -39371659, "C433@20265L963,451@21258L896:PandalDetailDialog.kt#qonjpd");
            Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier6 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically5, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash20 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap14 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composer2, modifier6);
            Function0<ComposeUiNode> constructor20 = ComposeUiNode.INSTANCE.getConstructor();
            int i40 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function10 = constructor20;
                composer2.createNode(function10);
            } else {
                function10 = constructor20;
                composer2.useNode();
            }
            Composer composerM3652constructorimpl20 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl20, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl20, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl20.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl20.rememberedValue(), Integer.valueOf(currentCompositeKeyHash20))) {
                composerM3652constructorimpl20.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash20));
                composerM3652constructorimpl20.apply(Integer.valueOf(currentCompositeKeyHash20), setCompositeKeyHash14);
            }
            Updater.m3659setimpl(composerM3652constructorimpl20, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
            int i41 = (i40 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            int i42 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 2111654443, "C434@20351L308,440@20692L39,443@20908L10,441@20764L434:PandalDetailDialog.kt#qonjpd");
            IconKt.m2150Iconww6aTOc(PlaceKt.getPlace(Icons.Filled.INSTANCE), "Location", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), ColorKt.getEmberOrangeBright(), composer2, 3504, 0);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
            TextKt.m2693Text4IGK_g("Location: " + $pandal.getZone() + ", Kolkata", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextPrimary(), TextUnitKt.getSp(12.5d), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 0, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier7 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically6, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash21 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap15 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer2, modifier7);
            Function0<ComposeUiNode> constructor21 = ComposeUiNode.INSTANCE.getConstructor();
            int i43 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function11 = constructor21;
                composer2.createNode(function11);
            } else {
                function11 = constructor21;
                composer2.useNode();
            }
            Composer composerM3652constructorimpl21 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl21, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl21, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl21.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl21.rememberedValue(), Integer.valueOf(currentCompositeKeyHash21))) {
                composerM3652constructorimpl21.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash21));
                composerM3652constructorimpl21.apply(Integer.valueOf(currentCompositeKeyHash21), setCompositeKeyHash15);
            }
            Updater.m3659setimpl(composerM3652constructorimpl21, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
            int i44 = (i43 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
            int i45 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 455949509, "C452@21344L308,458@21685L39,461@21906L10,459@21757L367:PandalDetailDialog.kt#qonjpd");
            IconKt.m2150Iconww6aTOc(SubwayKt.getSubway(Icons.Filled.INSTANCE), "Transit", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), ColorKt.getEmberOrangeBright(), composer2, 3504, 0);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
            TextKt.m2693Text4IGK_g("Transit: Auto / Metro accessible trail", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp((int) r1), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), composer2, 6, 0, 65534);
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
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(12)), composer2, 6);
            Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m670padding3ABfNKs(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), Dp.m6622constructorimpl(12)), "detail_toilet_section_" + $pandal.getId());
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash22 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap16 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag2);
            Function0<ComposeUiNode> constructor22 = ComposeUiNode.INSTANCE.getConstructor();
            int i46 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function12 = constructor22;
                composer2.createNode(function12);
            } else {
                function12 = constructor22;
                composer2.useNode();
            }
            Composer composerM3652constructorimpl22 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl22, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl22, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl22.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl22.rememberedValue(), Integer.valueOf(currentCompositeKeyHash22))) {
                composerM3652constructorimpl22.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash22));
                composerM3652constructorimpl22.apply(Integer.valueOf(currentCompositeKeyHash22), setCompositeKeyHash16);
            }
            Updater.m3659setimpl(composerM3652constructorimpl22, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
            int i47 = (i46 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
            int i48 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 726207189, "C482@22816L3756:PandalDetailDialog.kt#qonjpd");
            Arrangement.Vertical verticalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier8 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash23 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap17 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composer2, modifier8);
            Function0<ComposeUiNode> constructor23 = ComposeUiNode.INSTANCE.getConstructor();
            int i49 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function13 = constructor23;
                composer2.createNode(function13);
            } else {
                function13 = constructor23;
                composer2.useNode();
            }
            Composer composerM3652constructorimpl23 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl23, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl23, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl23.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl23.rememberedValue(), Integer.valueOf(currentCompositeKeyHash23))) {
                composerM3652constructorimpl23.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash23));
                composerM3652constructorimpl23.apply(Integer.valueOf(currentCompositeKeyHash23), setCompositeKeyHash17);
            }
            Updater.m3659setimpl(composerM3652constructorimpl23, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
            int i50 = (i49 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            int i51 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 747033372, "C483@22903L1493,512@24558L10,510@24426L390,527@25422L192,521@24957L85,520@24907L1639:PandalDetailDialog.kt#qonjpd");
            Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier9 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically7, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash24 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap18 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composer2, modifier9);
            Function0<ComposeUiNode> constructor24 = ComposeUiNode.INSTANCE.getConstructor();
            int i52 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function14 = constructor24;
                composer2.createNode(function14);
            } else {
                function14 = constructor24;
                composer2.useNode();
            }
            Composer composerM3652constructorimpl24 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl24, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl24, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl24.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl24.rememberedValue(), Integer.valueOf(currentCompositeKeyHash24))) {
                composerM3652constructorimpl24.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash24));
                composerM3652constructorimpl24.apply(Integer.valueOf(currentCompositeKeyHash24), setCompositeKeyHash18);
            }
            Updater.m3659setimpl(composerM3652constructorimpl24, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
            int i53 = (i52 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
            int i54 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -1396945766, "C484@22989L837,499@23859L39,502@24075L10,500@23931L435:PandalDetailDialog.kt#qonjpd");
            Modifier modifierM236borderxT4_qwU2 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(28)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoCardMatteElevated(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash25 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap19 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composer2, modifierM236borderxT4_qwU2);
            Function0<ComposeUiNode> constructor25 = ComposeUiNode.INSTANCE.getConstructor();
            int i55 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function15 = constructor25;
                composer2.createNode(function15);
            } else {
                function15 = constructor25;
                composer2.useNode();
            }
            Composer composerM3652constructorimpl25 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl25, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl25, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl25.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl25.rememberedValue(), Integer.valueOf(currentCompositeKeyHash25))) {
                composerM3652constructorimpl25.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash25));
                composerM3652constructorimpl25.apply(Integer.valueOf(currentCompositeKeyHash25), setCompositeKeyHash19);
            }
            Updater.m3659setimpl(composerM3652constructorimpl25, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
            int i56 = (i55 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
            int i57 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 381869341, "C492@23468L324:PandalDetailDialog.kt#qonjpd");
            IconKt.m2150Iconww6aTOc(WcKt.getWc(Icons.Filled.INSTANCE), "Toilets", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), ColorKt.getEmberOrangeBright(), composer2, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
            TextKt.m2693Text4IGK_g("Nearby Public Toilets & Washrooms", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            TextKt.m2693Text4IGK_g($pandal.getEffectiveToiletInfo(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(17), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
            Modifier modifierTestTag3 = TestTagKt.testTag(BorderKt.m236borderxT4_qwU(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(38)), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10))), "detail_toilet_map_btn");
            ButtonColors buttonColorsM1809buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getAutoCardMatteElevated(), ColorKt.getEmberOrangeBright(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12);
            RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10));
            PaddingValues paddingValuesM664PaddingValuesYgX7TsA = PaddingKt.m664PaddingValuesYgX7TsA(Dp.m6622constructorimpl(12), Dp.m6622constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart(composer2, 439802017, "CC(remember):PandalDetailDialog.kt#9igjgp");
            boolean zChangedInstance6 = composer2.changedInstance($context) | composer2.changed($pandal);
            Object objRememberedValue4 = composer2.rememberedValue();
            if (zChangedInstance6) {
                modifier = modifierTestTag3;
            } else {
                modifier = modifierTestTag3;
                if (objRememberedValue4 != Composer.INSTANCE.getEmpty()) {
                    obj2 = objRememberedValue4;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.Button((Function0) obj2, modifier, false, roundedCornerShapeM953RoundedCornerShape0680j_4, buttonColorsM1809buttonColorsro_MJ88, null, null, paddingValuesM664PaddingValuesYgX7TsA, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.m6982getLambda$1634556708$app(), composer2, 817889280, 356);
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
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), composer2, 6);
                Modifier modifierTestTag4 = TestTagKt.testTag(PaddingKt.m670padding3ABfNKs(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), Dp.m6622constructorimpl(12)), "detail_restaurant_section_" + $pandal.getId());
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap20 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier20 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i58 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function16 = constructor;
                    composer2.createNode(function16);
                } else {
                    function16 = constructor;
                    composer2.useNode();
                }
                composerM3652constructorimpl = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap20, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash20 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash20);
                }
                Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier20, ComposeUiNode.INSTANCE.getSetModifier());
                int i59 = (i58 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                int i60 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1512558342, "C562@27225L3772:PandalDetailDialog.kt#qonjpd");
                Arrangement.Vertical verticalM550spacedBy0680j_6 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                Modifier modifier10 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_6, Alignment.INSTANCE.getStart(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap21 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier21 = ComposedModifierKt.materializeModifier(composer2, modifier10);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i61 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function17 = constructor2;
                    composer2.createNode(function17);
                } else {
                    function17 = constructor2;
                    composer2.useNode();
                }
                composerM3652constructorimpl2 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap21, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash21 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash21);
                }
                Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier21, ComposeUiNode.INSTANCE.getSetModifier());
                int i62 = (i61 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i63 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1533384525, "C563@27312L1500,592@28978L10,590@28842L394,607@29854L186,601@29381L89,600@29331L1640:PandalDetailDialog.kt#qonjpd");
                Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                Modifier modifier11 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically8, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier22 = ComposedModifierKt.materializeModifier(composer2, modifier11);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i64 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function18 = constructor3;
                    composer2.createNode(function18);
                } else {
                    function18 = constructor3;
                    composer2.useNode();
                }
                composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyRowMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash22 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash22);
                }
                Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
                int i65 = (i64 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                int i66 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -610594892, "C564@27398L843,579@28274L39,582@28491L10,580@28346L436:PandalDetailDialog.kt#qonjpd");
                Modifier modifierM236borderxT4_qwU3 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(28)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoCardMatteElevated(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap23 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier23 = ComposedModifierKt.materializeModifier(composer2, modifierM236borderxT4_qwU3);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i67 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function19 = constructor4;
                    composer2.createNode(function19);
                } else {
                    function19 = constructor4;
                    composer2.useNode();
                }
                composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap23, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash23 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash23);
                }
                Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier23, ComposeUiNode.INSTANCE.getSetModifier());
                int i68 = (i67 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                int i69 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1168220184, "C572@27877L330:PandalDetailDialog.kt#qonjpd");
                IconKt.m2150Iconww6aTOc(RestaurantKt.getRestaurant(Icons.Filled.INSTANCE), "Restaurants", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), ColorKt.getFestiveGold(), composer2, 432, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
                TextKt.m2693Text4IGK_g("Nearby Restaurants & Food Hotspots", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TextKt.m2693Text4IGK_g($pandal.getEffectiveRestaurantInfo(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(17), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
                Modifier modifierTestTag5 = TestTagKt.testTag(BorderKt.m236borderxT4_qwU(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(38)), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10))), "detail_restaurant_map_btn");
                ButtonColors buttonColorsM1809buttonColorsro_MJ89 = ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getAutoCardMatteElevated(), ColorKt.getFestiveGold(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 12);
                RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10));
                PaddingValues paddingValuesM664PaddingValuesYgX7TsA2 = PaddingKt.m664PaddingValuesYgX7TsA(Dp.m6622constructorimpl(12), Dp.m6622constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart(composer2, 1296452644, "CC(remember):PandalDetailDialog.kt#9igjgp");
                zChangedInstance = composer2.changedInstance($context) | composer2.changed($pandal);
                Object objRememberedValue5 = composer2.rememberedValue();
                if (!zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    obj3 = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$43$lambda$42$lambda$41$lambda$40($context, $pandal);
                        }
                    };
                    composer2.updateRememberedValue(obj3);
                } else {
                    obj3 = objRememberedValue5;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.Button((Function0) obj3, modifierTestTag5, false, roundedCornerShapeM953RoundedCornerShape0680j_5, buttonColorsM1809buttonColorsro_MJ89, null, null, paddingValuesM664PaddingValuesYgX7TsA2, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.getLambda$1740632635$app(), composer2, 817889280, 356);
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
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Vertical verticalM550spacedBy0680j_7 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_7, Alignment.INSTANCE.getStart(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap24 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier24 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default3);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i70 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function20 = constructor5;
                    composer2.createNode(function20);
                } else {
                    function20 = constructor5;
                    composer2.useNode();
                }
                composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
                Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap24, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash24 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash24);
                }
                Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier24, ComposeUiNode.INSTANCE.getSetModifier());
                int i71 = (i70 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i72 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1015190040, "C649@32025L206,654@32321L661,638@31426L1556,680@33697L176,670@33135L56,669@33089L1474:PandalDetailDialog.kt#qonjpd");
                Modifier modifierM701height3ABfNKs = SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(46));
                float fM6622constructorimpl = Dp.m6622constructorimpl(1);
                if ($isVisited) {
                    autoControlBorder = ColorKt.getVisitedGreen();
                } else {
                    autoControlBorder = ColorKt.getAutoControlBorder();
                }
                Modifier modifierTestTag6 = TestTagKt.testTag(BorderKt.m236borderxT4_qwU(modifierM701height3ABfNKs, fM6622constructorimpl, autoControlBorder, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), "detail_toggle_visited_button");
                ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
                long jPandalDetailDialog$lambda$8 = PandalDetailDialog$lambda$8($visitedButtonBg$delegate);
                if ($isVisited) {
                    textPrimary = androidx.compose.ui.graphics.ColorKt.Color(4279181351L);
                } else {
                    textPrimary = ColorKt.getTextPrimary();
                }
                ButtonKt.Button($onToggleVisited, modifierTestTag6, false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), buttonDefaults.m1809buttonColorsro_MJ88(jPandalDetailDialog$lambda$8, textPrimary, 0L, 0L, composer2, ButtonDefaults.$stable << 12, 12), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(37472794, true, new Function3() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj5, Object obj6, Object obj7) {
                        return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$47$lambda$44($isVisited, (RowScope) obj5, (Composer) obj6, ((Integer) obj7).intValue());
                    }
                }, composer2, 54), composer2, 805306368, 484);
                Modifier modifierTestTag7 = TestTagKt.testTag(BorderKt.m238borderziNgDLE(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(48)), Dp.m6622constructorimpl(1), ColorKt.getGlassSpecularBorderBrush(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(24))), "detail_navigate_button");
                ButtonColors buttonColorsM1809buttonColorsro_MJ810 = ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getPillButtonBackground(), ColorKt.getPillButtonText(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12);
                RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(24));
                ComposerKt.sourceInformationMarkerStart(composer2, 1418272994, "CC(remember):PandalDetailDialog.kt#9igjgp");
                zChangedInstance2 = composer2.changedInstance($context) | composer2.changed($pandal);
                objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$47$lambda$46$lambda$45($context, $pandal);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.Button((Function0) objRememberedValue, modifierTestTag7, false, roundedCornerShapeM953RoundedCornerShape0680j_6, buttonColorsM1809buttonColorsro_MJ810, null, null, null, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.getLambda$887409603$app(), composer2, 805306368, 484);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), composer2, 6);
                if ($onOpenLiveMap != null) {
                    composer2.startReplaceGroup(1369918931);
                    ComposerKt.sourceInformation(composer2, "711@35163L171,704@34776L1180,729@35982L41");
                    composer2 = composer2;
                    ButtonKt.Button($onOpenLiveMap, TestTagKt.testTag(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(44)), "detail_live_map_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.getLambda$1150937662$app(), composer2, 805306416, 484);
                    SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), composer2, 6);
                } else {
                    composer2.startReplaceGroup(1335405794);
                }
                composer2.endReplaceGroup();
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalM550spacedBy0680j_5 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
                composer = composer2;
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap25 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier25 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default4);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int i73 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function21 = constructor6;
                    composer.createNode(function21);
                } else {
                    function21 = constructor6;
                    composer.useNode();
                }
                composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer);
                Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyRowMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap25, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash25 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3652constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash25);
                }
                Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier25, ComposeUiNode.INSTANCE.getSetModifier());
                int i74 = (i73 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
                int i75 = ((54 >> 6) & 112) | 6;
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 228842913, "C739@36425L56,746@36892L175,738@36379L1171,762@37662L62,769@38137L169,761@37616L1225:PandalDetailDialog.kt#qonjpd");
                ComposerKt.sourceInformationMarkerStart(composer, 700117756, "CC(remember):PandalDetailDialog.kt#9igjgp");
                zChangedInstance3 = composer.changedInstance($context) | composer.changed($pandal);
                objRememberedValue2 = composer.rememberedValue();
                if (!zChangedInstance3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$52$lambda$49$lambda$48($context, $pandal);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.Button((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(42)), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10))), "detail_map_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getAutoControlMatte(), ColorKt.getEmberOrangeBright(), 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.m6981getLambda$1632181388$app(), composer, 805306368, 484);
                ComposerKt.sourceInformationMarkerStart(composer, 700157346, "CC(remember):PandalDetailDialog.kt#9igjgp");
                zChangedInstance4 = composer.changedInstance($context) | composer.changed($pandal);
                Object objRememberedValue6 = composer.rememberedValue();
                if (!zChangedInstance4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    obj4 = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50($context, $pandal);
                        }
                    };
                    composer.updateRememberedValue(obj4);
                } else {
                    obj4 = objRememberedValue6;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.Button((Function0) obj4, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope3, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(42)), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10))), "detail_share_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getAutoControlMatte(), ColorKt.getTextPrimary(), 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 6, 12), null, null, null, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.getLambda$812458397$app(), composer, 805306368, 484);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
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
            obj2 = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$37$lambda$36$lambda$35$lambda$34($context, $pandal);
                }
            };
            composer2.updateRememberedValue(obj2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ButtonKt.Button((Function0) obj2, modifier, false, roundedCornerShapeM953RoundedCornerShape0680j_4, buttonColorsM1809buttonColorsro_MJ88, null, null, paddingValuesM664PaddingValuesYgX7TsA, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.m6982getLambda$1634556708$app(), composer2, 817889280, 356);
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
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), composer2, 6);
            Modifier modifierTestTag8 = TestTagKt.testTag(PaddingKt.m670padding3ABfNKs(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getAutoControlMatte(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), Dp.m6622constructorimpl(12)), "detail_restaurant_section_" + $pandal.getId());
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap26 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier26 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag8);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i510 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function16 = constructor;
                composer2.createNode(function16);
            } else {
                function16 = constructor;
                composer2.useNode();
            }
            composerM3652constructorimpl = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap26, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash26 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl.getInserting()) {
            }
            composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash26);
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier26, ComposeUiNode.INSTANCE.getSetModifier());
            int i511 = (i510 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
            int i610 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1512558342, "C562@27225L3772:PandalDetailDialog.kt#qonjpd");
            Arrangement.Vertical verticalM550spacedBy0680j_8 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier12 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_8, Alignment.INSTANCE.getStart(), composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap27 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier27 = ComposedModifierKt.materializeModifier(composer2, modifier12);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i611 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function17 = constructor2;
                composer2.createNode(function17);
            } else {
                function17 = constructor2;
                composer2.useNode();
            }
            composerM3652constructorimpl2 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap27, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash27 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl2.getInserting()) {
            }
            composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash27);
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier27, ComposeUiNode.INSTANCE.getSetModifier());
            int i612 = (i611 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            int i613 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1533384525, "C563@27312L1500,592@28978L10,590@28842L394,607@29854L186,601@29381L89,600@29331L1640:PandalDetailDialog.kt#qonjpd");
            Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            Modifier modifier13 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically9, composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap28 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier28 = ComposedModifierKt.materializeModifier(composer2, modifier13);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i614 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function18 = constructor3;
                composer2.createNode(function18);
            } else {
                function18 = constructor3;
                composer2.useNode();
            }
            composerM3652constructorimpl3 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl3, measurePolicyRowMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl3, currentCompositionLocalMap28, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash28 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl3.getInserting()) {
            }
            composerM3652constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3652constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash28);
            Updater.m3659setimpl(composerM3652constructorimpl3, modifierMaterializeModifier28, ComposeUiNode.INSTANCE.getSetModifier());
            int i615 = (i614 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
            int i616 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -610594892, "C564@27398L843,579@28274L39,582@28491L10,580@28346L436:PandalDetailDialog.kt#qonjpd");
            Modifier modifierM236borderxT4_qwU4 = BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(28)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getAutoCardMatteElevated(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.getCircleShape());
            Alignment center4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap29 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier29 = ComposedModifierKt.materializeModifier(composer2, modifierM236borderxT4_qwU4);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i617 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function19 = constructor4;
                composer2.createNode(function19);
            } else {
                function19 = constructor4;
                composer2.useNode();
            }
            composerM3652constructorimpl4 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl4, currentCompositionLocalMap29, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash29 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl4.getInserting()) {
            }
            composerM3652constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
            composerM3652constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash29);
            Updater.m3659setimpl(composerM3652constructorimpl4, modifierMaterializeModifier29, ComposeUiNode.INSTANCE.getSetModifier());
            int i618 = (i617 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
            int i619 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1168220184, "C572@27877L330:PandalDetailDialog.kt#qonjpd");
            IconKt.m2150Iconww6aTOc(RestaurantKt.getRestaurant(Icons.Filled.INSTANCE), "Restaurants", SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(15)), ColorKt.getFestiveGold(), composer2, 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), composer2, 6);
            TextKt.m2693Text4IGK_g("Nearby Restaurants & Food Hotspots", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), ColorKt.getTextPrimary(), TextUnitKt.getSp(13), FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), composer2, 6, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            TextKt.m2693Text4IGK_g($pandal.getEffectiveRestaurantInfo(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(17), null, null, null, 0, 0, null, 16646140, null), composer2, 0, 0, 65534);
            Modifier modifierTestTag9 = TestTagKt.testTag(BorderKt.m236borderxT4_qwU(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(38)), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10))), "detail_restaurant_map_btn");
            ButtonColors buttonColorsM1809buttonColorsro_MJ811 = ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getAutoCardMatteElevated(), ColorKt.getFestiveGold(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 12);
            RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_7 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10));
            PaddingValues paddingValuesM664PaddingValuesYgX7TsA3 = PaddingKt.m664PaddingValuesYgX7TsA(Dp.m6622constructorimpl(12), Dp.m6622constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart(composer2, 1296452644, "CC(remember):PandalDetailDialog.kt#9igjgp");
            zChangedInstance = composer2.changedInstance($context) | composer2.changed($pandal);
            Object objRememberedValue7 = composer2.rememberedValue();
            if (zChangedInstance) {
                obj3 = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$43$lambda$42$lambda$41$lambda$40($context, $pandal);
                    }
                };
                composer2.updateRememberedValue(obj3);
            } else {
                obj3 = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$43$lambda$42$lambda$41$lambda$40($context, $pandal);
                    }
                };
                composer2.updateRememberedValue(obj3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ButtonKt.Button((Function0) obj3, modifierTestTag9, false, roundedCornerShapeM953RoundedCornerShape0680j_7, buttonColorsM1809buttonColorsro_MJ811, null, null, paddingValuesM664PaddingValuesYgX7TsA3, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.getLambda$1740632635$app(), composer2, 817889280, 356);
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
            Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Vertical verticalM550spacedBy0680j_9 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(verticalM550spacedBy0680j_9, Alignment.INSTANCE.getStart(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap210 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier210 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default5);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int i76 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function20 = constructor5;
                composer2.createNode(function20);
            } else {
                function20 = constructor5;
                composer2.useNode();
            }
            composerM3652constructorimpl5 = Updater.m3652constructorimpl(composer2);
            Updater.m3659setimpl(composerM3652constructorimpl5, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl5, currentCompositionLocalMap210, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash210 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl5.getInserting()) {
            }
            composerM3652constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
            composerM3652constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash210);
            Updater.m3659setimpl(composerM3652constructorimpl5, modifierMaterializeModifier210, ComposeUiNode.INSTANCE.getSetModifier());
            int i77 = (i76 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
            int i78 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1015190040, "C649@32025L206,654@32321L661,638@31426L1556,680@33697L176,670@33135L56,669@33089L1474:PandalDetailDialog.kt#qonjpd");
            Modifier modifierM701height3ABfNKs2 = SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(46));
            float fM6622constructorimpl2 = Dp.m6622constructorimpl(1);
            if ($isVisited) {
                autoControlBorder = ColorKt.getVisitedGreen();
            } else {
                autoControlBorder = ColorKt.getAutoControlBorder();
            }
            Modifier modifierTestTag10 = TestTagKt.testTag(BorderKt.m236borderxT4_qwU(modifierM701height3ABfNKs2, fM6622constructorimpl2, autoControlBorder, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), "detail_toggle_visited_button");
            ButtonDefaults buttonDefaults2 = ButtonDefaults.INSTANCE;
            long jPandalDetailDialog$lambda$9 = PandalDetailDialog$lambda$8($visitedButtonBg$delegate);
            if ($isVisited) {
                textPrimary = androidx.compose.ui.graphics.ColorKt.Color(4279181351L);
            } else {
                textPrimary = ColorKt.getTextPrimary();
            }
            ButtonKt.Button($onToggleVisited, modifierTestTag10, false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), buttonDefaults2.m1809buttonColorsro_MJ88(jPandalDetailDialog$lambda$9, textPrimary, 0L, 0L, composer2, ButtonDefaults.$stable << 12, 12), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(37472794, true, new Function3() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj5, Object obj6, Object obj7) {
                    return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$47$lambda$44($isVisited, (RowScope) obj5, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, composer2, 54), composer2, 805306368, 484);
            Modifier modifierTestTag11 = TestTagKt.testTag(BorderKt.m238borderziNgDLE(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(48)), Dp.m6622constructorimpl(1), ColorKt.getGlassSpecularBorderBrush(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(24))), "detail_navigate_button");
            ButtonColors buttonColorsM1809buttonColorsro_MJ812 = ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getPillButtonBackground(), ColorKt.getPillButtonText(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12);
            RoundedCornerShape roundedCornerShapeM953RoundedCornerShape0680j_8 = RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(24));
            ComposerKt.sourceInformationMarkerStart(composer2, 1418272994, "CC(remember):PandalDetailDialog.kt#9igjgp");
            zChangedInstance2 = composer2.changedInstance($context) | composer2.changed($pandal);
            objRememberedValue = composer2.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$47$lambda$46$lambda$45($context, $pandal);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$47$lambda$46$lambda$45($context, $pandal);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ButtonKt.Button((Function0) objRememberedValue, modifierTestTag11, false, roundedCornerShapeM953RoundedCornerShape0680j_8, buttonColorsM1809buttonColorsro_MJ812, null, null, null, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.getLambda$887409603$app(), composer2, 805306368, 484);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), composer2, 6);
            if ($onOpenLiveMap != null) {
                composer2.startReplaceGroup(1369918931);
                ComposerKt.sourceInformation(composer2, "711@35163L171,704@34776L1180,729@35982L41");
                composer2 = composer2;
                ButtonKt.Button($onOpenLiveMap, TestTagKt.testTag(SizeKt.m701height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6622constructorimpl(44)), "detail_live_map_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getEmberOrangePrimary(), Color.INSTANCE.m4196getWhite0d7_KjU(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.getLambda$1150937662$app(), composer2, 805306416, 484);
                SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(10)), composer2, 6);
            } else {
                composer2.startReplaceGroup(1335405794);
            }
            composer2.endReplaceGroup();
            Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalM550spacedBy0680j_6 = Arrangement.INSTANCE.m550spacedBy0680j_4(Dp.m6622constructorimpl(8));
            composer = composer2;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(horizontalM550spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap211 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier211 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default6);
            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int i79 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function21 = constructor6;
                composer.createNode(function21);
            } else {
                function21 = constructor6;
                composer.useNode();
            }
            composerM3652constructorimpl6 = Updater.m3652constructorimpl(composer);
            Updater.m3659setimpl(composerM3652constructorimpl6, measurePolicyRowMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl6, currentCompositionLocalMap211, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash211 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3652constructorimpl6.getInserting()) {
            }
            composerM3652constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
            composerM3652constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash211);
            Updater.m3659setimpl(composerM3652constructorimpl6, modifierMaterializeModifier211, ComposeUiNode.INSTANCE.getSetModifier());
            int i710 = (i79 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -407918630, "C100@5047L9:Row.kt#2w3rfo");
            int i711 = ((54 >> 6) & 112) | 6;
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 228842913, "C739@36425L56,746@36892L175,738@36379L1171,762@37662L62,769@38137L169,761@37616L1225:PandalDetailDialog.kt#qonjpd");
            ComposerKt.sourceInformationMarkerStart(composer, 700117756, "CC(remember):PandalDetailDialog.kt#9igjgp");
            zChangedInstance3 = composer.changedInstance($context) | composer.changed($pandal);
            objRememberedValue2 = composer.rememberedValue();
            if (!zChangedInstance3) {
            }
            objRememberedValue2 = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$52$lambda$49$lambda$48($context, $pandal);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) objRememberedValue2, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope4, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(42)), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10))), "detail_map_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getAutoControlMatte(), ColorKt.getEmberOrangeBright(), 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.m6981getLambda$1632181388$app(), composer, 805306368, 484);
            ComposerKt.sourceInformationMarkerStart(composer, 700157346, "CC(remember):PandalDetailDialog.kt#9igjgp");
            zChangedInstance4 = composer.changedInstance($context) | composer.changed($pandal);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChangedInstance4) {
            }
            obj4 = new Function0() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PandalDetailDialogKt.PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50($context, $pandal);
                }
            };
            composer.updateRememberedValue(obj4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) obj4, TestTagKt.testTag(BorderKt.m236borderxT4_qwU(SizeKt.m701height3ABfNKs(RowScope.weight$default(rowScope4, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6622constructorimpl(42)), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10))), "detail_share_button"), false, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(10)), ButtonDefaults.INSTANCE.m1809buttonColorsro_MJ88(ColorKt.getAutoControlMatte(), ColorKt.getTextPrimary(), 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 6, 12), null, null, null, null, ComposableSingletons$PandalDetailDialogKt.INSTANCE.getLambda$812458397$app(), composer, 805306368, 484);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    static final Unit PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$25$lambda$24$lambda$23(CoroutineScope $coroutineScope, Function0 $onDismiss, MutableState $isDialogVisible$delegate) {
        PandalDetailDialog$animateDismiss($coroutineScope, $onDismiss, $isDialogVisible$delegate);
        return Unit.INSTANCE;
    }

    static final Unit PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$37$lambda$36$lambda$35$lambda$34(Context $context, PandalItem $pandal) {
        IntentUtils.INSTANCE.openNearbyToilets($context, $pandal.getName() + ", " + $pandal.getZone() + ", Kolkata");
        return Unit.INSTANCE;
    }

    static final Unit PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$43$lambda$42$lambda$41$lambda$40(Context $context, PandalItem $pandal) {
        IntentUtils.INSTANCE.openNearbyRestaurants($context, $pandal.getName() + ", " + $pandal.getZone() + ", Kolkata");
        return Unit.INSTANCE;
    }

    static final Unit PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$47$lambda$44(boolean $isVisited, RowScope Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C655@32351L268,660@32648L39,661@32716L240:PandalDetailDialog.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(37472794, $changed, -1, "com.example.ui.components.PandalDetailDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PandalDetailDialog.kt:655)");
            }
            Icons.Filled filled = Icons.Filled.INSTANCE;
            IconKt.m2150Iconww6aTOc($isVisited ? CheckKt.getCheck(filled) : DirectionsKt.getDirections(filled), (String) null, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(18)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m720width3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(8)), $composer, 6);
            TextKt.m2693Text4IGK_g($isVisited ? "Visited" : "Mark as Visited", (Modifier) null, 0L, TextUnitKt.getSp(13.5d), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$47$lambda$46$lambda$45(Context $context, PandalItem $pandal) {
        IntentUtils.INSTANCE.openGoogleMaps($context, $pandal.getMapQuery());
        return Unit.INSTANCE;
    }

    static final Unit PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$52$lambda$49$lambda$48(Context $context, PandalItem $pandal) {
        IntentUtils.INSTANCE.openGoogleMaps($context, $pandal.getMapQuery());
        return Unit.INSTANCE;
    }

    static final Unit PandalDetailDialog$lambda$56$lambda$55$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50(Context $context, PandalItem $pandal) {
        IntentUtils.INSTANCE.sharePandal($context, $pandal.getName(), $pandal.getZone());
        return Unit.INSTANCE;
    }

    private static final void DetailSpecSquircle(final ImageVector icon, final String label, final String value, Modifier modifier, Composer $composer, final int $changed, final int i) {
        ImageVector imageVector;
        String str;
        final Modifier modifier2;
        Modifier.Companion modifier3;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(823077637);
        ComposerKt.sourceInformation($composer2, "C(DetailSpecSquircle)P(!2,3)800@39184L1354:PandalDetailDialog.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            imageVector = icon;
            $dirty |= $composer2.changed(imageVector) ? 4 : 2;
        } else {
            imageVector = icon;
        }
        if (($changed & 48) == 0) {
            str = label;
            $dirty |= $composer2.changed(str) ? 32 : 16;
        } else {
            str = label;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(value) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (i2 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(823077637, $dirty, -1, "com.example.ui.components.DetailSpecSquircle (PandalDetailDialog.kt:799)");
            }
            Modifier modifierM671paddingVpY3zN4 = PaddingKt.m671paddingVpY3zN4(BorderKt.m236borderxT4_qwU(BackgroundKt.m225backgroundbw27NRU$default(ClipKt.clip(modifier3, RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), ColorKt.getSquircleGlassBg(), null, 2, null), Dp.m6622constructorimpl(1), ColorKt.getAutoControlBorder(), RoundedCornerShapeKt.m953RoundedCornerShape0680j_4(Dp.m6622constructorimpl(12))), Dp.m6622constructorimpl(6), Dp.m6622constructorimpl(10));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifierM671paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((48 << 3) & 112) << 6) & 896) | 6;
            int $dirty2 = $dirty;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer composerM3652constructorimpl = Updater.m3652constructorimpl($composer2);
            Modifier modifier4 = modifier3;
            Updater.m3659setimpl(composerM3652constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3652constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3652constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3659setimpl(composerM3652constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i5 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1996725002, "C808@39494L1038:PandalDetailDialog.kt#qonjpd");
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.Vertical center2 = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo");
            Modifier modifier5 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center2, centerHorizontally, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer2, modifier5);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor2;
                $composer2.createNode(function1);
            } else {
                function1 = constructor2;
                $composer2.useNode();
            }
            Composer composerM3652constructorimpl2 = Updater.m3652constructorimpl($composer2);
            Updater.m3659setimpl(composerM3652constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3659setimpl(composerM3652constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3652constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3652constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3652constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3652constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3659setimpl(composerM3652constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384862393, "C87@4365L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i8 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1345053459, "C812@39643L189,818@39845L40,821@39972L10,819@39898L265,827@40176L40,830@40303L10,828@40229L293:PandalDetailDialog.kt#qonjpd");
            IconKt.m2150Iconww6aTOc(imageVector, str, SizeKt.m715size3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(16)), ColorKt.getEmberOrangeBright(), $composer2, ($dirty2 & 14) | 3456 | ($dirty2 & 112), 0);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(4)), $composer2, 6);
            TextKt.m2693Text4IGK_g(label, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getTextSecondary(), TextUnitKt.getSp(10), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, ($dirty2 >> 3) & 14, 0, 65534);
            SpacerKt.Spacer(SizeKt.m701height3ABfNKs(Modifier.INSTANCE, Dp.m6622constructorimpl(2)), $composer2, 6);
            TextKt.m2693Text4IGK_g(value, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m6101copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), ColorKt.getTextPrimary(), TextUnitKt.getSp(10.5d), FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), $composer2, ($dirty2 >> 6) & 14, 3072, 57342);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.PandalDetailDialogKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PandalDetailDialogKt.DetailSpecSquircle$lambda$60(icon, label, value, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
