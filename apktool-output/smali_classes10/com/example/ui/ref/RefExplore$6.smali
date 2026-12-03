.class Lcom/example/ui/ref/RefExplore$6;
.super Ljava/lang/Object;
.source "RefExplore.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefExplore;->showDetail(Lcom/example/ui/ref/RefData$Pandal;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefExplore;

.field final synthetic val$pandal:Lcom/example/ui/ref/RefData$Pandal;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefExplore;Lcom/example/ui/ref/RefData$Pandal;)V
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

    .line 293
    iput-object p2, p0, Lcom/example/ui/ref/RefExplore$6;->val$pandal:Lcom/example/ui/ref/RefData$Pandal;

    iput-object p1, p0, Lcom/example/ui/ref/RefExplore$6;->this$0:Lcom/example/ui/ref/RefExplore;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 296
    iget-object p1, p0, Lcom/example/ui/ref/RefExplore$6;->this$0:Lcom/example/ui/ref/RefExplore;

    iget-object v0, p0, Lcom/example/ui/ref/RefExplore$6;->val$pandal:Lcom/example/ui/ref/RefData$Pandal;

    iget-object v0, v0, Lcom/example/ui/ref/RefData$Pandal;->mapQuery:Ljava/lang/String;

    # invokes: Lcom/example/ui/ref/RefExplore;->openMaps(Ljava/lang/String;)V
    invoke-static {p1, v0}, Lcom/example/ui/ref/RefExplore;->access$400(Lcom/example/ui/ref/RefExplore;Ljava/lang/String;)V

    .line 297
    return-void
.end method
