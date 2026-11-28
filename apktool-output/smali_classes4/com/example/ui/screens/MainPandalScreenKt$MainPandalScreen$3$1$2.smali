.class final Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;
.super Ljava/lang/Object;
.source "MainPandalScreen.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/FlowCollector;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/FlowCollector;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $trailPages:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/data/TrailType;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $uiState$delegate:Landroidx/compose/runtime/State;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/State<",
            "Lcom/example/ui/PandalUiState;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $viewModel:Lcom/example/ui/PandalViewModel;


# direct methods
.method constructor <init>(Ljava/util/List;Lcom/example/ui/PandalViewModel;Landroidx/compose/runtime/State;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/example/data/TrailType;",
            ">;",
            "Lcom/example/ui/PandalViewModel;",
            "Landroidx/compose/runtime/State<",
            "Lcom/example/ui/PandalUiState;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->$trailPages:Ljava/util/List;

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->$viewModel:Lcom/example/ui/PandalViewModel;

    iput-object p3, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->$uiState$delegate:Landroidx/compose/runtime/State;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1, "settledPage"    # I
    .param p2, "$completion"    # Lkotlin/coroutines/Continuation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 296
    const/4 v0, 0x0

    if-ltz p1, :cond_0

    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->$trailPages:Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    if-ge p1, v1, :cond_0

    const/4 v0, 0x1

    :cond_0
    if-eqz v0, :cond_1

    .line 297
    iget-object v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->$trailPages:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/example/data/TrailType;

    .line 298
    .local v0, "targetTrail":Lcom/example/data/TrailType;
    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->$uiState$delegate:Landroidx/compose/runtime/State;

    invoke-static {v1}, Lcom/example/ui/screens/MainPandalScreenKt;->access$MainPandalScreen$lambda$2(Landroidx/compose/runtime/State;)Lcom/example/ui/PandalUiState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/example/ui/PandalUiState;->getSelectedTrail()Lcom/example/data/TrailType;

    move-result-object v1

    if-eq v0, v1, :cond_1

    .line 299
    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->$uiState$delegate:Landroidx/compose/runtime/State;

    invoke-static {v1}, Lcom/example/ui/screens/MainPandalScreenKt;->access$MainPandalScreen$lambda$2(Landroidx/compose/runtime/State;)Lcom/example/ui/PandalUiState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/example/ui/PandalUiState;->getSelectedTrail()Lcom/example/data/TrailType;

    move-result-object v1

    sget-object v2, Lcom/example/data/TrailType;->ABOUT:Lcom/example/data/TrailType;

    if-eq v1, v2, :cond_1

    .line 300
    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->$uiState$delegate:Landroidx/compose/runtime/State;

    invoke-static {v1}, Lcom/example/ui/screens/MainPandalScreenKt;->access$MainPandalScreen$lambda$2(Landroidx/compose/runtime/State;)Lcom/example/ui/PandalUiState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/example/ui/PandalUiState;->getSelectedTrail()Lcom/example/data/TrailType;

    move-result-object v1

    sget-object v2, Lcom/example/data/TrailType;->HELP_FEEDBACK:Lcom/example/data/TrailType;

    if-eq v1, v2, :cond_1

    .line 301
    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->$uiState$delegate:Landroidx/compose/runtime/State;

    invoke-static {v1}, Lcom/example/ui/screens/MainPandalScreenKt;->access$MainPandalScreen$lambda$2(Landroidx/compose/runtime/State;)Lcom/example/ui/PandalUiState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/example/ui/PandalUiState;->getSelectedTrail()Lcom/example/data/TrailType;

    move-result-object v1

    sget-object v2, Lcom/example/data/TrailType;->KOLKATA_THEME_2026:Lcom/example/data/TrailType;

    if-eq v1, v2, :cond_1

    .line 302
    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->$uiState$delegate:Landroidx/compose/runtime/State;

    invoke-static {v1}, Lcom/example/ui/screens/MainPandalScreenKt;->access$MainPandalScreen$lambda$2(Landroidx/compose/runtime/State;)Lcom/example/ui/PandalUiState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/example/ui/PandalUiState;->getSelectedTrail()Lcom/example/data/TrailType;

    move-result-object v1

    sget-object v2, Lcom/example/data/TrailType;->KALYANI:Lcom/example/data/TrailType;

    if-eq v1, v2, :cond_1

    .line 304
    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->$viewModel:Lcom/example/ui/PandalViewModel;

    invoke-virtual {v1, v0}, Lcom/example/ui/PandalViewModel;->selectTrail(Lcom/example/data/TrailType;)V

    .line 307
    .end local v0    # "targetTrail":Lcom/example/data/TrailType;
    :cond_1
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p1, "value"    # Ljava/lang/Object;
    .param p2, "$completion"    # Lkotlin/coroutines/Continuation;

    .line 295
    move-object v0, p1

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-virtual {p0, v0, p2}, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$3$1$2;->emit(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
