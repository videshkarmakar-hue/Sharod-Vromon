package com.example.ui.screens;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.example.data.TrailType;
import com.example.ui.PandalUiState;
import com.example.ui.PandalViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: MainPandalScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.screens.MainPandalScreenKt$MainPandalScreen$3$1", f = "MainPandalScreen.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
final class MainPandalScreenKt$MainPandalScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ List<TrailType> $trailPages;
    final /* synthetic */ State<PandalUiState> $uiState$delegate;
    final /* synthetic */ PandalViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MainPandalScreenKt$MainPandalScreen$3$1(PagerState pagerState, List<? extends TrailType> list, PandalViewModel pandalViewModel, State<PandalUiState> state, Continuation<? super MainPandalScreenKt$MainPandalScreen$3$1> continuation) {
        super(2, continuation);
        this.$pagerState = pagerState;
        this.$trailPages = list;
        this.$viewModel = pandalViewModel;
        this.$uiState$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainPandalScreenKt$MainPandalScreen$3$1(this.$pagerState, this.$trailPages, this.$viewModel, this.$uiState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainPandalScreenKt$MainPandalScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final PagerState pagerState = this.$pagerState;
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.example.ui.screens.MainPandalScreenKt$MainPandalScreen$3$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(pagerState.getSettledPage());
                    }
                });
                final List<TrailType> list = this.$trailPages;
                final PandalViewModel pandalViewModel = this.$viewModel;
                final State<PandalUiState> state = this.$uiState$delegate;
                this.label = 1;
                if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.example.ui.screens.MainPandalScreenKt$MainPandalScreen$3$1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit(((Number) value).intValue(), (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(int settledPage, Continuation<? super Unit> continuation) {
                        TrailType targetTrail;
                        boolean z = false;
                        if (settledPage >= 0 && settledPage < list.size()) {
                            z = true;
                        }
                        if (z && (targetTrail = list.get(settledPage)) != MainPandalScreenKt.MainPandalScreen$lambda$2(state).getSelectedTrail() && MainPandalScreenKt.MainPandalScreen$lambda$2(state).getSelectedTrail() != TrailType.ABOUT && MainPandalScreenKt.MainPandalScreen$lambda$2(state).getSelectedTrail() != TrailType.HELP_FEEDBACK && MainPandalScreenKt.MainPandalScreen$lambda$2(state).getSelectedTrail() != TrailType.KOLKATA_THEME_2026 && MainPandalScreenKt.MainPandalScreen$lambda$2(state).getSelectedTrail() != TrailType.KALYANI) {
                            pandalViewModel.selectTrail(targetTrail);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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
}
