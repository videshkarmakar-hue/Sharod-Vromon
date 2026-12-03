.class Lcom/example/ui/m3/ExploreScreen$8;
.super Ljava/lang/Object;
.source "ExploreScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/ExploreScreen;->row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/ExploreScreen;

.field final synthetic val$pandal:Lcom/example/ui/m3/Data$Pandal;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;)V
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

    .line 548
    iput-object p2, p0, Lcom/example/ui/m3/ExploreScreen$8;->val$pandal:Lcom/example/ui/m3/Data$Pandal;

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen$8;->this$0:Lcom/example/ui/m3/ExploreScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 551
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$8;->this$0:Lcom/example/ui/m3/ExploreScreen;

    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen$8;->val$pandal:Lcom/example/ui/m3/Data$Pandal;

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Lcom/example/ui/m3/ExploreScreen;->showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V

    .line 552
    return-void
.end method
