.class public final synthetic Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic f$0:Lcom/example/data/PandalItem;

.field public final synthetic f$1:Ljava/util/Set;

.field public final synthetic f$2:Ljava/util/Set;

.field public final synthetic f$3:Z

.field public final synthetic f$4:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$5:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$6:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$7:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$8:Lkotlin/jvm/functions/Function1;

.field public final synthetic f$9:Landroidx/compose/runtime/MutableState;


# direct methods
.method public synthetic constructor <init>(Lcom/example/data/PandalItem;Ljava/util/Set;Ljava/util/Set;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$0:Lcom/example/data/PandalItem;

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$1:Ljava/util/Set;

    iput-object p3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$2:Ljava/util/Set;

    iput-boolean p4, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$3:Z

    iput-object p5, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$4:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$5:Lkotlin/jvm/functions/Function1;

    iput-object p7, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$6:Lkotlin/jvm/functions/Function1;

    iput-object p8, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$7:Lkotlin/jvm/functions/Function1;

    iput-object p9, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$8:Lkotlin/jvm/functions/Function1;

    iput-object p10, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$9:Landroidx/compose/runtime/MutableState;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 0
    iget-object v0, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$0:Lcom/example/data/PandalItem;

    iget-object v1, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$1:Ljava/util/Set;

    iget-object v2, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$2:Ljava/util/Set;

    iget-boolean v3, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$3:Z

    iget-object v4, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$4:Lkotlin/jvm/functions/Function1;

    iget-object v5, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$5:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$6:Lkotlin/jvm/functions/Function1;

    iget-object v7, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$7:Lkotlin/jvm/functions/Function1;

    iget-object v8, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$8:Lkotlin/jvm/functions/Function1;

    iget-object v9, p0, Lcom/example/ui/screens/MainPandalScreenKt$$ExternalSyntheticLambda40;->f$9:Landroidx/compose/runtime/MutableState;

    move-object v10, p1

    check-cast v10, Landroidx/compose/animation/AnimatedVisibilityScope;

    move-object v11, p2

    check-cast v11, Landroidx/compose/runtime/Composer;

    move-object/from16 p1, p3

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v12

    invoke-static/range {v0 .. v12}, Lcom/example/ui/screens/MainPandalScreenKt;->KalyaniSpecialCard$lambda$402$lambda$401$lambda$400$lambda$399(Lcom/example/data/PandalItem;Ljava/util/Set;Ljava/util/Set;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/animation/AnimatedVisibilityScope;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
