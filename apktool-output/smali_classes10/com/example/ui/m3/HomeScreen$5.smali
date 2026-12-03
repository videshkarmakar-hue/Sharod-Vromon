.class Lcom/example/ui/m3/HomeScreen$5;
.super Ljava/lang/Object;
.source "HomeScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/HomeScreen;->featured()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/HomeScreen;

.field final synthetic val$featured:Lcom/example/ui/m3/Data$Pandal;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/HomeScreen;Lcom/example/ui/m3/Data$Pandal;)V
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

    .line 179
    iput-object p2, p0, Lcom/example/ui/m3/HomeScreen$5;->val$featured:Lcom/example/ui/m3/Data$Pandal;

    iput-object p1, p0, Lcom/example/ui/m3/HomeScreen$5;->this$0:Lcom/example/ui/m3/HomeScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 182
    iget-object p1, p0, Lcom/example/ui/m3/HomeScreen$5;->val$featured:Lcom/example/ui/m3/Data$Pandal;

    if-eqz p1, :cond_10

    iget-object p1, p0, Lcom/example/ui/m3/HomeScreen$5;->this$0:Lcom/example/ui/m3/HomeScreen;

    # getter for: Lcom/example/ui/m3/HomeScreen;->host:Lcom/example/ui/m3/Shell$Host;
    invoke-static {p1}, Lcom/example/ui/m3/HomeScreen;->access$000(Lcom/example/ui/m3/HomeScreen;)Lcom/example/ui/m3/Shell$Host;

    move-result-object p1

    iget-object v0, p0, Lcom/example/ui/m3/HomeScreen$5;->val$featured:Lcom/example/ui/m3/Data$Pandal;

    invoke-interface {p1, v0}, Lcom/example/ui/m3/Shell$Host;->openPandal(Lcom/example/ui/m3/Data$Pandal;)V

    goto :goto_1a

    .line 183
    :cond_10
    iget-object p1, p0, Lcom/example/ui/m3/HomeScreen$5;->this$0:Lcom/example/ui/m3/HomeScreen;

    # getter for: Lcom/example/ui/m3/HomeScreen;->host:Lcom/example/ui/m3/Shell$Host;
    invoke-static {p1}, Lcom/example/ui/m3/HomeScreen;->access$000(Lcom/example/ui/m3/HomeScreen;)Lcom/example/ui/m3/Shell$Host;

    move-result-object p1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/example/ui/m3/Shell$Host;->openTrail(Ljava/lang/String;)V

    .line 184
    :goto_1a
    return-void
.end method
