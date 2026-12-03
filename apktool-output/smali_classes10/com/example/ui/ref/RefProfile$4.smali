.class Lcom/example/ui/ref/RefProfile$4;
.super Ljava/lang/Object;
.source "RefProfile.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefProfile;->build()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefProfile;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefProfile;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 95
    iput-object p1, p0, Lcom/example/ui/ref/RefProfile$4;->this$0:Lcom/example/ui/ref/RefProfile;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 99
    :try_start_0
    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 100
    iget-object v0, p0, Lcom/example/ui/ref/RefProfile$4;->this$0:Lcom/example/ui/ref/RefProfile;

    # getter for: Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;
    invoke-static {v0}, Lcom/example/ui/ref/RefProfile;->access$000(Lcom/example/ui/ref/RefProfile;)Landroid/app/Activity;

    move-result-object v0

    const-string v1, "com.example.MainActivity"

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 101
    iget-object v0, p0, Lcom/example/ui/ref/RefProfile$4;->this$0:Lcom/example/ui/ref/RefProfile;

    # getter for: Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;
    invoke-static {v0}, Lcom/example/ui/ref/RefProfile;->access$000(Lcom/example/ui/ref/RefProfile;)Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_19
    .catchall {:try_start_0 .. :try_end_19} :catchall_1a

    .line 104
    goto :goto_24

    .line 102
    :catchall_1a
    move-exception p1

    .line 103
    iget-object p1, p0, Lcom/example/ui/ref/RefProfile$4;->this$0:Lcom/example/ui/ref/RefProfile;

    const-string v0, "Full Guide"

    const-string v1, "The map and trail view could not be opened."

    # invokes: Lcom/example/ui/ref/RefProfile;->show(Ljava/lang/String;Ljava/lang/String;)V
    invoke-static {p1, v0, v1}, Lcom/example/ui/ref/RefProfile;->access$100(Lcom/example/ui/ref/RefProfile;Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    :goto_24
    return-void
.end method
