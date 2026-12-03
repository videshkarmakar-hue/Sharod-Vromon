.class Lcom/example/update/UpdateGate$2;
.super Ljava/lang/Object;
.source "UpdateGate.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/update/UpdateGate;->startDownload(Landroid/app/Activity;Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;Landroid/widget/Button;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$action:Landroid/widget/Button;

.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$progress:Landroid/widget/ProgressBar;

.field final synthetic val$status:Landroid/widget/TextView;

.field final synthetic val$target:Ljava/io/File;

.field final synthetic val$temp:Ljava/io/File;

.field final synthetic val$url:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;Ljava/io/File;Landroid/app/Activity;Landroid/widget/Button;)V
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 380
    iput-object p1, p0, Lcom/example/update/UpdateGate$2;->val$url:Ljava/lang/String;

    iput-object p2, p0, Lcom/example/update/UpdateGate$2;->val$temp:Ljava/io/File;

    iput-object p3, p0, Lcom/example/update/UpdateGate$2;->val$progress:Landroid/widget/ProgressBar;

    iput-object p4, p0, Lcom/example/update/UpdateGate$2;->val$status:Landroid/widget/TextView;

    iput-object p5, p0, Lcom/example/update/UpdateGate$2;->val$target:Ljava/io/File;

    iput-object p6, p0, Lcom/example/update/UpdateGate$2;->val$activity:Landroid/app/Activity;

    iput-object p7, p0, Lcom/example/update/UpdateGate$2;->val$action:Landroid/widget/Button;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 10

    .line 383
    nop

    .line 385
    :try_start_1
    iget-object v0, p0, Lcom/example/update/UpdateGate$2;->val$url:Ljava/lang/String;

    iget-object v1, p0, Lcom/example/update/UpdateGate$2;->val$temp:Ljava/io/File;

    iget-object v2, p0, Lcom/example/update/UpdateGate$2;->val$progress:Landroid/widget/ProgressBar;

    iget-object v3, p0, Lcom/example/update/UpdateGate$2;->val$status:Landroid/widget/TextView;

    # invokes: Lcom/example/update/UpdateGate;->download(Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;)V
    invoke-static {v0, v1, v2, v3}, Lcom/example/update/UpdateGate;->access$600(Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;)V

    .line 386
    iget-object v0, p0, Lcom/example/update/UpdateGate$2;->val$target:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_19

    .line 387
    iget-object v0, p0, Lcom/example/update/UpdateGate$2;->val$target:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 389
    :cond_19
    iget-object v0, p0, Lcom/example/update/UpdateGate$2;->val$temp:Ljava/io/File;

    iget-object v1, p0, Lcom/example/update/UpdateGate$2;->val$target:Ljava/io/File;

    invoke-virtual {v0, v1}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v0

    if-eqz v0, :cond_3b

    .line 392
    iget-object v0, p0, Lcom/example/update/UpdateGate$2;->val$activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/update/UpdateGate$2;->val$target:Ljava/io/File;

    # invokes: Lcom/example/update/UpdateGate;->validate(Landroid/app/Activity;Ljava/io/File;)Ljava/lang/String;
    invoke-static {v0, v1}, Lcom/example/update/UpdateGate;->access$700(Landroid/app/Activity;Ljava/io/File;)Ljava/lang/String;

    move-result-object v0

    .line 393
    if-nez v0, :cond_30

    .line 405
    const/4 v0, 0x0

    move-object v4, v0

    goto :goto_63

    .line 394
    :cond_30
    iget-object v1, p0, Lcom/example/update/UpdateGate$2;->val$target:Ljava/io/File;

    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 395
    new-instance v1, Ljava/io/IOException;

    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 390
    :cond_3b
    new-instance v0, Ljava/io/IOException;

    const-string v1, "Could not finalise the download."

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_43
    .catchall {:try_start_1 .. :try_end_43} :catchall_43

    .line 397
    :catchall_43
    move-exception v0

    .line 398
    iget-object v1, p0, Lcom/example/update/UpdateGate$2;->val$temp:Ljava/io/File;

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v1

    if-eqz v1, :cond_51

    .line 399
    iget-object v1, p0, Lcom/example/update/UpdateGate$2;->val$temp:Ljava/io/File;

    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 401
    :cond_51
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    .line 402
    if-eqz v0, :cond_60

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_5e

    goto :goto_60

    :cond_5e
    move-object v4, v0

    goto :goto_63

    .line 403
    :cond_60
    :goto_60
    const-string v0, "Download failed."

    move-object v4, v0

    .line 406
    :goto_63
    nop

    .line 407
    # getter for: Lcom/example/update/UpdateGate;->MAIN:Landroid/os/Handler;
    invoke-static {}, Lcom/example/update/UpdateGate;->access$500()Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Lcom/example/update/UpdateGate$2$1;

    iget-object v3, p0, Lcom/example/update/UpdateGate$2;->val$progress:Landroid/widget/ProgressBar;

    iget-object v5, p0, Lcom/example/update/UpdateGate$2;->val$status:Landroid/widget/TextView;

    iget-object v6, p0, Lcom/example/update/UpdateGate$2;->val$activity:Landroid/app/Activity;

    iget-object v7, p0, Lcom/example/update/UpdateGate$2;->val$target:Ljava/io/File;

    iget-object v8, p0, Lcom/example/update/UpdateGate$2;->val$action:Landroid/widget/Button;

    move-object v2, p0

    invoke-direct/range {v1 .. v8}, Lcom/example/update/UpdateGate$2$1;-><init>(Lcom/example/update/UpdateGate$2;Landroid/widget/ProgressBar;Ljava/lang/String;Landroid/widget/TextView;Landroid/app/Activity;Ljava/io/File;Landroid/widget/Button;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 435
    return-void
.end method
