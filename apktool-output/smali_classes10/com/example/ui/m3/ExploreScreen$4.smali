.class Lcom/example/ui/m3/ExploreScreen$4;
.super Ljava/lang/Object;
.source "ExploreScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/ExploreScreen;->buildFilters()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/ExploreScreen;

.field final synthetic val$key:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)V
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

    .line 196
    iput-object p2, p0, Lcom/example/ui/m3/ExploreScreen$4;->val$key:Ljava/lang/String;

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen$4;->this$0:Lcom/example/ui/m3/ExploreScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 199
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->haptics()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 200
    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 203
    :cond_a
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$4;->this$0:Lcom/example/ui/m3/ExploreScreen;

    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen$4;->val$key:Ljava/lang/String;

    # setter for: Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;
    invoke-static {p1, v0}, Lcom/example/ui/m3/ExploreScreen;->access$102(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)Ljava/lang/String;

    .line 204
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$4;->this$0:Lcom/example/ui/m3/ExploreScreen;

    # invokes: Lcom/example/ui/m3/ExploreScreen;->paintFilters()V
    invoke-static {p1}, Lcom/example/ui/m3/ExploreScreen;->access$200(Lcom/example/ui/m3/ExploreScreen;)V

    .line 205
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$4;->this$0:Lcom/example/ui/m3/ExploreScreen;

    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen$4;->val$key:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 206
    return-void
.end method
