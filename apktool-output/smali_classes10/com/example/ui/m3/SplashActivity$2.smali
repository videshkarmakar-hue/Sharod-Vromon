.class Lcom/example/ui/m3/SplashActivity$2;
.super Ljava/lang/Object;
.source "SplashActivity.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/SplashActivity;->footer()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/SplashActivity;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/SplashActivity;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 128
    iput-object p1, p0, Lcom/example/ui/m3/SplashActivity$2;->this$0:Lcom/example/ui/m3/SplashActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 131
    iget-object p1, p0, Lcom/example/ui/m3/SplashActivity$2;->this$0:Lcom/example/ui/m3/SplashActivity;

    # invokes: Lcom/example/ui/m3/SplashActivity;->openGuide()V
    invoke-static {p1}, Lcom/example/ui/m3/SplashActivity;->access$000(Lcom/example/ui/m3/SplashActivity;)V

    .line 132
    return-void
.end method
