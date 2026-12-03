.class Lcom/example/ui/m3/TripsScreen$1;
.super Ljava/lang/Object;
.source "TripsScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/TripsScreen;->content()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/TripsScreen;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/TripsScreen;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 90
    iput-object p1, p0, Lcom/example/ui/m3/TripsScreen$1;->this$0:Lcom/example/ui/m3/TripsScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 93
    iget-object p1, p0, Lcom/example/ui/m3/TripsScreen$1;->this$0:Lcom/example/ui/m3/TripsScreen;

    # getter for: Lcom/example/ui/m3/TripsScreen;->host:Lcom/example/ui/m3/Shell$Host;
    invoke-static {p1}, Lcom/example/ui/m3/TripsScreen;->access$000(Lcom/example/ui/m3/TripsScreen;)Lcom/example/ui/m3/Shell$Host;

    move-result-object p1

    const/4 v0, 0x1

    invoke-interface {p1, v0}, Lcom/example/ui/m3/Shell$Host;->go(I)V

    .line 94
    return-void
.end method
