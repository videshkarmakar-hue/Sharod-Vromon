.class Lcom/example/ui/settings/CustomizationDialog$3;
.super Ljava/lang/Object;
.source "CustomizationDialog.java"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/settings/CustomizationDialog;->addSlider(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$box:Landroid/widget/LinearLayout;

.field final synthetic val$key:Ljava/lang/String;

.field final synthetic val$min:I

.field final synthetic val$sp:Landroid/content/SharedPreferences;

.field final synthetic val$vv:Landroid/widget/TextView;


# direct methods
.method constructor <init>(ILandroid/widget/TextView;Landroid/content/SharedPreferences;Ljava/lang/String;Landroid/widget/LinearLayout;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 210
    iput p1, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$min:I

    iput-object p2, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$vv:Landroid/widget/TextView;

    iput-object p3, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$sp:Landroid/content/SharedPreferences;

    iput-object p4, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$key:Ljava/lang/String;

    iput-object p5, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$box:Landroid/widget/LinearLayout;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .registers 6

    .line 212
    iget p1, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$min:I

    add-int/2addr p2, p1

    .line 213
    iget-object p1, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$vv:Landroid/widget/TextView;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "%"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 214
    if-eqz p3, :cond_2c

    iget-object p1, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$sp:Landroid/content/SharedPreferences;

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    iget-object p3, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$key:Ljava/lang/String;

    invoke-interface {p1, p3, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 215
    :cond_2c
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 2

    .line 216
    iget-object p1, p0, Lcom/example/ui/settings/CustomizationDialog$3;->val$box:Landroid/widget/LinearLayout;

    # invokes: Lcom/example/ui/settings/CustomizationDialog;->pulse(Landroid/view/View;)V
    invoke-static {p1}, Lcom/example/ui/settings/CustomizationDialog;->access$000(Landroid/view/View;)V

    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 2

    .line 217
    return-void
.end method
