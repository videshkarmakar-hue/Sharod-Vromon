.class Lcom/example/ui/ref/RefProfile$2;
.super Ljava/lang/Object;
.source "RefProfile.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/ref/RefProfile;->build()Landroid/view/View;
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

    .line 72
    iput-object p1, p0, Lcom/example/ui/ref/RefProfile$2;->this$0:Lcom/example/ui/ref/RefProfile;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 75
    iget-object p1, p0, Lcom/example/ui/ref/RefProfile$2;->this$0:Lcom/example/ui/ref/RefProfile;

    const-string v0, "About App"

    const-string v1, "Sharod Vromon is an independent guide to the Durga Puja pandals of Kolkata \u2014 built to help you plan a route, discover heritage houses and find the season\'s must-visit installations."

    # invokes: Lcom/example/ui/ref/RefProfile;->show(Ljava/lang/String;Ljava/lang/String;)V
    invoke-static {p1, v0, v1}, Lcom/example/ui/ref/RefProfile;->access$100(Lcom/example/ui/ref/RefProfile;Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    return-void
.end method
