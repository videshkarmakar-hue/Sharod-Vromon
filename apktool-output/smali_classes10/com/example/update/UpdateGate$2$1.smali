.class Lcom/example/update/UpdateGate$2$1;
.super Ljava/lang/Object;
.source "UpdateGate.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/update/UpdateGate$2;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/update/UpdateGate$2;

.field final synthetic val$action:Landroid/widget/Button;

.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$failure:Ljava/lang/String;

.field final synthetic val$progress:Landroid/widget/ProgressBar;

.field final synthetic val$status:Landroid/widget/TextView;

.field final synthetic val$target:Ljava/io/File;


# direct methods
.method constructor <init>(Lcom/example/update/UpdateGate$2;Landroid/widget/ProgressBar;Ljava/lang/String;Landroid/widget/TextView;Landroid/app/Activity;Ljava/io/File;Landroid/widget/Button;)V
    .registers 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010,
            0x1010,
            0x1010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null,
            null,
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

    .line 425
    iput-object p2, p0, Lcom/example/update/UpdateGate$2$1;->val$progress:Landroid/widget/ProgressBar;

    iput-object p3, p0, Lcom/example/update/UpdateGate$2$1;->val$failure:Ljava/lang/String;

    iput-object p4, p0, Lcom/example/update/UpdateGate$2$1;->val$status:Landroid/widget/TextView;

    iput-object p5, p0, Lcom/example/update/UpdateGate$2$1;->val$activity:Landroid/app/Activity;

    iput-object p6, p0, Lcom/example/update/UpdateGate$2$1;->val$target:Ljava/io/File;

    iput-object p7, p0, Lcom/example/update/UpdateGate$2$1;->val$action:Landroid/widget/Button;

    iput-object p1, p0, Lcom/example/update/UpdateGate$2$1;->this$0:Lcom/example/update/UpdateGate$2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .line 429
    :try_start_0
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$progress:Landroid/widget/ProgressBar;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    .line 430
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$failure:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_41

    .line 431
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$progress:Landroid/widget/ProgressBar;

    const/16 v2, 0x64

    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 432
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$status:Landroid/widget/TextView;

    const-string v2, "Download complete."

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 433
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$activity:Landroid/app/Activity;

    # invokes: Lcom/example/update/UpdateGate;->canInstall(Landroid/app/Activity;)Z
    invoke-static {v0}, Lcom/example/update/UpdateGate;->access$800(Landroid/app/Activity;)Z

    move-result v0

    if-eqz v0, :cond_2d

    .line 434
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/update/UpdateGate$2$1;->val$target:Ljava/io/File;

    iget-object v2, p0, Lcom/example/update/UpdateGate$2$1;->val$status:Landroid/widget/TextView;

    iget-object v3, p0, Lcom/example/update/UpdateGate$2$1;->val$action:Landroid/widget/Button;

    # invokes: Lcom/example/update/UpdateGate;->install(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V
    invoke-static {v0, v1, v2, v3}, Lcom/example/update/UpdateGate;->access$900(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V

    goto :goto_6e

    .line 436
    :cond_2d
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$action:Landroid/widget/Button;

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setEnabled(Z)V

    .line 437
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$action:Landroid/widget/Button;

    const-string v1, "Allow installs"

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 438
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$status:Landroid/widget/TextView;

    const-string v1, "Allow installs from this app to finish the update."

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_6e

    .line 442
    :cond_41
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$progress:Landroid/widget/ProgressBar;

    const/16 v2, 0x8

    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 443
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$action:Landroid/widget/Button;

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setEnabled(Z)V

    .line 444
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$action:Landroid/widget/Button;

    const-string v1, "Retry"

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 445
    iget-object v0, p0, Lcom/example/update/UpdateGate$2$1;->val$status:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/example/update/UpdateGate$2$1;->val$failure:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " Check your connection and try again."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_6e
    .catchall {:try_start_0 .. :try_end_6e} :catchall_6f

    .line 450
    :goto_6e
    goto :goto_70

    .line 448
    :catchall_6f
    move-exception v0

    .line 451
    :goto_70
    return-void
.end method
