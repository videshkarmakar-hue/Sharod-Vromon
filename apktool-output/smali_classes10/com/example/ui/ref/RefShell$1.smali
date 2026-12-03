.class Lcom/example/ui/ref/RefShell$1;
.super Ljava/lang/Object;
.source "RefShell.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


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

.field final synthetic val$index:I


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefShell;I)V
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

    .line 109
    iput p2, p0, Lcom/example/ui/ref/RefShell$1;->val$index:I

    iput-object p1, p0, Lcom/example/ui/ref/RefShell$1;->this$0:Lcom/example/ui/ref/RefShell;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 112
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->haptics()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 113
    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 115
    :cond_a
    iget-object p1, p0, Lcom/example/ui/ref/RefShell$1;->this$0:Lcom/example/ui/ref/RefShell;

    iget v0, p0, Lcom/example/ui/ref/RefShell$1;->val$index:I

    invoke-virtual {p1, v0}, Lcom/example/ui/ref/RefShell;->select(I)V

    .line 116
    return-void
.end method
