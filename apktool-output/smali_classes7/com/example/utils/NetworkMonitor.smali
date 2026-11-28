.class public final Lcom/example/utils/NetworkMonitor;
.super Ljava/lang/Object;
.source "NetworkMonitor.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0006\u0010\u0008\u001a\u00020\tR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/example/utils/NetworkMonitor;",
        "",
        "context",
        "Landroid/content/Context;",
        "<init>",
        "(Landroid/content/Context;)V",
        "connectivityManager",
        "Landroid/net/ConnectivityManager;",
        "isCurrentlyOnline",
        "",
        "networkStatusFlow",
        "Lkotlinx/coroutines/flow/Flow;",
        "Lcom/example/utils/NetworkQuality;",
        "getNetworkStatusFlow",
        "()Lkotlinx/coroutines/flow/Flow;",
        "app"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final connectivityManager:Landroid/net/ConnectivityManager;

.field private final networkStatusFlow:Lkotlinx/coroutines/flow/Flow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/Flow<",
            "Lcom/example/utils/NetworkQuality;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x8

    sput v0, Lcom/example/utils/NetworkMonitor;->$stable:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "connectivity"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.net.ConnectivityManager"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/net/ConnectivityManager;

    iput-object v0, p0, Lcom/example/utils/NetworkMonitor;->connectivityManager:Landroid/net/ConnectivityManager;

    .line 77
    nop

    .line 30
    new-instance v0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;-><init>(Lcom/example/utils/NetworkMonitor;Lkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/jvm/functions/Function2;

    invoke-static {v0}, Lkotlinx/coroutines/flow/FlowKt;->callbackFlow(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;

    move-result-object v0

    .line 77
    invoke-static {v0}, Lkotlinx/coroutines/flow/FlowKt;->distinctUntilChanged(Lkotlinx/coroutines/flow/Flow;)Lkotlinx/coroutines/flow/Flow;

    move-result-object v0

    iput-object v0, p0, Lcom/example/utils/NetworkMonitor;->networkStatusFlow:Lkotlinx/coroutines/flow/Flow;

    .line 19
    return-void
.end method

.method public static final synthetic access$getConnectivityManager$p(Lcom/example/utils/NetworkMonitor;)Landroid/net/ConnectivityManager;
    .locals 1
    .param p0, "$this"    # Lcom/example/utils/NetworkMonitor;

    .line 19
    iget-object v0, p0, Lcom/example/utils/NetworkMonitor;->connectivityManager:Landroid/net/ConnectivityManager;

    return-object v0
.end method


# virtual methods
.method public final getNetworkStatusFlow()Lkotlinx/coroutines/flow/Flow;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/Flow<",
            "Lcom/example/utils/NetworkQuality;",
            ">;"
        }
    .end annotation

    .line 30
    iget-object v0, p0, Lcom/example/utils/NetworkMonitor;->networkStatusFlow:Lkotlinx/coroutines/flow/Flow;

    return-object v0
.end method

.method public final isCurrentlyOnline()Z
    .locals 4

    .line 24
    iget-object v0, p0, Lcom/example/utils/NetworkMonitor;->connectivityManager:Landroid/net/ConnectivityManager;

    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 25
    .local v0, "activeNetwork":Landroid/net/Network;
    :cond_0
    iget-object v2, p0, Lcom/example/utils/NetworkMonitor;->connectivityManager:Landroid/net/ConnectivityManager;

    invoke-virtual {v2, v0}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v2

    if-nez v2, :cond_1

    return v1

    .line 26
    .local v2, "capabilities":Landroid/net/NetworkCapabilities;
    :cond_1
    const/16 v3, 0xc

    invoke-virtual {v2, v3}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 27
    const/16 v3, 0x10

    invoke-virtual {v2, v3}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    move-result v3

    if-eqz v3, :cond_2

    const/4 v1, 0x1

    goto :goto_0

    :cond_2
    nop

    .line 26
    :goto_0
    return v1
.end method
