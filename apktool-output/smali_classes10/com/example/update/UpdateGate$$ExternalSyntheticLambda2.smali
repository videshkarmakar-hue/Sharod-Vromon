.class public final synthetic Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic f$0:Ljava/io/File;

.field public final synthetic f$1:Landroid/app/Activity;

.field public final synthetic f$2:Landroid/widget/TextView;

.field public final synthetic f$3:Landroid/widget/Button;

.field public final synthetic f$4:Landroid/app/AlertDialog;

.field public final synthetic f$5:Lcom/example/update/UpdateGate$Release;

.field public final synthetic f$6:Landroid/widget/ProgressBar;


# direct methods
.method public synthetic constructor <init>(Ljava/io/File;Landroid/app/Activity;Landroid/widget/TextView;Landroid/widget/Button;Landroid/app/AlertDialog;Lcom/example/update/UpdateGate$Release;Landroid/widget/ProgressBar;)V
    .registers 8

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$0:Ljava/io/File;

    iput-object p2, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$1:Landroid/app/Activity;

    iput-object p3, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$2:Landroid/widget/TextView;

    iput-object p4, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$3:Landroid/widget/Button;

    iput-object p5, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$4:Landroid/app/AlertDialog;

    iput-object p6, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$5:Lcom/example/update/UpdateGate$Release;

    iput-object p7, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$6:Landroid/widget/ProgressBar;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .registers 10

    .line 0
    iget-object v0, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$0:Ljava/io/File;

    iget-object v1, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$1:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$2:Landroid/widget/TextView;

    iget-object v3, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$3:Landroid/widget/Button;

    iget-object v4, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$4:Landroid/app/AlertDialog;

    iget-object v5, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$5:Lcom/example/update/UpdateGate$Release;

    iget-object v6, p0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;->f$6:Landroid/widget/ProgressBar;

    move-object v7, p1

    invoke-static/range {v0 .. v7}, Lcom/example/update/UpdateGate;->lambda$showDialog$2(Ljava/io/File;Landroid/app/Activity;Landroid/widget/TextView;Landroid/widget/Button;Landroid/app/AlertDialog;Lcom/example/update/UpdateGate$Release;Landroid/widget/ProgressBar;Landroid/view/View;)V

    return-void
.end method
