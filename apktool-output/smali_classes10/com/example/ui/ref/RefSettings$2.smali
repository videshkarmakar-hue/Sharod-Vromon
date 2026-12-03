.class Lcom/example/ui/ref/RefSettings$2;
.super Ljava/lang/Object;
.source "RefSettings.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefSettings;->build()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefSettings;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefSettings;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 77
    iput-object p1, p0, Lcom/example/ui/ref/RefSettings$2;->this$0:Lcom/example/ui/ref/RefSettings;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 80
    iget-object p1, p0, Lcom/example/ui/ref/RefSettings$2;->this$0:Lcom/example/ui/ref/RefSettings;

    # getter for: Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;
    invoke-static {p1}, Lcom/example/ui/ref/RefSettings;->access$000(Lcom/example/ui/ref/RefSettings;)Landroid/app/Activity;

    move-result-object p1

    const-string v0, "pandal_prefs"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 81
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->darkMode()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    const-string v1, "dark_mode"

    invoke-interface {p1, v1, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 82
    iget-object p1, p0, Lcom/example/ui/ref/RefSettings$2;->this$0:Lcom/example/ui/ref/RefSettings;

    # getter for: Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;
    invoke-static {p1}, Lcom/example/ui/ref/RefSettings;->access$000(Lcom/example/ui/ref/RefSettings;)Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Activity;->recreate()V

    .line 83
    return-void
.end method
