.class Lcom/example/update/UpdateGate$1$1;
.super Ljava/lang/Object;
.source "UpdateGate.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/update/UpdateGate$1;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/update/UpdateGate$1;

.field final synthetic val$found:Lcom/example/update/UpdateGate$Release;

.field final synthetic val$host:Landroid/app/Activity;


# direct methods
.method constructor <init>(Lcom/example/update/UpdateGate$1;Landroid/app/Activity;Lcom/example/update/UpdateGate$Release;)V
    .registers 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 111
    iput-object p2, p0, Lcom/example/update/UpdateGate$1$1;->val$host:Landroid/app/Activity;

    iput-object p3, p0, Lcom/example/update/UpdateGate$1$1;->val$found:Lcom/example/update/UpdateGate$Release;

    iput-object p1, p0, Lcom/example/update/UpdateGate$1$1;->this$0:Lcom/example/update/UpdateGate$1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .line 114
    # getter for: Lcom/example/update/UpdateGate;->LOCK:Ljava/lang/Object;
    invoke-static {}, Lcom/example/update/UpdateGate;->access$100()Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 115
    const/4 v1, 0x0

    :try_start_6
    # setter for: Lcom/example/update/UpdateGate;->fetching:Z
    invoke-static {v1}, Lcom/example/update/UpdateGate;->access$202(Z)Z

    .line 116
    monitor-exit v0
    :try_end_a
    .catchall {:try_start_6 .. :try_end_a} :catchall_41

    .line 117
    iget-object v0, p0, Lcom/example/update/UpdateGate$1$1;->val$host:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_13

    .line 118
    return-void

    .line 120
    :cond_13
    iget-object v0, p0, Lcom/example/update/UpdateGate$1$1;->val$host:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-eqz v0, :cond_1c

    .line 121
    return-void

    .line 123
    :cond_1c
    iget-object v0, p0, Lcom/example/update/UpdateGate$1$1;->val$found:Lcom/example/update/UpdateGate$Release;

    if-eqz v0, :cond_40

    iget-object v0, p0, Lcom/example/update/UpdateGate$1$1;->val$found:Lcom/example/update/UpdateGate$Release;

    iget-object v0, v0, Lcom/example/update/UpdateGate$Release;->apkUrl:Ljava/lang/String;

    if-nez v0, :cond_27

    goto :goto_40

    .line 126
    :cond_27
    iget-object v0, p0, Lcom/example/update/UpdateGate$1$1;->val$found:Lcom/example/update/UpdateGate$Release;

    iget-wide v0, v0, Lcom/example/update/UpdateGate$Release;->versionCode:J

    iget-object v2, p0, Lcom/example/update/UpdateGate$1$1;->val$host:Landroid/app/Activity;

    # invokes: Lcom/example/update/UpdateGate;->installedVersionCode(Landroid/content/Context;)J
    invoke-static {v2}, Lcom/example/update/UpdateGate;->access$300(Landroid/content/Context;)J

    move-result-wide v2

    cmp-long v0, v0, v2

    if-gtz v0, :cond_36

    .line 127
    return-void

    .line 130
    :cond_36
    :try_start_36
    iget-object v0, p0, Lcom/example/update/UpdateGate$1$1;->val$host:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/update/UpdateGate$1$1;->val$found:Lcom/example/update/UpdateGate$Release;

    # invokes: Lcom/example/update/UpdateGate;->showDialog(Landroid/app/Activity;Lcom/example/update/UpdateGate$Release;)V
    invoke-static {v0, v1}, Lcom/example/update/UpdateGate;->access$400(Landroid/app/Activity;Lcom/example/update/UpdateGate$Release;)V
    :try_end_3d
    .catchall {:try_start_36 .. :try_end_3d} :catchall_3e

    .line 133
    goto :goto_3f

    .line 131
    :catchall_3e
    move-exception v0

    .line 134
    :goto_3f
    return-void

    .line 124
    :cond_40
    :goto_40
    return-void

    .line 116
    :catchall_41
    move-exception v1

    :try_start_42
    monitor-exit v0
    :try_end_43
    .catchall {:try_start_42 .. :try_end_43} :catchall_41

    throw v1
.end method
