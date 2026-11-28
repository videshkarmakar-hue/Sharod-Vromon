.class public final synthetic Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Landroidx/compose/animation/core/Animatable;

.field public final synthetic f$1:Landroidx/compose/runtime/State;

.field public final synthetic f$10:Z

.field public final synthetic f$11:Landroid/content/Context;

.field public final synthetic f$12:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$13:Landroidx/compose/runtime/State;

.field public final synthetic f$2:Landroidx/compose/runtime/State;

.field public final synthetic f$3:F

.field public final synthetic f$4:Lkotlinx/coroutines/CoroutineScope;

.field public final synthetic f$5:Landroid/view/View;

.field public final synthetic f$6:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$7:Landroidx/compose/runtime/MutableState;

.field public final synthetic f$8:Lcom/example/data/PandalItem;

.field public final synthetic f$9:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/Animatable;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;FLkotlinx/coroutines/CoroutineScope;Landroid/view/View;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Lcom/example/data/PandalItem;Lkotlin/jvm/functions/Function0;ZLandroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$0:Landroidx/compose/animation/core/Animatable;

    iput-object p2, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$1:Landroidx/compose/runtime/State;

    iput-object p3, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$2:Landroidx/compose/runtime/State;

    iput p4, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$3:F

    iput-object p5, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$4:Lkotlinx/coroutines/CoroutineScope;

    iput-object p6, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$5:Landroid/view/View;

    iput-object p7, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$6:Lkotlin/jvm/functions/Function0;

    iput-object p8, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$7:Landroidx/compose/runtime/MutableState;

    iput-object p9, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$8:Lcom/example/data/PandalItem;

    iput-object p10, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$9:Lkotlin/jvm/functions/Function0;

    iput-boolean p11, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$10:Z

    iput-object p12, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$11:Landroid/content/Context;

    iput-object p13, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$12:Lkotlin/jvm/functions/Function0;

    iput-object p14, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$13:Landroidx/compose/runtime/State;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 0
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$0:Landroidx/compose/animation/core/Animatable;

    iget-object v2, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$1:Landroidx/compose/runtime/State;

    iget-object v3, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$2:Landroidx/compose/runtime/State;

    iget v4, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$3:F

    iget-object v5, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$4:Lkotlinx/coroutines/CoroutineScope;

    iget-object v6, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$5:Landroid/view/View;

    iget-object v7, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$6:Lkotlin/jvm/functions/Function0;

    iget-object v8, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$7:Landroidx/compose/runtime/MutableState;

    iget-object v9, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$8:Lcom/example/data/PandalItem;

    iget-object v10, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$9:Lkotlin/jvm/functions/Function0;

    iget-boolean v11, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$10:Z

    iget-object v12, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$11:Landroid/content/Context;

    iget-object v13, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$12:Lkotlin/jvm/functions/Function0;

    iget-object v14, v0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda2;->f$13:Landroidx/compose/runtime/State;

    move-object/from16 v15, p1

    check-cast v15, Landroidx/compose/runtime/Composer;

    move-object/from16 v16, p2

    check-cast v16, Ljava/lang/Integer;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    move-result v16

    invoke-static/range {v1 .. v16}, Lcom/example/ui/components/PandalDetailDialogKt;->PandalDetailDialog$lambda$56(Landroidx/compose/animation/core/Animatable;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;FLkotlinx/coroutines/CoroutineScope;Landroid/view/View;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Lcom/example/data/PandalItem;Lkotlin/jvm/functions/Function0;ZLandroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object v1

    return-object v1
.end method
