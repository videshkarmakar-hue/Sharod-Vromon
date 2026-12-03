.class Lcom/example/update/UpdateGate$1;
.super Ljava/lang/Object;
.source "UpdateGate.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/update/UpdateGate;->check(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$host:Landroid/app/Activity;


# direct methods
.method constructor <init>(Landroid/app/Activity;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 101
    iput-object p1, p0, Lcom/example/update/UpdateGate$1;->val$host:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .line 104
    nop

    .line 106
    :try_start_1
    # invokes: Lcom/example/update/UpdateGate;->fetchLatest()Lcom/example/update/UpdateGate$Release;
    invoke-static {}, Lcom/example/update/UpdateGate;->access$000()Lcom/example/update/UpdateGate$Release;

    move-result-object v0
    :try_end_5
    .catchall {:try_start_1 .. :try_end_5} :catchall_6

    .line 109
    goto :goto_8

    .line 107
    :catchall_6
    move-exception v0

    const/4 v0, 0x0

    .line 110
    :goto_8
    nop

    .line 111
    # getter for: Lcom/example/update/UpdateGate;->MAIN:Landroid/os/Handler;
    invoke-static {}, Lcom/example/update/UpdateGate;->access$500()Landroid/os/Handler;

    move-result-object v1

    new-instance v2, Lcom/example/update/UpdateGate$1$1;

    iget-object v3, p0, Lcom/example/update/UpdateGate$1;->val$host:Landroid/app/Activity;

    invoke-direct {v2, p0, v3, v0}, Lcom/example/update/UpdateGate$1$1;-><init>(Lcom/example/update/UpdateGate$1;Landroid/app/Activity;Lcom/example/update/UpdateGate$Release;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 136
    return-void
.end method
