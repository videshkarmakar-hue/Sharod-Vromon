package com.example.ui.components;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.LayoutCoordinates;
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
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: CollapsibleZoneSection.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.components.CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1", f = "CollapsibleZoneSection.kt", i = {}, l = {382}, m = "invokeSuspend", n = {}, s = {})
final class CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<LayoutCoordinates> $cardCoordinates$delegate;
    final /* synthetic */ MutableState<Boolean> $hasTriggeredCenter$delegate;
    final /* synthetic */ boolean $isExpanded;
    final /* synthetic */ boolean $isTargetCenter;
    final /* synthetic */ Function1<LayoutCoordinates, Unit> $onCenterRequest;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1(boolean z, boolean z2, MutableState<Boolean> mutableState, MutableState<LayoutCoordinates> mutableState2, Function1<? super LayoutCoordinates, Unit> function1, Continuation<? super CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1> continuation) {
        super(2, continuation);
        this.$isExpanded = z;
        this.$isTargetCenter = z2;
        this.$hasTriggeredCenter$delegate = mutableState;
        this.$cardCoordinates$delegate = mutableState2;
        this.$onCenterRequest = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1(this.$isExpanded, this.$isTargetCenter, this.$hasTriggeredCenter$delegate, this.$cardCoordinates$delegate, this.$onCenterRequest, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        LayoutCoordinates layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38;
        Function1<LayoutCoordinates, Unit> function1;
        MutableState<Boolean> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$isExpanded && this.$isTargetCenter && !CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$41(this.$hasTriggeredCenter$delegate)) {
                    this.label = 1;
                    if (DelayKt.delay(120L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38 = CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38(this.$cardCoordinates$delegate);
                    if (layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38 != null) {
                        function1 = this.$onCenterRequest;
                        mutableState = this.$hasTriggeredCenter$delegate;
                        if (layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38.isAttached()) {
                            if (function1 != null) {
                                function1.invoke(layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38);
                            }
                            CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$42(mutableState, true);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38 = CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38(this.$cardCoordinates$delegate);
                if (layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38 != null) {
                    function1 = this.$onCenterRequest;
                    mutableState = this.$hasTriggeredCenter$delegate;
                    if (layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38.isAttached()) {
                        if (function1 != null) {
                            function1.invoke(layoutCoordinatesCollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38);
                        }
                        CollapsibleZoneSectionKt.CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$42(mutableState, true);
                    }
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
