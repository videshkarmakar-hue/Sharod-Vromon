.class Lcom/example/ui/ref/RefSettings$1;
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

    .line 69
    iput-object p1, p0, Lcom/example/ui/ref/RefSettings$1;->this$0:Lcom/example/ui/ref/RefSettings;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 72
    iget-object p1, p0, Lcom/example/ui/ref/RefSettings$1;->this$0:Lcom/example/ui/ref/RefSettings;

    # getter for: Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;
    invoke-static {p1}, Lcom/example/ui/ref/RefSettings;->access$000(Lcom/example/ui/ref/RefSettings;)Landroid/app/Activity;

    move-result-object p1

    invoke-static {p1}, Lcom/example/ui/settings/CustomizationDialog;->show(Landroid/content/Context;)V

    .line 73
    return-void
.end method
