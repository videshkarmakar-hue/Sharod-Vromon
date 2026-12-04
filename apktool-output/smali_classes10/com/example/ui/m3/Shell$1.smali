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

    .line 116
    iput-object p1, p0, Lcom/example/ui/m3/Shell$1;->this$0:Lcom/example/ui/m3/Shell;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .registers 7

    .line 120
    invoke-virtual {p2}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    move-result v0

    .line 121
    invoke-virtual {p2}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    move-result v1

    .line 122
    const/4 v2, 0x0

    invoke-virtual {p1, v2, v0, v2, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 123
    iget-object p1, p0, Lcom/example/ui/m3/Shell$1;->this$0:Lcom/example/ui/m3/Shell;

    .line 124
    # getter for: Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;
    invoke-static {p1}, Lcom/example/ui/m3/Shell;->access$000(Lcom/example/ui/m3/Shell;)Landroid/widget/FrameLayout;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 125
    iget-object v0, p0, Lcom/example/ui/m3/Shell$1;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$100(Lcom/example/ui/m3/Shell;)Landroid/app/Activity;

    move-result-object v0

    const/high16 v3, 0x41400000    # 12.0f

    invoke-static {v0, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v0

    add-int/2addr v0, v1

    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 126
    iget-object v0, p0, Lcom/example/ui/m3/Shell$1;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$000(Lcom/example/ui/m3/Shell;)Landroid/widget/FrameLayout;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 127
    iget-object p1, p0, Lcom/example/ui/m3/Shell$1;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;
    invoke-static {p1}, Lcom/example/ui/m3/Shell;->access$200(Lcom/example/ui/m3/Shell;)Landroid/widget/FrameLayout;

    move-result-object p1

    iget-object v0, p0, Lcom/example/ui/m3/Shell$1;->this$0:Lcom/example/ui/m3/Shell;

    # getter for: Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;
    invoke-static {v0}, Lcom/example/ui/m3/Shell;->access$100(Lcom/example/ui/m3/Shell;)Landroid/app/Activity;

    move-result-object v0

    const/high16 v3, 0x42c00000    # 96.0f

    invoke-static {v0, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v0

    add-int/2addr v0, v1

    invoke-virtual {p1, v2, v2, v2, v0}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 128
    return-object p2
.end method
