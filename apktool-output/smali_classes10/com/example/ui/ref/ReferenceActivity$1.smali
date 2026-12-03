.class Lcom/example/ui/ref/ReferenceActivity$1;
.super Ljava/lang/Object;
.source "ReferenceActivity.java"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/ReferenceActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/ReferenceActivity;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/ReferenceActivity;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 37
    iput-object p1, p0, Lcom/example/ui/ref/ReferenceActivity$1;->this$0:Lcom/example/ui/ref/ReferenceActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onBackInvoked()V
    .registers 2

    .line 40
    iget-object v0, p0, Lcom/example/ui/ref/ReferenceActivity$1;->this$0:Lcom/example/ui/ref/ReferenceActivity;

    # invokes: Lcom/example/ui/ref/ReferenceActivity;->handleBack()V
    invoke-static {v0}, Lcom/example/ui/ref/ReferenceActivity;->access$000(Lcom/example/ui/ref/ReferenceActivity;)V

    .line 41
    return-void
.end method
