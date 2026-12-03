.class Lcom/example/ui/m3/ExploreScreen$2;
.super Ljava/lang/Object;
.source "ExploreScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/m3/ExploreScreen;->build()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/example/ui/m3/ExploreScreen;


# direct methods
.method constructor <init>(Lcom/example/ui/m3/ExploreScreen;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 94
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen$2;->this$0:Lcom/example/ui/m3/ExploreScreen;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 97
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen$2;->this$0:Lcom/example/ui/m3/ExploreScreen;

    invoke-virtual {p1}, Lcom/example/ui/m3/ExploreScreen;->showSearch()V

    .line 98
    return-void
.end method
