.class final Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "CollapsibleZoneSection.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/components/CollapsibleZoneSectionKt;->CollapsibleZoneSection(Lcom/example/data/ZoneSection;ZLjava/util/Set;Ljava/util/Set;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V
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
    c = "com.example.ui.components.CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1"
    f = "CollapsibleZoneSection.kt"
    i = {}
    l = {
        0x17e
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field final synthetic $cardCoordinates$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Landroidx/compose/ui/layout/LayoutCoordinates;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $hasTriggeredCenter$delegate:Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $isExpanded:Z

.field final synthetic $isTargetCenter:Z

.field final synthetic $onCenterRequest:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/layout/LayoutCoordinates;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field label:I


# direct methods
.method constructor <init>(ZZLandroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/MutableState<",
            "Landroidx/compose/ui/layout/LayoutCoordinates;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/LayoutCoordinates;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;",
            ">;)V"
        }
    .end annotation

    iput-boolean p1, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$isExpanded:Z

    iput-boolean p2, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$isTargetCenter:Z

    iput-object p3, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$hasTriggeredCenter$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p4, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$cardCoordinates$delegate:Landroidx/compose/runtime/MutableState;

    iput-object p5, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$onCenterRequest:Lkotlin/jvm/functions/Function1;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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

    new-instance v0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;

    iget-boolean v1, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$isExpanded:Z

    iget-boolean v2, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$isTargetCenter:Z

    iget-object v3, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$hasTriggeredCenter$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v4, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$cardCoordinates$delegate:Landroidx/compose/runtime/MutableState;

    iget-object v5, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$onCenterRequest:Lkotlin/jvm/functions/Function1;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;-><init>(ZZLandroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

    invoke-virtual {p0, p1, p2}, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object v0

    check-cast v0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {v0, v1}, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6
    .param p1, "$result"    # Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v0

    .line 379
    iget v1, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->label:I

    const/4 v2, 0x1

    packed-switch v1, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 380
    iget-boolean v1, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$isExpanded:Z

    if-eqz v1, :cond_3

    iget-boolean v1, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$isTargetCenter:Z

    if-eqz v1, :cond_3

    iget-object v1, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$hasTriggeredCenter$delegate:Landroidx/compose/runtime/MutableState;

    invoke-static {v1}, Lcom/example/ui/components/CollapsibleZoneSectionKt;->access$CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$41(Landroidx/compose/runtime/MutableState;)Z

    move-result v1

    if-nez v1, :cond_3

    .line 382
    move-object v1, p0

    check-cast v1, Lkotlin/coroutines/Continuation;

    iput v2, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->label:I

    const-wide/16 v3, 0x78

    invoke-static {v3, v4, v1}, Lkotlinx/coroutines/DelayKt;->delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_0

    .line 379
    return-object v0

    .line 383
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$cardCoordinates$delegate:Landroidx/compose/runtime/MutableState;

    invoke-static {v0}, Lcom/example/ui/components/CollapsibleZoneSectionKt;->access$CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$38(Landroidx/compose/runtime/MutableState;)Landroidx/compose/ui/layout/LayoutCoordinates;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v1, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$onCenterRequest:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/example/ui/components/CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1;->$hasTriggeredCenter$delegate:Landroidx/compose/runtime/MutableState;

    .local v0, "coords\\1":Landroidx/compose/ui/layout/LayoutCoordinates;
    const/4 v4, 0x0

    .line 384
    .local v4, "$i$a$-let-CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1$1\\1\\383\\0":I
    invoke-interface {v0}, Landroidx/compose/ui/layout/LayoutCoordinates;->isAttached()Z

    move-result v5

    if-eqz v5, :cond_2

    .line 385
    if-eqz v1, :cond_1

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 386
    :cond_1
    invoke-static {v3, v2}, Lcom/example/ui/components/CollapsibleZoneSectionKt;->access$CollapsibleZoneSection$lambda$64$lambda$63$lambda$62$lambda$57$lambda$42(Landroidx/compose/runtime/MutableState;Z)V

    .line 388
    :cond_2
    nop

    .line 383
    .end local v0    # "coords\\1":Landroidx/compose/ui/layout/LayoutCoordinates;
    .end local v4    # "$i$a$-let-CollapsibleZoneSectionKt$CollapsibleZoneSection$4$5$1$1$1$1$1\\1\\383\\0":I
    nop

    .line 390
    :cond_3
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
