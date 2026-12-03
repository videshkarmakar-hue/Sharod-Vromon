.class public final Lcom/example/MainActivity;
.super Landroidx/activity/ComponentActivity;
.source "MainActivity.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/example/MainActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,75:1\n70#2,11:76\n81#3:87\n81#3:88\n107#3,2:89\n1225#4,6:91\n1225#4,6:97\n1225#4,6:143\n1225#4,6:149\n71#5:103\n68#5,6:104\n74#5:138\n78#5:142\n78#6,6:110\n85#6,4:125\n89#6,2:135\n93#6:141\n368#7,9:116\n377#7:137\n378#7,2:139\n4032#8,6:129\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/example/MainActivity\n*L\n27#1:76,11\n34#1:87\n35#1:88\n35#1:89,2\n55#1:91,6\n61#1:97,6\n35#1:143,6\n40#1:149,6\n47#1:103\n47#1:104,6\n47#1:138\n47#1:142\n47#1:110,6\n47#1:125,4\n47#1:135,2\n47#1:141\n47#1:116,9\n47#1:137\n47#1:139,2\n47#1:129,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\rH\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u000e\u00b2\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/example/MainActivity;",
        "Landroidx/activity/ComponentActivity;",
        "<init>",
        "()V",
        "viewModel",
        "Lcom/example/ui/PandalViewModel;",
        "getViewModel",
        "()Lcom/example/ui/PandalViewModel;",
        "viewModel$delegate",
        "Lkotlin/Lazy;",
        "onCreate",
        "",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "app",
        "uiState",
        "Lcom/example/ui/PandalUiState;",
        "hasStarted",
        ""
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final viewModel$delegate:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x8

    sput v0, Lcom/example/MainActivity;->$stable:I

    return-void
.end method

.method public constructor <init>()V
    .locals 9

    .line 26
    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    .line 27
    move-object v0, p0

    check-cast v0, Landroidx/activity/ComponentActivity;

    .line 76
    .local v0, "$this$viewModels_u24default\\1":Landroidx/activity/ComponentActivity;
    nop

    .line 77
    const/4 v1, 0x0

    .line 76
    .local v1, "extrasProducer\\1":Lkotlin/jvm/functions/Function0;
    nop

    .line 78
    const/4 v2, 0x0

    .line 76
    .local v2, "factoryProducer\\1":Lkotlin/jvm/functions/Function0;
    const/4 v3, 0x0

    .line 80
    .local v3, "$i$f$viewModels\\1\\27":I
    new-instance v4, Lcom/example/MainActivity$special$$inlined$viewModels$default$1;

    invoke-direct {v4, v0}, Lcom/example/MainActivity$special$$inlined$viewModels$default$1;-><init>(Landroidx/activity/ComponentActivity;)V

    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 82
    .local v4, "factoryPromise\\1":Lkotlin/jvm/functions/Function0;
    new-instance v5, Landroidx/lifecycle/ViewModelLazy;

    const-class v6, Lcom/example/ui/PandalViewModel;

    invoke-static {v6}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v6

    .line 84
    new-instance v7, Lcom/example/MainActivity$special$$inlined$viewModels$default$2;

    invoke-direct {v7, v0}, Lcom/example/MainActivity$special$$inlined$viewModels$default$2;-><init>(Landroidx/activity/ComponentActivity;)V

    check-cast v7, Lkotlin/jvm/functions/Function0;

    .line 85
    nop

    .line 86
    new-instance v8, Lcom/example/MainActivity$special$$inlined$viewModels$default$3;

    invoke-direct {v8, v1, v0}, Lcom/example/MainActivity$special$$inlined$viewModels$default$3;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/activity/ComponentActivity;)V

    check-cast v8, Lkotlin/jvm/functions/Function0;

    .line 82
    invoke-direct {v5, v6, v7, v4, v8}, Landroidx/lifecycle/ViewModelLazy;-><init>(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    check-cast v5, Lkotlin/Lazy;

    .line 27
    .end local v0    # "$this$viewModels_u24default\\1":Landroidx/activity/ComponentActivity;
    .end local v1    # "extrasProducer\\1":Lkotlin/jvm/functions/Function0;
    .end local v2    # "factoryProducer\\1":Lkotlin/jvm/functions/Function0;
    .end local v3    # "$i$f$viewModels\\1\\27":I
    .end local v4    # "factoryPromise\\1":Lkotlin/jvm/functions/Function0;
    iput-object v5, p0, Lcom/example/MainActivity;->viewModel$delegate:Lkotlin/Lazy;

    .line 26
    return-void
.end method

.method private final getViewModel()Lcom/example/ui/PandalViewModel;
    .locals 1

    .line 27
    iget-object v0, p0, Lcom/example/MainActivity;->viewModel$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/example/ui/PandalViewModel;

    return-object v0
.end method

.method static final onCreate$lambda$13(Lcom/example/MainActivity;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;
    .locals 13
    .param p0, "this$0"    # Lcom/example/MainActivity;
    .param p1, "$composer"    # Landroidx/compose/runtime/Composer;
    .param p2, "$changed"    # I

    const-string v0, "C33@1309L16,34@1356L34,39@1626L351,37@1497L480,45@2047L1065,45@1991L1121:MainActivity.kt#to5c3"

    invoke-static {p1, v0}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-interface {p1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 33
    :cond_0
    invoke-interface {p1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    goto/16 :goto_3

    .line 0
    :cond_1
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, -0x1

    const-string v2, "com.example.MainActivity.onCreate.<anonymous> (MainActivity.kt:33)"

    const v3, -0x23d4bb05

    invoke-static {v3, p2, v0, v2}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 34
    :cond_2
    invoke-direct {p0}, Lcom/example/MainActivity;->getViewModel()Lcom/example/ui/PandalViewModel;

    move-result-object v0

    invoke-virtual {v0}, Lcom/example/ui/PandalViewModel;->getUiState()Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-static {v0, v2, p1, v3, v4}, Landroidx/compose/runtime/SnapshotStateKt;->collectAsState(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;

    move-result-object v0

    .line 35
    .local v0, "uiState$delegate":Landroidx/compose/runtime/State;
    const v5, 0x7e6dfe1d

    const-string v6, "CC(remember):MainActivity.kt#9igjgp"

    invoke-static {p1, v5, v6}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    const/4 v5, 0x0

    .local v5, "invalid\\1":Z
    move-object v7, p1

    .local v7, "$this$cache\\1":Landroidx/compose/runtime/Composer;
    const/4 v8, 0x0

    .line 143
    .local v8, "$i$f$cache\\1\\35":I
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v9

    .local v9, "it\\1":Ljava/lang/Object;
    const/4 v10, 0x0

    .line 144
    .local v10, "$i$a$-let-ComposerKt$cache$1\\2\\143\\1":I
    sget-object v11, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v11}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v11

    if-ne v9, v11, :cond_3

    .line 145
    const/4 v11, 0x0

    .line 35
    .local v11, "$i$a$-cache-MainActivity$onCreate$1$hasStarted$2\\3\\145\\0":I
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v12

    invoke-static {v12, v2, v1, v2}, Landroidx/compose/runtime/SnapshotStateKt;->mutableStateOf$default(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;

    move-result-object v1

    .line 145
    .end local v11    # "$i$a$-cache-MainActivity$onCreate$1$hasStarted$2\\3\\145\\0":I
    nop

    .line 146
    .local v1, "value\\2":Ljava/lang/Object;
    invoke-interface {v7, v1}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 147
    nop

    .end local v1    # "value\\2":Ljava/lang/Object;
    goto :goto_1

    .line 148
    :cond_3
    move-object v1, v9

    .line 144
    :goto_1
    nop

    .line 143
    .end local v9    # "it\\1":Ljava/lang/Object;
    .end local v10    # "$i$a$-let-ComposerKt$cache$1\\2\\143\\1":I
    nop

    .line 35
    .end local v5    # "invalid\\1":Z
    .end local v7    # "$this$cache\\1":Landroidx/compose/runtime/Composer;
    .end local v8    # "$i$f$cache\\1\\35":I
    check-cast v1, Landroidx/compose/runtime/MutableState;

    .local v1, "hasStarted$delegate":Landroidx/compose/runtime/MutableState;
    invoke-static {p1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 39
    new-instance v2, Landroidx/activity/result/contract/ActivityResultContracts$RequestMultiplePermissions;

    invoke-direct {v2}, Landroidx/activity/result/contract/ActivityResultContracts$RequestMultiplePermissions;-><init>()V

    check-cast v2, Landroidx/activity/result/contract/ActivityResultContract;

    .line 40
    const v5, 0x7e6e211a

    invoke-static {p1, v5, v6}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    const/4 v5, 0x0

    .local v5, "invalid\\4":Z
    move-object v6, p1

    .local v6, "$this$cache\\4":Landroidx/compose/runtime/Composer;
    const/4 v7, 0x0

    .line 149
    .local v7, "$i$f$cache\\4\\40":I
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v8

    .local v8, "it\\4":Ljava/lang/Object;
    const/4 v9, 0x0

    .line 150
    .local v9, "$i$a$-let-ComposerKt$cache$1\\5\\149\\4":I
    sget-object v10, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v10}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v10

    if-ne v8, v10, :cond_4

    .line 151
    const/4 v10, 0x0

    .local v10, "$i$a$-cache-MainActivity$onCreate$1$locationPermissionLauncher$1\\6\\151\\0":I
    new-instance v11, Lcom/example/MainActivity$$ExternalSyntheticLambda1;

    invoke-direct {v11}, Lcom/example/MainActivity$$ExternalSyntheticLambda1;-><init>()V

    .line 152
    .end local v10    # "$i$a$-cache-MainActivity$onCreate$1$locationPermissionLauncher$1\\6\\151\\0":I
    .local v11, "value\\5":Ljava/lang/Object;
    invoke-interface {v6, v11}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 153
    nop

    .end local v11    # "value\\5":Ljava/lang/Object;
    goto :goto_2

    .line 154
    :cond_4
    move-object v11, v8

    .line 150
    :goto_2
    nop

    .line 149
    .end local v8    # "it\\4":Ljava/lang/Object;
    .end local v9    # "$i$a$-let-ComposerKt$cache$1\\5\\149\\4":I
    nop

    .line 40
    .end local v5    # "invalid\\4":Z
    .end local v6    # "$this$cache\\4":Landroidx/compose/runtime/Composer;
    .end local v7    # "$i$f$cache\\4\\40":I
    check-cast v11, Lkotlin/jvm/functions/Function1;

    invoke-static {p1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 38
    const/16 v5, 0x30

    invoke-static {v2, v11, p1, v5}, Landroidx/activity/compose/ActivityResultRegistryKt;->rememberLauncherForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/activity/compose/ManagedActivityResultLauncher;

    move-result-object v2

    .line 46
    .local v2, "locationPermissionLauncher":Landroidx/activity/compose/ManagedActivityResultLauncher;
    invoke-static {v0}, Lcom/example/MainActivity;->onCreate$lambda$13$lambda$0(Landroidx/compose/runtime/State;)Lcom/example/ui/PandalUiState;

    move-result-object v6

    invoke-virtual {v6}, Lcom/example/ui/PandalUiState;->isDarkTheme()Z

    move-result v6

    new-instance v7, Lcom/example/MainActivity$$ExternalSyntheticLambda2;

    invoke-direct {v7, v1, p0, v2}, Lcom/example/MainActivity$$ExternalSyntheticLambda2;-><init>(Landroidx/compose/runtime/MutableState;Lcom/example/MainActivity;Landroidx/activity/compose/ManagedActivityResultLauncher;)V

    const/16 v8, 0x36

    const v9, 0x52bc56e3

    invoke-static {v9, v4, v7, p1, v8}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v4

    check-cast v4, Lkotlin/jvm/functions/Function2;

    invoke-static {v6, v4, p1, v5, v3}, Lcom/example/ui/theme/ThemeKt;->SharadiyarBhromonTheme(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 70
    .end local v0    # "uiState$delegate":Landroidx/compose/runtime/State;
    .end local v1    # "hasStarted$delegate":Landroidx/compose/runtime/MutableState;
    .end local v2    # "locationPermissionLauncher":Landroidx/activity/compose/ManagedActivityResultLauncher;
    :cond_5
    :goto_3
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method private static final onCreate$lambda$13$lambda$0(Landroidx/compose/runtime/State;)Lcom/example/ui/PandalUiState;
    .locals 4
    .param p0, "$uiState$delegate"    # Landroidx/compose/runtime/State;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/State<",
            "Lcom/example/ui/PandalUiState;",
            ">;)",
            "Lcom/example/ui/PandalUiState;"
        }
    .end annotation

    .line 34
    const/4 v0, 0x0

    .local v0, "this_\\1":Ljava/lang/Object;
    const/4 v1, 0x0

    .local v1, "property\\1":Lkotlin/reflect/KProperty;
    move-object v2, p0

    .local v2, "$this$getValue\\1":Landroidx/compose/runtime/State;
    const/4 v3, 0x0

    .line 87
    .local v3, "$i$f$getValue\\1\\34":I
    invoke-interface {v2}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object v0

    .end local v0    # "this_\\1":Ljava/lang/Object;
    .end local v1    # "property\\1":Lkotlin/reflect/KProperty;
    .end local v2    # "$this$getValue\\1":Landroidx/compose/runtime/State;
    .end local v3    # "$i$f$getValue\\1\\34":I
    check-cast v0, Lcom/example/ui/PandalUiState;

    .line 34
    return-object v0
.end method

.method static final onCreate$lambda$13$lambda$12(Landroidx/compose/runtime/MutableState;Lcom/example/MainActivity;Landroidx/activity/compose/ManagedActivityResultLauncher;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;
    .locals 35
    .param p0, "$hasStarted$delegate"    # Landroidx/compose/runtime/MutableState;
    .param p1, "this$0"    # Lcom/example/MainActivity;
    .param p2, "$locationPermissionLauncher"    # Landroidx/activity/compose/ManagedActivityResultLauncher;
    .param p3, "$composer"    # Landroidx/compose/runtime/Composer;
    .param p4, "$changed"    # I

    move/from16 v0, p4

    const-string v1, "C46@2065L1033:MainActivity.kt#to5c3"

    move-object/from16 v2, p3

    invoke-static {v2, v1}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    and-int/lit8 v1, v0, 0x3

    const/4 v3, 0x2

    if-ne v1, v3, :cond_1

    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 46
    :cond_0
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    goto/16 :goto_4

    .line 0
    :cond_1
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 v1, -0x1

    const-string v3, "com.example.MainActivity.onCreate.<anonymous>.<anonymous> (MainActivity.kt:46)"

    const v4, 0x52bc56e3

    invoke-static {v4, v0, v1, v3}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 47
    :cond_2
    sget-object v1, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v1, Landroidx/compose/ui/Modifier;

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-static {v1, v3, v4, v5}, Landroidx/compose/foundation/layout/SizeKt;->fillMaxSize$default(Landroidx/compose/ui/Modifier;FILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    move-result-object v1

    .local v1, "modifier\\1":Landroidx/compose/ui/Modifier;
    const/4 v3, 0x6

    .local v3, "$changed\\1":I
    move-object/from16 v6, p3

    .local v6, "$composer\\1":Landroidx/compose/runtime/Composer;
    const/4 v7, 0x0

    .line 103
    .local v7, "$i$f$Box\\1\\47":I
    const v8, 0x2bb5b5d7

    const-string v9, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"

    invoke-static {v6, v8, v9}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    .line 104
    sget-object v8, Landroidx/compose/ui/Alignment;->Companion:Landroidx/compose/ui/Alignment$Companion;

    invoke-virtual {v8}, Landroidx/compose/ui/Alignment$Companion;->getTopStart()Landroidx/compose/ui/Alignment;

    move-result-object v8

    .line 105
    .local v8, "contentAlignment\\1":Landroidx/compose/ui/Alignment;
    const/4 v9, 0x0

    .line 108
    .local v9, "propagateMinConstraints\\1":Z
    invoke-static {v8, v9}, Landroidx/compose/foundation/layout/BoxKt;->maybeCachedBoxMeasurePolicy(Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;

    move-result-object v10

    .local v10, "measurePolicy\\1":Landroidx/compose/ui/layout/MeasurePolicy;
    shl-int/lit8 v11, v3, 0x3

    and-int/lit8 v11, v11, 0x70

    .line 109
    nop

    .local v11, "$changed\\2":I
    const/4 v12, 0x0

    .line 110
    .local v12, "$i$f$Layout\\2\\109":I
    const v13, -0x4ee9b9da

    const-string v14, "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"

    invoke-static {v6, v13, v14}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    .line 111
    const/4 v13, 0x0

    invoke-static {v6, v13}, Landroidx/compose/runtime/ComposablesKt;->getCurrentCompositeKeyHash(Landroidx/compose/runtime/Composer;I)I

    move-result v14

    .line 112
    .local v14, "compositeKeyHash\\2":I
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->getCurrentCompositionLocalMap()Landroidx/compose/runtime/CompositionLocalMap;

    move-result-object v15

    .line 113
    .local v15, "localMap\\2":Landroidx/compose/runtime/CompositionLocalMap;
    invoke-static {v6, v1}, Landroidx/compose/ui/ComposedModifierKt;->materializeModifier(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;

    move-result-object v4

    .line 115
    .local v4, "materialized\\2":Landroidx/compose/ui/Modifier;
    sget-object v16, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getConstructor()Lkotlin/jvm/functions/Function0;

    move-result-object v16

    shl-int/lit8 v5, v11, 0x6

    and-int/lit16 v5, v5, 0x380

    const/4 v13, 0x6

    or-int/2addr v5, v13

    .line 114
    move-object/from16 v19, v16

    .local v5, "$changed\\3":I
    .local v19, "factory\\3":Lkotlin/jvm/functions/Function0;
    const/16 v16, 0x0

    .line 116
    .local v16, "$i$f$ReusableComposeNode\\3\\114":I
    move/from16 v20, v13

    const v13, -0x2942ffcf

    const-string v0, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"

    invoke-static {v6, v13, v0}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    .line 117
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->getApplier()Landroidx/compose/runtime/Applier;

    move-result-object v0

    instance-of v0, v0, Landroidx/compose/runtime/Applier;

    if-nez v0, :cond_3

    invoke-static {}, Landroidx/compose/runtime/ComposablesKt;->invalidApplier()V

    .line 118
    :cond_3
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->startReusableNode()V

    .line 119
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->getInserting()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 120
    move-object/from16 v0, v19

    .end local v19    # "factory\\3":Lkotlin/jvm/functions/Function0;
    .local v0, "factory\\3":Lkotlin/jvm/functions/Function0;
    invoke-interface {v6, v0}, Landroidx/compose/runtime/Composer;->createNode(Lkotlin/jvm/functions/Function0;)V

    goto :goto_1

    .line 122
    .end local v0    # "factory\\3":Lkotlin/jvm/functions/Function0;
    .restart local v19    # "factory\\3":Lkotlin/jvm/functions/Function0;
    :cond_4
    move-object/from16 v0, v19

    .end local v19    # "factory\\3":Lkotlin/jvm/functions/Function0;
    .restart local v0    # "factory\\3":Lkotlin/jvm/functions/Function0;
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->useNode()V

    .line 124
    :goto_1
    invoke-static {v6}, Landroidx/compose/runtime/Updater;->constructor-impl(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;

    move-result-object v13

    .local v13, "$this$Layout_u24lambda_u240\\4":Landroidx/compose/runtime/Composer;
    const/16 v19, 0x0

    .line 125
    .local v19, "$i$a$-ReusableComposeNode-LayoutKt$Layout$1\\4\\124\\2":I
    sget-object v21, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    move-object/from16 v22, v0

    .end local v0    # "factory\\3":Lkotlin/jvm/functions/Function0;
    .local v22, "factory\\3":Lkotlin/jvm/functions/Function0;
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetMeasurePolicy()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v13, v10, v0}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 126
    sget-object v0, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v0}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetResolvedCompositionLocals()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v13, v15, v0}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 128
    sget-object v0, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v0}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetCompositeKeyHash()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    .local v0, "block\\5":Lkotlin/jvm/functions/Function2;
    const/16 v21, 0x0

    .line 129
    .local v21, "$i$f$set-impl\\5\\128":I
    move-object/from16 v23, v13

    .local v23, "$this$set_impl_u24lambda_u240\\5":Landroidx/compose/runtime/Composer;
    const/16 v24, 0x0

    .line 130
    .local v24, "$i$a$-with-Updater$set$1\\6\\129\\5":I
    invoke-interface/range {v23 .. v23}, Landroidx/compose/runtime/Composer;->getInserting()Z

    move-result v25

    if-nez v25, :cond_6

    move-object/from16 v25, v1

    .end local v1    # "modifier\\1":Landroidx/compose/ui/Modifier;
    .local v25, "modifier\\1":Landroidx/compose/ui/Modifier;
    invoke-interface/range {v23 .. v23}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_2

    :cond_5
    move-object/from16 v2, v23

    goto :goto_3

    .end local v25    # "modifier\\1":Landroidx/compose/ui/Modifier;
    .restart local v1    # "modifier\\1":Landroidx/compose/ui/Modifier;
    :cond_6
    move-object/from16 v25, v1

    .line 131
    .end local v1    # "modifier\\1":Landroidx/compose/ui/Modifier;
    .restart local v25    # "modifier\\1":Landroidx/compose/ui/Modifier;
    :goto_2
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v2, v23

    .end local v23    # "$this$set_impl_u24lambda_u240\\5":Landroidx/compose/runtime/Composer;
    .local v2, "$this$set_impl_u24lambda_u240\\5":Landroidx/compose/runtime/Composer;
    invoke-interface {v2, v1}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 132
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v13, v1, v0}, Landroidx/compose/runtime/Composer;->apply(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 134
    :goto_3
    nop

    .line 129
    .end local v2    # "$this$set_impl_u24lambda_u240\\5":Landroidx/compose/runtime/Composer;
    .end local v24    # "$i$a$-with-Updater$set$1\\6\\129\\5":I
    nop

    .line 134
    nop

    .line 135
    .end local v0    # "block\\5":Lkotlin/jvm/functions/Function2;
    .end local v21    # "$i$f$set-impl\\5\\128":I
    sget-object v0, Landroidx/compose/ui/node/ComposeUiNode;->Companion:Landroidx/compose/ui/node/ComposeUiNode$Companion;

    invoke-virtual {v0}, Landroidx/compose/ui/node/ComposeUiNode$Companion;->getSetModifier()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v13, v4, v0}, Landroidx/compose/runtime/Updater;->set-impl(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 136
    nop

    .line 124
    .end local v13    # "$this$Layout_u24lambda_u240\\4":Landroidx/compose/runtime/Composer;
    .end local v19    # "$i$a$-ReusableComposeNode-LayoutKt$Layout$1\\4\\124\\2":I
    nop

    .line 137
    shr-int/lit8 v0, v5, 0x6

    and-int/lit8 v0, v0, 0xe

    .local v0, "$changed\\7":I
    move-object v1, v6

    .local v1, "$composer\\7":Landroidx/compose/runtime/Composer;
    const/4 v2, 0x0

    .line 138
    .local v2, "$i$a$-Layout-BoxKt$Box$1\\7\\137\\1":I
    const v13, -0x7ff519f7    # -1.000876E-39f

    move/from16 v19, v0

    .end local v0    # "$changed\\7":I
    .local v19, "$changed\\7":I
    const-string v0, "C73@3429L9:Box.kt#2w3rfo"

    invoke-static {v1, v13, v0}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    sget-object v0, Landroidx/compose/foundation/layout/BoxScopeInstance;->INSTANCE:Landroidx/compose/foundation/layout/BoxScopeInstance;

    shr-int/lit8 v13, v3, 0x6

    and-int/lit8 v13, v13, 0x70

    or-int/lit8 v13, v13, 0x6

    .local v13, "$changed\\8":I
    check-cast v0, Landroidx/compose/foundation/layout/BoxScope;

    .local v0, "$this$onCreate_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411\\8":Landroidx/compose/foundation/layout/BoxScope;
    move-object/from16 v31, v1

    .local v31, "$composer\\8":Landroidx/compose/runtime/Composer;
    const/16 v21, 0x0

    .line 48
    .local v21, "$i$a$-Box-MainActivity$onCreate$1$1$1\\8\\138\\0":I
    move-object/from16 v23, v0

    .end local v0    # "$this$onCreate_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411\\8":Landroidx/compose/foundation/layout/BoxScope;
    .local v23, "$this$onCreate_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411\\8":Landroidx/compose/foundation/layout/BoxScope;
    const v0, 0x3427218c

    move-object/from16 v24, v1

    .end local v1    # "$composer\\7":Landroidx/compose/runtime/Composer;
    .local v24, "$composer\\7":Landroidx/compose/runtime/Composer;
    const-string v1, "C51@2325L755,47@2126L954:MainActivity.kt#to5c3"

    move/from16 v34, v2

    move-object/from16 v2, v31

    .end local v31    # "$composer\\8":Landroidx/compose/runtime/Composer;
    .local v2, "$composer\\8":Landroidx/compose/runtime/Composer;
    .local v34, "$i$a$-Layout-BoxKt$Box$1\\7\\137\\1":I
    invoke-static {v2, v0, v1}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    .line 49
    invoke-static/range {p0 .. p0}, Lcom/example/MainActivity;->onCreate$lambda$13$lambda$2(Landroidx/compose/runtime/MutableState;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v26

    .line 50
    const/16 v0, 0xdc

    move/from16 v17, v3

    move-object/from16 v18, v4

    move/from16 v4, v20

    const/4 v1, 0x0

    const/4 v3, 0x0

    .end local v3    # "$changed\\1":I
    .end local v4    # "materialized\\2":Landroidx/compose/ui/Modifier;
    .local v17, "$changed\\1":I
    .local v18, "materialized\\2":Landroidx/compose/ui/Modifier;
    invoke-static {}, Lcom/example/ui/motion/MotionKt;->base()Landroidx/compose/animation/core/TweenSpec;

    move-result-object v0

    move-object/from16 v28, v0

    check-cast v28, Landroidx/compose/animation/core/FiniteAnimationSpec;

    .line 51
    nop

    .line 52
    new-instance v0, Lcom/example/MainActivity$$ExternalSyntheticLambda3;

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    invoke-direct {v0, v3, v4, v1}, Lcom/example/MainActivity$$ExternalSyntheticLambda3;-><init>(Lcom/example/MainActivity;Landroidx/activity/compose/ManagedActivityResultLauncher;Landroidx/compose/runtime/MutableState;)V

    const/16 v1, 0x36

    const v3, -0x4f0e7842

    const/4 v4, 0x1

    invoke-static {v3, v4, v0, v2, v1}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v0

    move-object/from16 v30, v0

    check-cast v30, Lkotlin/jvm/functions/Function3;

    .line 48
    const/16 v27, 0x0

    const-string v29, "get_started_to_main_crossfade"

    const/16 v32, 0x6d80

    const/16 v33, 0x2

    .end local v2    # "$composer\\8":Landroidx/compose/runtime/Composer;
    .restart local v31    # "$composer\\8":Landroidx/compose/runtime/Composer;
    invoke-static/range {v26 .. v33}, Landroidx/compose/animation/CrossfadeKt;->Crossfade(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V

    invoke-static/range {v31 .. v31}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 68
    nop

    .line 138
    .end local v13    # "$changed\\8":I
    .end local v21    # "$i$a$-Box-MainActivity$onCreate$1$1$1\\8\\138\\0":I
    .end local v23    # "$this$onCreate_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411\\8":Landroidx/compose/foundation/layout/BoxScope;
    .end local v31    # "$composer\\8":Landroidx/compose/runtime/Composer;
    invoke-static/range {v24 .. v24}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 137
    .end local v19    # "$changed\\7":I
    .end local v24    # "$composer\\7":Landroidx/compose/runtime/Composer;
    .end local v34    # "$i$a$-Layout-BoxKt$Box$1\\7\\137\\1":I
    nop

    .line 139
    invoke-interface {v6}, Landroidx/compose/runtime/Composer;->endNode()V

    .line 116
    invoke-static {v6}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 140
    nop

    .line 110
    .end local v5    # "$changed\\3":I
    .end local v16    # "$i$f$ReusableComposeNode\\3\\114":I
    .end local v22    # "factory\\3":Lkotlin/jvm/functions/Function0;
    invoke-static {v6}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 141
    nop

    .line 103
    .end local v11    # "$changed\\2":I
    .end local v12    # "$i$f$Layout\\2\\109":I
    .end local v14    # "compositeKeyHash\\2":I
    .end local v15    # "localMap\\2":Landroidx/compose/runtime/CompositionLocalMap;
    .end local v18    # "materialized\\2":Landroidx/compose/ui/Modifier;
    invoke-static {v6}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 142
    nop

    .end local v6    # "$composer\\1":Landroidx/compose/runtime/Composer;
    .end local v7    # "$i$f$Box\\1\\47":I
    .end local v8    # "contentAlignment\\1":Landroidx/compose/ui/Alignment;
    .end local v9    # "propagateMinConstraints\\1":Z
    .end local v10    # "measurePolicy\\1":Landroidx/compose/ui/layout/MeasurePolicy;
    .end local v17    # "$changed\\1":I
    .end local v25    # "modifier\\1":Landroidx/compose/ui/Modifier;
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 69
    :cond_7
    :goto_4
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method static final onCreate$lambda$13$lambda$12$lambda$11$lambda$10(Lcom/example/MainActivity;Landroidx/activity/compose/ManagedActivityResultLauncher;Landroidx/compose/runtime/MutableState;ZLandroidx/compose/runtime/Composer;I)Lkotlin/Unit;
    .locals 16
    .param p0, "this$0"    # Lcom/example/MainActivity;
    .param p1, "$locationPermissionLauncher"    # Landroidx/activity/compose/ManagedActivityResultLauncher;
    .param p2, "$hasStarted$delegate"    # Landroidx/compose/runtime/MutableState;
    .param p3, "started"    # Z
    .param p4, "$composer"    # Landroidx/compose/runtime/Composer;
    .param p5, "$changed"    # I

    move-object/from16 v0, p1

    move/from16 v1, p3

    move-object/from16 v5, p4

    const-string v2, "C:MainActivity.kt#to5c3"

    invoke-static {v5, v2}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    move/from16 v2, p5

    .local v2, "$dirty":I
    and-int/lit8 v3, p5, 0x6

    if-nez v3, :cond_1

    invoke-interface {v5, v1}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v2, v3

    :cond_1
    move v8, v2

    .end local v2    # "$dirty":I
    .local v8, "$dirty":I
    and-int/lit8 v2, v8, 0x13

    const/16 v3, 0x12

    if-ne v2, v3, :cond_3

    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_1

    .line 52
    :cond_2
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    move-object/from16 v14, p2

    goto/16 :goto_6

    .line 0
    :cond_3
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v2

    if-eqz v2, :cond_4

    const/4 v2, -0x1

    const-string v3, "com.example.MainActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:52)"

    const v4, -0x4f0e7842

    invoke-static {v4, v8, v2, v3}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 53
    :cond_4
    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    const-string v6, "CC(remember):MainActivity.kt#9igjgp"

    if-nez v1, :cond_6

    const v7, 0x1b245aee

    invoke-interface {v5, v7}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const-string v7, "54@2478L21,53@2406L190"

    invoke-static {v5, v7}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    .line 55
    const v7, 0x3aaea373

    invoke-static {v5, v7, v6}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    const/4 v6, 0x0

    .local v6, "invalid\\1":Z
    move-object/from16 v7, p4

    .local v7, "$this$cache\\1":Landroidx/compose/runtime/Composer;
    const/4 v9, 0x0

    .line 91
    .local v9, "$i$f$cache\\1\\55":I
    invoke-interface {v7}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v10

    .local v10, "it\\1":Ljava/lang/Object;
    const/4 v11, 0x0

    .line 92
    .local v11, "$i$a$-let-ComposerKt$cache$1\\2\\91\\1":I
    sget-object v12, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v12}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v12

    if-ne v10, v12, :cond_5

    .line 93
    const/4 v12, 0x0

    .line 55
    .local v12, "$i$a$-cache-MainActivity$onCreate$1$1$1$1$1\\3\\93\\0":I
    new-instance v13, Lcom/example/MainActivity$$ExternalSyntheticLambda4;

    move-object/from16 v14, p2

    invoke-direct {v13, v14}, Lcom/example/MainActivity$$ExternalSyntheticLambda4;-><init>(Landroidx/compose/runtime/MutableState;)V

    .line 93
    .end local v12    # "$i$a$-cache-MainActivity$onCreate$1$1$1$1$1\\3\\93\\0":I
    nop

    .line 94
    .local v13, "value\\2":Ljava/lang/Object;
    invoke-interface {v7, v13}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 95
    nop

    .end local v13    # "value\\2":Ljava/lang/Object;
    goto :goto_2

    .line 96
    :cond_5
    move-object/from16 v14, p2

    move-object v13, v10

    .line 92
    :goto_2
    nop

    .line 91
    .end local v10    # "it\\1":Ljava/lang/Object;
    .end local v11    # "$i$a$-let-ComposerKt$cache$1\\2\\91\\1":I
    nop

    .line 55
    .end local v6    # "invalid\\1":Z
    .end local v7    # "$this$cache\\1":Landroidx/compose/runtime/Composer;
    .end local v9    # "$i$f$cache\\1\\55":I
    check-cast v13, Lkotlin/jvm/functions/Function0;

    invoke-static {v5}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 56
    sget-object v6, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v6, Landroidx/compose/ui/Modifier;

    invoke-static {v6, v4, v3, v2}, Landroidx/compose/foundation/layout/SizeKt;->fillMaxSize$default(Landroidx/compose/ui/Modifier;FILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    move-result-object v2

    .line 54
    const/16 v3, 0x36

    const/4 v4, 0x0

    invoke-static {v13, v2, v5, v3, v4}, Lcom/example/ui/screens/GetStartedScreenKt;->GetStartedScreen(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    .line 53
    invoke-interface {v5}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    goto :goto_5

    .line 58
    :cond_6
    move-object/from16 v14, p2

    const v7, 0x1b2841b6

    invoke-interface {v5, v7}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    const-string v7, "60@2793L142,58@2658L374"

    invoke-static {v5, v7}, Landroidx/compose/runtime/ComposerKt;->sourceInformation(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V

    .line 60
    invoke-direct/range {p0 .. p0}, Lcom/example/MainActivity;->getViewModel()Lcom/example/ui/PandalViewModel;

    move-result-object v7

    .line 61
    const v9, 0x3aaecb4c

    invoke-static {v5, v9, v6}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerStart(Landroidx/compose/runtime/Composer;ILjava/lang/String;)V

    invoke-interface {v5, v0}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    move-result v6

    .local v6, "invalid\\4":Z
    move-object/from16 v9, p4

    .local v9, "$this$cache\\4":Landroidx/compose/runtime/Composer;
    const/4 v10, 0x0

    .line 97
    .local v10, "$i$f$cache\\4\\61":I
    invoke-interface {v9}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    move-result-object v11

    .local v11, "it\\4":Ljava/lang/Object;
    const/4 v12, 0x0

    .line 98
    .local v12, "$i$a$-let-ComposerKt$cache$1\\5\\97\\4":I
    if-nez v6, :cond_8

    sget-object v13, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    invoke-virtual {v13}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    move-result-object v13

    if-ne v11, v13, :cond_7

    goto :goto_3

    .line 102
    :cond_7
    move-object v15, v11

    goto :goto_4

    .line 99
    :cond_8
    :goto_3
    const/4 v13, 0x0

    .line 61
    .local v13, "$i$a$-cache-MainActivity$onCreate$1$1$1$1$2\\6\\99\\0":I
    new-instance v15, Lcom/example/MainActivity$$ExternalSyntheticLambda5;

    invoke-direct {v15, v0}, Lcom/example/MainActivity$$ExternalSyntheticLambda5;-><init>(Landroidx/activity/compose/ManagedActivityResultLauncher;)V

    .line 99
    .end local v13    # "$i$a$-cache-MainActivity$onCreate$1$1$1$1$2\\6\\99\\0":I
    nop

    .line 100
    .local v15, "value\\5":Ljava/lang/Object;
    invoke-interface {v9, v15}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 101
    nop

    .line 98
    .end local v15    # "value\\5":Ljava/lang/Object;
    :goto_4
    nop

    .line 97
    .end local v11    # "it\\4":Ljava/lang/Object;
    .end local v12    # "$i$a$-let-ComposerKt$cache$1\\5\\97\\4":I
    nop

    .line 61
    .end local v6    # "invalid\\4":Z
    .end local v9    # "$this$cache\\4":Landroidx/compose/runtime/Composer;
    .end local v10    # "$i$f$cache\\4\\61":I
    check-cast v15, Lkotlin/jvm/functions/Function0;

    invoke-static {v5}, Landroidx/compose/runtime/ComposerKt;->sourceInformationMarkerEnd(Landroidx/compose/runtime/Composer;)V

    .line 64
    sget-object v6, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    check-cast v6, Landroidx/compose/ui/Modifier;

    invoke-static {v6, v4, v3, v2}, Landroidx/compose/foundation/layout/SizeKt;->fillMaxSize$default(Landroidx/compose/ui/Modifier;FILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    move-result-object v4

    .line 59
    const/16 v6, 0x180

    move-object v2, v7

    const/4 v7, 0x0

    move-object v3, v15

    invoke-static/range {v2 .. v7}, Lcom/example/ui/screens/MainPandalScreenKt;->MainPandalScreen(Lcom/example/ui/PandalViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V

    .line 58
    invoke-interface/range {p4 .. p4}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    :goto_5
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 67
    :cond_9
    :goto_6
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v2
.end method

.method static final onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(Landroidx/compose/runtime/MutableState;)Lkotlin/Unit;
    .locals 1
    .param p0, "$hasStarted$delegate"    # Landroidx/compose/runtime/MutableState;

    .line 55
    const/4 v0, 0x1

    invoke-static {p0, v0}, Lcom/example/MainActivity;->onCreate$lambda$13$lambda$3(Landroidx/compose/runtime/MutableState;Z)V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method static final onCreate$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(Landroidx/activity/compose/ManagedActivityResultLauncher;)Lkotlin/Unit;
    .locals 1
    .param p0, "$locationPermissionLauncher"    # Landroidx/activity/compose/ManagedActivityResultLauncher;

    .line 62
    sget-object v0, Lcom/example/location/LocationHelper;->INSTANCE:Lcom/example/location/LocationHelper;

    invoke-virtual {v0}, Lcom/example/location/LocationHelper;->getREQUIRED_PERMISSIONS()[Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/activity/compose/ManagedActivityResultLauncher;->launch(Ljava/lang/Object;)V

    .line 63
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method private static final onCreate$lambda$13$lambda$2(Landroidx/compose/runtime/MutableState;)Z
    .locals 4
    .param p0, "$hasStarted$delegate"    # Landroidx/compose/runtime/MutableState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 35
    move-object v0, p0

    check-cast v0, Landroidx/compose/runtime/State;

    .local v0, "$this$getValue\\1":Landroidx/compose/runtime/State;
    const/4 v1, 0x0

    .local v1, "this_\\1":Ljava/lang/Object;
    const/4 v2, 0x0

    .local v2, "property\\1":Lkotlin/reflect/KProperty;
    const/4 v3, 0x0

    .line 88
    .local v3, "$i$f$getValue\\1\\35":I
    invoke-interface {v0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    move-result-object v0

    .end local v0    # "$this$getValue\\1":Landroidx/compose/runtime/State;
    .end local v1    # "this_\\1":Ljava/lang/Object;
    .end local v2    # "property\\1":Lkotlin/reflect/KProperty;
    .end local v3    # "$i$f$getValue\\1\\35":I
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 35
    return v0
.end method

.method private static final onCreate$lambda$13$lambda$3(Landroidx/compose/runtime/MutableState;Z)V
    .locals 5
    .param p0, "$hasStarted$delegate"    # Landroidx/compose/runtime/MutableState;
    .param p1, "<set-?>"    # Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Ljava/lang/Boolean;",
            ">;Z)V"
        }
    .end annotation

    .line 35
    const/4 v0, 0x0

    .local v0, "this_\\1":Ljava/lang/Object;
    const/4 v1, 0x0

    .local v1, "property\\1":Lkotlin/reflect/KProperty;
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    .local v2, "value\\1":Ljava/lang/Object;
    move-object v3, p0

    .local v3, "$this$setValue\\1":Landroidx/compose/runtime/MutableState;
    const/4 v4, 0x0

    .line 89
    .local v4, "$i$f$setValue\\1\\35":I
    invoke-interface {v3, v2}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 90
    nop

    .line 35
    .end local v0    # "this_\\1":Ljava/lang/Object;
    .end local v1    # "property\\1":Lkotlin/reflect/KProperty;
    .end local v2    # "value\\1":Ljava/lang/Object;
    .end local v3    # "$this$setValue\\1":Landroidx/compose/runtime/MutableState;
    .end local v4    # "$i$f$setValue\\1\\35":I
    return-void
.end method

.method static final onCreate$lambda$13$lambda$5$lambda$4(Ljava/util/Map;)Lkotlin/Unit;
    .locals 3
    .param p0, "permissionsMap"    # Ljava/util/Map;

    const-string v0, "permissionsMap"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    const-string v0, "android.permission.ACCESS_FINE_LOCATION"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    .line 42
    .local v0, "fineGranted":Z
    :goto_0
    const-string v2, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    .line 44
    .local v1, "coarseGranted":Z
    :cond_1
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v2
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 5
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 30
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 31
    move-object v0, p0

    check-cast v0, Landroidx/activity/ComponentActivity;

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-static {v0, v2, v2, v1, v2}, Landroidx/activity/EdgeToEdge;->enable$default(Landroidx/activity/ComponentActivity;Landroidx/activity/SystemBarStyle;Landroidx/activity/SystemBarStyle;ILjava/lang/Object;)V

    .line 33
    move-object v0, p0

    check-cast v0, Landroidx/activity/ComponentActivity;

    new-instance v1, Lcom/example/MainActivity$$ExternalSyntheticLambda0;

    invoke-direct {v1, p0}, Lcom/example/MainActivity$$ExternalSyntheticLambda0;-><init>(Lcom/example/MainActivity;)V

    const v3, -0x23d4bb05

    const/4 v4, 0x1

    invoke-static {v3, v4, v1}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->composableLambdaInstance(IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function2;

    invoke-static {v0, v2, v1, v4, v2}, Landroidx/activity/compose/ComponentActivityKt;->setContent$default(Landroidx/activity/ComponentActivity;Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 71
    return-void
.end method

.method protected onResume()V
    .locals 1

    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onResume()V

    # Launch-time update gate: checks the latest GitHub release and, when a
    # newer build with a direct APK asset exists, blocks the app with a
    # non-cancellable in-app download and install flow.
    :try_start_gate
    invoke-static {p0}, Lcom/example/update/UpdateGate;->check(Landroid/app/Activity;)V
    :try_end_gate
    .catch Ljava/lang/Throwable; {:try_start_gate .. :try_end_gate} :catch_gate

    return-void

    :catch_gate
    move-exception v0

    return-void
.end method
