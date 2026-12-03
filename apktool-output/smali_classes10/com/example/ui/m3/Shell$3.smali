.class Lcom/example/ui/m3/Shell$3;
.super Ljava/lang/Object;
.source "Shell.java"

# interfaces
.implements Lcom/example/ui/m3/Shell$Host;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/example/ui/m3/Shell;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/Shell;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/Shell;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 188
    iput-object p1, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public go(I)V
    .registers 3

    .line 191
    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    invoke-virtual {v0, p1}, Lcom/example/ui/m3/Shell;->go(I)V

    .line 192
    return-void
.end method

.method public openPandal(Lcom/example/ui/m3/Data$Pandal;)V
    .registers 4

    .line 208
    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    const/4 v1, 0x1

    # invokes: Lcom/example/ui/m3/Shell;->showExplore(Z)V
    invoke-static {v0, v1}, Lcom/example/ui/m3/Shell;->access$100(Lcom/example/ui/m3/Shell;Z)V

    .line 209
    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$200(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    if-eqz v0, :cond_18

    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$200(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Lcom/example/ui/m3/ExploreScreen;->showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V

    .line 210
    :cond_18
    return-void
.end method

.method public openRandom()V
    .registers 3

    .line 214
    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    const/4 v1, 0x1

    # invokes: Lcom/example/ui/m3/Shell;->showExplore(Z)V
    invoke-static {v0, v1}, Lcom/example/ui/m3/Shell;->access$100(Lcom/example/ui/m3/Shell;Z)V

    .line 215
    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$200(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    if-eqz v0, :cond_17

    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$200(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    invoke-virtual {v0}, Lcom/example/ui/m3/ExploreScreen;->showRandom()V

    .line 216
    :cond_17
    return-void
.end method

.method public openSearch()V
    .registers 3

    .line 196
    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    const/4 v1, 0x1

    # invokes: Lcom/example/ui/m3/Shell;->showExplore(Z)V
    invoke-static {v0, v1}, Lcom/example/ui/m3/Shell;->access$100(Lcom/example/ui/m3/Shell;Z)V

    .line 197
    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$200(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    if-eqz v0, :cond_17

    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$200(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    invoke-virtual {v0}, Lcom/example/ui/m3/ExploreScreen;->showSearch()V

    .line 198
    :cond_17
    return-void
.end method

.method public openTrail(Ljava/lang/String;)V
    .registers 4

    .line 202
    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    const/4 v1, 0x1

    # invokes: Lcom/example/ui/m3/Shell;->showExplore(Z)V
    invoke-static {v0, v1}, Lcom/example/ui/m3/Shell;->access$100(Lcom/example/ui/m3/Shell;Z)V

    .line 203
    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$200(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    if-eqz v0, :cond_17

    iget-object v0, p0, Lcom/example/ui/m3/Shell$3;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$200(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/example/ui/m3/ExploreScreen;->showTrail(Ljava/lang/String;)V

    .line 204
    :cond_17
    return-void
.end method

.method public refreshTrips()V
    .registers 1

    .line 221
    return-void
.end method
