.class public final Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;
.super Lkotlin/jvm/internal/Lambda;
.source "LazyDsl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/screens/MainPandalScreenKt;->SouthKolkataView(Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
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
    value = "SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$4\n+ 2 MainPandalScreen.kt\ncom/example/ui/screens/MainPandalScreenKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,433:1\n1000#2,8:434\n1008#2:448\n1009#2:455\n1010#2:462\n1011#2:469\n1012#2:476\n1014#2:483\n1225#3,6:442\n1225#3,6:449\n1225#3,6:456\n1225#3,6:463\n1225#3,6:470\n1225#3,6:477\n*S KotlinDebug\n*F\n+ 1 MainPandalScreen.kt\ncom/example/ui/screens/MainPandalScreenKt\n*L\n1007#1:442,6\n1008#1:449,6\n1009#1:456,6\n1010#1:463,6\n1011#1:470,6\n1012#1:477,6\n*E\n"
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
.field final synthetic $coroutineScope$inlined:Lkotlinx/coroutines/CoroutineScope;

.field final synthetic $items:Ljava/util/List;

.field final synthetic $lazyColumnCoords$delegate$inlined:Landroidx/compose/runtime/MutableState;

.field final synthetic $listState$inlined:Landroidx/compose/foundation/lazy/LazyListState;

.field final synthetic $uiState$inlined:Lcom/example/ui/PandalUiState;

.field final synthetic $viewModel$inlined:Lcom/example/ui/PandalViewModel;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/example/ui/PandalUiState;Lcom/example/ui/PandalViewModel;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/runtime/MutableState;)V
    .locals 0

    iput-object p1, p0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$items:Ljava/util/List;

    iput-object p2, p0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$uiState$inlined:Lcom/example/ui/PandalUiState;

    iput-object p3, p0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    iput-object p4, p0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$coroutineScope$inlined:Lkotlinx/coroutines/CoroutineScope;

    iput-object p5, p0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$listState$inlined:Landroidx/compose/foundation/lazy/LazyListState;

    iput-object p6, p0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$lazyColumnCoords$delegate$inlined:Landroidx/compose/runtime/MutableState;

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

    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->invoke(Landroidx/compose/foundation/lazy/LazyItemScope;ILandroidx/compose/runtime/Composer;I)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke(Landroidx/compose/foundation/lazy/LazyItemScope;ILandroidx/compose/runtime/Composer;I)V
    .locals 28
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

    move/from16 v26, v3

    goto/16 :goto_12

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
    iget-object v5, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$items:Ljava/util/List;

    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    and-int/lit8 v6, v3, 0xe

    .local v6, "$changed\\1":I
    move-object v7, v5

    check-cast v7, Lcom/example/data/ZoneSection;

    .local v7, "zone\\1":Lcom/example/data/ZoneSection;
    move-object/from16 v5, p1

    .local v5, "$this$SouthKolkataView_u24lambda_u24160_u24lambda_u24159_u24lambda_u24155\\1":Landroidx/compose/foundation/lazy/LazyItemScope;
    move-object/from16 v8, p3

    .local v8, "$composer\\1":Landroidx/compose/runtime/Composer;
    const/16 v25, 0x0

    .line 434
    .local v25, "$i$a$-items$default-MainPandalScreenKt$SouthKolkataView$2$1$4\\1\\153\\0":I
    const v9, 0x4fcfd3ab

    invoke-interface {v8, v9}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const-string v9, "C*1006@46819L42,1007@46901L49,1008@46992L51,1009@47082L48,1010@47167L56,1011@47263L40,999@46346L975:MainPandalScreen.kt#2thlc2"

    invoke-static {v8, v9}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    .line 435
    nop

    .line 436
    iget-object v9, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$uiState$inlined:Lcom/example/ui/PandalUiState;

    invoke-virtual {v9}, Lcom/example/ui/PandalUiState;->getExpandedZoneIds()Ljava/util/Set;

    move-result-object v9

    invoke-virtual {v7}, Lcom/example/data/ZoneSection;->getId()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v9, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_8

    iget-object v9, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$uiState$inlined:Lcom/example/ui/PandalUiState;

    invoke-virtual {v9}, Lcom/example/ui/PandalUiState;->isAllExpanded()Z

    move-result v9

    if-nez v9, :cond_8

    iget-object v9, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$uiState$inlined:Lcom/example/ui/PandalUiState;

    invoke-virtual {v9}, Lcom/example/ui/PandalUiState;->getSearchQuery()Ljava/lang/String;

    move-result-object v9

    check-cast v9, Ljava/lang/CharSequence;

    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_7

    goto :goto_4

    :cond_7
    const/4 v9, 0x0

    goto :goto_5

    :cond_8
    :goto_4
    const/4 v9, 0x1

    .line 437
    :goto_5
    iget-object v10, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$uiState$inlined:Lcom/example/ui/PandalUiState;

    invoke-virtual {v10}, Lcom/example/ui/PandalUiState;->getVisitedIds()Ljava/util/Set;

    move-result-object v10

    .line 438
    iget-object v11, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$uiState$inlined:Lcom/example/ui/PandalUiState;

    invoke-virtual {v11}, Lcom/example/ui/PandalUiState;->getItineraryIds()Ljava/util/Set;

    move-result-object v11

    .line 439
    iget-object v12, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$uiState$inlined:Lcom/example/ui/PandalUiState;

    invoke-virtual {v12}, Lcom/example/ui/PandalUiState;->getSelectedPandalId()Ljava/lang/String;

    move-result-object v12

    .line 440
    iget-object v13, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$uiState$inlined:Lcom/example/ui/PandalUiState;

    invoke-virtual {v13}, Lcom/example/ui/PandalUiState;->getAutoScrollTrigger()J

    move-result-wide v13

    .line 441
    const v15, 0x2934ed3

    const-string v1, "CC(remember):MainPandalScreen.kt#9igjgp"

    invoke-static {v8, v15, v1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    iget-object v15, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-interface {v8, v15}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v15

    invoke-interface {v8, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v16

    or-int v15, v15, v16

    .local v15, "invalid\\2":Z
    move-object/from16 v16, v8

    .local v16, "$this$cache\\2":Landroidx/compose/runtime/Composer;
    const/16 v17, 0x0

    .line 442
    .local v17, "$i$f$cache\\2\\441":I
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v2

    .local v2, "it\\2":Ljava/lang/Object;
    const/16 v18, 0x0

    .line 443
    .local v18, "$i$a$-let-ComposerKt$cache$1\\3\\442\\2":I
    if-nez v15, :cond_a

    sget-object v19, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    move/from16 v26, v3

    .end local v3    # "$dirty":I
    .local v26, "$dirty":I
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v3

    if-ne v2, v3, :cond_9

    goto :goto_6

    .line 447
    :cond_9
    move-object/from16 v19, v2

    move-object/from16 v3, v16

    goto :goto_7

    .line 443
    .end local v26    # "$dirty":I
    .restart local v3    # "$dirty":I
    :cond_a
    move/from16 v26, v3

    .line 444
    .end local v3    # "$dirty":I
    .restart local v26    # "$dirty":I
    :goto_6
    const/4 v3, 0x0

    .line 441
    .local v3, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$1\\4\\444\\1":I
    move-object/from16 v19, v2

    .end local v2    # "it\\2":Ljava/lang/Object;
    .local v19, "it\\2":Ljava/lang/Object;
    new-instance v2, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$1$1;

    move/from16 v20, v3

    .end local v3    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$1\\4\\444\\1":I
    .local v20, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$1\\4\\444\\1":I
    iget-object v3, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-direct {v2, v3, v7}, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$1$1;-><init>(Lcom/example/ui/PandalViewModel;Lcom/example/data/ZoneSection;)V

    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 444
    .end local v20    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$1\\4\\444\\1":I
    nop

    .line 445
    .local v2, "value\\3":Ljava/lang/Object;
    move-object/from16 v3, v16

    .end local v16    # "$this$cache\\2":Landroidx/compose/runtime/Composer;
    .local v3, "$this$cache\\2":Landroidx/compose/runtime/Composer;
    invoke-interface {v3, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 446
    nop

    .line 443
    .end local v2    # "value\\3":Ljava/lang/Object;
    :goto_7
    nop

    .line 442
    .end local v18    # "$i$a$-let-ComposerKt$cache$1\\3\\442\\2":I
    .end local v19    # "it\\2":Ljava/lang/Object;
    nop

    .line 441
    .end local v3    # "$this$cache\\2":Landroidx/compose/runtime/Composer;
    .end local v15    # "invalid\\2":Z
    .end local v17    # "$i$f$cache\\2\\441":I
    check-cast v2, Lkotlin/jvm/functions/Function0;

    invoke-static {v8}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 448
    const v3, 0x293591a

    invoke-static {v8, v3, v1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    iget-object v3, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-interface {v8, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v3

    .local v3, "invalid\\5":Z
    move-object v15, v8

    .local v15, "$this$cache\\5":Landroidx/compose/runtime/Composer;
    const/16 v16, 0x0

    .line 449
    .local v16, "$i$f$cache\\5\\448":I
    move-object/from16 v17, v2

    invoke-interface {v15}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v2

    .local v2, "it\\5":Ljava/lang/Object;
    const/16 v18, 0x0

    .line 450
    .local v18, "$i$a$-let-ComposerKt$cache$1\\6\\449\\5":I
    if-nez v3, :cond_c

    sget-object v19, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    move/from16 v20, v3

    .end local v3    # "invalid\\5":Z
    .local v20, "invalid\\5":Z
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v3

    if-ne v2, v3, :cond_b

    goto :goto_8

    .line 454
    :cond_b
    move-object/from16 v19, v2

    goto :goto_9

    .line 450
    .end local v20    # "invalid\\5":Z
    .restart local v3    # "invalid\\5":Z
    :cond_c
    move/from16 v20, v3

    .line 451
    .end local v3    # "invalid\\5":Z
    .restart local v20    # "invalid\\5":Z
    :goto_8
    const/4 v3, 0x0

    .line 448
    .local v3, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$2\\7\\451\\1":I
    move-object/from16 v19, v2

    .end local v2    # "it\\5":Ljava/lang/Object;
    .local v19, "it\\5":Ljava/lang/Object;
    new-instance v2, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$2$1;

    move/from16 v21, v3

    .end local v3    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$2\\7\\451\\1":I
    .local v21, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$2\\7\\451\\1":I
    iget-object v3, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-direct {v2, v3}, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$2$1;-><init>(Lcom/example/ui/PandalViewModel;)V

    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 451
    .end local v21    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$2\\7\\451\\1":I
    nop

    .line 452
    .local v2, "value\\6":Ljava/lang/Object;
    invoke-interface {v15, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 453
    nop

    .line 450
    .end local v2    # "value\\6":Ljava/lang/Object;
    :goto_9
    nop

    .line 449
    .end local v18    # "$i$a$-let-ComposerKt$cache$1\\6\\449\\5":I
    .end local v19    # "it\\5":Ljava/lang/Object;
    nop

    .line 448
    .end local v15    # "$this$cache\\5":Landroidx/compose/runtime/Composer;
    .end local v16    # "$i$f$cache\\5\\448":I
    .end local v20    # "invalid\\5":Z
    move-object v15, v2

    check-cast v15, Lkotlin/jvm/functions/Function1;

    invoke-static {v8}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 455
    const v2, 0x293647c

    invoke-static {v8, v2, v1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    iget-object v2, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v2

    .local v2, "invalid\\8":Z
    move-object v3, v8

    .local v3, "$this$cache\\8":Landroidx/compose/runtime/Composer;
    const/16 v16, 0x0

    .line 456
    .local v16, "$i$f$cache\\8\\455":I
    move/from16 v18, v2

    .end local v2    # "invalid\\8":Z
    .local v18, "invalid\\8":Z
    invoke-interface {v3}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v2

    .local v2, "it\\8":Ljava/lang/Object;
    const/16 v19, 0x0

    .line 457
    .local v19, "$i$a$-let-ComposerKt$cache$1\\9\\456\\8":I
    if-nez v18, :cond_e

    sget-object v20, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual/range {v20 .. v20}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v4

    if-ne v2, v4, :cond_d

    goto :goto_a

    .line 461
    :cond_d
    move-object/from16 v20, v2

    goto :goto_b

    .line 458
    :cond_e
    :goto_a
    const/4 v4, 0x0

    .line 455
    .local v4, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$3\\10\\458\\1":I
    move-object/from16 v20, v2

    .end local v2    # "it\\8":Ljava/lang/Object;
    .local v20, "it\\8":Ljava/lang/Object;
    new-instance v2, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$3$1;

    move/from16 v21, v4

    .end local v4    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$3\\10\\458\\1":I
    .local v21, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$3\\10\\458\\1":I
    iget-object v4, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-direct {v2, v4}, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$3$1;-><init>(Lcom/example/ui/PandalViewModel;)V

    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 458
    .end local v21    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$3\\10\\458\\1":I
    nop

    .line 459
    .local v2, "value\\9":Ljava/lang/Object;
    invoke-interface {v3, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 460
    nop

    .line 457
    .end local v2    # "value\\9":Ljava/lang/Object;
    :goto_b
    nop

    .line 456
    .end local v19    # "$i$a$-let-ComposerKt$cache$1\\9\\456\\8":I
    .end local v20    # "it\\8":Ljava/lang/Object;
    nop

    .line 455
    .end local v3    # "$this$cache\\8":Landroidx/compose/runtime/Composer;
    .end local v16    # "$i$f$cache\\8\\455":I
    .end local v18    # "invalid\\8":Z
    move-object/from16 v16, v2

    check-cast v16, Lkotlin/jvm/functions/Function1;

    invoke-static {v8}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 462
    const v2, 0x2936fb9

    invoke-static {v8, v2, v1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    iget-object v2, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v2

    .local v2, "invalid\\11":Z
    move-object v3, v8

    .local v3, "$this$cache\\11":Landroidx/compose/runtime/Composer;
    const/4 v4, 0x0

    .line 463
    .local v4, "$i$f$cache\\11\\462":I
    move/from16 v18, v2

    .end local v2    # "invalid\\11":Z
    .local v18, "invalid\\11":Z
    invoke-interface {v3}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v2

    .local v2, "it\\11":Ljava/lang/Object;
    const/16 v19, 0x0

    .line 464
    .local v19, "$i$a$-let-ComposerKt$cache$1\\12\\463\\11":I
    if-nez v18, :cond_10

    sget-object v20, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    move/from16 v21, v4

    .end local v4    # "$i$f$cache\\11\\462":I
    .local v21, "$i$f$cache\\11\\462":I
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v4

    if-ne v2, v4, :cond_f

    goto :goto_c

    .line 468
    :cond_f
    move-object/from16 v20, v2

    goto :goto_d

    .line 464
    .end local v21    # "$i$f$cache\\11\\462":I
    .restart local v4    # "$i$f$cache\\11\\462":I
    :cond_10
    move/from16 v21, v4

    .line 465
    .end local v4    # "$i$f$cache\\11\\462":I
    .restart local v21    # "$i$f$cache\\11\\462":I
    :goto_c
    const/4 v4, 0x0

    .line 462
    .local v4, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$4\\13\\465\\1":I
    move-object/from16 v20, v2

    .end local v2    # "it\\11":Ljava/lang/Object;
    .local v20, "it\\11":Ljava/lang/Object;
    new-instance v2, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$4$1;

    move/from16 v22, v4

    .end local v4    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$4\\13\\465\\1":I
    .local v22, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$4\\13\\465\\1":I
    iget-object v4, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-direct {v2, v4}, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$4$1;-><init>(Lcom/example/ui/PandalViewModel;)V

    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 465
    .end local v22    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$4\\13\\465\\1":I
    nop

    .line 466
    .local v2, "value\\12":Ljava/lang/Object;
    invoke-interface {v3, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 467
    nop

    .line 464
    .end local v2    # "value\\12":Ljava/lang/Object;
    :goto_d
    nop

    .line 463
    .end local v19    # "$i$a$-let-ComposerKt$cache$1\\12\\463\\11":I
    .end local v20    # "it\\11":Ljava/lang/Object;
    nop

    .line 462
    .end local v3    # "$this$cache\\11":Landroidx/compose/runtime/Composer;
    .end local v18    # "invalid\\11":Z
    .end local v21    # "$i$f$cache\\11\\462":I
    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v8}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 469
    const v3, 0x2937a61

    invoke-static {v8, v3, v1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    iget-object v3, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-interface {v8, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v3

    .local v3, "invalid\\14":Z
    move-object v4, v8

    .local v4, "$this$cache\\14":Landroidx/compose/runtime/Composer;
    const/16 v18, 0x0

    .line 470
    .local v18, "$i$f$cache\\14\\469":I
    move-object/from16 v19, v2

    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v2

    .local v2, "it\\14":Ljava/lang/Object;
    const/16 v20, 0x0

    .line 471
    .local v20, "$i$a$-let-ComposerKt$cache$1\\15\\470\\14":I
    if-nez v3, :cond_12

    sget-object v21, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    move/from16 v22, v3

    .end local v3    # "invalid\\14":Z
    .local v22, "invalid\\14":Z
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v3

    if-ne v2, v3, :cond_11

    goto :goto_e

    .line 475
    :cond_11
    move-object/from16 v21, v2

    goto :goto_f

    .line 471
    .end local v22    # "invalid\\14":Z
    .restart local v3    # "invalid\\14":Z
    :cond_12
    move/from16 v22, v3

    .line 472
    .end local v3    # "invalid\\14":Z
    .restart local v22    # "invalid\\14":Z
    :goto_e
    const/4 v3, 0x0

    .line 469
    .local v3, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$5\\16\\472\\1":I
    move-object/from16 v21, v2

    .end local v2    # "it\\14":Ljava/lang/Object;
    .local v21, "it\\14":Ljava/lang/Object;
    new-instance v2, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$5$1;

    move/from16 v23, v3

    .end local v3    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$5\\16\\472\\1":I
    .local v23, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$5\\16\\472\\1":I
    iget-object v3, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$viewModel$inlined:Lcom/example/ui/PandalViewModel;

    invoke-direct {v2, v3}, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$5$1;-><init>(Lcom/example/ui/PandalViewModel;)V

    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 472
    .end local v23    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$5\\16\\472\\1":I
    nop

    .line 473
    .local v2, "value\\15":Ljava/lang/Object;
    invoke-interface {v4, v2}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 474
    nop

    .line 471
    .end local v2    # "value\\15":Ljava/lang/Object;
    :goto_f
    nop

    .line 470
    .end local v20    # "$i$a$-let-ComposerKt$cache$1\\15\\470\\14":I
    .end local v21    # "it\\14":Ljava/lang/Object;
    nop

    .line 469
    .end local v4    # "$this$cache\\14":Landroidx/compose/runtime/Composer;
    .end local v18    # "$i$f$cache\\14\\469":I
    .end local v22    # "invalid\\14":Z
    move-object/from16 v18, v2

    check-cast v18, Lkotlin/jvm/functions/Function1;

    invoke-static {v8}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 476
    const v2, 0x2938651

    invoke-static {v8, v2, v1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    iget-object v1, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$coroutineScope$inlined:Lkotlinx/coroutines/CoroutineScope;

    invoke-interface {v8, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v1

    iget-object v2, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$listState$inlined:Landroidx/compose/foundation/lazy/LazyListState;

    invoke-interface {v8, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    .local v1, "invalid\\17":Z
    move-object v2, v8

    .local v2, "$this$cache\\17":Landroidx/compose/runtime/Composer;
    const/4 v3, 0x0

    .line 477
    .local v3, "$i$f$cache\\17\\476":I
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v4

    .local v4, "it\\17":Ljava/lang/Object;
    const/16 v20, 0x0

    .line 478
    .local v20, "$i$a$-let-ComposerKt$cache$1\\18\\477\\17":I
    if-nez v1, :cond_14

    sget-object v21, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    move/from16 v22, v1

    .end local v1    # "invalid\\17":Z
    .local v22, "invalid\\17":Z
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v1

    if-ne v4, v1, :cond_13

    goto :goto_10

    .line 482
    :cond_13
    move/from16 v23, v3

    move-object v1, v4

    move-object/from16 v24, v1

    move-object/from16 v27, v5

    goto :goto_11

    .line 478
    .end local v22    # "invalid\\17":Z
    .restart local v1    # "invalid\\17":Z
    :cond_14
    move/from16 v22, v1

    .line 479
    .end local v1    # "invalid\\17":Z
    .restart local v22    # "invalid\\17":Z
    :goto_10
    const/4 v1, 0x0

    .line 476
    .local v1, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$6\\19\\479\\1":I
    move/from16 v21, v1

    .end local v1    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$6\\19\\479\\1":I
    .local v21, "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$6\\19\\479\\1":I
    new-instance v1, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$6$1;

    move/from16 v23, v3

    .end local v3    # "$i$f$cache\\17\\476":I
    .local v23, "$i$f$cache\\17\\476":I
    iget-object v3, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$coroutineScope$inlined:Lkotlinx/coroutines/CoroutineScope;

    move-object/from16 v24, v4

    .end local v4    # "it\\17":Ljava/lang/Object;
    .local v24, "it\\17":Ljava/lang/Object;
    iget-object v4, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$lazyColumnCoords$delegate$inlined:Landroidx/compose/runtime/MutableState;

    move-object/from16 v27, v5

    .end local v5    # "$this$SouthKolkataView_u24lambda_u24160_u24lambda_u24159_u24lambda_u24155\\1":Landroidx/compose/foundation/lazy/LazyItemScope;
    .local v27, "$this$SouthKolkataView_u24lambda_u24160_u24lambda_u24159_u24lambda_u24155\\1":Landroidx/compose/foundation/lazy/LazyItemScope;
    iget-object v5, v0, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$lambda$160$lambda$159$$inlined$items$default$4;->$listState$inlined:Landroidx/compose/foundation/lazy/LazyListState;

    invoke-direct {v1, v3, v4, v5}, Lcom/example/ui/screens/MainPandalScreenKt$SouthKolkataView$2$1$4$6$1;-><init>(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/foundation/lazy/LazyListState;)V

    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 479
    .end local v21    # "$i$a$-cache-MainPandalScreenKt$SouthKolkataView$2$1$4$6\\19\\479\\1":I
    nop

    .line 480
    .local v1, "value\\18":Ljava/lang/Object;
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 481
    nop

    .line 478
    .end local v1    # "value\\18":Ljava/lang/Object;
    :goto_11
    nop

    .line 477
    .end local v20    # "$i$a$-let-ComposerKt$cache$1\\18\\477\\17":I
    .end local v24    # "it\\17":Ljava/lang/Object;
    nop

    .line 476
    .end local v2    # "$this$cache\\17":Landroidx/compose/runtime/Composer;
    .end local v22    # "invalid\\17":Z
    .end local v23    # "$i$f$cache\\17\\476":I
    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {v8}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    shr-int/lit8 v2, v6, 0x3

    and-int/lit8 v22, v2, 0xe

    .line 434
    const/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x1000

    move-object/from16 v21, v8

    move v8, v9

    move-object v9, v10

    move-object v10, v11

    move-object v11, v12

    move-wide v12, v13

    move-object/from16 v14, v17

    move-object/from16 v17, v19

    move-object/from16 v19, v1

    .end local v8    # "$composer\\1":Landroidx/compose/runtime/Composer;
    .local v21, "$composer\\1":Landroidx/compose/runtime/Composer;
    invoke-static/range {v7 .. v24}, Lcom/example/ui/components/CollapsibleZoneSectionKt;->CollapsibleZoneSection(Lcom/example/data/ZoneSection;ZLjava/util/Set;Ljava/util/Set;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V

    move-object/from16 v3, v21

    .end local v21    # "$composer\\1":Landroidx/compose/runtime/Composer;
    .local v3, "$composer\\1":Landroidx/compose/runtime/Composer;
    invoke-interface {v3}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 483
    nop

    .line 153
    .end local v3    # "$composer\\1":Landroidx/compose/runtime/Composer;
    .end local v6    # "$changed\\1":I
    .end local v7    # "zone\\1":Lcom/example/data/ZoneSection;
    .end local v25    # "$i$a$-items$default-MainPandalScreenKt$SouthKolkataView$2$1$4\\1\\153\\0":I
    .end local v27    # "$this$SouthKolkataView_u24lambda_u24160_u24lambda_u24159_u24lambda_u24155\\1":Landroidx/compose/foundation/lazy/LazyItemScope;
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v1

    if-eqz v1, :cond_15

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 154
    :cond_15
    :goto_12
    return-void
.end method
