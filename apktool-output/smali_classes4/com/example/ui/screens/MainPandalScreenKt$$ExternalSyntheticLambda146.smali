.class public final synthetic Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic f$0:Lcom/example/data/ZoneSection;

.field public final synthetic f$1:Ljava/util/List;

.field public final synthetic f$2:Lcom/example/ui/PandalUiState;

.field public final synthetic f$3:Lcom/example/ui/PandalViewModel;

.field public final synthetic f$4:Lkotlinx/coroutines/CoroutineScope;

.field public final synthetic f$5:Landroidx/compose/foundation/lazy/LazyListState;

.field public final synthetic f$6:Landroidx/compose/runtime/MutableState;


# direct methods
.method public synthetic constructor <init>(Lcom/example/data/ZoneSection;Ljava/util/List;Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/MutableState;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$0:Lcom/example/data/ZoneSection;

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$1:Ljava/util/List;

    iput-object p3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$2:Lcom/example/ui/PandalUiState;

    iput-object p4, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$3:Lcom/example/ui/PandalViewModel;

    iput-object p5, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$4:Lkotlinx/coroutines/CoroutineScope;

    iput-object p6, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$5:Landroidx/compose/foundation/lazy/LazyListState;

    iput-object p7, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$6:Landroidx/compose/runtime/MutableState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 0
    iget-object v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$0:Lcom/example/data/ZoneSection;

    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$1:Ljava/util/List;

    iget-object v2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$2:Lcom/example/ui/PandalUiState;

    iget-object v3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$3:Lcom/example/ui/PandalViewModel;

    iget-object v4, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$4:Lkotlinx/coroutines/CoroutineScope;

    iget-object v5, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$5:Landroidx/compose/foundation/lazy/LazyListState;

    iget-object v6, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda146;->f$6:Landroidx/compose/runtime/MutableState;

    move-object v7, p1

    check-cast v7, Landroidx/compose/foundation/lazy/LazyItemScope;

    move-object v8, p2

    check-cast v8, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result v9

    invoke-static/range {v0 .. v9}, Lcom/example/ui/screens/MainPandalScreenKt;->KalyaniView$lambda$215$lambda$214$lambda$210(Lcom/example/data/ZoneSection;Ljava/util/List;Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/MutableState;Landroidx/compose/foundation/lazy/LazyItemScope;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
