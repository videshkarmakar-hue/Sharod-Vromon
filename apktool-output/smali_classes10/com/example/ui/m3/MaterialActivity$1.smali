.class Lcom/example/ui/m3/MaterialActivity$1;
.super Ljava/lang/Object;
.source "MaterialActivity.java"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/MaterialActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/MaterialActivity;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/MaterialActivity;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 47
    iput-object p1, p0, Lcom/example/ui/m3/MaterialActivity$1;->this$0:Lcom/example/ui/m3/MaterialActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onBackInvoked()V
    .registers 2

    .line 50
    iget-object v0, p0, Lcom/example/ui/m3/MaterialActivity$1;->this$0:Lcom/example/ui/m3/MaterialActivity;

    # invokes: Lcom/example/ui/m3/MaterialActivity;->handleBack()V
    invoke-static {v0}, Lcom/example/ui/m3/MaterialActivity;->access$000(Lcom/example/ui/m3/MaterialActivity;)V

    .line 51
    return-void
.end method
