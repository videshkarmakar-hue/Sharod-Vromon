.class final Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$1$1$2$1$1;
.super Ljava/lang/Object;
.source "MainPandalScreen.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/screens/MainPandalScreenKt;->LocalTrainsView(Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $route:Lcom/example/data/LocalTrainRouteData;

.field final synthetic $viewModel:Lcom/example/ui/PandalViewModel;


# direct methods
.method constructor <init>(Lcom/example/ui/PandalViewModel;Lcom/example/data/LocalTrainRouteData;)V
    .locals 0

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$1$1$2$1$1;->$viewModel:Lcom/example/ui/PandalViewModel;

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$1$1$2$1$1;->$route:Lcom/example/data/LocalTrainRouteData;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1633
    invoke-virtual {p0}, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$1$1$2$1$1;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 1633
    iget-object v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$1$1$2$1$1;->$viewModel:Lcom/example/ui/PandalViewModel;

    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$1$1$2$1$1;->$route:Lcom/example/data/LocalTrainRouteData;

    invoke-virtual {v1}, Lcom/example/data/LocalTrainRouteData;->getRouteNumber()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/example/ui/PandalViewModel;->toggleTrainRouteExpansion(I)V

    return-void
.end method
