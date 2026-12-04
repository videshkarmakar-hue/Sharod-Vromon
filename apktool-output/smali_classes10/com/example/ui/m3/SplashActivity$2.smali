.class Lcom/example/ui/m3/SplashActivity$2;
.super Ljava/lang/Object;
.source "SplashActivity.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/SplashActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/SplashActivity;

.field final synthetic val$center:Lcom/example/ui/m3/SplashActivity$CenterBlock;

.field final synthetic val$footer:Lcom/example/ui/m3/SplashActivity$Footer;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/SplashActivity;Lcom/example/ui/m3/SplashActivity$CenterBlock;Lcom/example/ui/m3/SplashActivity$Footer;)V
    .registers 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 87
    iput-object p2, p0, Lcom/example/ui/m3/SplashActivity$2;->val$center:Lcom/example/ui/m3/SplashActivity$CenterBlock;

    iput-object p3, p0, Lcom/example/ui/m3/SplashActivity$2;->val$footer:Lcom/example/ui/m3/SplashActivity$Footer;

    iput-object p1, p0, Lcom/example/ui/m3/SplashActivity$2;->this$0:Lcom/example/ui/m3/SplashActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 90
    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity$2;->this$0:Lcom/example/ui/m3/SplashActivity;

    iget-object v1, p0, Lcom/example/ui/m3/SplashActivity$2;->val$center:Lcom/example/ui/m3/SplashActivity$CenterBlock;

    iget-object v2, p0, Lcom/example/ui/m3/SplashActivity$2;->val$footer:Lcom/example/ui/m3/SplashActivity$Footer;

    # invokes: Lcom/example/ui/m3/SplashActivity;->startCrazyAnimation(Lcom/example/ui/m3/SplashActivity$CenterBlock;Lcom/example/ui/m3/SplashActivity$Footer;)V
    invoke-static {v0, v1, v2}, Lcom/example/ui/m3/SplashActivity;->access$000(Lcom/example/ui/m3/SplashActivity;Lcom/example/ui/m3/SplashActivity$CenterBlock;Lcom/example/ui/m3/SplashActivity$Footer;)V

    .line 91
    return-void
.end method
