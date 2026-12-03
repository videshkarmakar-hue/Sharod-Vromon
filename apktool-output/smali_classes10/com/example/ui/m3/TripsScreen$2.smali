.class Lcom/example/ui/m3/TripsScreen$2;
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

.field final synthetic val$pandal:Lcom/example/ui/m3/Data$Pandal;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/TripsScreen;Lcom/example/ui/m3/Data$Pandal;)V
    .registers 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 131
    iput-object p2, p0, Lcom/example/ui/m3/TripsScreen$2;->val$pandal:Lcom/example/ui/m3/Data$Pandal;

    iput-object p1, p0, Lcom/example/ui/m3/TripsScreen$2;->this$0:Lcom/example/ui/m3/TripsScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 134
    iget-object p1, p0, Lcom/example/ui/m3/TripsScreen$2;->this$0:Lcom/example/ui/m3/TripsScreen;

    # getter for: Lcom/example/ui/m3/TripsScreen;->host:Lcom/example/ui/m3/Shell$Host;
    invoke-static {p1}, Lcom/example/ui/m3/TripsScreen;->access$000(Lcom/example/ui/m3/TripsScreen;)Lcom/example/ui/m3/Shell$Host;

    move-result-object p1

    iget-object v0, p0, Lcom/example/ui/m3/TripsScreen$2;->val$pandal:Lcom/example/ui/m3/Data$Pandal;

    invoke-interface {p1, v0}, Lcom/example/ui/m3/Shell$Host;->openPandal(Lcom/example/ui/m3/Data$Pandal;)V

    .line 135
    return-void
.end method
