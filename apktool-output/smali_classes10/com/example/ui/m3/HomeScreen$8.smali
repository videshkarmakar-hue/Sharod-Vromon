.class Lcom/example/ui/m3/HomeScreen$8;
.super Ljava/lang/Object;
.source "HomeScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/HomeScreen;->trailRow(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/HomeScreen;

.field final synthetic val$trail:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/HomeScreen;Ljava/lang/String;)V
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

    .line 316
    iput-object p2, p0, Lcom/example/ui/m3/HomeScreen$8;->val$trail:Ljava/lang/String;

    iput-object p1, p0, Lcom/example/ui/m3/HomeScreen$8;->this$0:Lcom/example/ui/m3/HomeScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 319
    iget-object p1, p0, Lcom/example/ui/m3/HomeScreen$8;->this$0:Lcom/example/ui/m3/HomeScreen;

    # getter for: Lcom/example/ui/m3/HomeScreen;->host:Lcom/example/ui/m3/Shell$Host;
    invoke-static {p1}, Lcom/example/ui/m3/HomeScreen;->access$000(Lcom/example/ui/m3/HomeScreen;)Lcom/example/ui/m3/Shell$Host;

    move-result-object p1

    iget-object v0, p0, Lcom/example/ui/m3/HomeScreen$8;->val$trail:Ljava/lang/String;

    invoke-interface {p1, v0}, Lcom/example/ui/m3/Shell$Host;->openTrail(Ljava/lang/String;)V

    .line 320
    return-void
.end method
