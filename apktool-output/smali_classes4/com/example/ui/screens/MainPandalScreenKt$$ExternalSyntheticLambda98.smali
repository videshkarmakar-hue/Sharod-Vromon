.class public final synthetic Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda98;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lcom/example/ui/PandalViewModel;

.field public final synthetic f$1:Ljava/util/List;

.field public final synthetic f$2:Landroidx/compose/foundation/pager/PagerState;

.field public final synthetic f$3:Lkotlinx/coroutines/CoroutineScope;


# direct methods
.method public synthetic constructor <init>(Lcom/example/ui/PandalViewModel;Ljava/util/List;Landroidx/compose/foundation/pager/PagerState;Lkotlinx/coroutines/CoroutineScope;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda98;->f$0:Lcom/example/ui/PandalViewModel;

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda98;->f$1:Ljava/util/List;

    iput-object p3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda98;->f$2:Landroidx/compose/foundation/pager/PagerState;

    iput-object p4, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda98;->f$3:Lkotlinx/coroutines/CoroutineScope;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 0
    iget-object v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda98;->f$0:Lcom/example/ui/PandalViewModel;

    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda98;->f$1:Ljava/util/List;

    iget-object v2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda98;->f$2:Landroidx/compose/foundation/pager/PagerState;

    iget-object v3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda98;->f$3:Lkotlinx/coroutines/CoroutineScope;

    check-cast p1, Lcom/example/data/TrailType;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/example/ui/screens/MainPandalScreenKt;->MainPandalScreen$lambda$15$lambda$14(Lcom/example/ui/PandalViewModel;Ljava/util/List;Landroidx/compose/foundation/pager/PagerState;Lkotlinx/coroutines/CoroutineScope;Lcom/example/data/TrailType;)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
