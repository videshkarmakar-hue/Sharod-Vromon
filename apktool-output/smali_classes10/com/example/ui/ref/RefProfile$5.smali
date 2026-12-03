.class Lcom/example/ui/ref/RefProfile$5;
.super Ljava/lang/Object;
.source "RefProfile.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefProfile;->identityCard()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefProfile;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefProfile;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 155
    iput-object p1, p0, Lcom/example/ui/ref/RefProfile$5;->this$0:Lcom/example/ui/ref/RefProfile;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 158
    iget-object p1, p0, Lcom/example/ui/ref/RefProfile$5;->this$0:Lcom/example/ui/ref/RefProfile;

    # getter for: Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;
    invoke-static {p1}, Lcom/example/ui/ref/RefProfile;->access$000(Lcom/example/ui/ref/RefProfile;)Landroid/app/Activity;

    move-result-object p1

    invoke-static {p1}, Lcom/example/ui/ref/RefCredits;->show(Landroid/app/Activity;)V

    .line 159
    return-void
.end method
