.class Lcom/example/ui/m3/ExploreScreen$6;
.super Ljava/lang/Object;
.source "ExploreScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/ExploreScreen;->showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V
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

    .line 379
    iput-object p2, p0, Lcom/example/ui/m3/ExploreScreen$6;->val$pandal:Lcom/example/ui/m3/Data$Pandal;

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen$6;->this$0:Lcom/example/ui/m3/ExploreScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 382
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$6;->this$0:Lcom/example/ui/m3/ExploreScreen;

    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen$6;->val$pandal:Lcom/example/ui/m3/Data$Pandal;

    iget-object v0, v0, Lcom/example/ui/m3/Data$Pandal;->mapQuery:Ljava/lang/String;

    # invokes: Lcom/example/ui/m3/ExploreScreen;->openMaps(Ljava/lang/String;)V
    invoke-static {p1, v0}, Lcom/example/ui/m3/ExploreScreen;->access$500(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)V

    .line 383
    return-void
.end method
