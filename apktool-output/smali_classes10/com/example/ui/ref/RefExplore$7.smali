.class Lcom/example/ui/ref/RefExplore$7;
.super Ljava/lang/Object;
.source "RefExplore.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefExplore;->category([Ljava/lang/String;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefExplore;

.field final synthetic val$trail:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefExplore;Ljava/lang/String;)V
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

    .line 377
    iput-object p2, p0, Lcom/example/ui/ref/RefExplore$7;->val$trail:Ljava/lang/String;

    iput-object p1, p0, Lcom/example/ui/ref/RefExplore$7;->this$0:Lcom/example/ui/ref/RefExplore;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 380
    const-string p1, "ROUTES"

    iget-object v0, p0, Lcom/example/ui/ref/RefExplore$7;->val$trail:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_10

    iget-object p1, p0, Lcom/example/ui/ref/RefExplore$7;->this$0:Lcom/example/ui/ref/RefExplore;

    # invokes: Lcom/example/ui/ref/RefExplore;->showRoutes()V
    invoke-static {p1}, Lcom/example/ui/ref/RefExplore;->access$500(Lcom/example/ui/ref/RefExplore;)V

    goto :goto_17

    .line 381
    :cond_10
    iget-object p1, p0, Lcom/example/ui/ref/RefExplore$7;->this$0:Lcom/example/ui/ref/RefExplore;

    iget-object v0, p0, Lcom/example/ui/ref/RefExplore$7;->val$trail:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lcom/example/ui/ref/RefExplore;->showTrail(Ljava/lang/String;)V

    .line 382
    :goto_17
    return-void
.end method
