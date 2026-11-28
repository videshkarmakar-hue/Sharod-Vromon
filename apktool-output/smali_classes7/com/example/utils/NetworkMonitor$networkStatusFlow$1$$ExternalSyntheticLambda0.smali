.class public final synthetic Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic f$0:Lcom/example/utils/NetworkMonitor;

.field public final synthetic f$1:Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;


# direct methods
.method public synthetic constructor <init>(Lcom/example/utils/NetworkMonitor;Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$$ExternalSyntheticLambda0;->f$0:Lcom/example/utils/NetworkMonitor;

    iput-object p2, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$$ExternalSyntheticLambda0;->f$1:Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$$ExternalSyntheticLambda0;->f$0:Lcom/example/utils/NetworkMonitor;

    iget-object v1, p0, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$$ExternalSyntheticLambda0;->f$1:Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;

    invoke-static {v0, v1}, Lcom/example/utils/NetworkMonitor$networkStatusFlow$1;->invokeSuspend$lambda$0(Lcom/example/utils/NetworkMonitor;Lcom/example/utils/NetworkMonitor$networkStatusFlow$1$callback$1;)Lkotlin/Unit;

    move-result-object v0

    return-object v0
.end method
