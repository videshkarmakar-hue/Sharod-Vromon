package com.example.ui.components;

import android.view.View;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InteractiveGoogleMapDialog.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.components.InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1", f = "InteractiveGoogleMapDialog.kt", i = {0}, l = {685}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
final class InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ float $dismissThresholdPx;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $dragOffsetY;
    final /* synthetic */ Function0<Unit> $onClose;
    final /* synthetic */ View $view;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1(Animatable<Float, AnimationVector1D> animatable, float f, CoroutineScope coroutineScope, View view, Function0<Unit> function0, Continuation<? super InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1> continuation) {
        super(2, continuation);
        this.$dragOffsetY = animatable;
        this.$dismissThresholdPx = f;
        this.$coroutineScope = coroutineScope;
        this.$view = view;
        this.$onClose = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1 interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1 = new InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1(this.$dragOffsetY, this.$dismissThresholdPx, this.$coroutineScope, this.$view, this.$onClose, continuation);
        interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1.L$0 = obj;
        return interactiveGoogleMapDialogKt$SelectedPandalMapCard$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        PointerInputScope $this$pointerInput = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final Animatable<Float, AnimationVector1D> animatable = this.$dragOffsetY;
                final float f = this.$dismissThresholdPx;
                final CoroutineScope coroutineScope = this.$coroutineScope;
                final View view = this.$view;
                final Function0<Unit> function0 = this.$onClose;
                Function0 function1 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1.invokeSuspend$lambda$0(animatable, f, coroutineScope, view, function0);
                    }
                };
                final CoroutineScope coroutineScope2 = this.$coroutineScope;
                final Animatable<Float, AnimationVector1D> animatable2 = this.$dragOffsetY;
                Function0 function2 = new Function0() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1.invokeSuspend$lambda$1(coroutineScope2, animatable2);
                    }
                };
                final Animatable<Float, AnimationVector1D> animatable3 = this.$dragOffsetY;
                final CoroutineScope coroutineScope3 = this.$coroutineScope;
                this.L$0 = SpillingKt.nullOutSpilledVariable($this$pointerInput);
                this.label = 1;
                if (DragGestureDetectorKt.detectVerticalDragGestures$default($this$pointerInput, null, function1, function2, new Function2() { // from class: com.example.ui.components.InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1.invokeSuspend$lambda$2(animatable3, coroutineScope3, (PointerInputChange) obj, ((Float) obj2).floatValue());
                    }
                }, this, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$0(Animatable $dragOffsetY, float $dismissThresholdPx, CoroutineScope $coroutineScope, View $view, Function0 $onClose) {
        if (((Number) $dragOffsetY.getValue()).floatValue() > $dismissThresholdPx) {
            BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$1$1($dragOffsetY, $view, $onClose, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$1$2($dragOffsetY, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$1(CoroutineScope $coroutineScope, Animatable $dragOffsetY) {
        BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$2$1($dragOffsetY, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$2(Animatable $dragOffsetY, CoroutineScope $coroutineScope, PointerInputChange change, float dragAmount) {
        if (dragAmount > 0.0f || ((Number) $dragOffsetY.getValue()).floatValue() > 0.0f) {
            change.consume();
            BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new InteractiveGoogleMapDialogKt$SelectedPandalMapCard$3$1$3$1($dragOffsetY, dragAmount, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
