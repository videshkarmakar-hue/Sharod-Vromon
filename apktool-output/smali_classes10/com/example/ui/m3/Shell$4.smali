.class Lcom/example/ui/m3/Shell$4;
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

    .line 262
    iput-object p1, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public go(I)V
    .registers 3

    .line 265
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    invoke-virtual {v0, p1}, Lcom/example/ui/m3/Shell;->go(I)V

    .line 266
    return-void
.end method

.method public openPandal(Lcom/example/ui/m3/Data$Pandal;)V
    .registers 4

    .line 282
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/Shell$4;->go(I)V

    .line 283
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    if-eqz v0, :cond_16

    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Lcom/example/ui/m3/ExploreScreen;->showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V

    .line 284
    :cond_16
    return-void
.end method

.method public openRandom()V
    .registers 2

    .line 288
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/Shell$4;->go(I)V

    .line 289
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    if-eqz v0, :cond_15

    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    invoke-virtual {v0}, Lcom/example/ui/m3/ExploreScreen;->showRandom()V

    .line 290
    :cond_15
    return-void
.end method

.method public openSearch()V
    .registers 2

    .line 270
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/Shell$4;->go(I)V

    .line 271
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    if-eqz v0, :cond_15

    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    invoke-virtual {v0}, Lcom/example/ui/m3/ExploreScreen;->showSearch()V

    .line 272
    :cond_15
    return-void
.end method

.method public openTrail(Ljava/lang/String;)V
    .registers 3

    .line 276
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/Shell$4;->go(I)V

    .line 277
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    if-eqz v0, :cond_15

    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/example/ui/m3/ExploreScreen;->showTrail(Ljava/lang/String;)V

    .line 278
    :cond_15
    return-void
.end method

.method public refreshTrips()V
    .registers 3

    .line 294
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    const/4 v1, 0x0

    # setter for: Lcom/example/ui/m3/Shell;->trips:Lcom/example/ui/m3/TripsScreen;
    invoke-static {v0, v1}, Lcom/example/ui/m3/Shell;->access$402(Lcom/example/ui/m3/Shell;Lcom/example/ui/m3/TripsScreen;)Lcom/example/ui/m3/TripsScreen;

    .line 295
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Lcom/example/ui/m3/Shell;->invalidate(I)V

    .line 296
    return-void
.end method
