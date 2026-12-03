.class Lcom/example/ui/settings/CustomizationDialog$3;
.super Ljava/lang/Object;
.source "CustomizationDialog.java"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/settings/CustomizationDialog;->show(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$ctx:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 123
    iput-object p1, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$ctx:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .registers 3

    .line 126
    iget-object p1, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$ctx:Landroid/content/Context;

    instance-of p1, p1, Landroid/app/Activity;

    if-eqz p1, :cond_13

    .line 127
    iget-object p1, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$ctx:Landroid/content/Context;

    check-cast p1, Landroid/app/Activity;

    .line 128
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_13

    invoke-virtual {p1}, Landroid/app/Activity;->recreate()V

    .line 130
    :cond_13
    return-void
.end method
