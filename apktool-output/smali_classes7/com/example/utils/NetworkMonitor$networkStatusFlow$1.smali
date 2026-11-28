.class final Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "NetworkMonitor.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/utils/NetworkMonitor;-><init>(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/channels/ProducerScope<",
        "-",
        "Lcom/example/utils/NetworkQuality;",
        ">;",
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
        "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlinx/coroutines/channels/ProducerScope;",
        "Lcom/example/utils/NetworkQuality;"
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
    c = "com.example.utils.NetworkMonitor$networkStatusFlow$1"
    f = "NetworkMonitor.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0
    }
    l = {
        0x4a
    }
    m = "invokeSuspend"
    n = {
        "$this$callbackFlow",
        "callback",
        "request",
        "initialStatus"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$3"
    }
.end annotation


# instance fields
.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/example/utils/NetworkMonitor;


# direct methods
.method constructor <init>(Lcom/example/utils/NetworkMonitor;Lkotlin/coroutines/Continuation;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/example/utils/NetworkMonitor;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->this$0:Lcom/example/utils/NetworkMonitor;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method

.method static final invokeSuspend$lambda$0(Lcom/example/utils/NetworkMonitor;Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;)Lkotlin/Unit;
    .locals 2
    .param p0, "this$0"    # Lcom/example/utils/NetworkMonitor;
    .param p1, "$callback"    # Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;

    .line 75
    invoke-static {p0}, Lcom/example/utils/NetworkMonitor;->access$getConnectivityManager$p(Lcom/example/utils/NetworkMonitor;)Landroid/net/ConnectivityManager;

    move-result-object v0

    move-object v1, p1

    check-cast v1, Landroid/net/ConnectivityManager$NetworkCallback;

    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 76
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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

    new-instance v0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;

    iget-object v1, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->this$0:Lcom/example/utils/NetworkMonitor;

    invoke-direct {v0, v1, p2}, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;-><init>(Lcom/example/utils/NetworkMonitor;Lkotlin/coroutines/Continuation;)V

    iput-object p1, v0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lkotlinx/coroutines/channels/ProducerScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->invoke(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invoke(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/ProducerScope<",
            "-",
            "Lcom/example/utils/NetworkQuality;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object v0

    check-cast v0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {v0, v1}, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8
    .param p1, "$result"    # Ljava/lang/Object;

    iget-object v0, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/channels/ProducerScope;

    .local v0, "$this$callbackFlow":Lkotlinx/coroutines/channels/ProducerScope;
    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v1

    .line 30
    iget v2, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->label:I

    packed-switch v2, :pswitch_data_0

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    iget-object v1, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->L$3:Ljava/lang/Object;

    check-cast v1, Lcom/example/utils/NetworkQuality;

    .local v1, "initialStatus":Lcom/example/utils/NetworkQuality;
    iget-object v2, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->L$2:Ljava/lang/Object;

    check-cast v2, Landroid/net/NetworkRequest;

    .local v2, "request":Landroid/net/NetworkRequest;
    iget-object v3, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->L$1:Ljava/lang/Object;

    check-cast v3, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;

    .local v3, "callback":Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    goto :goto_1

    .end local v1    # "initialStatus":Lcom/example/utils/NetworkQuality;
    .end local v2    # "request":Landroid/net/NetworkRequest;
    .end local v3    # "callback":Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;
    :pswitch_1
    invoke-static {p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 31
    new-instance v2, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;

    iget-object v3, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->this$0:Lcom/example/utils/NetworkMonitor;

    invoke-direct {v2, v3, v0}, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;-><init>(Lcom/example/utils/NetworkMonitor;Lkotlinx/coroutines/channels/ProducerScope;)V

    move-object v3, v2

    .line 64
    .restart local v3    # "callback":Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;
    new-instance v2, Landroid/net/NetworkRequest$Builder;

    invoke-direct {v2}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 65
    const/16 v4, 0xc

    invoke-virtual {v2, v4}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    move-result-object v2

    .line 66
    invoke-virtual {v2}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    move-result-object v2

    .line 64
    nop

    .line 69
    .restart local v2    # "request":Landroid/net/NetworkRequest;
    iget-object v4, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->this$0:Lcom/example/utils/NetworkMonitor;

    invoke-virtual {v4}, Lcom/example/utils/NetworkMonitor;->isCurrentlyOnline()Z

    move-result v4

    if-eqz v4, :cond_0

    sget-object v4, Lcom/example/utils/NetworkQuality;->ONLINE_STABLE:Lcom/example/utils/NetworkQuality;

    goto :goto_0

    :cond_0
    sget-object v4, Lcom/example/utils/NetworkQuality;->ONLINE_UNSTABLE:Lcom/example/utils/NetworkQuality;

    .line 70
    .local v4, "initialStatus":Lcom/example/utils/NetworkQuality;
    :goto_0
    invoke-interface {v0, v4}, Lkotlinx/coroutines/channels/ProducerScope;->trySend-JP2dKIU(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    iget-object v5, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->this$0:Lcom/example/utils/NetworkMonitor;

    invoke-static {v5}, Lcom/example/utils/NetworkMonitor;->access$getConnectivityManager$p(Lcom/example/utils/NetworkMonitor;)Landroid/net/ConnectivityManager;

    move-result-object v5

    move-object v6, v3

    check-cast v6, Landroid/net/ConnectivityManager$NetworkCallback;

    invoke-virtual {v5, v2, v6}, Landroid/net/ConnectivityManager;->registerNetworkCallback(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 74
    iget-object v5, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->this$0:Lcom/example/utils/NetworkMonitor;

    new-instance v6, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$$ExternalSyntheticLambda0;

    invoke-direct {v6, v5, v3}, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$$ExternalSyntheticLambda0;-><init>(Lcom/example/utils/NetworkMonitor;Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;)V

    move-object v5, p0

    check-cast v5, Lkotlin/coroutines/Continuation;

    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    iput-object v7, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->L$0:Ljava/lang/Object;

    invoke-static {v3}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    iput-object v7, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->L$1:Ljava/lang/Object;

    invoke-static {v2}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    iput-object v7, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->L$2:Ljava/lang/Object;

    invoke-static {v4}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    iput-object v7, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->L$3:Ljava/lang/Object;

    const/4 v7, 0x1

    iput v7, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->label:I

    invoke-static {v0, v6, v5}, Lkotlinx/coroutines/channels/ProduceKt;->awaitClose(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_1

    .line 30
    return-object v1

    .line 74
    :cond_1
    move-object v1, v4

    .line 77
    .end local v4    # "initialStatus":Lcom/example/utils/NetworkQuality;
    .restart local v1    # "initialStatus":Lcom/example/utils/NetworkQuality;
    :goto_1
    sget-object v4, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v4

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
