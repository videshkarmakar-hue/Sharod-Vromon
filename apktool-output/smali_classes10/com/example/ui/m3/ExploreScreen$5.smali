.class Lcom/example/ui/m3/ExploreScreen$5;
.super Ljava/lang/Object;
.source "ExploreScreen.java"

# interfaces
.implements Ljava/lang/Runnable;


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

.field final synthetic val$input:Landroid/widget/EditText;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/EditText;)V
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

    .line 235
    iput-object p2, p0, Lcom/example/ui/m3/ExploreScreen$5;->val$input:Landroid/widget/EditText;

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen$5;->this$0:Lcom/example/ui/m3/ExploreScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 239
    :try_start_0
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen$5;->this$0:Lcom/example/ui/m3/ExploreScreen;

    # getter for: Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;
    invoke-static {v0}, Lcom/example/ui/m3/ExploreScreen;->access$400(Lcom/example/ui/m3/ExploreScreen;)Landroid/app/Activity;

    move-result-object v0

    const-string v1, "input_method"

    .line 240
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 241
    if-eqz v0, :cond_18

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen$5;->val$input:Landroid/widget/EditText;

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z
    :try_end_16
    .catchall {:try_start_0 .. :try_end_16} :catchall_17

    goto :goto_18

    .line 242
    :catchall_17
    move-exception v0

    :cond_18
    :goto_18
    nop

    .line 243
    return-void
.end method
