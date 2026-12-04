.class Lcom/example/ui/m3/Shell$2;
.super Ljava/lang/Object;
.source "Shell.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/Shell;->navItem(I)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/Shell;

.field final synthetic val$index:I


# direct methods
.method constructor <init>(Lcom/example/ui/m3/Shell;I)V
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

    .line 169
    iput p2, p0, Lcom/example/ui/m3/Shell$2;->val$index:I

    iput-object p1, p0, Lcom/example/ui/m3/Shell$2;->this$0:Lcom/example/ui/m3/Shell;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 172
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->haptics()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 173
    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 175
    :cond_a
    iget-object p1, p0, Lcom/example/ui/m3/Shell$2;->this$0:Lcom/example/ui/m3/Shell;

    iget v0, p0, Lcom/example/ui/m3/Shell$2;->val$index:I

    invoke-virtual {p1, v0}, Lcom/example/ui/m3/Shell;->go(I)V

    .line 176
    return-void
.end method
