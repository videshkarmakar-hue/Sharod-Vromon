.class Lcom/example/ui/m3/SplashActivity$ParticleField$1;
.super Ljava/lang/Object;
.source "SplashActivity.java"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/SplashActivity$ParticleField;->start()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/SplashActivity$ParticleField;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/SplashActivity$ParticleField;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 477
    iput-object p1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField$1;->this$0:Lcom/example/ui/m3/SplashActivity$ParticleField;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .registers 2

    .line 480
    iget-object p1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField$1;->this$0:Lcom/example/ui/m3/SplashActivity$ParticleField;

    # invokes: Lcom/example/ui/m3/SplashActivity$ParticleField;->step()V
    invoke-static {p1}, Lcom/example/ui/m3/SplashActivity$ParticleField;->access$400(Lcom/example/ui/m3/SplashActivity$ParticleField;)V

    .line 481
    iget-object p1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField$1;->this$0:Lcom/example/ui/m3/SplashActivity$ParticleField;

    invoke-virtual {p1}, Lcom/example/ui/m3/SplashActivity$ParticleField;->invalidate()V

    .line 482
    return-void
.end method
