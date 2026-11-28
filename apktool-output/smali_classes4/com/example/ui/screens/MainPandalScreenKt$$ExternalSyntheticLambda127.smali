.class public final synthetic Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic f$0:I

.field public final synthetic f$1:I

.field public final synthetic f$2:F

.field public final synthetic f$3:Landroid/view/View;

.field public final synthetic f$4:Lkotlinx/coroutines/CoroutineScope;

.field public final synthetic f$5:Landroidx/compose/material3/DrawerState;

.field public final synthetic f$6:Lcom/example/ui/PandalViewModel;

.field public final synthetic f$7:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$8:Landroidx/compose/runtime/State;


# direct methods
.method public synthetic constructor <init>(IIFLandroid/view/View;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/material3/DrawerState;Lcom/example/ui/PandalViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/State;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$0:I

    iput p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$1:I

    iput p3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$2:F

    iput-object p4, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$3:Landroid/view/View;

    iput-object p5, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$4:Lkotlinx/coroutines/CoroutineScope;

    iput-object p6, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$5:Landroidx/compose/material3/DrawerState;

    iput-object p7, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$6:Lcom/example/ui/PandalViewModel;

    iput-object p8, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$7:Lkotlin/jvm/functions/Function1;

    iput-object p9, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$8:Landroidx/compose/runtime/State;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 0
    iget v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$0:I

    iget v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$1:I

    iget v2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$2:F

    iget-object v3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$3:Landroid/view/View;

    iget-object v4, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$4:Lkotlinx/coroutines/CoroutineScope;

    iget-object v5, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$5:Landroidx/compose/material3/DrawerState;

    iget-object v6, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$6:Lcom/example/ui/PandalViewModel;

    iget-object v7, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$7:Lkotlin/jvm/functions/Function1;

    iget-object v8, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda127;->f$8:Landroidx/compose/runtime/State;

    move-object v9, p1

    check-cast v9, Landroidx/compose/foundation/layout/ColumnScope;

    move-object v10, p2

    check-cast v10, Landroidx/compose/runtime/Composer;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result v11

    invoke-static/range {v0 .. v11}, Lcom/example/ui/screens/MainPandalScreenKt;->MainPandalScreen$lambda$65$lambda$64(IIFLandroid/view/View;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/material3/DrawerState;Lcom/example/ui/PandalViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/State;Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
