.class public final synthetic Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Landroidx/compose/runtime/State;

.field public final synthetic f$1:Landroidx/compose/runtime/State;

.field public final synthetic f$2:Lkotlinx/coroutines/CoroutineScope;

.field public final synthetic f$3:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$4:Landroidx/compose/runtime/MutableIntState;

.field public final synthetic f$5:Landroidx/compose/runtime/MutableState;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$0:Landroidx/compose/runtime/State;

    iput-object p2, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$1:Landroidx/compose/runtime/State;

    iput-object p3, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$2:Lkotlinx/coroutines/CoroutineScope;

    iput-object p4, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$3:Lkotlin/jvm/functions/Function0;

    iput-object p5, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$4:Landroidx/compose/runtime/MutableIntState;

    iput-object p6, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$5:Landroidx/compose/runtime/MutableState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 0
    iget-object v0, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$0:Landroidx/compose/runtime/State;

    iget-object v1, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$1:Landroidx/compose/runtime/State;

    iget-object v2, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$2:Lkotlinx/coroutines/CoroutineScope;

    iget-object v3, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$3:Lkotlin/jvm/functions/Function0;

    iget-object v4, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$4:Landroidx/compose/runtime/MutableIntState;

    iget-object v5, p0, Lcom/example/ui/components/AboutMeDialogKt$$ExternalSyntheticLambda7;->f$5:Landroidx/compose/runtime/MutableState;

    move-object v6, p1

    check-cast v6, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v7

    invoke-static/range {v0 .. v7}, Lcom/example/ui/components/AboutMeDialogKt;->AboutMeDialog$lambda$31(Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
