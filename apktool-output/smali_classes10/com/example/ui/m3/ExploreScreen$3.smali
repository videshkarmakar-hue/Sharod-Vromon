.class Lcom/example/ui/m3/ExploreScreen$3;
.super Ljava/lang/Object;
.source "ExploreScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/ExploreScreen;->build()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/ExploreScreen;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/ExploreScreen;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 112
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen$3;->this$0:Lcom/example/ui/m3/ExploreScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 115
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$3;->this$0:Lcom/example/ui/m3/ExploreScreen;

    # getter for: Lcom/example/ui/m3/ExploreScreen;->host:Lcom/example/ui/m3/Shell$Host;
    invoke-static {p1}, Lcom/example/ui/m3/ExploreScreen;->access$000(Lcom/example/ui/m3/ExploreScreen;)Lcom/example/ui/m3/Shell$Host;

    move-result-object p1

    const/4 v0, 0x5

    invoke-interface {p1, v0}, Lcom/example/ui/m3/Shell$Host;->go(I)V

    .line 116
    return-void
.end method
