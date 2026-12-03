.class Lcom/example/ui/ref/RefExplore$8;
.super Ljava/lang/Object;
.source "RefExplore.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefExplore;->pandalRow(Lcom/example/ui/ref/RefData$Pandal;)Landroid/view/View;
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

    .line 467
    iput-object p2, p0, Lcom/example/ui/ref/RefExplore$8;->val$pandal:Lcom/example/ui/ref/RefData$Pandal;

    iput-object p1, p0, Lcom/example/ui/ref/RefExplore$8;->this$0:Lcom/example/ui/ref/RefExplore;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 470
    iget-object p1, p0, Lcom/example/ui/ref/RefExplore$8;->this$0:Lcom/example/ui/ref/RefExplore;

    iget-object v0, p0, Lcom/example/ui/ref/RefExplore$8;->val$pandal:Lcom/example/ui/ref/RefData$Pandal;

    invoke-virtual {p1, v0}, Lcom/example/ui/ref/RefExplore;->showDetail(Lcom/example/ui/ref/RefData$Pandal;)V

    .line 471
    return-void
.end method
