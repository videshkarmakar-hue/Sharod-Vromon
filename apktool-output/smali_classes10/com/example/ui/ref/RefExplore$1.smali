.class Lcom/example/ui/ref/RefExplore$1;
.super Ljava/lang/Object;
.source "RefExplore.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefExplore;->build()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefExplore;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefExplore;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 74
    iput-object p1, p0, Lcom/example/ui/ref/RefExplore$1;->this$0:Lcom/example/ui/ref/RefExplore;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 77
    iget-object p1, p0, Lcom/example/ui/ref/RefExplore$1;->this$0:Lcom/example/ui/ref/RefExplore;

    # getter for: Lcom/example/ui/ref/RefExplore;->depth:I
    invoke-static {p1}, Lcom/example/ui/ref/RefExplore;->access$000(Lcom/example/ui/ref/RefExplore;)I

    move-result p1

    if-nez p1, :cond_12

    iget-object p1, p0, Lcom/example/ui/ref/RefExplore$1;->this$0:Lcom/example/ui/ref/RefExplore;

    # getter for: Lcom/example/ui/ref/RefExplore;->host:Lcom/example/ui/ref/RefShell$Host;
    invoke-static {p1}, Lcom/example/ui/ref/RefExplore;->access$100(Lcom/example/ui/ref/RefExplore;)Lcom/example/ui/ref/RefShell$Host;

    move-result-object p1

    invoke-interface {p1}, Lcom/example/ui/ref/RefShell$Host;->openHome()V

    goto :goto_17

    .line 78
    :cond_12
    iget-object p1, p0, Lcom/example/ui/ref/RefExplore$1;->this$0:Lcom/example/ui/ref/RefExplore;

    invoke-virtual {p1}, Lcom/example/ui/ref/RefExplore;->onBack()Z

    .line 79
    :goto_17
    return-void
.end method
