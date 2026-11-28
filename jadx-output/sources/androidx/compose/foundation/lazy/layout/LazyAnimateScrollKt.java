package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.google.android.gms.common.ConnectionResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LazyAnimateScroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082\b\u001a2\u0010\f\u001a\u00020\b*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0080@¢\u0006\u0002\u0010\u0014\u001a\u0014\u0010\u0015\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0016"}, d2 = {"BoundDistance", "Landroidx/compose/ui/unit/Dp;", "F", "DEBUG", "", "MinimumDistance", "TargetDistance", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "animateScrollToItem", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "index", "", "scrollOffset", "numOfItemsForTeleport", "density", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;IIILandroidx/compose/ui/unit/Density;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isItemVisible", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyAnimateScrollKt {
    private static final boolean DEBUG = false;
    private static final float TargetDistance = Dp.m6622constructorimpl(2500);
    private static final float BoundDistance = Dp.m6622constructorimpl(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
    private static final float MinimumDistance = Dp.m6622constructorimpl(50);

    private static final void debugLog(Function0<String> function0) {
    }

    public static final boolean isItemVisible(LazyLayoutAnimateScrollScope $this$isItemVisible, int index) {
        return index <= $this$isItemVisible.getLastVisibleItemIndex() && $this$isItemVisible.getFirstVisibleItemIndex() <= index;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2, reason: invalid class name */
    /* JADX INFO: compiled from: LazyAnimateScroll.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2", f = "LazyAnimateScroll.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1}, l = {174, 272}, m = "invokeSuspend", n = {"$this$scroll", "loop", "anim", "loops", "targetDistancePx", "boundDistancePx", "minDistancePx", "forward", "$this$scroll"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "F$1", "F$2", "I$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Density $density;
        final /* synthetic */ int $index;
        final /* synthetic */ int $numOfItemsForTeleport;
        final /* synthetic */ int $scrollOffset;
        final /* synthetic */ LazyLayoutAnimateScrollScope $this_animateScrollToItem;
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, Density density, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i2, int i3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$index = i;
            this.$density = density;
            this.$this_animateScrollToItem = lazyLayoutAnimateScrollScope;
            this.$scrollOffset = i2;
            this.$numOfItemsForTeleport = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$index, this.$density, this.$this_animateScrollToItem, this.$scrollOffset, this.$numOfItemsForTeleport, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ScrollScope scrollScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(scrollScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00da A[Catch: ItemFoundInScroll -> 0x01e2, TryCatch #6 {ItemFoundInScroll -> 0x01e2, blocks: (B:26:0x00d6, B:28:0x00da, B:30:0x00e2, B:43:0x0115, B:50:0x0162), top: B:107:0x00d6 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x023e  */
        /* JADX WARN: Code duplicated, block: B:85:0x0241  */
        /* JADX WARN: Code duplicated, block: B:88:0x026c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:89:0x026d  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v16, types: [T, androidx.compose.animation.core.AnimationState] */
        /* JADX WARN: Type inference failed for: r13v1, types: [T, androidx.compose.animation.core.AnimationState] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01ba -> B:109:0x01c0). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            Object $result;
            final ScrollScope $this$scroll;
            float targetDistancePx;
            Ref.BooleanRef loop;
            Ref.ObjectRef anim;
            int i;
            final ScrollScope $this$scroll2;
            final float boundDistancePx;
            float minDistancePx;
            final Ref.IntRef loops;
            AnimationState anim2;
            Float fBoxFloat;
            boolean z;
            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function1;
            AnonymousClass2 anonymousClass3;
            AnonymousClass2 anonymousClass4;
            Object $result2;
            final float target;
            ScrollScope $this$scroll3;
            Ref.IntRef loops2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            float f = 0.0f;
            boolean z2 = true;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    anonymousClass2 = this;
                    $result = obj;
                    ScrollScope $this$scroll4 = (ScrollScope) anonymousClass2.L$0;
                    boolean z3 = ((float) anonymousClass2.$index) >= 0.0f;
                    int i2 = anonymousClass2.$index;
                    if (!z3) {
                        throw new IllegalArgumentException(("Index should be non-negative (" + i2 + ')').toString());
                    }
                    try {
                        Density $this$invokeSuspend_u24lambda_u241 = anonymousClass2.$density;
                        targetDistancePx = $this$invokeSuspend_u24lambda_u241.mo362toPx0680j_4(LazyAnimateScrollKt.TargetDistance);
                        Density $this$invokeSuspend_u24lambda_u242 = anonymousClass2.$density;
                        float boundDistancePx2 = $this$invokeSuspend_u24lambda_u242.mo362toPx0680j_4(LazyAnimateScrollKt.BoundDistance);
                        Density $this$invokeSuspend_u24lambda_u243 = anonymousClass2.$density;
                        float minDistancePx2 = $this$invokeSuspend_u24lambda_u243.mo362toPx0680j_4(LazyAnimateScrollKt.MinimumDistance);
                        loop = new Ref.BooleanRef();
                        loop.element = true;
                        anim = new Ref.ObjectRef();
                        anim.element = AnimationStateKt.AnimationState$default(0.0f, 0.0f, 0L, 0L, false, 30, null);
                        if (!LazyAnimateScrollKt.isItemVisible(anonymousClass2.$this_animateScrollToItem, anonymousClass2.$index)) {
                            i = anonymousClass2.$index > anonymousClass2.$this_animateScrollToItem.getFirstVisibleItemIndex() ? 1 : 0;
                            Ref.IntRef loops3 = new Ref.IntRef();
                            loops3.element = 1;
                            $this$scroll2 = $this$scroll4;
                            boundDistancePx = boundDistancePx2;
                            minDistancePx = minDistancePx2;
                            loops = loops3;
                            try {
                                if (loop.element || anonymousClass2.$this_animateScrollToItem.getItemCount() <= 0) {
                                    return Unit.INSTANCE;
                                }
                                try {
                                    try {
                                        float expectedDistance = anonymousClass2.$this_animateScrollToItem.calculateDistanceTo(anonymousClass2.$index) + anonymousClass2.$scrollOffset;
                                        if (Math.abs(expectedDistance) >= targetDistancePx) {
                                            target = i != 0 ? targetDistancePx : -targetDistancePx;
                                        } else {
                                            try {
                                                float absTargetPx = Math.max(Math.abs(expectedDistance), minDistancePx);
                                                target = i != 0 ? absTargetPx : -absTargetPx;
                                            } catch (ItemFoundInScroll e) {
                                                itemFound = e;
                                                f = f;
                                                $this$scroll = $this$scroll2;
                                                anim2 = AnimationStateKt.copy$default((AnimationState) itemFound.getPreviousAnimation(), 0.0f, 0.0f, 0L, 0L, false, 30, (Object) null);
                                                final float target2 = itemFound.getItemOffset() + anonymousClass2.$scrollOffset;
                                                final Ref.FloatRef prevValue = new Ref.FloatRef();
                                                fBoxFloat = Boxing.boxFloat(target2);
                                                if (((Number) anim2.getVelocity()).floatValue() == f) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.5
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(AnimationScope<Float, AnimationVector1D> animationScope) {
                                                        invoke2(animationScope);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
                                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(AnimationScope<Float, AnimationVector1D> animationScope) {
                                                        float coercedValue = 0.0f;
                                                        if (target2 > 0.0f) {
                                                            coercedValue = RangesKt.coerceAtMost(animationScope.getValue().floatValue(), target2);
                                                        } else if (target2 < 0.0f) {
                                                            coercedValue = RangesKt.coerceAtLeast(animationScope.getValue().floatValue(), target2);
                                                        }
                                                        float delta = coercedValue - prevValue.element;
                                                        float consumed = $this$scroll.scrollBy(delta);
                                                        if (delta == consumed) {
                                                            if (!(coercedValue == animationScope.getValue().floatValue())) {
                                                                animationScope.cancelAnimation();
                                                            }
                                                        } else {
                                                            animationScope.cancelAnimation();
                                                        }
                                                        prevValue.element += delta;
                                                    }
                                                };
                                                anonymousClass3 = anonymousClass2;
                                                anonymousClass2.L$0 = $this$scroll;
                                                anonymousClass2.L$1 = null;
                                                anonymousClass2.L$2 = null;
                                                anonymousClass2.L$3 = null;
                                                anonymousClass2.label = 2;
                                                if (SuspendAnimationKt.animateTo(anim2, fBoxFloat, (4 & 2) != 0 ? AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null) : null, (4 & 4) != 0 ? false : !z, (4 & 8) != 0 ? SuspendAnimationKt.C02052.INSTANCE : function1, anonymousClass3) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                anonymousClass4 = anonymousClass2;
                                                $result2 = $result;
                                                anonymousClass4.$this_animateScrollToItem.snapToItem($this$scroll, anonymousClass4.$index, anonymousClass4.$scrollOffset);
                                                return Unit.INSTANCE;
                                            }
                                        }
                                        int i3 = anonymousClass2.$index;
                                        int i4 = anonymousClass2.$scrollOffset;
                                        LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope = anonymousClass2.$this_animateScrollToItem;
                                        anim.element = AnimationStateKt.copy$default((AnimationState) anim.element, 0.0f, 0.0f, 0L, 0L, false, 30, (Object) null);
                                        final Ref.FloatRef prevValue2 = new Ref.FloatRef();
                                        AnimationState animationState = (AnimationState) anim.element;
                                        Float fBoxFloat2 = Boxing.boxFloat(target);
                                        boolean z4 = !((((Number) ((AnimationState) anim.element).getVelocity()).floatValue() > f ? 1 : (((Number) ((AnimationState) anim.element).getVelocity()).floatValue() == f ? 0 : -1)) == 0 ? z2 : false) ? z2 : false;
                                        final LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope2 = anonymousClass2.$this_animateScrollToItem;
                                        f = f;
                                        final int i5 = anonymousClass2.$index;
                                        final boolean z5 = i != 0 ? z2 : false;
                                        final int i6 = anonymousClass2.$numOfItemsForTeleport;
                                        final int i7 = anonymousClass2.$scrollOffset;
                                        final Ref.BooleanRef loop2 = loop;
                                        final Ref.ObjectRef anim3 = anim;
                                        Function1<AnimationScope<Float, AnimationVector1D>, Unit> function2 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(AnimationScope<Float, AnimationVector1D> animationScope) {
                                                invoke2(animationScope);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(AnimationScope<Float, AnimationVector1D> animationScope) {
                                                float coercedValue;
                                                if (!LazyAnimateScrollKt.isItemVisible(lazyLayoutAnimateScrollScope2, i5)) {
                                                    if (target > 0.0f) {
                                                        coercedValue = RangesKt.coerceAtMost(animationScope.getValue().floatValue(), target);
                                                    } else {
                                                        coercedValue = RangesKt.coerceAtLeast(animationScope.getValue().floatValue(), target);
                                                    }
                                                    float delta = coercedValue - prevValue2.element;
                                                    float consumed = $this$scroll2.scrollBy(delta);
                                                    if (!LazyAnimateScrollKt.isItemVisible(lazyLayoutAnimateScrollScope2, i5) && !AnonymousClass2.invokeSuspend$isOvershot(z5, lazyLayoutAnimateScrollScope2, i5, i7)) {
                                                        if (!(delta == consumed)) {
                                                            animationScope.cancelAnimation();
                                                            loop2.element = false;
                                                            return;
                                                        }
                                                        prevValue2.element += delta;
                                                        if (z5) {
                                                            if (animationScope.getValue().floatValue() > boundDistancePx) {
                                                                animationScope.cancelAnimation();
                                                            }
                                                        } else if (animationScope.getValue().floatValue() < (-boundDistancePx)) {
                                                            animationScope.cancelAnimation();
                                                        }
                                                        boolean z6 = z5;
                                                        Ref.IntRef intRef = loops;
                                                        if (z6) {
                                                            if (intRef.element >= 2 && i5 - lazyLayoutAnimateScrollScope2.getLastVisibleItemIndex() > i6) {
                                                                lazyLayoutAnimateScrollScope2.snapToItem($this$scroll2, i5 - i6, 0);
                                                            }
                                                        } else if (intRef.element >= 2 && lazyLayoutAnimateScrollScope2.getFirstVisibleItemIndex() - i5 > i6) {
                                                            lazyLayoutAnimateScrollScope2.snapToItem($this$scroll2, i5 + i6, 0);
                                                        }
                                                    }
                                                }
                                                boolean zInvokeSuspend$isOvershot = AnonymousClass2.invokeSuspend$isOvershot(z5, lazyLayoutAnimateScrollScope2, i5, i7);
                                                LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope3 = lazyLayoutAnimateScrollScope2;
                                                if (zInvokeSuspend$isOvershot) {
                                                    lazyLayoutAnimateScrollScope2.snapToItem($this$scroll2, i5, i7);
                                                    loop2.element = false;
                                                    animationScope.cancelAnimation();
                                                } else if (LazyAnimateScrollKt.isItemVisible(lazyLayoutAnimateScrollScope3, i5)) {
                                                    int targetItemOffset = MathKt.roundToInt(lazyLayoutAnimateScrollScope2.calculateDistanceTo(i5));
                                                    throw new ItemFoundInScroll(targetItemOffset, anim3.element);
                                                }
                                            }
                                        };
                                        $this$scroll3 = $this$scroll2;
                                        float boundDistancePx3 = boundDistancePx;
                                        loops2 = loops;
                                        AnonymousClass2 anonymousClass5 = anonymousClass2;
                                        anonymousClass2.L$0 = $this$scroll3;
                                        anonymousClass2.L$1 = loop2;
                                        anonymousClass2.L$2 = anim3;
                                        anonymousClass2.L$3 = loops2;
                                        anonymousClass2.F$0 = targetDistancePx;
                                        anonymousClass2.F$1 = boundDistancePx3;
                                        anonymousClass2.F$2 = minDistancePx;
                                        anonymousClass2.I$0 = i;
                                        anonymousClass2.label = 1;
                                        if (SuspendAnimationKt.animateTo(animationState, fBoxFloat2, (4 & 2) != 0 ? AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null) : null, (4 & 4) != 0 ? false : z4, (4 & 8) != 0 ? SuspendAnimationKt.C02052.INSTANCE : function2, anonymousClass5) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        try {
                                            $this$scroll2 = $this$scroll3;
                                            boundDistancePx = boundDistancePx3;
                                            anim = anim3;
                                            loop = loop2;
                                            loops2.element++;
                                            f = f;
                                            z2 = true;
                                            loops = loops2;
                                            if (loop.element) {
                                            }
                                        } catch (ItemFoundInScroll e2) {
                                            itemFound = e2;
                                            $this$scroll = $this$scroll2;
                                            anim2 = AnimationStateKt.copy$default((AnimationState) itemFound.getPreviousAnimation(), 0.0f, 0.0f, 0L, 0L, false, 30, (Object) null);
                                            final float target3 = itemFound.getItemOffset() + anonymousClass2.$scrollOffset;
                                            final Ref.FloatRef prevValue3 = new Ref.FloatRef();
                                            fBoxFloat = Boxing.boxFloat(target3);
                                            if (((Number) anim2.getVelocity()).floatValue() == f) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.5
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(AnimationScope<Float, AnimationVector1D> animationScope) {
                                                    invoke2(animationScope);
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX WARN: Code duplicated, block: B:19:0x0061  */
                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(AnimationScope<Float, AnimationVector1D> animationScope) {
                                                    float coercedValue = 0.0f;
                                                    if (target3 > 0.0f) {
                                                        coercedValue = RangesKt.coerceAtMost(animationScope.getValue().floatValue(), target3);
                                                    } else if (target3 < 0.0f) {
                                                        coercedValue = RangesKt.coerceAtLeast(animationScope.getValue().floatValue(), target3);
                                                    }
                                                    float delta = coercedValue - prevValue3.element;
                                                    float consumed = $this$scroll.scrollBy(delta);
                                                    if (delta == consumed) {
                                                        if (!(coercedValue == animationScope.getValue().floatValue())) {
                                                            animationScope.cancelAnimation();
                                                        }
                                                    } else {
                                                        animationScope.cancelAnimation();
                                                    }
                                                    prevValue3.element += delta;
                                                }
                                            };
                                            anonymousClass3 = anonymousClass2;
                                            anonymousClass2.L$0 = $this$scroll;
                                            anonymousClass2.L$1 = null;
                                            anonymousClass2.L$2 = null;
                                            anonymousClass2.L$3 = null;
                                            anonymousClass2.label = 2;
                                            if (SuspendAnimationKt.animateTo(anim2, fBoxFloat, (4 & 2) != 0 ? AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null) : null, (4 & 4) != 0 ? false : !z, (4 & 8) != 0 ? SuspendAnimationKt.C02052.INSTANCE : function1, anonymousClass3) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            anonymousClass4 = anonymousClass2;
                                            $result2 = $result;
                                            anonymousClass4.$this_animateScrollToItem.snapToItem($this$scroll, anonymousClass4.$index, anonymousClass4.$scrollOffset);
                                            return Unit.INSTANCE;
                                        }
                                        return Unit.INSTANCE;
                                    } catch (ItemFoundInScroll e3) {
                                        itemFound = e3;
                                    }
                                } catch (ItemFoundInScroll e4) {
                                    itemFound = e4;
                                    $this$scroll = $this$scroll3;
                                }
                            } catch (ItemFoundInScroll e5) {
                                itemFound = e5;
                                f = f;
                            }
                            $this$scroll = $this$scroll2;
                            anim2 = AnimationStateKt.copy$default((AnimationState) itemFound.getPreviousAnimation(), 0.0f, 0.0f, 0L, 0L, false, 30, (Object) null);
                            final float target4 = itemFound.getItemOffset() + anonymousClass2.$scrollOffset;
                            final Ref.FloatRef prevValue4 = new Ref.FloatRef();
                            fBoxFloat = Boxing.boxFloat(target4);
                            if (((Number) anim2.getVelocity()).floatValue() == f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(AnimationScope<Float, AnimationVector1D> animationScope) {
                                    invoke2(animationScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Code duplicated, block: B:19:0x0061  */
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(AnimationScope<Float, AnimationVector1D> animationScope) {
                                    float coercedValue = 0.0f;
                                    if (target4 > 0.0f) {
                                        coercedValue = RangesKt.coerceAtMost(animationScope.getValue().floatValue(), target4);
                                    } else if (target4 < 0.0f) {
                                        coercedValue = RangesKt.coerceAtLeast(animationScope.getValue().floatValue(), target4);
                                    }
                                    float delta = coercedValue - prevValue4.element;
                                    float consumed = $this$scroll.scrollBy(delta);
                                    if (delta == consumed) {
                                        if (!(coercedValue == animationScope.getValue().floatValue())) {
                                            animationScope.cancelAnimation();
                                        }
                                    } else {
                                        animationScope.cancelAnimation();
                                    }
                                    prevValue4.element += delta;
                                }
                            };
                            anonymousClass3 = anonymousClass2;
                            anonymousClass2.L$0 = $this$scroll;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.label = 2;
                            if (SuspendAnimationKt.animateTo(anim2, fBoxFloat, (4 & 2) != 0 ? AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null) : null, (4 & 4) != 0 ? false : !z, (4 & 8) != 0 ? SuspendAnimationKt.C02052.INSTANCE : function1, anonymousClass3) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anonymousClass4 = anonymousClass2;
                            $result2 = $result;
                            anonymousClass4.$this_animateScrollToItem.snapToItem($this$scroll, anonymousClass4.$index, anonymousClass4.$scrollOffset);
                            return Unit.INSTANCE;
                        }
                        try {
                            int targetItemInitialOffset = MathKt.roundToInt(anonymousClass2.$this_animateScrollToItem.calculateDistanceTo(anonymousClass2.$index));
                            throw new ItemFoundInScroll(targetItemInitialOffset, (AnimationState) anim.element);
                        } catch (ItemFoundInScroll e6) {
                            itemFound = e6;
                        }
                    } catch (ItemFoundInScroll e7) {
                        itemFound = e7;
                    }
                    $this$scroll = $this$scroll4;
                    anim2 = AnimationStateKt.copy$default((AnimationState) itemFound.getPreviousAnimation(), 0.0f, 0.0f, 0L, 0L, false, 30, (Object) null);
                    final float target5 = itemFound.getItemOffset() + anonymousClass2.$scrollOffset;
                    final Ref.FloatRef prevValue5 = new Ref.FloatRef();
                    fBoxFloat = Boxing.boxFloat(target5);
                    if (((Number) anim2.getVelocity()).floatValue() == f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(AnimationScope<Float, AnimationVector1D> animationScope) {
                            invoke2(animationScope);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:19:0x0061  */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(AnimationScope<Float, AnimationVector1D> animationScope) {
                            float coercedValue = 0.0f;
                            if (target5 > 0.0f) {
                                coercedValue = RangesKt.coerceAtMost(animationScope.getValue().floatValue(), target5);
                            } else if (target5 < 0.0f) {
                                coercedValue = RangesKt.coerceAtLeast(animationScope.getValue().floatValue(), target5);
                            }
                            float delta = coercedValue - prevValue5.element;
                            float consumed = $this$scroll.scrollBy(delta);
                            if (delta == consumed) {
                                if (!(coercedValue == animationScope.getValue().floatValue())) {
                                    animationScope.cancelAnimation();
                                }
                            } else {
                                animationScope.cancelAnimation();
                            }
                            prevValue5.element += delta;
                        }
                    };
                    anonymousClass3 = anonymousClass2;
                    anonymousClass2.L$0 = $this$scroll;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.label = 2;
                    if (SuspendAnimationKt.animateTo(anim2, fBoxFloat, (4 & 2) != 0 ? AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null) : null, (4 & 4) != 0 ? false : !z, (4 & 8) != 0 ? SuspendAnimationKt.C02052.INSTANCE : function1, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass4 = anonymousClass2;
                    $result2 = $result;
                    anonymousClass4.$this_animateScrollToItem.snapToItem($this$scroll, anonymousClass4.$index, anonymousClass4.$scrollOffset);
                    return Unit.INSTANCE;
                case 1:
                    anonymousClass2 = this;
                    $result = obj;
                    int i8 = anonymousClass2.I$0;
                    minDistancePx = anonymousClass2.F$2;
                    float boundDistancePx4 = anonymousClass2.F$1;
                    targetDistancePx = anonymousClass2.F$0;
                    Ref.IntRef loops4 = (Ref.IntRef) anonymousClass2.L$3;
                    Ref.ObjectRef anim4 = (Ref.ObjectRef) anonymousClass2.L$2;
                    Ref.BooleanRef loop3 = (Ref.BooleanRef) anonymousClass2.L$1;
                    ScrollScope $this$scroll5 = (ScrollScope) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        i = i8;
                        loop = loop3;
                        f = 0.0f;
                        boundDistancePx = boundDistancePx4;
                        anim = anim4;
                        $this$scroll2 = $this$scroll5;
                        loops2 = loops4;
                        loops2.element++;
                        f = f;
                        z2 = true;
                        loops = loops2;
                        if (loop.element) {
                        }
                        break;
                    } catch (ItemFoundInScroll e8) {
                        itemFound = e8;
                        f = 0.0f;
                        $this$scroll = $this$scroll5;
                        break;
                    }
                    return Unit.INSTANCE;
                case 2:
                    anonymousClass4 = this;
                    $result2 = obj;
                    $this$scroll = (ScrollScope) anonymousClass4.L$0;
                    ResultKt.throwOnFailure($result2);
                    anonymousClass4.$this_animateScrollToItem.snapToItem($this$scroll, anonymousClass4.$index, anonymousClass4.$scrollOffset);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$isOvershot(boolean forward, LazyLayoutAnimateScrollScope $this_animateScrollToItem, int $index, int $scrollOffset) {
            if (forward) {
                if ($this_animateScrollToItem.getFirstVisibleItemIndex() > $index) {
                    return true;
                }
                return $this_animateScrollToItem.getFirstVisibleItemIndex() == $index && $this_animateScrollToItem.getFirstVisibleItemScrollOffset() > $scrollOffset;
            }
            if ($this_animateScrollToItem.getFirstVisibleItemIndex() < $index) {
                return true;
            }
            return $this_animateScrollToItem.getFirstVisibleItemIndex() == $index && $this_animateScrollToItem.getFirstVisibleItemScrollOffset() < $scrollOffset;
        }
    }

    public static final Object animateScrollToItem(LazyLayoutAnimateScrollScope $this$animateScrollToItem, int index, int scrollOffset, int numOfItemsForTeleport, Density density, Continuation<? super Unit> continuation) {
        Object objScroll = $this$animateScrollToItem.scroll(new AnonymousClass2(index, density, $this$animateScrollToItem, scrollOffset, numOfItemsForTeleport, null), continuation);
        return objScroll == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScroll : Unit.INSTANCE;
    }
}
