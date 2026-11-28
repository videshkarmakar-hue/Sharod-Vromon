.class final Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "MainPandalScreen.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/screens/MainPandalScreenKt;->MainPandalScreen(Lcom/example/ui/PandalViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/CoroutineScope;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlinx/coroutines/CoroutineScope;"
    }
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.example.ui.screens.MainPandalScreenKt$MainPandalScreen$4$1"
    f = "MainPandalScreen.kt"
    i = {
        0x0
    }
    l = {
        0x13a
    }
    m = "invokeSuspend"
    n = {
        "targetPage"
    }
    s = {
        "I$0"
    }
.end annotation


# instance fields
.field final synthetic $pagerState:Landroidx/compose/foundation/pager/PagerState;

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

.field I$0:I

.field label:I


# direct methods
.method constructor <init>(Ljava/util/List;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/runtime/State;Lkotlin/coroutines/Continuation;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/example/data/TrailType;",
            ">;",
            "Landroidx/compose/foundation/pager/PagerState;",
            "Landroidx/compose/runtime/State<",
            "Lcom/example/ui/PandalUiState;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->$trailPages:Ljava/util/List;

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->$pagerState:Landroidx/compose/foundation/pager/PagerState;

    iput-object p3, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->$uiState$delegate:Landroidx/compose/runtime/State;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    new-instance v0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;

    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->$trailPages:Ljava/util/List;

    iget-object v2, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->$pagerState:Landroidx/compose/foundation/pager/PagerState;

    iget-object v3, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->$uiState$delegate:Landroidx/compose/runtime/State;

    invoke-direct {v0, v1, v2, v3, p2}, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;-><init>(Ljava/util/List;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/runtime/State;Lkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/CoroutineScope;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object v0

    check-cast v0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {v0, v1}, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10
    .param p1, "$result"    # Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 311
    iget v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->label:I

    packed-switch v1, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->I$0:I

    .local v0, "targetPage":I
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_0

    .end local v0    # "targetPage":I
    :pswitch_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 312
    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->$trailPages:Ljava/util/List;

    iget-object v2, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->$uiState$delegate:Landroidx/compose/runtime/State;

    invoke-static {v2}, Lcom/example/ui/screens/MainPandalScreenKt;->access$MainPandalScreen$lambda$2(Landroidx/compose/runtime/State;)Lcom/example/ui/PandalUiState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/example/ui/PandalUiState;->getSelectedTrail()Lcom/example/data/TrailType;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v4

    .line 313
    .local v4, "targetPage":I
    if-ltz v4, :cond_1

    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->$pagerState:Landroidx/compose/foundation/pager/PagerState;

    invoke-virtual {v1}, Landroidx/compose/foundation/pager/PagerState;->getCurrentPage()I

    move-result v1

    if-eq v4, v1, :cond_1

    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->$pagerState:Landroidx/compose/foundation/pager/PagerState;

    invoke-virtual {v1}, Landroidx/compose/foundation/pager/PagerState;->isScrollInProgress()Z

    move-result v1

    if-nez v1, :cond_1

    .line 314
    iget-object v3, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->$pagerState:Landroidx/compose/foundation/pager/PagerState;

    .line 315
    nop

    .line 314
    nop

    .line 317
    nop

    .line 316
    nop

    .line 318
    new-instance v1, Landroidx/compose/animation/core/CubicBezierEasing;

    const v2, 0x3dcccccd    # 0.1f

    const/high16 v5, 0x3f800000    # 1.0f

    const/high16 v6, 0x3e800000    # 0.25f

    invoke-direct {v1, v6, v2, v6, v5}, Landroidx/compose/animation/core/CubicBezierEasing;-><init>(FFFF)V

    check-cast v1, Landroidx/compose/animation/core/Easing;

    .line 316
    const/4 v2, 0x2

    const/4 v5, 0x0

    const/16 v6, 0x140

    const/4 v7, 0x0

    invoke-static {v6, v7, v1, v2, v5}, Landroidx/compose/animation/core/AnimationSpecKt;->tween$default(IILandroidx/compose/animation/core/Easing;ILjava/lang/Object;)Landroidx/compose/animation/core/TweenSpec;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Landroidx/compose/animation/core/AnimationSpec;

    move-object v7, p0

    check-cast v7, Lkotlin/coroutines/Continuation;

    .line 314
    iput v4, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->I$0:I

    const/4 v1, 0x1

    iput v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$MainPandalScreen$4$1;->label:I

    const/4 v5, 0x0

    const/4 v8, 0x2

    const/4 v9, 0x0

    invoke-static/range {v3 .. v9}, Landroidx/compose/foundation/pager/PagerState;->animateScrollToPage$default(Landroidx/compose/foundation/pager/PagerState;IFLandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_0

    .line 311
    return-object v0

    .line 314
    :cond_0
    move v0, v4

    .line 322
    .end local v4    # "targetPage":I
    .restart local v0    # "targetPage":I
    :goto_0
    move v4, v0

    .end local v0    # "targetPage":I
    .restart local v4    # "targetPage":I
    :cond_1
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
