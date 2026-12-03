.class Lcom/example/ui/ref/RefSettings$6;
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

    .line 124
    iput-object p1, p0, Lcom/example/ui/ref/RefSettings$6;->this$0:Lcom/example/ui/ref/RefSettings;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 128
    :try_start_0
    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 129
    iget-object v0, p0, Lcom/example/ui/ref/RefSettings$6;->this$0:Lcom/example/ui/ref/RefSettings;

    # getter for: Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;
    invoke-static {v0}, Lcom/example/ui/ref/RefSettings;->access$000(Lcom/example/ui/ref/RefSettings;)Landroid/app/Activity;

    move-result-object v0

    const-string v1, "com.example.MainActivity"

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 130
    iget-object v0, p0, Lcom/example/ui/ref/RefSettings$6;->this$0:Lcom/example/ui/ref/RefSettings;

    # getter for: Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;
    invoke-static {v0}, Lcom/example/ui/ref/RefSettings;->access$000(Lcom/example/ui/ref/RefSettings;)Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_19
    .catchall {:try_start_0 .. :try_end_19} :catchall_1a

    .line 133
    goto :goto_24

    .line 131
    :catchall_1a
    move-exception p1

    .line 132
    iget-object p1, p0, Lcom/example/ui/ref/RefSettings$6;->this$0:Lcom/example/ui/ref/RefSettings;

    const-string v0, "Full Guide"

    const-string v1, "The map and trail view could not be opened."

    # invokes: Lcom/example/ui/ref/RefSettings;->show(Ljava/lang/String;Ljava/lang/String;)V
    invoke-static {p1, v0, v1}, Lcom/example/ui/ref/RefSettings;->access$300(Lcom/example/ui/ref/RefSettings;Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    :goto_24
    return-void
.end method
