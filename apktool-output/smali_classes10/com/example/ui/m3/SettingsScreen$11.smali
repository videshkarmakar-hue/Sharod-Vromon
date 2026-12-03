.class Lcom/example/ui/m3/SettingsScreen$11;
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

    .line 246
    iput-object p1, p0, Lcom/example/ui/m3/SettingsScreen$11;->this$0:Lcom/example/ui/m3/SettingsScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 249
    iget-object p1, p0, Lcom/example/ui/m3/SettingsScreen$11;->this$0:Lcom/example/ui/m3/SettingsScreen;

    # invokes: Lcom/example/ui/m3/SettingsScreen;->clearCache()V
    invoke-static {p1}, Lcom/example/ui/m3/SettingsScreen;->access$500(Lcom/example/ui/m3/SettingsScreen;)V

    .line 250
    iget-object p1, p0, Lcom/example/ui/m3/SettingsScreen$11;->this$0:Lcom/example/ui/m3/SettingsScreen;

    const-string v0, "Cache cleared"

    const-string v1, "Temporary update files were removed."

    # invokes: Lcom/example/ui/m3/SettingsScreen;->message(Ljava/lang/String;Ljava/lang/String;)V
    invoke-static {p1, v0, v1}, Lcom/example/ui/m3/SettingsScreen;->access$400(Lcom/example/ui/m3/SettingsScreen;Ljava/lang/String;Ljava/lang/String;)V

    .line 251
    return-void
.end method
