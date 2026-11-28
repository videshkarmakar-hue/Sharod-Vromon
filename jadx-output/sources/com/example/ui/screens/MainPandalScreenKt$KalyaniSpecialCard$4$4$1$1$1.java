package com.example.ui.screens;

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

/* JADX INFO: compiled from: MainPandalScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.screens.MainPandalScreenKt$KalyaniSpecialCard$4$4$1$1$1", f = "MainPandalScreen.kt", i = {}, l = {2526}, m = "invokeSuspend", n = {}, s = {})
final class MainPandalScreenKt$KalyaniSpecialCard$4$4$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<LayoutCoordinates> $cardCoordinates$delegate;
    final /* synthetic */ boolean $isSelected;
    final /* synthetic */ Function1<LayoutCoordinates, Unit> $onCenterRequest;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MainPandalScreenKt$KalyaniSpecialCard$4$4$1$1$1(boolean z, MutableState<LayoutCoordinates> mutableState, Function1<? super LayoutCoordinates, Unit> function1, Continuation<? super MainPandalScreenKt$KalyaniSpecialCard$4$4$1$1$1> continuation) {
        super(2, continuation);
        this.$isSelected = z;
        this.$cardCoordinates$delegate = mutableState;
        this.$onCenterRequest = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainPandalScreenKt$KalyaniSpecialCard$4$4$1$1$1(this.$isSelected, this.$cardCoordinates$delegate, this.$onCenterRequest, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainPandalScreenKt$KalyaniSpecialCard$4$4$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        LayoutCoordinates layoutCoordinatesKalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$383;
        Function1<LayoutCoordinates, Unit> function1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$isSelected) {
                    this.label = 1;
                    if (DelayKt.delay(120L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    layoutCoordinatesKalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$383 = MainPandalScreenKt.KalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$383(this.$cardCoordinates$delegate);
                    if (layoutCoordinatesKalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$383 != null) {
                        function1 = this.$onCenterRequest;
                        if (layoutCoordinatesKalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$383.isAttached() && function1 != null) {
                            function1.invoke(layoutCoordinatesKalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$383);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                layoutCoordinatesKalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$383 = MainPandalScreenKt.KalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$383(this.$cardCoordinates$delegate);
                if (layoutCoordinatesKalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$383 != null) {
                    function1 = this.$onCenterRequest;
                    if (layoutCoordinatesKalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$383.isAttached()) {
                        function1.invoke(layoutCoordinatesKalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$383);
                    }
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
