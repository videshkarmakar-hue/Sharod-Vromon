.class public final synthetic Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda22;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic f$0:Landroid/view/View;

.field public final synthetic f$1:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$2:Lcom/example/ui/PandalUiState;

.field public final synthetic f$3:Lcom/example/ui/PandalViewModel;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Lkotlin/jvm/functions/Function0;Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda22;->f$0:Landroid/view/View;

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda22;->f$1:Lkotlin/jvm/functions/Function0;

    iput-object p3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda22;->f$2:Lcom/example/ui/PandalUiState;

    iput-object p4, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda22;->f$3:Lcom/example/ui/PandalViewModel;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 0
    iget-object v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda22;->f$0:Landroid/view/View;

    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda22;->f$1:Lkotlin/jvm/functions/Function0;

    iget-object v2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda22;->f$2:Lcom/example/ui/PandalUiState;

    iget-object v3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda22;->f$3:Lcom/example/ui/PandalViewModel;

    move-object v4, p1

    check-cast v4, Landroidx/compose/foundation/lazy/LazyItemScope;

    move-object v5, p2

    check-cast v5, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-static/range {v0 .. v6}, Lcom/example/ui/screens/MainPandalScreenKt;->BonediBariView$lambda$250$lambda$249$lambda$235(Landroid/view/View;Lkotlin/jvm/functions/Function0;Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Landroidx/compose/foundation/lazy/LazyItemScope;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
