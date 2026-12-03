.class Lcom/example/ui/ref/RefHome$4;
.super Ljava/lang/Object;
.source "RefHome.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefHome;->hero()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefHome;

.field final synthetic val$featured:Lcom/example/ui/ref/RefData$Pandal;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefHome;Lcom/example/ui/ref/RefData$Pandal;)V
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

    .line 115
    iput-object p2, p0, Lcom/example/ui/ref/RefHome$4;->val$featured:Lcom/example/ui/ref/RefData$Pandal;

    iput-object p1, p0, Lcom/example/ui/ref/RefHome$4;->this$0:Lcom/example/ui/ref/RefHome;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 118
    iget-object p1, p0, Lcom/example/ui/ref/RefHome$4;->this$0:Lcom/example/ui/ref/RefHome;

    # getter for: Lcom/example/ui/ref/RefHome;->host:Lcom/example/ui/ref/RefShell$Host;
    invoke-static {p1}, Lcom/example/ui/ref/RefHome;->access$000(Lcom/example/ui/ref/RefHome;)Lcom/example/ui/ref/RefShell$Host;

    move-result-object p1

    iget-object v0, p0, Lcom/example/ui/ref/RefHome$4;->val$featured:Lcom/example/ui/ref/RefData$Pandal;

    invoke-interface {p1, v0}, Lcom/example/ui/ref/RefShell$Host;->openPandal(Lcom/example/ui/ref/RefData$Pandal;)V

    .line 119
    return-void
.end method
