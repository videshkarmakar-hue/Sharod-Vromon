package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.ui.unit.IntOffset;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", f = "LazyLayoutItemAnimation.kt", i = {0}, l = {151, 158}, m = "invokeSuspend", n = {"finalSpec"}, s = {"L$0"})
final class LazyLayoutItemAnimation$animatePlacementDelta$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FiniteAnimationSpec<IntOffset> $spec;
    final /* synthetic */ long $totalDelta;
    Object L$0;
    int label;
    final /* synthetic */ LazyLayoutItemAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyLayoutItemAnimation$animatePlacementDelta$1(LazyLayoutItemAnimation lazyLayoutItemAnimation, FiniteAnimationSpec<IntOffset> finiteAnimationSpec, long j, Continuation<? super LazyLayoutItemAnimation$animatePlacementDelta$1> continuation) {
        super(2, continuation);
        this.this$0 = lazyLayoutItemAnimation;
        this.$spec = finiteAnimationSpec;
        this.$totalDelta = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LazyLayoutItemAnimation$animatePlacementDelta$1(this.this$0, this.$spec, this.$totalDelta, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LazyLayoutItemAnimation$animatePlacementDelta$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b9 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        LazyLayoutItemAnimation$animatePlacementDelta$1 lazyLayoutItemAnimation$animatePlacementDelta$1;
        FiniteAnimationSpec<IntOffset> finiteAnimationSpec;
        final long animationTarget;
        Animatable animatable;
        Function1<Animatable<IntOffset, AnimationVector2D>, Unit> function1;
        LazyLayoutItemAnimation$animatePlacementDelta$1 lazyLayoutItemAnimation$animatePlacementDelta$2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    lazyLayoutItemAnimation$animatePlacementDelta$1 = this;
                    boolean zIsRunning = lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.placementDeltaAnimation.isRunning();
                    SpringSpec springSpec = lazyLayoutItemAnimation$animatePlacementDelta$1.$spec;
                    if (zIsRunning) {
                        springSpec = springSpec instanceof SpringSpec ? (SpringSpec) lazyLayoutItemAnimation$animatePlacementDelta$1.$spec : LazyLayoutItemAnimationKt.InterruptionSpec;
                    }
                    finiteAnimationSpec = springSpec;
                    if (!lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.placementDeltaAnimation.isRunning()) {
                        lazyLayoutItemAnimation$animatePlacementDelta$1.L$0 = finiteAnimationSpec;
                        lazyLayoutItemAnimation$animatePlacementDelta$1.label = 1;
                        if (lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.placementDeltaAnimation.snapTo(IntOffset.m6741boximpl(lazyLayoutItemAnimation$animatePlacementDelta$1.$totalDelta), lazyLayoutItemAnimation$animatePlacementDelta$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.onLayerPropertyChanged.invoke();
                    }
                    animationTarget = IntOffset.m6753minusqkQi6aY(((IntOffset) lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.placementDeltaAnimation.getValue()).getPackedValue(), lazyLayoutItemAnimation$animatePlacementDelta$1.$totalDelta);
                    animatable = lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.placementDeltaAnimation;
                    final LazyLayoutItemAnimation lazyLayoutItemAnimation = lazyLayoutItemAnimation$animatePlacementDelta$1.this$0;
                    function1 = new Function1<Animatable<IntOffset, AnimationVector2D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Animatable<IntOffset, AnimationVector2D> animatable2) {
                            invoke2(animatable2);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Animatable<IntOffset, AnimationVector2D> animatable2) {
                            lazyLayoutItemAnimation.m825setPlacementDeltagyyYBs(IntOffset.m6753minusqkQi6aY(animatable2.getValue().getPackedValue(), animationTarget));
                            lazyLayoutItemAnimation.onLayerPropertyChanged.invoke();
                        }
                    };
                    lazyLayoutItemAnimation$animatePlacementDelta$2 = lazyLayoutItemAnimation$animatePlacementDelta$1;
                    lazyLayoutItemAnimation$animatePlacementDelta$1.L$0 = null;
                    lazyLayoutItemAnimation$animatePlacementDelta$1.label = 2;
                    if (animatable.animateTo(IntOffset.m6741boximpl(animationTarget), (4 & 2) != 0 ? animatable.defaultSpringSpec : finiteAnimationSpec, (4 & 4) != 0 ? animatable.getVelocity() : null, (4 & 8) != 0 ? null : function1, lazyLayoutItemAnimation$animatePlacementDelta$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.setPlacementAnimationInProgress(false);
                    lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.isRunningMovingAwayAnimation = false;
                    return Unit.INSTANCE;
                case 1:
                    lazyLayoutItemAnimation$animatePlacementDelta$1 = this;
                    finiteAnimationSpec = (FiniteAnimationSpec) lazyLayoutItemAnimation$animatePlacementDelta$1.L$0;
                    ResultKt.throwOnFailure($result);
                    lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.onLayerPropertyChanged.invoke();
                    animationTarget = IntOffset.m6753minusqkQi6aY(((IntOffset) lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.placementDeltaAnimation.getValue()).getPackedValue(), lazyLayoutItemAnimation$animatePlacementDelta$1.$totalDelta);
                    animatable = lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.placementDeltaAnimation;
                    final LazyLayoutItemAnimation lazyLayoutItemAnimation2 = lazyLayoutItemAnimation$animatePlacementDelta$1.this$0;
                    function1 = new Function1<Animatable<IntOffset, AnimationVector2D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Animatable<IntOffset, AnimationVector2D> animatable2) {
                            invoke2(animatable2);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Animatable<IntOffset, AnimationVector2D> animatable2) {
                            lazyLayoutItemAnimation2.m825setPlacementDeltagyyYBs(IntOffset.m6753minusqkQi6aY(animatable2.getValue().getPackedValue(), animationTarget));
                            lazyLayoutItemAnimation2.onLayerPropertyChanged.invoke();
                        }
                    };
                    lazyLayoutItemAnimation$animatePlacementDelta$2 = lazyLayoutItemAnimation$animatePlacementDelta$1;
                    lazyLayoutItemAnimation$animatePlacementDelta$1.L$0 = null;
                    lazyLayoutItemAnimation$animatePlacementDelta$1.label = 2;
                    if (animatable.animateTo(IntOffset.m6741boximpl(animationTarget), (4 & 2) != 0 ? animatable.defaultSpringSpec : finiteAnimationSpec, (4 & 4) != 0 ? animatable.getVelocity() : null, (4 & 8) != 0 ? null : function1, lazyLayoutItemAnimation$animatePlacementDelta$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.setPlacementAnimationInProgress(false);
                    lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.isRunningMovingAwayAnimation = false;
                    return Unit.INSTANCE;
                case 2:
                    lazyLayoutItemAnimation$animatePlacementDelta$1 = this;
                    ResultKt.throwOnFailure($result);
                    lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.setPlacementAnimationInProgress(false);
                    lazyLayoutItemAnimation$animatePlacementDelta$1.this$0.isRunningMovingAwayAnimation = false;
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
        }
    }
}
