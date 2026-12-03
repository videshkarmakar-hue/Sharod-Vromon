.class Lcom/example/update/UpdateGate$4;
.super Ljava/lang/Object;
.source "UpdateGate.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/update/UpdateGate;->watchInstallPermission(Landroid/app/Activity;Landroid/app/AlertDialog;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$action:Landroid/widget/Button;

.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$apk:Ljava/io/File;

.field final synthetic val$attempts:[I

.field final synthetic val$dialog:Landroid/app/AlertDialog;

.field final synthetic val$handler:Landroid/os/Handler;

.field final synthetic val$status:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Landroid/app/AlertDialog;Landroid/app/Activity;Landroid/widget/Button;Landroid/widget/TextView;Ljava/io/File;[ILandroid/os/Handler;)V
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 516
    iput-object p1, p0, Lcom/example/update/UpdateGate$4;->val$dialog:Landroid/app/AlertDialog;

    iput-object p2, p0, Lcom/example/update/UpdateGate$4;->val$activity:Landroid/app/Activity;

    iput-object p3, p0, Lcom/example/update/UpdateGate$4;->val$action:Landroid/widget/Button;

    iput-object p4, p0, Lcom/example/update/UpdateGate$4;->val$status:Landroid/widget/TextView;

    iput-object p5, p0, Lcom/example/update/UpdateGate$4;->val$apk:Ljava/io/File;

    iput-object p6, p0, Lcom/example/update/UpdateGate$4;->val$attempts:[I

    iput-object p7, p0, Lcom/example/update/UpdateGate$4;->val$handler:Landroid/os/Handler;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .line 519
    iget-object v0, p0, Lcom/example/update/UpdateGate$4;->val$dialog:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->isShowing()Z

    move-result v0

    if-nez v0, :cond_9

    .line 520
    return-void

    .line 522
    :cond_9
    iget-object v0, p0, Lcom/example/update/UpdateGate$4;->val$activity:Landroid/app/Activity;

    # invokes: Lcom/example/update/UpdateGate;->canInstall(Landroid/app/Activity;)Z
    invoke-static {v0}, Lcom/example/update/UpdateGate;->access$800(Landroid/app/Activity;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_31

    .line 523
    iget-object v0, p0, Lcom/example/update/UpdateGate$4;->val$action:Landroid/widget/Button;

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setEnabled(Z)V

    .line 524
    iget-object v0, p0, Lcom/example/update/UpdateGate$4;->val$action:Landroid/widget/Button;

    const-string v1, "INSTALL UPDATE"

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 525
    iget-object v0, p0, Lcom/example/update/UpdateGate$4;->val$status:Landroid/widget/TextView;

    const-string v1, "Permission granted. Finishing the update."

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 526
    iget-object v0, p0, Lcom/example/update/UpdateGate$4;->val$activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/update/UpdateGate$4;->val$apk:Ljava/io/File;

    iget-object v2, p0, Lcom/example/update/UpdateGate$4;->val$status:Landroid/widget/TextView;

    iget-object v3, p0, Lcom/example/update/UpdateGate$4;->val$action:Landroid/widget/Button;

    # invokes: Lcom/example/update/UpdateGate;->install(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V
    invoke-static {v0, v1, v2, v3}, Lcom/example/update/UpdateGate;->access$900(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V

    .line 527
    return-void

    .line 529
    :cond_31
    iget-object v0, p0, Lcom/example/update/UpdateGate$4;->val$attempts:[I

    const/4 v2, 0x0

    aget v3, v0, v2

    add-int/2addr v3, v1

    aput v3, v0, v2

    .line 530
    iget-object v0, p0, Lcom/example/update/UpdateGate$4;->val$attempts:[I

    aget v0, v0, v2

    const/16 v1, 0x96

    if-ge v0, v1, :cond_48

    .line 531
    iget-object v0, p0, Lcom/example/update/UpdateGate$4;->val$handler:Landroid/os/Handler;

    const-wide/16 v1, 0x320

    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 533
    :cond_48
    return-void
.end method
