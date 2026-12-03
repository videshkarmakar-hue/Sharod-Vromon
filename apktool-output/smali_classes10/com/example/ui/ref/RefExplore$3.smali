.class Lcom/example/ui/ref/RefExplore$3;
.super Ljava/lang/Object;
.source "RefExplore.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefExplore;->showSearch()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefExplore;

.field final synthetic val$field:Landroid/widget/EditText;

.field final synthetic val$results:Landroid/widget/LinearLayout;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefExplore;Landroid/widget/LinearLayout;Landroid/widget/EditText;)V
    .registers 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 163
    iput-object p2, p0, Lcom/example/ui/ref/RefExplore$3;->val$results:Landroid/widget/LinearLayout;

    iput-object p3, p0, Lcom/example/ui/ref/RefExplore$3;->val$field:Landroid/widget/EditText;

    iput-object p1, p0, Lcom/example/ui/ref/RefExplore$3;->this$0:Lcom/example/ui/ref/RefExplore;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 166
    iget-object v0, p0, Lcom/example/ui/ref/RefExplore$3;->val$results:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 167
    iget-object v0, p0, Lcom/example/ui/ref/RefExplore$3;->this$0:Lcom/example/ui/ref/RefExplore;

    iget-object v1, p0, Lcom/example/ui/ref/RefExplore$3;->val$results:Landroid/widget/LinearLayout;

    iget-object v2, p0, Lcom/example/ui/ref/RefExplore$3;->val$field:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/example/ui/ref/RefData;->search(Ljava/lang/String;)Ljava/util/List;

    move-result-object v2

    # invokes: Lcom/example/ui/ref/RefExplore;->renderResults(Landroid/widget/LinearLayout;Ljava/util/List;)V
    invoke-static {v0, v1, v2}, Lcom/example/ui/ref/RefExplore;->access$200(Lcom/example/ui/ref/RefExplore;Landroid/widget/LinearLayout;Ljava/util/List;)V

    .line 168
    return-void
.end method
