.class Lcom/example/ui/m3/ExploreScreen$4;
.super Ljava/lang/Object;
.source "ExploreScreen.java"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/ExploreScreen;->showSearch()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/ExploreScreen;

.field final synthetic val$results:Landroid/widget/LinearLayout;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;)V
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

    .line 213
    iput-object p2, p0, Lcom/example/ui/m3/ExploreScreen$4;->val$results:Landroid/widget/LinearLayout;

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen$4;->this$0:Lcom/example/ui/m3/ExploreScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .registers 5

    .line 222
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen$4;->val$results:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 223
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/example/ui/m3/Data;->search(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    .line 224
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1d

    .line 225
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$4;->this$0:Lcom/example/ui/m3/ExploreScreen;

    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen$4;->val$results:Landroid/widget/LinearLayout;

    const-string v1, "No matches. Try another name or zone."

    # invokes: Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V
    invoke-static {p1, v0, v1}, Lcom/example/ui/m3/ExploreScreen;->access$200(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    goto :goto_26

    .line 227
    :cond_1d
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen$4;->this$0:Lcom/example/ui/m3/ExploreScreen;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen$4;->val$results:Landroid/widget/LinearLayout;

    const/16 v2, 0x28

    # invokes: Lcom/example/ui/m3/ExploreScreen;->render(Landroid/widget/LinearLayout;Ljava/util/List;I)V
    invoke-static {v0, v1, p1, v2}, Lcom/example/ui/m3/ExploreScreen;->access$300(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;Ljava/util/List;I)V

    .line 229
    :goto_26
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .registers 5

    .line 215
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .registers 5

    .line 218
    return-void
.end method
