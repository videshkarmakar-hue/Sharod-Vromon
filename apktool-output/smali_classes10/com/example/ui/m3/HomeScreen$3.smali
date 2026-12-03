.class Lcom/example/ui/m3/HomeScreen$3;
.super Ljava/lang/Object;
.source "HomeScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/HomeScreen;->primaryActions()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/HomeScreen;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/HomeScreen;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 129
    iput-object p1, p0, Lcom/example/ui/m3/HomeScreen$3;->this$0:Lcom/example/ui/m3/HomeScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 132
    iget-object p1, p0, Lcom/example/ui/m3/HomeScreen$3;->this$0:Lcom/example/ui/m3/HomeScreen;

    # getter for: Lcom/example/ui/m3/HomeScreen;->host:Lcom/example/ui/m3/Shell$Host;
    invoke-static {p1}, Lcom/example/ui/m3/HomeScreen;->access$000(Lcom/example/ui/m3/HomeScreen;)Lcom/example/ui/m3/Shell$Host;

    move-result-object p1

    const/4 v0, 0x1

    invoke-interface {p1, v0}, Lcom/example/ui/m3/Shell$Host;->go(I)V

    .line 133
    return-void
.end method
