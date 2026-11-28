.class public final Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;
.super Lkotlin/jvm/internal/Lambda;
.source "LazyDsl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/screens/MainPandalScreenKt;->LocalTrainsView(Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function4<",
        "Landroidx/compose/foundation/lazy/LazyItemScope;",
        "Ljava/lang/Integer;",
        "Landroidx/compose/runtime/Composer;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$4\n+ 2 MainPandalScreen.kt\ncom/example/ui/screens/MainPandalScreenKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,433:1\n1629#2,5:434\n1634#2:445\n1636#2:452\n1225#3,6:439\n1225#3,6:446\n*S KotlinDebug\n*F\n+ 1 MainPandalScreen.kt\ncom/example/ui/screens/MainPandalScreenKt\n*L\n1633#1:439,6\n1634#1:446,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u000b\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "<anonymous>",
        "",
        "T",
        "Landroidx/compose/foundation/lazy/LazyItemScope;",
        "it",
        "",
        "invoke",
        "(Landroidx/compose/foundation/lazy/LazyItemScope;ILandroidx/compose/runtime/Composer;I)V",
        "androidx/compose/foundation/lazy/LazyDslKt$items$4"
    }
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $items:Ljava/util/List;

.field final synthetic $uiState$inlined:Lcom/example/ui/PandalUiState;

.field final synthetic $viewModel$inlined:Lcom/example/ui/PandalViewModel;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;)V
    .locals 0

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;->$items:Ljava/util/List;

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;->$uiState$inlined:Lcom/example/ui/PandalUiState;

    iput-object p3, p0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    const/4 p2, 0x4

    invoke-direct {p0, p2}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .param p1, "p1"    # Ljava/lang/Object;
    .param p2, "p2"    # Ljava/lang/Object;
    .param p3, "p3"    # Ljava/lang/Object;
    .param p4, "p4"    # Ljava/lang/Object;

    .line 152
    move-object v0, p1

    check-cast v0, Landroidx/compose/foundation/lazy/LazyItemScope;

    move-object v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    move-object v2, p3

    check-cast v2, Landroidx/compose/runtime/Composer;

    move-object v3, p4

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;->invoke(Landroidx/compose/foundation/lazy/LazyItemScope;ILandroidx/compose/runtime/Composer;I)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke(Landroidx/compose/foundation/lazy/LazyItemScope;ILandroidx/compose/runtime/Composer;I)V
    .locals 19
    .param p1, "$this$items"    # Landroidx/compose/foundation/lazy/LazyItemScope;
    .param p2, "it"    # I
    .param p3, "$composer"    # Landroidx/compose/runtime/Composer;
    .param p4, "$changed"    # I

    move-object/from16 v0, p0

    move/from16 v1, p2

    move-object/from16 v2, p3

    const-string v3, "C152@7074L22:LazyDsl.kt#428nma"

    invoke-static {v2, v3}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    move/from16 v3, p4

    .local v3, "$dirty":I
    and-int/lit8 v4, p4, 0x6

    if-nez v4, :cond_1

    move-object/from16 v4, p1

    invoke-interface {v2, v4}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x4

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v3, v5

    goto :goto_1

    :cond_1
    move-object/from16 v4, p1

    :goto_1
    and-int/lit8 v5, p4, 0x30

    if-nez v5, :cond_3

    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->changed(I)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v3, v5

    .line 153
    :cond_3
    and-int/lit16 v5, v3, 0x93

    const/16 v6, 0x92

    if-ne v5, v6, :cond_5

    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v5

    if-nez v5, :cond_4

    goto :goto_3

    :cond_4
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    move/from16 v18, v3

    goto/16 :goto_8

    :cond_5
    :goto_3
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v5

    if-eqz v5, :cond_6

    const/4 v5, -0x1

    const-string v6, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)"

    const v7, -0x25b7f321

    invoke-static {v7, v3, v5, v6}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    :cond_6
    iget-object v5, v0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;->$items:Ljava/util/List;

    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    and-int/lit8 v6, v3, 0xe

    .local v6, "$changed\\1":I
    move-object v7, v5

    check-cast v7, Lcom/example/data/LocalTrainRouteData;

    .local v7, "route\\1":Lcom/example/data/LocalTrainRouteData;
    move-object/from16 v5, p1

    .local v5, "$this$LocalTrainsView_u24lambda_u24279_u24lambda_u24278_u24lambda_u24274\\1":Landroidx/compose/foundation/lazy/LazyItemScope;
    move-object/from16 v13, p3

    .local v13, "$composer\\1":Landroidx/compose/runtime/Composer;
    const/16 v16, 0x0

    .line 434
    .local v16, "$i$a$-items$default-MainPandalScreenKt$LocalTrainsView$1$1$2\\1\\153\\0":I
    const v8, -0x66fe6950

    invoke-interface {v13, v8}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const-string v8, "C*1632@71757L58,1633@71851L49,1628@71531L383:MainPandalScreen.kt#2thlc2"

    invoke-static {v13, v8}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    .line 435
    nop

    .line 436
    iget-object v8, v0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;->$uiState$inlined:Lcom/example/ui/PandalUiState;

    invoke-virtual {v8}, Lcom/example/ui/PandalUiState;->getExpandedTrainRouteIds()Ljava/util/Set;

    move-result-object v8

    invoke-virtual {v7}, Lcom/example/data/LocalTrainRouteData;->getRouteNumber()I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-interface {v8, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v8

    .line 437
    iget-object v9, v0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;->$uiState$inlined:Lcom/example/ui/PandalUiState;

    invoke-virtual {v9}, Lcom/example/ui/PandalUiState;->getVisitedIds()Ljava/util/Set;

    move-result-object v9

    .line 438
    const v10, 0x704a7aae

    const-string v11, "CC(remember):MainPandalScreen.kt#9igjgp"

    invoke-static {v13, v10, v11}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    iget-object v10, v0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-interface {v13, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v10

    invoke-interface {v13, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v10, v12

    .local v10, "invalid\\2":Z
    move-object v12, v13

    .local v12, "$this$cache\\2":Landroidx/compose/runtime/Composer;
    const/4 v14, 0x0

    .line 439
    .local v14, "$i$f$cache\\2\\438":I
    invoke-interface {v12}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v15

    .local v15, "it\\2":Ljava/lang/Object;
    const/16 v17, 0x0

    .line 440
    .local v17, "$i$a$-let-ComposerKt$cache$1\\3\\439\\2":I
    if-nez v10, :cond_8

    sget-object v18, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual/range {v18 .. v18}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v1

    if-ne v15, v1, :cond_7

    goto :goto_4

    .line 444
    :cond_7
    move-object v1, v15

    goto :goto_5

    .line 441
    :cond_8
    :goto_4
    const/4 v1, 0x0

    .line 438
    .local v1, "$i$a$-cache-MainPandalScreenKt$LocalTrainsView$1$1$2$1\\4\\441\\1":I
    move/from16 v18, v1

    .end local v1    # "$i$a$-cache-MainPandalScreenKt$LocalTrainsView$1$1$2$1\\4\\441\\1":I
    .local v18, "$i$a$-cache-MainPandalScreenKt$LocalTrainsView$1$1$2$1\\4\\441\\1":I
    new-instance v1, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$1$1$2$1$1;

    iget-object v2, v0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-direct {v1, v2, v7}, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$1$1$2$1$1;-><init>(Lcom/example/ui/PandalViewModel;Lcom/example/data/LocalTrainRouteData;)V

    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 441
    .end local v18    # "$i$a$-cache-MainPandalScreenKt$LocalTrainsView$1$1$2$1\\4\\441\\1":I
    nop

    .line 442
    .local v1, "value\\3":Ljava/lang/Object;
    invoke-interface {v12, v1}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 443
    nop

    .line 440
    .end local v1    # "value\\3":Ljava/lang/Object;
    :goto_5
    nop

    .line 439
    .end local v15    # "it\\2":Ljava/lang/Object;
    .end local v17    # "$i$a$-let-ComposerKt$cache$1\\3\\439\\2":I
    nop

    .line 438
    .end local v10    # "invalid\\2":Z
    .end local v12    # "$this$cache\\2":Landroidx/compose/runtime/Composer;
    .end local v14    # "$i$f$cache\\2\\438":I
    move-object v10, v1

    check-cast v10, Lkotlin/jvm/functions/Function0;

    invoke-static {v13}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 445
    const v1, 0x704a8665

    invoke-static {v13, v1, v11}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    iget-object v1, v0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-interface {v13, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v1

    .local v1, "invalid\\5":Z
    move-object v2, v13

    .local v2, "$this$cache\\5":Landroidx/compose/runtime/Composer;
    const/4 v11, 0x0

    .line 446
    .local v11, "$i$f$cache\\5\\445":I
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v12

    .local v12, "it\\5":Ljava/lang/Object;
    const/4 v14, 0x0

    .line 447
    .local v14, "$i$a$-let-ComposerKt$cache$1\\6\\446\\5":I
    if-nez v1, :cond_a

    sget-object v15, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v15}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v15

    if-ne v12, v15, :cond_9

    goto :goto_6

    .line 451
    :cond_9
    move/from16 v17, v1

    move/from16 v18, v3

    move-object v1, v12

    goto :goto_7

    .line 448
    :cond_a
    :goto_6
    const/4 v15, 0x0

    .line 445
    .local v15, "$i$a$-cache-MainPandalScreenKt$LocalTrainsView$1$1$2$2\\7\\448\\1":I
    move/from16 v17, v1

    .end local v1    # "invalid\\5":Z
    .local v17, "invalid\\5":Z
    new-instance v1, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$1$1$2$2$1;

    move/from16 v18, v3

    .end local v3    # "$dirty":I
    .local v18, "$dirty":I
    iget-object v3, v0, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$lambda$279$lambda$278$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-direct {v1, v3}, Lcom/example/ui/screens/MainPandalScreenKt$LocalTrainsView$1$1$2$2$1;-><init>(Lcom/example/ui/PandalViewModel;)V

    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 448
    .end local v15    # "$i$a$-cache-MainPandalScreenKt$LocalTrainsView$1$1$2$2\\7\\448\\1":I
    nop

    .line 449
    .local v1, "value\\6":Ljava/lang/Object;
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 450
    nop

    .line 447
    .end local v1    # "value\\6":Ljava/lang/Object;
    :goto_7
    nop

    .line 446
    .end local v12    # "it\\5":Ljava/lang/Object;
    .end local v14    # "$i$a$-let-ComposerKt$cache$1\\6\\446\\5":I
    nop

    .line 445
    .end local v2    # "$this$cache\\5":Landroidx/compose/runtime/Composer;
    .end local v11    # "$i$f$cache\\5\\445":I
    .end local v17    # "invalid\\5":Z
    move-object v11, v1

    check-cast v11, Lkotlin/jvm/functions/Function1;

    invoke-static {v13}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    shr-int/lit8 v1, v6, 0x3

    and-int/lit8 v14, v1, 0xe

    .line 434
    const/4 v12, 0x0

    const/16 v15, 0x20

    invoke-static/range {v7 .. v15}, Lcom/example/ui/components/TrainRouteComponentKt;->LocalTrainRouteCard(Lcom/example/data/LocalTrainRouteData;ZLjava/util/Set;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 452
    nop

    .line 153
    .end local v5    # "$this$LocalTrainsView_u24lambda_u24279_u24lambda_u24278_u24lambda_u24274\\1":Landroidx/compose/foundation/lazy/LazyItemScope;
    .end local v6    # "$changed\\1":I
    .end local v7    # "route\\1":Lcom/example/data/LocalTrainRouteData;
    .end local v13    # "$composer\\1":Landroidx/compose/runtime/Composer;
    .end local v16    # "$i$a$-items$default-MainPandalScreenKt$LocalTrainsView$1$1$2\\1\\153\\0":I
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 154
    :cond_b
    :goto_8
    return-void
.end method
