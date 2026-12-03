.class Lcom/example/ui/m3/SettingsScreen$10;
.super Ljava/lang/Object;
.source "SettingsScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/SettingsScreen;->data()Landroid/view/View;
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

    .line 233
    iput-object p1, p0, Lcom/example/ui/m3/SettingsScreen$10;->this$0:Lcom/example/ui/m3/SettingsScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 237
    :try_start_0
    const-string p1, "com.example.update.UpdateGate"

    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    .line 238
    const-string v0, "checkNow"

    const-class v1, Landroid/app/Activity;

    filled-new-array {v1}, [Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    iget-object v0, p0, Lcom/example/ui/m3/SettingsScreen$10;->this$0:Lcom/example/ui/m3/SettingsScreen;

    # getter for: Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;
    invoke-static {v0}, Lcom/example/ui/m3/SettingsScreen;->access$100(Lcom/example/ui/m3/SettingsScreen;)Landroid/app/Activity;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_20
    .catchall {:try_start_0 .. :try_end_20} :catchall_21

    .line 241
    goto :goto_2b

    .line 239
    :catchall_21
    move-exception p1

    .line 240
    iget-object p1, p0, Lcom/example/ui/m3/SettingsScreen$10;->this$0:Lcom/example/ui/m3/SettingsScreen;

    const-string v0, "Check for updates"

    const-string v1, "Update check is unavailable right now."

    # invokes: Lcom/example/ui/m3/SettingsScreen;->message(Ljava/lang/String;Ljava/lang/String;)V
    invoke-static {p1, v0, v1}, Lcom/example/ui/m3/SettingsScreen;->access$400(Lcom/example/ui/m3/SettingsScreen;Ljava/lang/String;Ljava/lang/String;)V

    .line 242
    :goto_2b
    return-void
.end method
