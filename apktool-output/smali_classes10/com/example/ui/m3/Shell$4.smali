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

    .line 319
    iput-object p1, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public go(I)V
    .registers 3

    .line 322
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    invoke-virtual {v0, p1}, Lcom/example/ui/m3/Shell;->go(I)V

    .line 323
    return-void
.end method

.method public openPandal(Lcom/example/ui/m3/Data$Pandal;)V
    .registers 4

    .line 343
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # invokes: Lcom/example/ui/m3/Shell;->hideSettings()V
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)V

    .line 344
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->current:I
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$400(Lcom/example/ui/m3/Shell;)I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/Shell$4;->go(I)V

    .line 345
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->screens:[Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$500(Lcom/example/ui/m3/Shell;)[Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    iget-object v1, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->current:I
    invoke-static {v1}, Lcom/example/ui/m3/Shell;->access$400(Lcom/example/ui/m3/Shell;)I

    move-result v1

    aget-object v0, v0, v1

    .line 346
    if-eqz v0, :cond_22

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Lcom/example/ui/m3/ExploreScreen;->showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V

    .line 347
    :cond_22
    return-void
.end method

.method public openRandom()V
    .registers 3

    .line 351
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # invokes: Lcom/example/ui/m3/Shell;->hideSettings()V
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)V

    .line 352
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->current:I
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$400(Lcom/example/ui/m3/Shell;)I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/Shell$4;->go(I)V

    .line 353
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->screens:[Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$500(Lcom/example/ui/m3/Shell;)[Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    iget-object v1, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->current:I
    invoke-static {v1}, Lcom/example/ui/m3/Shell;->access$400(Lcom/example/ui/m3/Shell;)I

    move-result v1

    aget-object v0, v0, v1

    .line 354
    if-eqz v0, :cond_21

    invoke-virtual {v0}, Lcom/example/ui/m3/ExploreScreen;->showRandom()V

    .line 355
    :cond_21
    return-void
.end method

.method public openSearch()V
    .registers 3

    .line 327
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # invokes: Lcom/example/ui/m3/Shell;->hideSettings()V
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)V

    .line 328
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->current:I
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$400(Lcom/example/ui/m3/Shell;)I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/Shell$4;->go(I)V

    .line 329
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->screens:[Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$500(Lcom/example/ui/m3/Shell;)[Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    iget-object v1, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->current:I
    invoke-static {v1}, Lcom/example/ui/m3/Shell;->access$400(Lcom/example/ui/m3/Shell;)I

    move-result v1

    aget-object v0, v0, v1

    .line 330
    if-eqz v0, :cond_21

    invoke-virtual {v0}, Lcom/example/ui/m3/ExploreScreen;->showSearch()V

    .line 331
    :cond_21
    return-void
.end method

.method public openTrail(Ljava/lang/String;)V
    .registers 4

    .line 335
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # invokes: Lcom/example/ui/m3/Shell;->hideSettings()V
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$300(Lcom/example/ui/m3/Shell;)V

    .line 336
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->current:I
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$400(Lcom/example/ui/m3/Shell;)I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/Shell$4;->go(I)V

    .line 337
    iget-object v0, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->screens:[Lcom/example/ui/m3/ExploreScreen;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$500(Lcom/example/ui/m3/Shell;)[Lcom/example/ui/m3/ExploreScreen;

    move-result-object v0

    iget-object v1, p0, Lcom/example/ui/m3/Shell$4;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->current:I
    invoke-static {v1}, Lcom/example/ui/m3/Shell;->access$400(Lcom/example/ui/m3/Shell;)I

    move-result v1

    aget-object v0, v0, v1

    .line 338
    if-eqz v0, :cond_21

    invoke-virtual {v0, p1}, Lcom/example/ui/m3/ExploreScreen;->showTrail(Ljava/lang/String;)V

    .line 339
    :cond_21
    return-void
.end method

.method public refreshTrips()V
    .registers 1

    .line 360
    return-void
.end method
