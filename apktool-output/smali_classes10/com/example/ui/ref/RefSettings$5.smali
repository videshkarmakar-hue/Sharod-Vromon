.class Lcom/example/ui/ref/RefSettings$5;
.super Ljava/lang/Object;
.source "RefSettings.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefSettings;->build()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/ref/RefSettings;


# direct methods
.method constructor <init>(Lcom/example/ui/ref/RefSettings;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 114
    iput-object p1, p0, Lcom/example/ui/ref/RefSettings$5;->this$0:Lcom/example/ui/ref/RefSettings;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 117
    iget-object p1, p0, Lcom/example/ui/ref/RefSettings$5;->this$0:Lcom/example/ui/ref/RefSettings;

    const-string v0, "About App"

    const-string v1, "Sharod Vromon is a field guide to the Durga Puja pandals of Kolkata, with curated trails, metro and local-train notes, and must-visit picks for the season."

    # invokes: Lcom/example/ui/ref/RefSettings;->show(Ljava/lang/String;Ljava/lang/String;)V
    invoke-static {p1, v0, v1}, Lcom/example/ui/ref/RefSettings;->access$300(Lcom/example/ui/ref/RefSettings;Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    return-void
.end method
