.class Lcom/example/ui/m3/Shell$1;
.super Ljava/lang/Object;
.source "Shell.java"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/Shell;->build()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/Shell;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/Shell;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 64
    iput-object p1, p0, Lcom/example/ui/m3/Shell$1;->this$0:Lcom/example/ui/m3/Shell;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .registers 6

    .line 68
    invoke-virtual {p2}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    move-result v0

    .line 69
    invoke-virtual {p2}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    move-result v1

    .line 70
    const/4 v2, 0x0

    invoke-virtual {p1, v2, v0, v2, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 71
    iget-object p1, p0, Lcom/example/ui/m3/Shell$1;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;
    invoke-static {p1}, Lcom/example/ui/m3/Shell;->access$000(Lcom/example/ui/m3/Shell;)Landroid/widget/FrameLayout;

    move-result-object p1

    invoke-virtual {p1, v2, v2, v2, v1}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 72
    return-object p2
.end method
