.class Lcom/example/ui/m3/SettingsScreen$5;
.super Ljava/lang/Object;
.source "SettingsScreen.java"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/SettingsScreen;->appearance()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/SettingsScreen;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/SettingsScreen;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 166
    iput-object p1, p0, Lcom/example/ui/m3/SettingsScreen$5;->this$0:Lcom/example/ui/m3/SettingsScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .registers 4

    .line 168
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 2

    .line 171
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 4

    .line 175
    iget-object v0, p0, Lcom/example/ui/m3/SettingsScreen$5;->this$0:Lcom/example/ui/m3/SettingsScreen;

    # invokes: Lcom/example/ui/m3/SettingsScreen;->prefs()Landroid/content/SharedPreferences;
    invoke-static {v0}, Lcom/example/ui/m3/SettingsScreen;->access$300(Lcom/example/ui/m3/SettingsScreen;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-virtual {p1}, Landroid/widget/SeekBar;->getProgress()I

    move-result p1

    add-int/lit8 p1, p1, 0x50

    const-string v1, "font_scale"

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 176
    iget-object p1, p0, Lcom/example/ui/m3/SettingsScreen$5;->this$0:Lcom/example/ui/m3/SettingsScreen;

    # getter for: Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;
    invoke-static {p1}, Lcom/example/ui/m3/SettingsScreen;->access$100(Lcom/example/ui/m3/SettingsScreen;)Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Activity;->recreate()V

    .line 177
    return-void
.end method
