.class Lcom/example/ui/ref/RefShell$2;
.super Ljava/lang/Object;
.source "RefShell.java"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefShell;->build()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefShell;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefShell;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 123
    iput-object p1, p0, Lcom/example/ui/ref/RefShell$2;->this$0:Lcom/example/ui/ref/RefShell;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .registers 6

    .line 126
    invoke-virtual {p2}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    move-result v0

    .line 127
    iget-object v1, p0, Lcom/example/ui/ref/RefShell$2;->this$0:Lcom/example/ui/ref/RefShell;

    invoke-virtual {p2}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    move-result v2

    # setter for: Lcom/example/ui/ref/RefShell;->bottomInset:I
    invoke-static {v1, v2}, Lcom/example/ui/ref/RefShell;->access$002(Lcom/example/ui/ref/RefShell;I)I

    .line 128
    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0, v1, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 129
    iget-object p1, p0, Lcom/example/ui/ref/RefShell$2;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->navHost:Landroid/widget/FrameLayout;
    invoke-static {p1}, Lcom/example/ui/ref/RefShell;->access$100(Lcom/example/ui/ref/RefShell;)Landroid/widget/FrameLayout;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 130
    iget-object v0, p0, Lcom/example/ui/ref/RefShell$2;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;
    invoke-static {v0}, Lcom/example/ui/ref/RefShell;->access$200(Lcom/example/ui/ref/RefShell;)Landroid/app/Activity;

    move-result-object v0

    const/high16 v2, 0x41400000    # 12.0f

    invoke-static {v0, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v0

    iget-object v2, p0, Lcom/example/ui/ref/RefShell$2;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->bottomInset:I
    invoke-static {v2}, Lcom/example/ui/ref/RefShell;->access$000(Lcom/example/ui/ref/RefShell;)I

    move-result v2

    add-int/2addr v0, v2

    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 131
    iget-object v0, p0, Lcom/example/ui/ref/RefShell$2;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->navHost:Landroid/widget/FrameLayout;
    invoke-static {v0}, Lcom/example/ui/ref/RefShell;->access$100(Lcom/example/ui/ref/RefShell;)Landroid/widget/FrameLayout;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/FrameLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 132
    iget-object p1, p0, Lcom/example/ui/ref/RefShell$2;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->content:Landroid/widget/FrameLayout;
    invoke-static {p1}, Lcom/example/ui/ref/RefShell;->access$300(Lcom/example/ui/ref/RefShell;)Landroid/widget/FrameLayout;

    move-result-object p1

    iget-object v0, p0, Lcom/example/ui/ref/RefShell$2;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;
    invoke-static {v0}, Lcom/example/ui/ref/RefShell;->access$200(Lcom/example/ui/ref/RefShell;)Landroid/app/Activity;

    move-result-object v0

    const/high16 v2, 0x42b40000    # 90.0f

    invoke-static {v0, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v0

    iget-object v2, p0, Lcom/example/ui/ref/RefShell$2;->this$0:Lcom/example/ui/ref/RefShell;

    # getter for: Lcom/example/ui/ref/RefShell;->bottomInset:I
    invoke-static {v2}, Lcom/example/ui/ref/RefShell;->access$000(Lcom/example/ui/ref/RefShell;)I

    move-result v2

    add-int/2addr v0, v2

    invoke-virtual {p1, v1, v1, v1, v0}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 133
    return-object p2
.end method
