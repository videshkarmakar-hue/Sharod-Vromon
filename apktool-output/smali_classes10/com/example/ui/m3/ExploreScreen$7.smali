.class Lcom/example/ui/m3/ExploreScreen$7;
.super Ljava/lang/Object;
.source "ExploreScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/ExploreScreen;->showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/ExploreScreen;

.field final synthetic val$fromList:Z

.field final synthetic val$pandal:Lcom/example/ui/m3/Data$Pandal;

.field final synthetic val$visited:Z


# direct methods
.method constructor <init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;ZZ)V
    .registers 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 351
    iput-object p2, p0, Lcom/example/ui/m3/ExploreScreen$7;->val$pandal:Lcom/example/ui/m3/Data$Pandal;

    iput-boolean p3, p0, Lcom/example/ui/m3/ExploreScreen$7;->val$visited:Z

    iput-boolean p4, p0, Lcom/example/ui/m3/ExploreScreen$7;->val$fromList:Z

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen$7;->this$0:Lcom/example/ui/m3/ExploreScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 354
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$7;->this$0:Lcom/example/ui/m3/ExploreScreen;

    # getter for: Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;
    invoke-static {p1}, Lcom/example/ui/m3/ExploreScreen;->access$400(Lcom/example/ui/m3/ExploreScreen;)Landroid/app/Activity;

    move-result-object p1

    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen$7;->val$pandal:Lcom/example/ui/m3/Data$Pandal;

    iget-object v0, v0, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    iget-boolean v1, p0, Lcom/example/ui/m3/ExploreScreen$7;->val$visited:Z

    xor-int/lit8 v1, v1, 0x1

    invoke-static {p1, v0, v1}, Lcom/example/ui/m3/Visits;->set(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 355
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$7;->this$0:Lcom/example/ui/m3/ExploreScreen;

    # getter for: Lcom/example/ui/m3/ExploreScreen;->host:Lcom/example/ui/m3/Shell$Host;
    invoke-static {p1}, Lcom/example/ui/m3/ExploreScreen;->access$600(Lcom/example/ui/m3/ExploreScreen;)Lcom/example/ui/m3/Shell$Host;

    move-result-object p1

    invoke-interface {p1}, Lcom/example/ui/m3/Shell$Host;->refreshTrips()V

    .line 356
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$7;->this$0:Lcom/example/ui/m3/ExploreScreen;

    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen$7;->val$pandal:Lcom/example/ui/m3/Data$Pandal;

    iget-boolean v1, p0, Lcom/example/ui/m3/ExploreScreen$7;->val$fromList:Z

    invoke-virtual {p1, v0, v1}, Lcom/example/ui/m3/ExploreScreen;->showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V

    .line 357
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$7;->this$0:Lcom/example/ui/m3/ExploreScreen;

    # getter for: Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;
    invoke-static {p1}, Lcom/example/ui/m3/ExploreScreen;->access$400(Lcom/example/ui/m3/ExploreScreen;)Landroid/app/Activity;

    move-result-object p1

    .line 358
    iget-boolean v0, p0, Lcom/example/ui/m3/ExploreScreen$7;->val$visited:Z

    if-eqz v0, :cond_30

    const-string v0, "Removed from visited"

    goto :goto_32

    :cond_30
    const-string v0, "Marked as visited"

    .line 357
    :goto_32
    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    .line 359
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 360
    return-void
.end method
