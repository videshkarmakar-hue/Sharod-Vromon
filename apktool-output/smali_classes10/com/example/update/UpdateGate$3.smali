.class Lcom/example/update/UpdateGate$3;
.super Ljava/lang/Object;
.source "UpdateGate.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/update/UpdateGate;->download(Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$percent:I

.field final synthetic val$progress:Landroid/widget/ProgressBar;

.field final synthetic val$status:Landroid/widget/TextView;


# direct methods
.method constructor <init>(ILandroid/widget/ProgressBar;Landroid/widget/TextView;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 466
    iput p1, p0, Lcom/example/update/UpdateGate$3;->val$percent:I

    iput-object p2, p0, Lcom/example/update/UpdateGate$3;->val$progress:Landroid/widget/ProgressBar;

    iput-object p3, p0, Lcom/example/update/UpdateGate$3;->val$status:Landroid/widget/TextView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 469
    iget v0, p0, Lcom/example/update/UpdateGate$3;->val$percent:I

    if-ltz v0, :cond_2b

    .line 470
    iget-object v0, p0, Lcom/example/update/UpdateGate$3;->val$progress:Landroid/widget/ProgressBar;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    .line 471
    iget-object v0, p0, Lcom/example/update/UpdateGate$3;->val$progress:Landroid/widget/ProgressBar;

    iget v1, p0, Lcom/example/update/UpdateGate$3;->val$percent:I

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 472
    iget-object v0, p0, Lcom/example/update/UpdateGate$3;->val$status:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget v2, p0, Lcom/example/update/UpdateGate$3;->val$percent:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "% downloaded"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 474
    :cond_2b
    return-void
.end method
