.class public final synthetic Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Lcom/example/data/PandalItem;

.field public final synthetic f$1:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$2:Lkotlinx/coroutines/CoroutineScope;

.field public final synthetic f$3:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$4:Z

.field public final synthetic f$5:Landroidx/compose/runtime/MutableState;

.field public final synthetic f$6:Landroid/content/Context;

.field public final synthetic f$7:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$8:Landroidx/compose/runtime/State;


# direct methods
.method public synthetic constructor <init>(Lcom/example/data/PandalItem;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/MutableState;Landroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$0:Lcom/example/data/PandalItem;

    iput-object p2, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$1:Lkotlin/jvm/functions/Function0;

    iput-object p3, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$2:Lkotlinx/coroutines/CoroutineScope;

    iput-object p4, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$3:Lkotlin/jvm/functions/Function0;

    iput-boolean p5, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$4:Z

    iput-object p6, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$5:Landroidx/compose/runtime/MutableState;

    iput-object p7, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$6:Landroid/content/Context;

    iput-object p8, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$7:Lkotlin/jvm/functions/Function0;

    iput-object p9, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$8:Landroidx/compose/runtime/State;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$0:Lcom/example/data/PandalItem;

    iget-object v1, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$1:Lkotlin/jvm/functions/Function0;

    iget-object v2, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$2:Lkotlinx/coroutines/CoroutineScope;

    iget-object v3, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$3:Lkotlin/jvm/functions/Function0;

    iget-boolean v4, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$4:Z

    iget-object v5, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$5:Landroidx/compose/runtime/MutableState;

    iget-object v6, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$6:Landroid/content/Context;

    iget-object v7, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$7:Lkotlin/jvm/functions/Function0;

    iget-object v8, p0, Lcom/example/ui/components/PandalDetailDialogKt$$ExternalSyntheticLambda6;->f$8:Landroidx/compose/runtime/State;

    move-object v9, p1

    check-cast v9, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v10

    invoke-static/range {v0 .. v10}, Lcom/example/ui/components/PandalDetailDialogKt;->PandalDetailDialog$lambda$56$lambda$55(Lcom/example/data/PandalItem;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/MutableState;Landroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
