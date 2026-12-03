.class Lcom/example/ui/m3/SettingsScreen$8;
.super Ljava/lang/Object;
.source "SettingsScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/SettingsScreen;->feedback()Landroid/view/View;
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

    .line 208
    iput-object p1, p0, Lcom/example/ui/m3/SettingsScreen$8;->this$0:Lcom/example/ui/m3/SettingsScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 211
    iget-object p1, p0, Lcom/example/ui/m3/SettingsScreen$8;->this$0:Lcom/example/ui/m3/SettingsScreen;

    # invokes: Lcom/example/ui/m3/SettingsScreen;->prefs()Landroid/content/SharedPreferences;
    invoke-static {p1}, Lcom/example/ui/m3/SettingsScreen;->access$300(Lcom/example/ui/m3/SettingsScreen;)Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 212
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->showImages()Z

    move-result v0

    .line 211
    xor-int/lit8 v0, v0, 0x1

    const-string v1, "show_images"

    invoke-interface {p1, v1, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 212
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 213
    iget-object p1, p0, Lcom/example/ui/m3/SettingsScreen$8;->this$0:Lcom/example/ui/m3/SettingsScreen;

    # getter for: Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;
    invoke-static {p1}, Lcom/example/ui/m3/SettingsScreen;->access$100(Lcom/example/ui/m3/SettingsScreen;)Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Activity;->recreate()V

    .line 214
    return-void
.end method
