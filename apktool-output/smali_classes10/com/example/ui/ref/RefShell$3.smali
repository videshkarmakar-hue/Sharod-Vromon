.class Lcom/example/ui/ref/RefShell$3;
.super Ljava/lang/Object;
.source "RefShell.java"

# interfaces
.implements Lcom/example/ui/ref/RefShell$Host;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/example/ui/ref/RefShell;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefShell;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefShell;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 203
    iput-object p1, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public openHome()V
    .registers 3

    .line 206
    iget-object v0, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/example/ui/ref/RefShell;->select(I)V

    .line 207
    return-void
.end method

.method public openPandal(Lcom/example/ui/ref/RefData$Pandal;)V
    .registers 4

    .line 223
    iget-object v0, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/example/ui/ref/RefShell;->select(I)V

    .line 224
    iget-object v0, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->explore:Lcom/example/ui/ref/RefExplore;
    invoke-static {v0}, Lcom/example/ui/ref/RefShell;->access$400(Lcom/example/ui/ref/RefShell;)Lcom/example/ui/ref/RefExplore;

    move-result-object v0

    if-eqz v0, :cond_17

    iget-object v0, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->explore:Lcom/example/ui/ref/RefExplore;
    invoke-static {v0}, Lcom/example/ui/ref/RefShell;->access$400(Lcom/example/ui/ref/RefShell;)Lcom/example/ui/ref/RefExplore;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/example/ui/ref/RefExplore;->showDetailRoot(Lcom/example/ui/ref/RefData$Pandal;)V

    .line 225
    :cond_17
    return-void
.end method

.method public openProfile()V
    .registers 3

    .line 229
    iget-object v0, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Lcom/example/ui/ref/RefShell;->select(I)V

    .line 230
    return-void
.end method

.method public openSearch()V
    .registers 3

    .line 211
    iget-object v0, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/example/ui/ref/RefShell;->select(I)V

    .line 212
    iget-object v0, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->explore:Lcom/example/ui/ref/RefExplore;
    invoke-static {v0}, Lcom/example/ui/ref/RefShell;->access$400(Lcom/example/ui/ref/RefShell;)Lcom/example/ui/ref/RefExplore;

    move-result-object v0

    if-eqz v0, :cond_17

    iget-object v0, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->explore:Lcom/example/ui/ref/RefExplore;
    invoke-static {v0}, Lcom/example/ui/ref/RefShell;->access$400(Lcom/example/ui/ref/RefShell;)Lcom/example/ui/ref/RefExplore;

    move-result-object v0

    invoke-virtual {v0}, Lcom/example/ui/ref/RefExplore;->showSearch()V

    .line 213
    :cond_17
    return-void
.end method

.method public openTrail(Ljava/lang/String;)V
    .registers 4

    .line 217
    iget-object v0, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/example/ui/ref/RefShell;->select(I)V

    .line 218
    iget-object v0, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->explore:Lcom/example/ui/ref/RefExplore;
    invoke-static {v0}, Lcom/example/ui/ref/RefShell;->access$400(Lcom/example/ui/ref/RefShell;)Lcom/example/ui/ref/RefExplore;

    move-result-object v0

    if-eqz v0, :cond_17

    iget-object v0, p0, Lcom/example/ui/ref/RefShell$3;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->explore:Lcom/example/ui/ref/RefExplore;
    invoke-static {v0}, Lcom/example/ui/ref/RefShell;->access$400(Lcom/example/ui/ref/RefShell;)Lcom/example/ui/ref/RefExplore;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/example/ui/ref/RefExplore;->showTrail(Ljava/lang/String;)V

    .line 219
    :cond_17
    return-void
.end method
