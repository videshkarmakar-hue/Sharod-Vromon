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

/* JADX INFO: compiled from: PandalCard.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.components.PandalCardKt$PandalCard$7$1", f = "PandalCard.kt", i = {0}, l = {183}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
final class PandalCardKt$PandalCard$7$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $swipeOffsetX;
    final /* synthetic */ float $swipeThresholdPx;
    final /* synthetic */ View $view;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PandalCardKt$PandalCard$7$1(Function0<Unit> function0, Animatable<Float, AnimationVector1D> animatable, float f, CoroutineScope coroutineScope, View view, Continuation<? super PandalCardKt$PandalCard$7$1> continuation) {
        super(2, continuation);
        this.$onDismiss = function0;
        this.$swipeOffsetX = animatable;
        this.$swipeThresholdPx = f;
        this.$coroutineScope = coroutineScope;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PandalCardKt$PandalCard$7$1 pandalCardKt$PandalCard$7$1 = new PandalCardKt$PandalCard$7$1(this.$onDismiss, this.$swipeOffsetX, this.$swipeThresholdPx, this.$coroutineScope, this.$view, continuation);
        pandalCardKt$PandalCard$7$1.L$0 = obj;
        return pandalCardKt$PandalCard$7$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((PandalCardKt$PandalCard$7$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        PointerInputScope $this$pointerInput = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$onDismiss != null) {
                    final Animatable<Float, AnimationVector1D> animatable = this.$swipeOffsetX;
                    final float f = this.$swipeThresholdPx;
                    final CoroutineScope coroutineScope = this.$coroutineScope;
                    final Function0<Unit> function0 = this.$onDismiss;
                    final View view = this.$view;
                    Function0 function1 = new Function0() { // from class: com.example.ui.components.PandalCardKt$PandalCard$7$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt$PandalCard$7$1.invokeSuspend$lambda$0(animatable, f, coroutineScope, function0, view);
                        }
                    };
                    final CoroutineScope coroutineScope2 = this.$coroutineScope;
                    final Animatable<Float, AnimationVector1D> animatable2 = this.$swipeOffsetX;
                    Function0 function2 = new Function0() { // from class: com.example.ui.components.PandalCardKt$PandalCard$7$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PandalCardKt$PandalCard$7$1.invokeSuspend$lambda$1(coroutineScope2, animatable2);
                        }
                    };
                    final CoroutineScope coroutineScope3 = this.$coroutineScope;
                    final Animatable<Float, AnimationVector1D> animatable3 = this.$swipeOffsetX;
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$pointerInput);
                    this.label = 1;
                    if (DragGestureDetectorKt.detectHorizontalDragGestures$default($this$pointerInput, null, function1, function2, new Function2() { // from class: com.example.ui.components.PandalCardKt$PandalCard$7$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PandalCardKt$PandalCard$7$1.invokeSuspend$lambda$2(coroutineScope3, animatable3, (PointerInputChange) obj, ((Float) obj2).floatValue());
                        }
                    }, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    static final Unit invokeSuspend$lambda$0(Animatable $swipeOffsetX, float $swipeThresholdPx, CoroutineScope $coroutineScope, Function0 $onDismiss, View $view) {
        if (Math.abs(((Number) $swipeOffsetX.getValue()).floatValue()) > $swipeThresholdPx) {
            float targetX = ((Number) $swipeOffsetX.getValue()).floatValue() > 0.0f ? 800.0f : -800.0f;
            BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new PandalCardKt$PandalCard$7$1$1$1($swipeOffsetX, targetX, $onDismiss, $view, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new PandalCardKt$PandalCard$7$1$1$2($swipeOffsetX, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$1(CoroutineScope $coroutineScope, Animatable $swipeOffsetX) {
        BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new PandalCardKt$PandalCard$7$1$2$1($swipeOffsetX, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$2(CoroutineScope $coroutineScope, Animatable $swipeOffsetX, PointerInputChange change, float dragAmount) {
        change.consume();
        BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new PandalCardKt$PandalCard$7$1$3$1($swipeOffsetX, dragAmount, null), 3, null);
        return Unit.INSTANCE;
    }
}
