.class Lcom/example/ui/settings/CustomizationDialog$4;
.super Ljava/lang/Object;
.source "CustomizationDialog.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/settings/CustomizationDialog;->presetButton(Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)Landroid/widget/TextView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$k1:Ljava/lang/String;

.field final synthetic val$k2:Ljava/lang/String;

.field final synthetic val$sp:Landroid/content/SharedPreferences;

.field final synthetic val$v1:Z

.field final synthetic val$v2:Z


# direct methods
.method constructor <init>(Landroid/content/SharedPreferences;Ljava/lang/String;ZLjava/lang/String;Z)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 243
    iput-object p1, p0, Lcom/example/ui/settings/CustomizationDialog$4;->val$sp:Landroid/content/SharedPreferences;

    iput-object p2, p0, Lcom/example/ui/settings/CustomizationDialog$4;->val$k1:Ljava/lang/String;

    iput-boolean p3, p0, Lcom/example/ui/settings/CustomizationDialog$4;->val$v1:Z

    iput-object p4, p0, Lcom/example/ui/settings/CustomizationDialog$4;->val$k2:Ljava/lang/String;

    iput-boolean p5, p0, Lcom/example/ui/settings/CustomizationDialog$4;->val$v2:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 5

    .line 245
    iget-object v0, p0, Lcom/example/ui/settings/CustomizationDialog$4;->val$sp:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    iget-object v1, p0, Lcom/example/ui/settings/CustomizationDialog$4;->val$k1:Ljava/lang/String;

    iget-boolean v2, p0, Lcom/example/ui/settings/CustomizationDialog$4;->val$v1:Z

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    iget-object v1, p0, Lcom/example/ui/settings/CustomizationDialog$4;->val$k2:Ljava/lang/String;

    iget-boolean v2, p0, Lcom/example/ui/settings/CustomizationDialog$4;->val$v2:Z

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 246
    # invokes: Lcom/example/ui/settings/CustomizationDialog;->pulse(Landroid/view/View;)V
    invoke-static {p1}, Lcom/example/ui/settings/CustomizationDialog;->access$000(Landroid/view/View;)V

    .line 247
    return-void
.end method
