package com.example.ui.components;

import android.view.View;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.runtime.MutableFloatState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CreativeNavigationBar.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.components.CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1", f = "CreativeNavigationBar.kt", i = {0}, l = {271}, m = "invokeSuspend", n = {"prevTimeNanos"}, s = {"L$0"})
final class CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableFloatState $lastSocketXPx$delegate;
    final /* synthetic */ MutableFloatState $socketVelocityPxPerSec$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $socketXAnim;
    final /* synthetic */ float $targetSocketXPx;
    final /* synthetic */ View $view;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1(Animatable<Float, AnimationVector1D> animatable, float f, View view, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, Continuation<? super CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1> continuation) {
        super(2, continuation);
        this.$socketXAnim = animatable;
        this.$targetSocketXPx = f;
        this.$view = view;
        this.$lastSocketXPx$delegate = mutableFloatState;
        this.$socketVelocityPxPerSec$delegate = mutableFloatState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1(this.$socketXAnim, this.$targetSocketXPx, this.$view, this.$lastSocketXPx$delegate, this.$socketVelocityPxPerSec$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final Ref.LongRef prevTimeNanos = new Ref.LongRef();
                Animatable<Float, AnimationVector1D> animatable = this.$socketXAnim;
                Float fBoxFloat = Boxing.boxFloat(this.$targetSocketXPx);
                SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.76f, 380.0f, null, 4, null);
                final MutableFloatState mutableFloatState = this.$lastSocketXPx$delegate;
                final MutableFloatState mutableFloatState2 = this.$socketVelocityPxPerSec$delegate;
                Function1 function1 = new Function1() { // from class: com.example.ui.components.CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CreativeNavigationBarKt$CreativeNavigationBar$3$1$1$1.invokeSuspend$lambda$0(prevTimeNanos, mutableFloatState, mutableFloatState2, (Animatable) obj);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(prevTimeNanos);
                this.label = 1;
                if (animatable.animateTo(fBoxFloat, (4 & 2) != 0 ? animatable.defaultSpringSpec : springSpecSpring$default, (4 & 4) != 0 ? animatable.getVelocity() : null, (4 & 8) != 0 ? null : function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$socketVelocityPxPerSec$delegate.setFloatValue(0.0f);
        try {
            this.$view.performHapticFeedback(4);
        } catch (Exception e) {
        }
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$0(Ref.LongRef $prevTimeNanos, MutableFloatState $lastSocketXPx$delegate, MutableFloatState $socketVelocityPxPerSec$delegate, Animatable $this$animateTo) {
        float currentX = ((Number) $this$animateTo.getValue()).floatValue();
        long currentTimeNanos = System.nanoTime();
        if ($prevTimeNanos.element > 0) {
            float dt = (currentTimeNanos - $prevTimeNanos.element) / 1.0E9f;
            if (dt > 0.001f) {
                $socketVelocityPxPerSec$delegate.setFloatValue((currentX - CreativeNavigationBarKt.CreativeNavigationBar$lambda$52$lambda$51$lambda$16($lastSocketXPx$delegate)) / dt);
            }
        }
        $lastSocketXPx$delegate.setFloatValue(currentX);
        $prevTimeNanos.element = currentTimeNanos;
        return Unit.INSTANCE;
    }
}
