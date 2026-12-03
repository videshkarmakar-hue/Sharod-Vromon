.class Lcom/example/ui/m3/TripsScreen$3$1;
.super Ljava/lang/Object;
.source "TripsScreen.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/TripsScreen$3;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/example/ui/m3/TripsScreen$3;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/TripsScreen$3;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 151
    iput-object p1, p0, Lcom/example/ui/m3/TripsScreen$3$1;->this$1:Lcom/example/ui/m3/TripsScreen$3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .registers 3

    .line 154
    iget-object p1, p0, Lcom/example/ui/m3/TripsScreen$3$1;->this$1:Lcom/example/ui/m3/TripsScreen$3;

    iget-object p1, p1, Lcom/example/ui/m3/TripsScreen$3;->this$0:Lcom/example/ui/m3/TripsScreen;

    # getter for: Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;
    invoke-static {p1}, Lcom/example/ui/m3/TripsScreen;->access$100(Lcom/example/ui/m3/TripsScreen;)Landroid/app/Activity;

    move-result-object p1

    invoke-static {p1}, Lcom/example/ui/m3/Visits;->clear(Landroid/content/Context;)V

    .line 155
    iget-object p1, p0, Lcom/example/ui/m3/TripsScreen$3$1;->this$1:Lcom/example/ui/m3/TripsScreen$3;

    iget-object p1, p1, Lcom/example/ui/m3/TripsScreen$3;->this$0:Lcom/example/ui/m3/TripsScreen;

    # getter for: Lcom/example/ui/m3/TripsScreen;->host:Lcom/example/ui/m3/Shell$Host;
    invoke-static {p1}, Lcom/example/ui/m3/TripsScreen;->access$000(Lcom/example/ui/m3/TripsScreen;)Lcom/example/ui/m3/Shell$Host;

    move-result-object p1

    invoke-interface {p1}, Lcom/example/ui/m3/Shell$Host;->refreshTrips()V

    .line 156
    return-void
.end method
