package com.example.ui.screens;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.State;
import com.example.data.TrailType;
import com.example.ui.PandalUiState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainPandalScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.screens.MainPandalScreenKt$MainPandalScreen$4$1", f = "MainPandalScreen.kt", i = {0}, l = {314}, m = "invokeSuspend", n = {"targetPage"}, s = {"I$0"})
final class MainPandalScreenKt$MainPandalScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ List<TrailType> $trailPages;
    final /* synthetic */ State<PandalUiState> $uiState$delegate;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MainPandalScreenKt$MainPandalScreen$4$1(List<? extends TrailType> list, PagerState pagerState, State<PandalUiState> state, Continuation<? super MainPandalScreenKt$MainPandalScreen$4$1> continuation) {
        super(2, continuation);
        this.$trailPages = list;
        this.$pagerState = pagerState;
        this.$uiState$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainPandalScreenKt$MainPandalScreen$4$1(this.$trailPages, this.$pagerState, this.$uiState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainPandalScreenKt$MainPandalScreen$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        int targetPage;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int targetPage2 = this.$trailPages.indexOf(MainPandalScreenKt.MainPandalScreen$lambda$2(this.$uiState$delegate).getSelectedTrail());
                if (targetPage2 >= 0 && targetPage2 != this.$pagerState.getCurrentPage() && !this.$pagerState.isScrollInProgress()) {
                    this.I$0 = targetPage2;
                    this.label = 1;
                    if (PagerState.animateScrollToPage$default(this.$pagerState, targetPage2, 0.0f, AnimationSpecKt.tween$default(320, 0, new CubicBezierEasing(0.25f, 0.1f, 0.25f, 1.0f), 2, null), this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    targetPage = targetPage2;
                }
                return Unit.INSTANCE;
            case 1:
                targetPage = this.I$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
