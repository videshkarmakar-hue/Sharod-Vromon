.class Lcom/example/ui/ref/RefHome$5;
.super Ljava/lang/Object;
.source "RefHome.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefHome;->dayStrip()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefHome;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefHome;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 250
    iput-object p1, p0, Lcom/example/ui/ref/RefHome$5;->this$0:Lcom/example/ui/ref/RefHome;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 253
    iget-object p1, p0, Lcom/example/ui/ref/RefHome$5;->this$0:Lcom/example/ui/ref/RefHome;

    # getter for: Lcom/example/ui/ref/RefHome;->host:Lcom/example/ui/ref/RefShell$Host;
    invoke-static {p1}, Lcom/example/ui/ref/RefHome;->access$000(Lcom/example/ui/ref/RefHome;)Lcom/example/ui/ref/RefShell$Host;

    move-result-object p1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/example/ui/ref/RefShell$Host;->openTrail(Ljava/lang/String;)V

    .line 254
    return-void
.end method
