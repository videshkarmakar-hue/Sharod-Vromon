.class public final Lcom/example/ui/PandalViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "PandalViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPandalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PandalViewModel.kt\ncom/example/ui/PandalViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,271:1\n230#2,5:272\n230#2,5:277\n230#2,5:282\n230#2,5:287\n230#2,5:292\n230#2,5:297\n230#2,5:302\n230#2,5:307\n230#2,5:312\n230#2,3:317\n233#2,2:324\n230#2,5:326\n230#2,5:334\n230#2,5:339\n230#2,5:344\n230#2,3:349\n233#2,2:364\n230#2,5:366\n230#2,5:371\n230#2,5:376\n230#2,5:381\n230#2,5:386\n230#2,5:391\n230#2,5:396\n230#2,5:401\n230#2,5:406\n230#2,5:411\n1#3:320\n1761#4,3:321\n1761#4,3:331\n1563#4:352\n1634#4,3:353\n1563#4:356\n1634#4,3:357\n1563#4:360\n1634#4,3:361\n*S KotlinDebug\n*F\n+ 1 PandalViewModel.kt\ncom/example/ui/PandalViewModel\n*L\n70#1:272,5\n80#1:277,5\n84#1:282,5\n88#1:287,5\n94#1:292,5\n106#1:297,5\n118#1:302,5\n122#1:307,5\n126#1:312,5\n130#1:317,3\n130#1:324,2\n156#1:326,5\n168#1:334,5\n183#1:339,5\n195#1:344,5\n208#1:349,3\n208#1:364,2\n224#1:366,5\n228#1:371,5\n232#1:376,5\n236#1:381,5\n241#1:386,5\n246#1:391,5\n255#1:396,5\n260#1:401,5\n264#1:406,5\n268#1:411,5\n137#1:321,3\n166#1:331,3\n210#1:352\n210#1:353,3\n211#1:356\n211#1:357,3\n212#1:360\n212#1:361,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020\u001dJ\u000e\u0010\'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\"J\u000e\u0010)\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\"J\u000e\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u001dJ\u001a\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\"2\n\u0008\u0002\u00100\u001a\u0004\u0018\u00010\"J\u001a\u00101\u001a\u00020\u001d2\u0008\u0010(\u001a\u0004\u0018\u00010\"2\u0008\u0008\u0002\u00102\u001a\u00020\u0016J\u000e\u00103\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\"J\u000e\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u0018J\u000e\u00106\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\u0018J\u0006\u00108\u001a\u00020\u001dJ\u000e\u00109\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\u0016J\u0012\u0010;\u001a\u00020\u001d2\n\u0008\u0002\u0010+\u001a\u0004\u0018\u00010,J\u0006\u0010<\u001a\u00020\u001dJ\u000e\u0010=\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\u0016J\u0006\u0010>\u001a\u00020\u001dJ\u0006\u0010?\u001a\u00020\u001dJ\u0006\u0010@\u001a\u00020\u0016J\u0006\u0010A\u001a\u00020\u001dJ\u0006\u0010B\u001a\u00020\u001dJ\u0010\u0010C\u001a\u00020\u001d2\u0008\u0008\u0002\u0010D\u001a\u00020EJ\u0006\u0010F\u001a\u00020\u001dR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0008\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\n\u0010\u000bR\u0014\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u0012\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00188FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\r\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006G"
    }
    d2 = {
        "Lcom/example/ui/PandalViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "application",
        "Landroid/app/Application;",
        "<init>",
        "(Landroid/app/Application;)V",
        "prefs",
        "Lcom/example/data/PandalPreferences;",
        "updateManager",
        "Lcom/example/data/update/UpdateManager;",
        "getUpdateManager",
        "()Lcom/example/data/update/UpdateManager;",
        "updateManager$delegate",
        "Lkotlin/Lazy;",
        "_uiState",
        "Lkotlinx/coroutines/flow/MutableStateFlow;",
        "Lcom/example/ui/PandalUiState;",
        "uiState",
        "Lkotlinx/coroutines/flow/StateFlow;",
        "getUiState",
        "()Lkotlinx/coroutines/flow/StateFlow;",
        "unlockTheme2026QuickSlot",
        "",
        "totalPandalsCount",
        "",
        "getTotalPandalsCount",
        "()I",
        "totalPandalsCount$delegate",
        "selectTrail",
        "",
        "trail",
        "Lcom/example/data/TrailType;",
        "updateSearchQuery",
        "query",
        "",
        "updateFilterStatus",
        "status",
        "Lcom/example/ui/FilterStatus;",
        "toggleDarkTheme",
        "toggleVisited",
        "pandalId",
        "toggleItinerary",
        "openPandalDetail",
        "pandal",
        "Lcom/example/data/PandalItem;",
        "closePandalDetail",
        "toggleZoneExpansion",
        "zoneId",
        "preferredPandalId",
        "selectPandal",
        "autoScroll",
        "selectAndFocusPandal",
        "toggleMetroPartExpansion",
        "partNumber",
        "toggleTrainRouteExpansion",
        "routeNumber",
        "toggleExpandAllZones",
        "setShowAboutDialog",
        "show",
        "openGoogleMap",
        "closeGoogleMap",
        "setShowLocationRationale",
        "onLocationRationaleProceeded",
        "onLocationRationaleDismissed",
        "hasPromptedLocationPermission",
        "clearVisited",
        "clearItinerary",
        "openSettings",
        "initialPage",
        "Lcom/example/ui/components/SettingsSubPage;",
        "closeSettings",
        "app"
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
.field private final _uiState:Lkotlinx/coroutines/flow/MutableStateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/MutableStateFlow<",
            "Lcom/example/ui/PandalUiState;",
            ">;"
        }
    .end annotation
.end field

.field private final prefs:Lcom/example/data/PandalPreferences;

.field private final totalPandalsCount$delegate:Lkotlin/Lazy;

.field private final uiState:Lkotlinx/coroutines/flow/StateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/example/ui/PandalUiState;",
            ">;"
        }
    .end annotation
.end field

.field private final updateManager$delegate:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x8

    sput v0, Lcom/example/ui/PandalViewModel;->$stable:I

    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 28
    .param p1, "application"    # Landroid/app/Application;

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "application"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    invoke-direct/range {p0 .. p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 50
    new-instance v2, Lcom/example/data/PandalPreferences;

    move-object v3, v1

    check-cast v3, Landroid/content/Context;

    invoke-direct {v2, v3}, Lcom/example/data/PandalPreferences;-><init>(Landroid/content/Context;)V

    iput-object v2, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    .line 52
    new-instance v2, Lcom/example/ui/PandalViewModel$$ExternalSyntheticLambda0;

    invoke-direct {v2, v1}, Lcom/example/ui/PandalViewModel$$ExternalSyntheticLambda0;-><init>(Landroid/app/Application;)V

    invoke-static {v2}, Lkotlin/LazyKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v2

    iput-object v2, v0, Lcom/example/ui/PandalViewModel;->updateManager$delegate:Lkotlin/Lazy;

    .line 56
    nop

    .line 57
    new-instance v3, Lcom/example/ui/PandalUiState;

    .line 58
    iget-object v2, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    invoke-virtual {v2}, Lcom/example/data/PandalPreferences;->isDarkTheme()Z

    move-result v7

    .line 59
    iget-object v2, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    invoke-virtual {v2}, Lcom/example/data/PandalPreferences;->getAllVisited()Ljava/util/Set;

    move-result-object v8

    .line 60
    iget-object v2, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    invoke-virtual {v2}, Lcom/example/data/PandalPreferences;->getAllItinerary()Ljava/util/Set;

    move-result-object v9

    .line 57
    nop

    .line 61
    iget-object v2, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    invoke-virtual {v2}, Lcom/example/data/PandalPreferences;->isTheme2026QuickSlotUnlocked()Z

    move-result v25

    .line 57
    const v26, 0xfffc7

    const/16 v27, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-direct/range {v3 .. v27}, Lcom/example/ui/PandalUiState;-><init>(Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 56
    invoke-static {v3}, Lkotlinx/coroutines/flow/StateFlowKt;->MutableStateFlow(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v2

    iput-object v2, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .line 64
    iget-object v2, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-static {v2}, Lkotlinx/coroutines/flow/FlowKt;->asStateFlow(Lkotlinx/coroutines/flow/MutableStateFlow;)Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v2

    iput-object v2, v0, Lcom/example/ui/PandalViewModel;->uiState:Lkotlinx/coroutines/flow/StateFlow;

    .line 75
    new-instance v2, Lcom/example/ui/PandalViewModel$$ExternalSyntheticLambda1;

    invoke-direct {v2}, Lcom/example/ui/PandalViewModel$$ExternalSyntheticLambda1;-><init>()V

    invoke-static {v2}, Lkotlin/LazyKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v2

    iput-object v2, v0, Lcom/example/ui/PandalViewModel;->totalPandalsCount$delegate:Lkotlin/Lazy;

    .line 49
    return-void
.end method

.method public static synthetic openGoogleMap$default(Lcom/example/ui/PandalViewModel;Lcom/example/data/PandalItem;ILjava/lang/Object;)V
    .locals 0

    .line 227
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    :cond_0
    invoke-virtual {p0, p1}, Lcom/example/ui/PandalViewModel;->openGoogleMap(Lcom/example/data/PandalItem;)V

    return-void
.end method

.method public static synthetic openSettings$default(Lcom/example/ui/PandalViewModel;Lcom/example/ui/components/SettingsSubPage;ILjava/lang/Object;)V
    .locals 0

    .line 263
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    sget-object p1, Lcom/example/ui/components/SettingsSubPage;->MAIN:Lcom/example/ui/components/SettingsSubPage;

    :cond_0
    invoke-virtual {p0, p1}, Lcom/example/ui/PandalViewModel;->openSettings(Lcom/example/ui/components/SettingsSubPage;)V

    return-void
.end method

.method public static synthetic selectPandal$default(Lcom/example/ui/PandalViewModel;Ljava/lang/String;ZILjava/lang/Object;)V
    .locals 0

    .line 155
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x1

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/example/ui/PandalViewModel;->selectPandal(Ljava/lang/String;Z)V

    return-void
.end method

.method public static synthetic toggleZoneExpansion$default(Lcom/example/ui/PandalViewModel;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 129
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/example/ui/PandalViewModel;->toggleZoneExpansion(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method static final totalPandalsCount_delegate$lambda$2()I
    .locals 1

    .line 76
    sget-object v0, Lcom/example/data/PandalRepository;->INSTANCE:Lcom/example/data/PandalRepository;

    invoke-virtual {v0}, Lcom/example/data/PandalRepository;->getAllPandals()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method static final updateManager_delegate$lambda$0(Landroid/app/Application;)Lcom/example/data/update/UpdateManager;
    .locals 6
    .param p0, "$application"    # Landroid/app/Application;

    .line 53
    new-instance v0, Lcom/example/data/update/UpdateManager;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/example/data/update/UpdateManager;-><init>(Landroid/content/Context;Lcom/example/data/update/UpdateRepository;Lokhttp3/OkHttpClient;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method


# virtual methods
.method public final clearItinerary()V
    .locals 30

    .line 259
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    invoke-virtual {v1}, Lcom/example/data/PandalPreferences;->clearItinerary()V

    .line 260
    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 401
    .local v2, "$i$f$update\\1\\260":I
    :cond_0
    nop

    .line 402
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 403
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 260
    .local v29, "$i$a$-update-PandalViewModel$clearItinerary$1\\2\\403\\0":I
    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v10

    const v27, 0x1fffdf

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 403
    .end local v4    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$clearItinerary$1\\2\\403\\0":I
    nop

    .line 404
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 405
    nop

    .line 261
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\260":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final clearVisited()V
    .locals 30

    .line 254
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    invoke-virtual {v1}, Lcom/example/data/PandalPreferences;->clearAllChecklist()V

    .line 255
    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 396
    .local v2, "$i$f$update\\1\\255":I
    :cond_0
    nop

    .line 397
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 398
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 255
    .local v29, "$i$a$-update-PandalViewModel$clearVisited$1\\2\\398\\0":I
    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v9

    const v27, 0x1fffef

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 398
    .end local v4    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$clearVisited$1\\2\\398\\0":I
    nop

    .line 399
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 400
    nop

    .line 256
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\255":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final closeGoogleMap()V
    .locals 30

    .line 232
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 376
    .local v2, "$i$f$update\\1\\232":I
    :cond_0
    nop

    .line 377
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 378
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 232
    .local v29, "$i$a$-update-PandalViewModel$closeGoogleMap$1\\2\\378\\0":I
    const v27, 0x1e7fff

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 378
    .end local v4    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$closeGoogleMap$1\\2\\378\\0":I
    nop

    .line 379
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 380
    nop

    .line 233
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\232":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final closePandalDetail()V
    .locals 30

    .line 126
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 312
    .local v2, "$i$f$update\\1\\126":I
    :cond_0
    nop

    .line 313
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 314
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 126
    .local v29, "$i$a$-update-PandalViewModel$closePandalDetail$1\\2\\314\\0":I
    const v27, 0x1fffbf

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 314
    .end local v4    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$closePandalDetail$1\\2\\314\\0":I
    nop

    .line 315
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 316
    nop

    .line 127
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\126":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final closeSettings()V
    .locals 30

    .line 268
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 411
    .local v2, "$i$f$update\\1\\268":I
    :cond_0
    nop

    .line 412
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 413
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 268
    .local v29, "$i$a$-update-PandalViewModel$closeSettings$1\\2\\413\\0":I
    const v27, 0x1bffff

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 413
    .end local v4    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$closeSettings$1\\2\\413\\0":I
    nop

    .line 414
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 415
    nop

    .line 269
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\268":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final getTotalPandalsCount()I
    .locals 1

    .line 75
    iget-object v0, p0, Lcom/example/ui/PandalViewModel;->totalPandalsCount$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    return v0
.end method

.method public final getUiState()Lkotlinx/coroutines/flow/StateFlow;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/example/ui/PandalUiState;",
            ">;"
        }
    .end annotation

    .line 64
    iget-object v0, p0, Lcom/example/ui/PandalViewModel;->uiState:Lkotlinx/coroutines/flow/StateFlow;

    return-object v0
.end method

.method public final getUpdateManager()Lcom/example/data/update/UpdateManager;
    .locals 1

    .line 52
    iget-object v0, p0, Lcom/example/ui/PandalViewModel;->updateManager$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/example/data/update/UpdateManager;

    return-object v0
.end method

.method public final hasPromptedLocationPermission()Z
    .locals 1

    .line 250
    iget-object v0, p0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    invoke-virtual {v0}, Lcom/example/data/PandalPreferences;->hasPromptedLocationPermission()Z

    move-result v0

    return v0
.end method

.method public final onLocationRationaleDismissed()V
    .locals 30

    .line 245
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lcom/example/data/PandalPreferences;->setPromptedLocationPermission(Z)V

    .line 246
    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 391
    .local v2, "$i$f$update\\1\\246":I
    :cond_0
    nop

    .line 392
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 393
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 246
    .local v29, "$i$a$-update-PandalViewModel$onLocationRationaleDismissed$1\\2\\393\\0":I
    const v27, 0x1dffff

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 393
    .end local v4    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$onLocationRationaleDismissed$1\\2\\393\\0":I
    nop

    .line 394
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 395
    nop

    .line 247
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\246":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final onLocationRationaleProceeded()V
    .locals 30

    .line 240
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lcom/example/data/PandalPreferences;->setPromptedLocationPermission(Z)V

    .line 241
    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 386
    .local v2, "$i$f$update\\1\\241":I
    :cond_0
    nop

    .line 387
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 388
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 241
    .local v29, "$i$a$-update-PandalViewModel$onLocationRationaleProceeded$1\\2\\388\\0":I
    const v27, 0x1dffff

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 388
    .end local v4    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$onLocationRationaleProceeded$1\\2\\388\\0":I
    nop

    .line 389
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 390
    nop

    .line 242
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\241":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final openGoogleMap(Lcom/example/data/PandalItem;)V
    .locals 30
    .param p1, "pandal"    # Lcom/example/data/PandalItem;

    .line 228
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 371
    .local v2, "$i$f$update\\1\\228":I
    :cond_0
    nop

    .line 372
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 373
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 228
    .local v29, "$i$a$-update-PandalViewModel$openGoogleMap$1\\2\\373\\0":I
    const v27, 0x1e7fff

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    move-object/from16 v22, p1

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 373
    .end local v4    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$openGoogleMap$1\\2\\373\\0":I
    nop

    .line 374
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 375
    nop

    .line 229
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\228":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final openPandalDetail(Lcom/example/data/PandalItem;)V
    .locals 31
    .param p1, "pandal"    # Lcom/example/data/PandalItem;

    const-string v0, "pandal"

    move-object/from16 v8, p1

    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v26, 0x0

    .line 307
    .local v26, "$i$f$update\\1\\122":I
    :goto_0
    nop

    .line 308
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v2

    .line 309
    .local v2, "prevValue\\1":Ljava/lang/Object;
    move-object v3, v1

    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v3, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    move-object v1, v2

    check-cast v1, Lcom/example/ui/PandalUiState;

    .local v1, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v27, 0x0

    .line 122
    .local v27, "$i$a$-update-PandalViewModel$openPandalDetail$1\\2\\309\\0":I
    const v24, 0x1fffbf

    const/16 v25, 0x0

    move-object v4, v2

    .end local v2    # "prevValue\\1":Ljava/lang/Object;
    .local v4, "prevValue\\1":Ljava/lang/Object;
    const/4 v2, 0x0

    move-object v5, v3

    .end local v3    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v5, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v3, 0x0

    move-object v6, v4

    .end local v4    # "prevValue\\1":Ljava/lang/Object;
    .local v6, "prevValue\\1":Ljava/lang/Object;
    const/4 v4, 0x0

    move-object v7, v5

    .end local v5    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v7, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v5, 0x0

    move-object v9, v6

    .end local v6    # "prevValue\\1":Ljava/lang/Object;
    .local v9, "prevValue\\1":Ljava/lang/Object;
    const/4 v6, 0x0

    move-object v10, v7

    .end local v7    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v10, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v7, 0x0

    move-object v11, v9

    .end local v9    # "prevValue\\1":Ljava/lang/Object;
    .local v11, "prevValue\\1":Ljava/lang/Object;
    const/4 v9, 0x0

    move-object v12, v10

    .end local v10    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v12, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v10, 0x0

    move-object v14, v11

    move-object v13, v12

    .end local v11    # "prevValue\\1":Ljava/lang/Object;
    .end local v12    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v13, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v14, "prevValue\\1":Ljava/lang/Object;
    const-wide/16 v11, 0x0

    move-object v15, v13

    .end local v13    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v15, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v13, 0x0

    move-object/from16 v16, v14

    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .local v16, "prevValue\\1":Ljava/lang/Object;
    const/4 v14, 0x0

    move-object/from16 v17, v15

    .end local v15    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v17, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v15, 0x0

    move-object/from16 v18, v16

    .end local v16    # "prevValue\\1":Ljava/lang/Object;
    .local v18, "prevValue\\1":Ljava/lang/Object;
    const/16 v16, 0x0

    move-object/from16 v19, v17

    .end local v17    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v19, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v17, 0x0

    move-object/from16 v20, v18

    .end local v18    # "prevValue\\1":Ljava/lang/Object;
    .local v20, "prevValue\\1":Ljava/lang/Object;
    const/16 v18, 0x0

    move-object/from16 v21, v19

    .end local v19    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v21, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v19, 0x0

    move-object/from16 v22, v20

    .end local v20    # "prevValue\\1":Ljava/lang/Object;
    .local v22, "prevValue\\1":Ljava/lang/Object;
    const/16 v20, 0x0

    move-object/from16 v23, v21

    .end local v21    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v23, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v21, 0x0

    move-object/from16 v28, v22

    .end local v22    # "prevValue\\1":Ljava/lang/Object;
    .local v28, "prevValue\\1":Ljava/lang/Object;
    const/16 v22, 0x0

    move-object/from16 v29, v23

    .end local v23    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v29, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v23, 0x0

    move-object/from16 v30, v28

    move-object/from16 v0, v29

    .end local v28    # "prevValue\\1":Ljava/lang/Object;
    .end local v29    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v0, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v30, "prevValue\\1":Ljava/lang/Object;
    invoke-static/range {v1 .. v25}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v1

    .line 309
    .end local v1    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v27    # "$i$a$-update-PandalViewModel$openPandalDetail$1\\2\\309\\0":I
    nop

    .line 310
    .local v1, "nextValue\\1":Ljava/lang/Object;
    move-object/from16 v14, v30

    .end local v30    # "prevValue\\1":Ljava/lang/Object;
    .restart local v14    # "prevValue\\1":Ljava/lang/Object;
    invoke-interface {v0, v14, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 311
    nop

    .line 123
    .end local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v1    # "nextValue\\1":Ljava/lang/Object;
    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .end local v26    # "$i$f$update\\1\\122":I
    return-void

    .line 310
    .restart local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .restart local v1    # "nextValue\\1":Ljava/lang/Object;
    .restart local v14    # "prevValue\\1":Ljava/lang/Object;
    .restart local v26    # "$i$f$update\\1\\122":I
    :cond_0
    move-object/from16 v8, p1

    move-object v1, v0

    move-object/from16 v0, p0

    goto :goto_0
.end method

.method public final openSettings(Lcom/example/ui/components/SettingsSubPage;)V
    .locals 30
    .param p1, "initialPage"    # Lcom/example/ui/components/SettingsSubPage;

    const-string v0, "initialPage"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 264
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v2, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v26, 0x0

    .line 406
    .local v26, "$i$f$update\\1\\264":I
    :goto_0
    nop

    .line 407
    invoke-interface {v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 408
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v1, v3

    check-cast v1, Lcom/example/ui/PandalUiState;

    .local v1, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v27, 0x0

    .line 264
    .local v27, "$i$a$-update-PandalViewModel$openSettings$1\\2\\408\\0":I
    const v24, 0x13ffff

    const/16 v25, 0x0

    move-object v4, v2

    .end local v2    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v4, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    move-object v5, v3

    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .local v5, "prevValue\\1":Ljava/lang/Object;
    const/4 v3, 0x0

    move-object v6, v4

    .end local v4    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v6, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v4, 0x0

    move-object v7, v5

    .end local v5    # "prevValue\\1":Ljava/lang/Object;
    .local v7, "prevValue\\1":Ljava/lang/Object;
    const/4 v5, 0x0

    move-object v8, v6

    .end local v6    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v8, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v6, 0x0

    move-object v9, v7

    .end local v7    # "prevValue\\1":Ljava/lang/Object;
    .local v9, "prevValue\\1":Ljava/lang/Object;
    const/4 v7, 0x0

    move-object v10, v8

    .end local v8    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v10, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v8, 0x0

    move-object v11, v9

    .end local v9    # "prevValue\\1":Ljava/lang/Object;
    .local v11, "prevValue\\1":Ljava/lang/Object;
    const/4 v9, 0x0

    move-object v12, v10

    .end local v10    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v12, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v10, 0x0

    move-object v14, v11

    move-object v13, v12

    .end local v11    # "prevValue\\1":Ljava/lang/Object;
    .end local v12    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v13, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v14, "prevValue\\1":Ljava/lang/Object;
    const-wide/16 v11, 0x0

    move-object v15, v13

    .end local v13    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v15, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v13, 0x0

    move-object/from16 v16, v14

    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .local v16, "prevValue\\1":Ljava/lang/Object;
    const/4 v14, 0x0

    move-object/from16 v17, v15

    .end local v15    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v17, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v15, 0x0

    move-object/from16 v18, v16

    .end local v16    # "prevValue\\1":Ljava/lang/Object;
    .local v18, "prevValue\\1":Ljava/lang/Object;
    const/16 v16, 0x0

    move-object/from16 v19, v17

    .end local v17    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v19, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v17, 0x0

    move-object/from16 v20, v18

    .end local v18    # "prevValue\\1":Ljava/lang/Object;
    .local v20, "prevValue\\1":Ljava/lang/Object;
    const/16 v18, 0x0

    move-object/from16 v21, v19

    .end local v19    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v21, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v19, 0x0

    move-object/from16 v22, v20

    .end local v20    # "prevValue\\1":Ljava/lang/Object;
    .local v22, "prevValue\\1":Ljava/lang/Object;
    const/16 v20, 0x0

    move-object/from16 v23, v21

    .end local v21    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v23, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v21, 0x1

    move-object/from16 v28, v23

    .end local v23    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v28, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v23, 0x0

    move-object/from16 v29, v22

    move-object/from16 v0, v28

    move-object/from16 v22, p1

    .end local v22    # "prevValue\\1":Ljava/lang/Object;
    .end local v28    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v0, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v29, "prevValue\\1":Ljava/lang/Object;
    invoke-static/range {v1 .. v25}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v1

    .line 408
    .end local v1    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v27    # "$i$a$-update-PandalViewModel$openSettings$1\\2\\408\\0":I
    nop

    .line 409
    .local v1, "nextValue\\1":Ljava/lang/Object;
    move-object/from16 v14, v29

    .end local v29    # "prevValue\\1":Ljava/lang/Object;
    .restart local v14    # "prevValue\\1":Ljava/lang/Object;
    invoke-interface {v0, v14, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 410
    nop

    .line 265
    .end local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v1    # "nextValue\\1":Ljava/lang/Object;
    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .end local v26    # "$i$f$update\\1\\264":I
    return-void

    .line 409
    .restart local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .restart local v1    # "nextValue\\1":Ljava/lang/Object;
    .restart local v14    # "prevValue\\1":Ljava/lang/Object;
    .restart local v26    # "$i$f$update\\1\\264":I
    :cond_0
    move-object/from16 v1, p1

    move-object v2, v0

    move-object/from16 v0, p0

    goto :goto_0
.end method

.method public final selectAndFocusPandal(Ljava/lang/String;)V
    .locals 32
    .param p1, "pandalId"    # Ljava/lang/String;

    move-object/from16 v9, p1

    const-string v0, "pandalId"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    sget-object v0, Lcom/example/data/PandalRepository;->INSTANCE:Lcom/example/data/PandalRepository;

    invoke-virtual {v0}, Lcom/example/data/PandalRepository;->getAllZones()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/16 v26, 0x0

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/example/data/ZoneSection;

    .local v2, "zone\\2":Lcom/example/data/ZoneSection;
    const/4 v3, 0x0

    .line 166
    .local v3, "$i$a$-find-PandalViewModel$selectAndFocusPandal$targetZone$1\\2\\165\\0":I
    invoke-virtual {v2}, Lcom/example/data/ZoneSection;->getPandals()Ljava/util/List;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    .local v4, "$this$any\\3":Ljava/lang/Iterable;
    const/4 v5, 0x0

    .line 331
    .local v5, "$i$f$any\\3\\166":I
    instance-of v6, v4, Ljava/util/Collection;

    const/4 v7, 0x0

    if-eqz v6, :cond_1

    move-object v6, v4

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_1

    goto :goto_0

    .line 332
    :cond_1
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_3

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .local v8, "element\\3":Ljava/lang/Object;
    move-object v10, v8

    check-cast v10, Lcom/example/data/PandalItem;

    .local v10, "it\\4":Lcom/example/data/PandalItem;
    const/4 v11, 0x0

    .line 166
    .local v11, "$i$a$-any-PandalViewModel$selectAndFocusPandal$targetZone$1$1\\4\\332\\2":I
    invoke-virtual {v10}, Lcom/example/data/PandalItem;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v9}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    .line 332
    .end local v10    # "it\\4":Lcom/example/data/PandalItem;
    .end local v11    # "$i$a$-any-PandalViewModel$selectAndFocusPandal$targetZone$1$1\\4\\332\\2":I
    if-eqz v10, :cond_2

    const/4 v7, 0x1

    goto :goto_0

    .line 333
    .end local v8    # "element\\3":Ljava/lang/Object;
    :cond_3
    nop

    .line 166
    .end local v4    # "$this$any\\3":Ljava/lang/Iterable;
    .end local v5    # "$i$f$any\\3\\166":I
    :goto_0
    nop

    .line 165
    .end local v2    # "zone\\2":Lcom/example/data/ZoneSection;
    .end local v3    # "$i$a$-find-PandalViewModel$selectAndFocusPandal$targetZone$1\\2\\165\\0":I
    if-eqz v7, :cond_0

    goto :goto_1

    :cond_4
    move-object/from16 v1, v26

    :goto_1
    move-object v0, v1

    check-cast v0, Lcom/example/data/ZoneSection;

    .line 168
    .local v0, "targetZone":Lcom/example/data/ZoneSection;
    move-object/from16 v1, p0

    iget-object v2, v1, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v2, "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v27, 0x0

    .line 334
    .local v27, "$i$f$update\\5\\168":I
    :goto_2
    nop

    .line 335
    invoke-interface {v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 336
    .local v3, "prevValue\\5":Ljava/lang/Object;
    move-object v1, v3

    check-cast v1, Lcom/example/ui/PandalUiState;

    .local v1, "state\\6":Lcom/example/ui/PandalUiState;
    const/16 v28, 0x0

    .line 169
    .local v28, "$i$a$-update-PandalViewModel$selectAndFocusPandal$1\\6\\336\\0":I
    invoke-virtual {v1}, Lcom/example/ui/PandalUiState;->getExpandedZoneIds()Ljava/util/Set;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->toMutableSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v13

    .line 170
    .local v13, "expanded\\6":Ljava/util/Set;
    if-eqz v0, :cond_5

    .line 171
    invoke-virtual {v0}, Lcom/example/data/ZoneSection;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v13, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 176
    :cond_5
    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lcom/example/data/ZoneSection;->getId()Ljava/lang/String;

    move-result-object v4

    move-object v10, v4

    goto :goto_3

    :cond_6
    move-object/from16 v10, v26

    .line 177
    :goto_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    .line 173
    nop

    .line 175
    nop

    .line 176
    nop

    .line 177
    nop

    .line 174
    nop

    .line 173
    const v24, 0x1ff87f

    const/16 v25, 0x0

    move-object v4, v2

    .end local v2    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v4, "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    move-object v5, v3

    .end local v3    # "prevValue\\5":Ljava/lang/Object;
    .local v5, "prevValue\\5":Ljava/lang/Object;
    const/4 v3, 0x0

    move-object v6, v4

    .end local v4    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v6, "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v4, 0x0

    move-object v7, v5

    .end local v5    # "prevValue\\5":Ljava/lang/Object;
    .local v7, "prevValue\\5":Ljava/lang/Object;
    const/4 v5, 0x0

    move-object v8, v6

    .end local v6    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v8, "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v6, 0x0

    move-object v14, v7

    .end local v7    # "prevValue\\5":Ljava/lang/Object;
    .local v14, "prevValue\\5":Ljava/lang/Object;
    const/4 v7, 0x0

    move-object v15, v8

    .end local v8    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v15, "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v8, 0x0

    move-object/from16 v16, v14

    .end local v14    # "prevValue\\5":Ljava/lang/Object;
    .local v16, "prevValue\\5":Ljava/lang/Object;
    const/4 v14, 0x0

    move-object/from16 v17, v15

    .end local v15    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v17, "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v15, 0x0

    move-object/from16 v18, v16

    .end local v16    # "prevValue\\5":Ljava/lang/Object;
    .local v18, "prevValue\\5":Ljava/lang/Object;
    const/16 v16, 0x0

    move-object/from16 v19, v17

    .end local v17    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v19, "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v17, 0x0

    move-object/from16 v20, v18

    .end local v18    # "prevValue\\5":Ljava/lang/Object;
    .local v20, "prevValue\\5":Ljava/lang/Object;
    const/16 v18, 0x0

    move-object/from16 v21, v19

    .end local v19    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v21, "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v19, 0x0

    move-object/from16 v22, v20

    .end local v20    # "prevValue\\5":Ljava/lang/Object;
    .local v22, "prevValue\\5":Ljava/lang/Object;
    const/16 v20, 0x0

    move-object/from16 v23, v21

    .end local v21    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v23, "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v21, 0x0

    move-object/from16 v29, v22

    .end local v22    # "prevValue\\5":Ljava/lang/Object;
    .local v29, "prevValue\\5":Ljava/lang/Object;
    const/16 v22, 0x0

    move-object/from16 v30, v23

    .end local v23    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v30, "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v23, 0x0

    move-object/from16 v31, v29

    move-object/from16 v29, v0

    move-object/from16 v0, v30

    .end local v30    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v0, "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v29, "targetZone":Lcom/example/data/ZoneSection;
    .local v31, "prevValue\\5":Ljava/lang/Object;
    invoke-static/range {v1 .. v25}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v2

    .line 178
    nop

    .line 336
    .end local v1    # "state\\6":Lcom/example/ui/PandalUiState;
    .end local v13    # "expanded\\6":Ljava/util/Set;
    .end local v28    # "$i$a$-update-PandalViewModel$selectAndFocusPandal$1\\6\\336\\0":I
    nop

    .line 337
    .local v2, "nextValue\\5":Ljava/lang/Object;
    move-object/from16 v14, v31

    .end local v31    # "prevValue\\5":Ljava/lang/Object;
    .restart local v14    # "prevValue\\5":Ljava/lang/Object;
    invoke-interface {v0, v14, v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 338
    nop

    .line 180
    .end local v0    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "nextValue\\5":Ljava/lang/Object;
    .end local v14    # "prevValue\\5":Ljava/lang/Object;
    .end local v27    # "$i$f$update\\5\\168":I
    return-void

    .line 337
    .restart local v0    # "$this$update\\5":Lkotlinx/coroutines/flow/MutableStateFlow;
    .restart local v2    # "nextValue\\5":Ljava/lang/Object;
    .restart local v14    # "prevValue\\5":Ljava/lang/Object;
    .restart local v27    # "$i$f$update\\5\\168":I
    :cond_7
    move-object/from16 v1, p0

    move-object/from16 v9, p1

    move-object v2, v0

    move-object/from16 v0, v29

    goto/16 :goto_2
.end method

.method public final selectPandal(Ljava/lang/String;Z)V
    .locals 30
    .param p1, "pandalId"    # Ljava/lang/String;
    .param p2, "autoScroll"    # Z

    .line 156
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 326
    .local v2, "$i$f$update\\1\\156":I
    :cond_0
    nop

    .line 327
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 328
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "state\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 157
    .local v29, "$i$a$-update-PandalViewModel$selectPandal$1\\2\\328\\0":I
    nop

    .line 158
    nop

    .line 157
    nop

    .line 159
    if-eqz p2, :cond_1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    goto :goto_0

    :cond_1
    invoke-virtual {v4}, Lcom/example/ui/PandalUiState;->getAutoScrollTrigger()J

    move-result-wide v5

    :goto_0
    move-wide v14, v5

    .line 157
    const v27, 0x1ffd7f

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    move-object/from16 v12, p1

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v5

    .line 160
    nop

    .line 328
    .end local v4    # "state\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$selectPandal$1\\2\\328\\0":I
    nop

    .line 329
    .local v5, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v5}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 330
    nop

    .line 162
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\156":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v5    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final selectTrail(Lcom/example/data/TrailType;)V
    .locals 31
    .param p1, "trail"    # Lcom/example/data/TrailType;

    const-string v0, "trail"

    move-object/from16 v2, p1

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v26, 0x0

    .line 277
    .local v26, "$i$f$update\\1\\80":I
    :goto_0
    nop

    .line 278
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 279
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v1

    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v4, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    move-object v1, v3

    check-cast v1, Lcom/example/ui/PandalUiState;

    .local v1, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v27, 0x0

    .line 80
    .local v27, "$i$a$-update-PandalViewModel$selectTrail$1\\2\\279\\0":I
    const v24, 0x1ffffe

    const/16 v25, 0x0

    move-object v5, v3

    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .local v5, "prevValue\\1":Ljava/lang/Object;
    const/4 v3, 0x0

    move-object v6, v4

    .end local v4    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v6, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v4, 0x0

    move-object v7, v5

    .end local v5    # "prevValue\\1":Ljava/lang/Object;
    .local v7, "prevValue\\1":Ljava/lang/Object;
    const/4 v5, 0x0

    move-object v8, v6

    .end local v6    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v8, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v6, 0x0

    move-object v9, v7

    .end local v7    # "prevValue\\1":Ljava/lang/Object;
    .local v9, "prevValue\\1":Ljava/lang/Object;
    const/4 v7, 0x0

    move-object v10, v8

    .end local v8    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v10, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v8, 0x0

    move-object v11, v9

    .end local v9    # "prevValue\\1":Ljava/lang/Object;
    .local v11, "prevValue\\1":Ljava/lang/Object;
    const/4 v9, 0x0

    move-object v12, v10

    .end local v10    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v12, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v10, 0x0

    move-object v14, v11

    move-object v13, v12

    .end local v11    # "prevValue\\1":Ljava/lang/Object;
    .end local v12    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v13, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v14, "prevValue\\1":Ljava/lang/Object;
    const-wide/16 v11, 0x0

    move-object v15, v13

    .end local v13    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v15, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v13, 0x0

    move-object/from16 v16, v14

    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .local v16, "prevValue\\1":Ljava/lang/Object;
    const/4 v14, 0x0

    move-object/from16 v17, v15

    .end local v15    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v17, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v15, 0x0

    move-object/from16 v18, v16

    .end local v16    # "prevValue\\1":Ljava/lang/Object;
    .local v18, "prevValue\\1":Ljava/lang/Object;
    const/16 v16, 0x0

    move-object/from16 v19, v17

    .end local v17    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v19, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v17, 0x0

    move-object/from16 v20, v18

    .end local v18    # "prevValue\\1":Ljava/lang/Object;
    .local v20, "prevValue\\1":Ljava/lang/Object;
    const/16 v18, 0x0

    move-object/from16 v21, v19

    .end local v19    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v21, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v19, 0x0

    move-object/from16 v22, v20

    .end local v20    # "prevValue\\1":Ljava/lang/Object;
    .local v22, "prevValue\\1":Ljava/lang/Object;
    const/16 v20, 0x0

    move-object/from16 v23, v21

    .end local v21    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v23, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v21, 0x0

    move-object/from16 v28, v22

    .end local v22    # "prevValue\\1":Ljava/lang/Object;
    .local v28, "prevValue\\1":Ljava/lang/Object;
    const/16 v22, 0x0

    move-object/from16 v29, v23

    .end local v23    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v29, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v23, 0x0

    move-object/from16 v30, v28

    move-object/from16 v0, v29

    .end local v28    # "prevValue\\1":Ljava/lang/Object;
    .end local v29    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v0, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v30, "prevValue\\1":Ljava/lang/Object;
    invoke-static/range {v1 .. v25}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v1

    .line 279
    .end local v1    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v27    # "$i$a$-update-PandalViewModel$selectTrail$1\\2\\279\\0":I
    nop

    .line 280
    .local v1, "nextValue\\1":Ljava/lang/Object;
    move-object/from16 v14, v30

    .end local v30    # "prevValue\\1":Ljava/lang/Object;
    .restart local v14    # "prevValue\\1":Ljava/lang/Object;
    invoke-interface {v0, v14, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 281
    nop

    .line 81
    .end local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v1    # "nextValue\\1":Ljava/lang/Object;
    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .end local v26    # "$i$f$update\\1\\80":I
    return-void

    .line 280
    .restart local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .restart local v1    # "nextValue\\1":Ljava/lang/Object;
    .restart local v14    # "prevValue\\1":Ljava/lang/Object;
    .restart local v26    # "$i$f$update\\1\\80":I
    :cond_0
    move-object/from16 v2, p1

    move-object v1, v0

    move-object/from16 v0, p0

    goto :goto_0
.end method

.method public final setShowAboutDialog(Z)V
    .locals 30
    .param p1, "show"    # Z

    .line 224
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 366
    .local v2, "$i$f$update\\1\\224":I
    :cond_0
    nop

    .line 367
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 368
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 224
    .local v29, "$i$a$-update-PandalViewModel$setShowAboutDialog$1\\2\\368\\0":I
    const v27, 0x1fbfff

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    move/from16 v20, p1

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 368
    .end local v4    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$setShowAboutDialog$1\\2\\368\\0":I
    nop

    .line 369
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 370
    nop

    .line 225
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\224":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final setShowLocationRationale(Z)V
    .locals 30
    .param p1, "show"    # Z

    .line 236
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 381
    .local v2, "$i$f$update\\1\\236":I
    :cond_0
    nop

    .line 382
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 383
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 236
    .local v29, "$i$a$-update-PandalViewModel$setShowLocationRationale$1\\2\\383\\0":I
    const v27, 0x1dffff

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    move/from16 v23, p1

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 383
    .end local v4    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$setShowLocationRationale$1\\2\\383\\0":I
    nop

    .line 384
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 385
    nop

    .line 237
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\236":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final toggleDarkTheme()V
    .locals 30

    .line 92
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/example/ui/PandalUiState;

    invoke-virtual {v1}, Lcom/example/ui/PandalUiState;->isDarkTheme()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    move v6, v1

    .line 93
    .local v6, "newTheme":Z
    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    invoke-virtual {v1, v6}, Lcom/example/data/PandalPreferences;->setDarkTheme(Z)V

    .line 94
    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v27, 0x0

    .line 292
    .local v27, "$i$f$update\\1\\94":I
    :goto_0
    nop

    .line 293
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v2

    .line 294
    .local v2, "prevValue\\1":Ljava/lang/Object;
    move-object v3, v2

    .end local v2    # "prevValue\\1":Ljava/lang/Object;
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v2, v3

    check-cast v2, Lcom/example/ui/PandalUiState;

    .local v2, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v28, 0x0

    .line 94
    .local v28, "$i$a$-update-PandalViewModel$toggleDarkTheme$1\\2\\294\\0":I
    const v25, 0x1ffff7

    const/16 v26, 0x0

    move-object v4, v3

    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .local v4, "prevValue\\1":Ljava/lang/Object;
    const/4 v3, 0x0

    move-object v5, v4

    .end local v4    # "prevValue\\1":Ljava/lang/Object;
    .local v5, "prevValue\\1":Ljava/lang/Object;
    const/4 v4, 0x0

    move-object v7, v5

    .end local v5    # "prevValue\\1":Ljava/lang/Object;
    .local v7, "prevValue\\1":Ljava/lang/Object;
    const/4 v5, 0x0

    move-object v8, v7

    .end local v7    # "prevValue\\1":Ljava/lang/Object;
    .local v8, "prevValue\\1":Ljava/lang/Object;
    const/4 v7, 0x0

    move-object v9, v8

    .end local v8    # "prevValue\\1":Ljava/lang/Object;
    .local v9, "prevValue\\1":Ljava/lang/Object;
    const/4 v8, 0x0

    move-object v10, v9

    .end local v9    # "prevValue\\1":Ljava/lang/Object;
    .local v10, "prevValue\\1":Ljava/lang/Object;
    const/4 v9, 0x0

    move-object v11, v10

    .end local v10    # "prevValue\\1":Ljava/lang/Object;
    .local v11, "prevValue\\1":Ljava/lang/Object;
    const/4 v10, 0x0

    move-object v12, v11

    .end local v11    # "prevValue\\1":Ljava/lang/Object;
    .local v12, "prevValue\\1":Ljava/lang/Object;
    const/4 v11, 0x0

    move-object v14, v12

    .end local v12    # "prevValue\\1":Ljava/lang/Object;
    .local v14, "prevValue\\1":Ljava/lang/Object;
    const-wide/16 v12, 0x0

    move-object v15, v14

    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .local v15, "prevValue\\1":Ljava/lang/Object;
    const/4 v14, 0x0

    move-object/from16 v16, v15

    .end local v15    # "prevValue\\1":Ljava/lang/Object;
    .local v16, "prevValue\\1":Ljava/lang/Object;
    const/4 v15, 0x0

    move-object/from16 v17, v16

    .end local v16    # "prevValue\\1":Ljava/lang/Object;
    .local v17, "prevValue\\1":Ljava/lang/Object;
    const/16 v16, 0x0

    move-object/from16 v18, v17

    .end local v17    # "prevValue\\1":Ljava/lang/Object;
    .local v18, "prevValue\\1":Ljava/lang/Object;
    const/16 v17, 0x0

    move-object/from16 v19, v18

    .end local v18    # "prevValue\\1":Ljava/lang/Object;
    .local v19, "prevValue\\1":Ljava/lang/Object;
    const/16 v18, 0x0

    move-object/from16 v20, v19

    .end local v19    # "prevValue\\1":Ljava/lang/Object;
    .local v20, "prevValue\\1":Ljava/lang/Object;
    const/16 v19, 0x0

    move-object/from16 v21, v20

    .end local v20    # "prevValue\\1":Ljava/lang/Object;
    .local v21, "prevValue\\1":Ljava/lang/Object;
    const/16 v20, 0x0

    move-object/from16 v22, v21

    .end local v21    # "prevValue\\1":Ljava/lang/Object;
    .local v22, "prevValue\\1":Ljava/lang/Object;
    const/16 v21, 0x0

    move-object/from16 v23, v22

    .end local v22    # "prevValue\\1":Ljava/lang/Object;
    .local v23, "prevValue\\1":Ljava/lang/Object;
    const/16 v22, 0x0

    move-object/from16 v24, v23

    .end local v23    # "prevValue\\1":Ljava/lang/Object;
    .local v24, "prevValue\\1":Ljava/lang/Object;
    const/16 v23, 0x0

    move-object/from16 v29, v24

    .end local v24    # "prevValue\\1":Ljava/lang/Object;
    .local v29, "prevValue\\1":Ljava/lang/Object;
    const/16 v24, 0x0

    move-object/from16 v0, v29

    .end local v29    # "prevValue\\1":Ljava/lang/Object;
    .local v0, "prevValue\\1":Ljava/lang/Object;
    invoke-static/range {v2 .. v26}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v2

    .line 294
    .end local v2    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v28    # "$i$a$-update-PandalViewModel$toggleDarkTheme$1\\2\\294\\0":I
    nop

    .line 295
    .local v2, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v0, v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 296
    nop

    .line 95
    .end local v0    # "prevValue\\1":Ljava/lang/Object;
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "nextValue\\1":Ljava/lang/Object;
    .end local v27    # "$i$f$update\\1\\94":I
    return-void

    .line 295
    .restart local v0    # "prevValue\\1":Ljava/lang/Object;
    .restart local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .restart local v2    # "nextValue\\1":Ljava/lang/Object;
    .restart local v27    # "$i$f$update\\1\\94":I
    :cond_0
    move-object/from16 v0, p0

    goto :goto_0
.end method

.method public final toggleExpandAllZones()V
    .locals 33

    .line 208
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 349
    .local v2, "$i$f$update\\1\\208":I
    :cond_0
    nop

    .line 350
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 351
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "state\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 209
    .local v29, "$i$a$-update-PandalViewModel$toggleExpandAllZones$1\\2\\351\\0":I
    invoke-virtual {v4}, Lcom/example/ui/PandalUiState;->isAllExpanded()Z

    move-result v5

    xor-int/lit8 v19, v5, 0x1

    .line 210
    .local v19, "newIsAllExpanded\\2":Z
    sget-object v5, Lcom/example/data/PandalRepository;->INSTANCE:Lcom/example/data/PandalRepository;

    invoke-virtual {v5}, Lcom/example/data/PandalRepository;->getNorthKolkataZones()Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/util/Collection;

    sget-object v6, Lcom/example/data/PandalRepository;->INSTANCE:Lcom/example/data/PandalRepository;

    invoke-virtual {v6}, Lcom/example/data/PandalRepository;->getSouthKolkataZones()Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    invoke-static {v5, v6}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/util/Collection;

    sget-object v6, Lcom/example/data/PandalRepository;->INSTANCE:Lcom/example/data/PandalRepository;

    invoke-virtual {v6}, Lcom/example/data/PandalRepository;->getBonediBariZones()Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    invoke-static {v5, v6}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/util/Collection;

    sget-object v6, Lcom/example/data/PandalRepository;->INSTANCE:Lcom/example/data/PandalRepository;

    invoke-virtual {v6}, Lcom/example/data/PandalRepository;->getKalyaniZone()Lcom/example/data/ZoneSection;

    move-result-object v6

    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    invoke-static {v5, v6}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .local v5, "$this$map\\3":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 352
    .local v6, "$i$f$map\\3\\210":I
    new-instance v7, Ljava/util/ArrayList;

    const/16 v8, 0xa

    invoke-static {v5, v8}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v7, Ljava/util/Collection;

    .local v7, "destination\\4":Ljava/util/Collection;
    move-object v9, v5

    .local v9, "$this$mapTo\\4":Ljava/lang/Iterable;
    const/4 v10, 0x0

    .line 353
    .local v10, "$i$f$mapTo\\4\\352":I
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_0
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_1

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    .line 354
    .local v12, "item\\4":Ljava/lang/Object;
    move-object v13, v12

    check-cast v13, Lcom/example/data/ZoneSection;

    .local v13, "it\\5":Lcom/example/data/ZoneSection;
    const/4 v14, 0x0

    .line 210
    .local v14, "$i$a$-map-PandalViewModel$toggleExpandAllZones$1$allZoneIds$1\\5\\354\\2":I
    invoke-virtual {v13}, Lcom/example/data/ZoneSection;->getId()Ljava/lang/String;

    move-result-object v13

    .line 354
    .end local v13    # "it\\5":Lcom/example/data/ZoneSection;
    .end local v14    # "$i$a$-map-PandalViewModel$toggleExpandAllZones$1$allZoneIds$1\\5\\354\\2":I
    invoke-interface {v7, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 355
    .end local v12    # "item\\4":Ljava/lang/Object;
    :cond_1
    nop

    .end local v7    # "destination\\4":Ljava/util/Collection;
    .end local v9    # "$this$mapTo\\4":Ljava/lang/Iterable;
    .end local v10    # "$i$f$mapTo\\4\\352":I
    check-cast v7, Ljava/util/List;

    .line 352
    nop

    .end local v5    # "$this$map\\3":Ljava/lang/Iterable;
    .end local v6    # "$i$f$map\\3\\210":I
    check-cast v7, Ljava/lang/Iterable;

    .line 210
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v30

    .line 211
    .local v30, "allZoneIds\\2":Ljava/util/Set;
    sget-object v5, Lcom/example/data/PandalRepository;->INSTANCE:Lcom/example/data/PandalRepository;

    invoke-virtual {v5}, Lcom/example/data/PandalRepository;->getMetroParts()Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .local v5, "$this$map\\6":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 356
    .local v6, "$i$f$map\\6\\211":I
    new-instance v7, Ljava/util/ArrayList;

    invoke-static {v5, v8}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v7, Ljava/util/Collection;

    .local v7, "destination\\7":Ljava/util/Collection;
    move-object v9, v5

    .local v9, "$this$mapTo\\7":Ljava/lang/Iterable;
    const/4 v10, 0x0

    .line 357
    .local v10, "$i$f$mapTo\\7\\356":I
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_1
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_2

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    .line 358
    .local v12, "item\\7":Ljava/lang/Object;
    move-object v13, v12

    check-cast v13, Lcom/example/data/MetroPartData;

    .local v13, "it\\8":Lcom/example/data/MetroPartData;
    const/4 v14, 0x0

    .line 211
    .local v14, "$i$a$-map-PandalViewModel$toggleExpandAllZones$1$allMetroParts$1\\8\\358\\2":I
    invoke-virtual {v13}, Lcom/example/data/MetroPartData;->getPartNumber()I

    move-result v13

    .end local v13    # "it\\8":Lcom/example/data/MetroPartData;
    .end local v14    # "$i$a$-map-PandalViewModel$toggleExpandAllZones$1$allMetroParts$1\\8\\358\\2":I
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    .line 358
    invoke-interface {v7, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 359
    .end local v12    # "item\\7":Ljava/lang/Object;
    :cond_2
    nop

    .end local v7    # "destination\\7":Ljava/util/Collection;
    .end local v9    # "$this$mapTo\\7":Ljava/lang/Iterable;
    .end local v10    # "$i$f$mapTo\\7\\356":I
    check-cast v7, Ljava/util/List;

    .line 356
    nop

    .end local v5    # "$this$map\\6":Ljava/lang/Iterable;
    .end local v6    # "$i$f$map\\6\\211":I
    check-cast v7, Ljava/lang/Iterable;

    .line 211
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v31

    .line 212
    .local v31, "allMetroParts\\2":Ljava/util/Set;
    sget-object v5, Lcom/example/data/PandalRepository;->INSTANCE:Lcom/example/data/PandalRepository;

    invoke-virtual {v5}, Lcom/example/data/PandalRepository;->getLocalTrainRoutes()Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .local v5, "$this$map\\9":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 360
    .local v6, "$i$f$map\\9\\212":I
    new-instance v7, Ljava/util/ArrayList;

    invoke-static {v5, v8}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v7, Ljava/util/Collection;

    .local v7, "destination\\10":Ljava/util/Collection;
    move-object v8, v5

    .local v8, "$this$mapTo\\10":Ljava/lang/Iterable;
    const/4 v9, 0x0

    .line 361
    .local v9, "$i$f$mapTo\\10\\360":I
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_2
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_3

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    .line 362
    .local v11, "item\\10":Ljava/lang/Object;
    move-object v12, v11

    check-cast v12, Lcom/example/data/LocalTrainRouteData;

    .local v12, "it\\11":Lcom/example/data/LocalTrainRouteData;
    const/4 v13, 0x0

    .line 212
    .local v13, "$i$a$-map-PandalViewModel$toggleExpandAllZones$1$allTrainRoutes$1\\11\\362\\2":I
    invoke-virtual {v12}, Lcom/example/data/LocalTrainRouteData;->getRouteNumber()I

    move-result v12

    .end local v12    # "it\\11":Lcom/example/data/LocalTrainRouteData;
    .end local v13    # "$i$a$-map-PandalViewModel$toggleExpandAllZones$1$allTrainRoutes$1\\11\\362\\2":I
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    .line 362
    invoke-interface {v7, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 363
    .end local v11    # "item\\10":Ljava/lang/Object;
    :cond_3
    nop

    .end local v7    # "destination\\10":Ljava/util/Collection;
    .end local v8    # "$this$mapTo\\10":Ljava/lang/Iterable;
    .end local v9    # "$i$f$mapTo\\10\\360":I
    check-cast v7, Ljava/util/List;

    .line 360
    nop

    .end local v5    # "$this$map\\9":Ljava/lang/Iterable;
    .end local v6    # "$i$f$map\\9\\212":I
    check-cast v7, Ljava/lang/Iterable;

    .line 212
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->toSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v32

    .line 216
    .local v32, "allTrainRoutes\\2":Ljava/util/Set;
    if-eqz v19, :cond_4

    move-object/from16 v16, v30

    goto :goto_3

    :cond_4
    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v5

    move-object/from16 v16, v5

    .line 217
    :goto_3
    if-eqz v19, :cond_5

    move-object/from16 v17, v31

    goto :goto_4

    :cond_5
    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v5

    move-object/from16 v17, v5

    .line 218
    :goto_4
    if-eqz v19, :cond_6

    move-object/from16 v18, v32

    goto :goto_5

    :cond_6
    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v5

    move-object/from16 v18, v5

    .line 214
    :goto_5
    nop

    .line 216
    nop

    .line 217
    nop

    .line 218
    nop

    .line 215
    nop

    .line 214
    const v27, 0x1fc3ff

    const/16 v28, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v5

    .line 219
    nop

    .line 351
    .end local v4    # "state\\2":Lcom/example/ui/PandalUiState;
    .end local v19    # "newIsAllExpanded\\2":Z
    .end local v29    # "$i$a$-update-PandalViewModel$toggleExpandAllZones$1\\2\\351\\0":I
    .end local v30    # "allZoneIds\\2":Ljava/util/Set;
    .end local v31    # "allMetroParts\\2":Ljava/util/Set;
    .end local v32    # "allTrainRoutes\\2":Ljava/util/Set;
    nop

    .line 364
    .local v5, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v5}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 365
    nop

    .line 221
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\208":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v5    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final toggleItinerary(Ljava/lang/String;)V
    .locals 32
    .param p1, "pandalId"    # Ljava/lang/String;

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "pandalId"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    iget-object v2, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/PandalUiState;

    invoke-virtual {v2}, Lcom/example/ui/PandalUiState;->getItineraryIds()Ljava/util/Set;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->toMutableSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v9

    .line 111
    .local v9, "current":Ljava/util/Set;
    invoke-interface {v9, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    xor-int/lit8 v2, v2, 0x1

    .line 112
    .local v2, "willBeInItinerary":Z
    if-eqz v2, :cond_0

    .line 113
    invoke-interface {v9, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 115
    :cond_0
    invoke-interface {v9, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 117
    :goto_0
    iget-object v3, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    invoke-virtual {v3, v1, v2}, Lcom/example/data/PandalPreferences;->setItinerary(Ljava/lang/String;Z)V

    .line 118
    iget-object v3, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v3, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v28, 0x0

    .line 302
    .local v28, "$i$f$update\\1\\118":I
    :goto_1
    nop

    .line 303
    invoke-interface {v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v4

    .line 304
    .local v4, "prevValue\\1":Ljava/lang/Object;
    move-object v5, v3

    .end local v3    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v5, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    move-object v3, v4

    check-cast v3, Lcom/example/ui/PandalUiState;

    .local v3, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 118
    .local v29, "$i$a$-update-PandalViewModel$toggleItinerary$1\\2\\304\\0":I
    const v26, 0x1fffdf

    const/16 v27, 0x0

    move-object v6, v4

    .end local v4    # "prevValue\\1":Ljava/lang/Object;
    .local v6, "prevValue\\1":Ljava/lang/Object;
    const/4 v4, 0x0

    move-object v7, v5

    .end local v5    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v7, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v5, 0x0

    move-object v8, v6

    .end local v6    # "prevValue\\1":Ljava/lang/Object;
    .local v8, "prevValue\\1":Ljava/lang/Object;
    const/4 v6, 0x0

    move-object v10, v7

    .end local v7    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v10, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v7, 0x0

    move-object v11, v8

    .end local v8    # "prevValue\\1":Ljava/lang/Object;
    .local v11, "prevValue\\1":Ljava/lang/Object;
    const/4 v8, 0x0

    move-object v12, v10

    .end local v10    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v12, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v10, 0x0

    move-object v13, v11

    .end local v11    # "prevValue\\1":Ljava/lang/Object;
    .local v13, "prevValue\\1":Ljava/lang/Object;
    const/4 v11, 0x0

    move-object v14, v12

    .end local v12    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v14, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v12, 0x0

    move-object/from16 v16, v13

    move-object v15, v14

    .end local v13    # "prevValue\\1":Ljava/lang/Object;
    .end local v14    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v15, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v16, "prevValue\\1":Ljava/lang/Object;
    const-wide/16 v13, 0x0

    move-object/from16 v17, v15

    .end local v15    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v17, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v15, 0x0

    move-object/from16 v18, v16

    .end local v16    # "prevValue\\1":Ljava/lang/Object;
    .local v18, "prevValue\\1":Ljava/lang/Object;
    const/16 v16, 0x0

    move-object/from16 v19, v17

    .end local v17    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v19, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v17, 0x0

    move-object/from16 v20, v18

    .end local v18    # "prevValue\\1":Ljava/lang/Object;
    .local v20, "prevValue\\1":Ljava/lang/Object;
    const/16 v18, 0x0

    move-object/from16 v21, v19

    .end local v19    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v21, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v19, 0x0

    move-object/from16 v22, v20

    .end local v20    # "prevValue\\1":Ljava/lang/Object;
    .local v22, "prevValue\\1":Ljava/lang/Object;
    const/16 v20, 0x0

    move-object/from16 v23, v21

    .end local v21    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v23, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v21, 0x0

    move-object/from16 v24, v22

    .end local v22    # "prevValue\\1":Ljava/lang/Object;
    .local v24, "prevValue\\1":Ljava/lang/Object;
    const/16 v22, 0x0

    move-object/from16 v25, v23

    .end local v23    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v25, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v23, 0x0

    move-object/from16 v30, v24

    .end local v24    # "prevValue\\1":Ljava/lang/Object;
    .local v30, "prevValue\\1":Ljava/lang/Object;
    const/16 v24, 0x0

    move-object/from16 v31, v25

    .end local v25    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v31, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v25, 0x0

    move-object/from16 v1, v30

    move-object/from16 v0, v31

    .end local v30    # "prevValue\\1":Ljava/lang/Object;
    .end local v31    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v0, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v1, "prevValue\\1":Ljava/lang/Object;
    invoke-static/range {v3 .. v27}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v3

    .line 304
    .end local v3    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$toggleItinerary$1\\2\\304\\0":I
    nop

    .line 305
    .local v3, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v0, v1, v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    .line 306
    nop

    .line 119
    .end local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v1    # "prevValue\\1":Ljava/lang/Object;
    .end local v3    # "nextValue\\1":Ljava/lang/Object;
    .end local v28    # "$i$f$update\\1\\118":I
    return-void

    .line 305
    .restart local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .restart local v1    # "prevValue\\1":Ljava/lang/Object;
    .restart local v3    # "nextValue\\1":Ljava/lang/Object;
    .restart local v28    # "$i$f$update\\1\\118":I
    :cond_1
    move-object/from16 v1, p1

    move-object v3, v0

    move-object/from16 v0, p0

    goto :goto_1
.end method

.method public final toggleMetroPartExpansion(I)V
    .locals 30
    .param p1, "partNumber"    # I

    .line 183
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 339
    .local v2, "$i$f$update\\1\\183":I
    :cond_0
    nop

    .line 340
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 341
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "state\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 184
    .local v29, "$i$a$-update-PandalViewModel$toggleMetroPartExpansion$1\\2\\341\\0":I
    invoke-virtual {v4}, Lcom/example/ui/PandalUiState;->getExpandedMetroPartIds()Ljava/util/Set;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->toMutableSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v5

    .line 185
    .local v5, "current\\2":Ljava/util/Set;
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    .line 186
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    .line 188
    :cond_1
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 190
    :goto_0
    const v27, 0x1ff7ff

    const/16 v28, 0x0

    move-object/from16 v17, v5

    .end local v5    # "current\\2":Ljava/util/Set;
    .local v17, "current\\2":Ljava/util/Set;
    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 341
    .end local v4    # "state\\2":Lcom/example/ui/PandalUiState;
    .end local v17    # "current\\2":Ljava/util/Set;
    .end local v29    # "$i$a$-update-PandalViewModel$toggleMetroPartExpansion$1\\2\\341\\0":I
    nop

    .line 342
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 343
    nop

    .line 192
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\183":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final toggleTrainRouteExpansion(I)V
    .locals 30
    .param p1, "routeNumber"    # I

    .line 195
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v2, 0x0

    .line 344
    .local v2, "$i$f$update\\1\\195":I
    :cond_0
    nop

    .line 345
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 346
    .local v3, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/example/ui/PandalUiState;

    .local v4, "state\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 196
    .local v29, "$i$a$-update-PandalViewModel$toggleTrainRouteExpansion$1\\2\\346\\0":I
    invoke-virtual {v4}, Lcom/example/ui/PandalUiState;->getExpandedTrainRouteIds()Ljava/util/Set;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->toMutableSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v5

    .line 197
    .local v5, "current\\2":Ljava/util/Set;
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    .line 198
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    .line 200
    :cond_1
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 202
    :goto_0
    const v27, 0x1fefff

    const/16 v28, 0x0

    move-object/from16 v18, v5

    .end local v5    # "current\\2":Ljava/util/Set;
    .local v18, "current\\2":Ljava/util/Set;
    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v4 .. v28}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v4

    .line 346
    .end local v4    # "state\\2":Lcom/example/ui/PandalUiState;
    .end local v18    # "current\\2":Ljava/util/Set;
    .end local v29    # "$i$a$-update-PandalViewModel$toggleTrainRouteExpansion$1\\2\\346\\0":I
    nop

    .line 347
    .local v4, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v1, v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 348
    nop

    .line 204
    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "$i$f$update\\1\\195":I
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v4    # "nextValue\\1":Ljava/lang/Object;
    return-void
.end method

.method public final toggleVisited(Ljava/lang/String;)V
    .locals 32
    .param p1, "pandalId"    # Ljava/lang/String;

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "pandalId"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    iget-object v2, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/PandalUiState;

    invoke-virtual {v2}, Lcom/example/ui/PandalUiState;->getVisitedIds()Ljava/util/Set;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->toMutableSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v8

    .line 99
    .local v8, "current":Ljava/util/Set;
    invoke-interface {v8, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    xor-int/lit8 v2, v2, 0x1

    .line 100
    .local v2, "willBeVisited":Z
    if-eqz v2, :cond_0

    .line 101
    invoke-interface {v8, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 103
    :cond_0
    invoke-interface {v8, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 105
    :goto_0
    iget-object v3, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    invoke-virtual {v3, v1, v2}, Lcom/example/data/PandalPreferences;->setVisited(Ljava/lang/String;Z)V

    .line 106
    iget-object v3, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v3, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v28, 0x0

    .line 297
    .local v28, "$i$f$update\\1\\106":I
    :goto_1
    nop

    .line 298
    invoke-interface {v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v4

    .line 299
    .local v4, "prevValue\\1":Ljava/lang/Object;
    move-object v5, v3

    .end local v3    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v5, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    move-object v3, v4

    check-cast v3, Lcom/example/ui/PandalUiState;

    .local v3, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v29, 0x0

    .line 106
    .local v29, "$i$a$-update-PandalViewModel$toggleVisited$1\\2\\299\\0":I
    const v26, 0x1fffef

    const/16 v27, 0x0

    move-object v6, v4

    .end local v4    # "prevValue\\1":Ljava/lang/Object;
    .local v6, "prevValue\\1":Ljava/lang/Object;
    const/4 v4, 0x0

    move-object v7, v5

    .end local v5    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v7, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v5, 0x0

    move-object v9, v6

    .end local v6    # "prevValue\\1":Ljava/lang/Object;
    .local v9, "prevValue\\1":Ljava/lang/Object;
    const/4 v6, 0x0

    move-object v10, v7

    .end local v7    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v10, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v7, 0x0

    move-object v11, v9

    .end local v9    # "prevValue\\1":Ljava/lang/Object;
    .local v11, "prevValue\\1":Ljava/lang/Object;
    const/4 v9, 0x0

    move-object v12, v10

    .end local v10    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v12, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v10, 0x0

    move-object v13, v11

    .end local v11    # "prevValue\\1":Ljava/lang/Object;
    .local v13, "prevValue\\1":Ljava/lang/Object;
    const/4 v11, 0x0

    move-object v14, v12

    .end local v12    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v14, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v12, 0x0

    move-object/from16 v16, v13

    move-object v15, v14

    .end local v13    # "prevValue\\1":Ljava/lang/Object;
    .end local v14    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v15, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v16, "prevValue\\1":Ljava/lang/Object;
    const-wide/16 v13, 0x0

    move-object/from16 v17, v15

    .end local v15    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v17, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v15, 0x0

    move-object/from16 v18, v16

    .end local v16    # "prevValue\\1":Ljava/lang/Object;
    .local v18, "prevValue\\1":Ljava/lang/Object;
    const/16 v16, 0x0

    move-object/from16 v19, v17

    .end local v17    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v19, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v17, 0x0

    move-object/from16 v20, v18

    .end local v18    # "prevValue\\1":Ljava/lang/Object;
    .local v20, "prevValue\\1":Ljava/lang/Object;
    const/16 v18, 0x0

    move-object/from16 v21, v19

    .end local v19    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v21, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v19, 0x0

    move-object/from16 v22, v20

    .end local v20    # "prevValue\\1":Ljava/lang/Object;
    .local v22, "prevValue\\1":Ljava/lang/Object;
    const/16 v20, 0x0

    move-object/from16 v23, v21

    .end local v21    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v23, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v21, 0x0

    move-object/from16 v24, v22

    .end local v22    # "prevValue\\1":Ljava/lang/Object;
    .local v24, "prevValue\\1":Ljava/lang/Object;
    const/16 v22, 0x0

    move-object/from16 v25, v23

    .end local v23    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v25, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v23, 0x0

    move-object/from16 v30, v24

    .end local v24    # "prevValue\\1":Ljava/lang/Object;
    .local v30, "prevValue\\1":Ljava/lang/Object;
    const/16 v24, 0x0

    move-object/from16 v31, v25

    .end local v25    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v31, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v25, 0x0

    move-object/from16 v1, v30

    move-object/from16 v0, v31

    .end local v30    # "prevValue\\1":Ljava/lang/Object;
    .end local v31    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v0, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v1, "prevValue\\1":Ljava/lang/Object;
    invoke-static/range {v3 .. v27}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v3

    .line 299
    .end local v3    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "$i$a$-update-PandalViewModel$toggleVisited$1\\2\\299\\0":I
    nop

    .line 300
    .local v3, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v0, v1, v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    .line 301
    nop

    .line 107
    .end local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v1    # "prevValue\\1":Ljava/lang/Object;
    .end local v3    # "nextValue\\1":Ljava/lang/Object;
    .end local v28    # "$i$f$update\\1\\106":I
    return-void

    .line 300
    .restart local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .restart local v1    # "prevValue\\1":Ljava/lang/Object;
    .restart local v3    # "nextValue\\1":Ljava/lang/Object;
    .restart local v28    # "$i$f$update\\1\\106":I
    :cond_1
    move-object/from16 v1, p1

    move-object v3, v0

    move-object/from16 v0, p0

    goto :goto_1
.end method

.method public final toggleZoneExpansion(Ljava/lang/String;Ljava/lang/String;)V
    .locals 55
    .param p1, "zoneId"    # Ljava/lang/String;
    .param p2, "preferredPandalId"    # Ljava/lang/String;

    move-object/from16 v10, p1

    const-string v0, "zoneId"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v26, 0x0

    .line 317
    .local v26, "$i$f$update\\1\\130":I
    :goto_0
    nop

    .line 318
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v2

    .line 319
    .local v2, "prevValue\\1":Ljava/lang/Object;
    move-object/from16 v27, v2

    check-cast v27, Lcom/example/ui/PandalUiState;

    .local v27, "state\\2":Lcom/example/ui/PandalUiState;
    const/16 v52, 0x0

    .line 131
    .local v52, "$i$a$-update-PandalViewModel$toggleZoneExpansion$1\\2\\319\\0":I
    invoke-virtual/range {v27 .. v27}, Lcom/example/ui/PandalUiState;->getExpandedZoneIds()Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->toMutableSet(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v13

    .line 132
    .local v13, "current\\2":Ljava/util/Set;
    invoke-interface {v13, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x1

    xor-int/2addr v3, v4

    move/from16 v53, v3

    .line 133
    .local v53, "willExpand\\2":Z
    if-eqz v53, :cond_9

    .line 134
    invoke-interface {v13, v10}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 135
    sget-object v3, Lcom/example/data/PandalRepository;->INSTANCE:Lcom/example/data/PandalRepository;

    invoke-virtual {v3}, Lcom/example/data/PandalRepository;->getAllZones()Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Lcom/example/data/ZoneSection;

    .line 320
    .local v7, "it\\3":Lcom/example/data/ZoneSection;
    const/4 v8, 0x0

    .line 135
    .local v8, "$i$a$-find-PandalViewModel$toggleZoneExpansion$1$targetZone$1\\3\\135\\2":I
    invoke-virtual {v7}, Lcom/example/data/ZoneSection;->getId()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    .end local v7    # "it\\3":Lcom/example/data/ZoneSection;
    .end local v8    # "$i$a$-find-PandalViewModel$toggleZoneExpansion$1$targetZone$1\\3\\135\\2":I
    if-eqz v7, :cond_0

    goto :goto_1

    :cond_1
    move-object v5, v6

    :goto_1
    move-object/from16 v28, v5

    check-cast v28, Lcom/example/data/ZoneSection;

    .line 136
    .local v28, "targetZone\\2":Lcom/example/data/ZoneSection;
    if-nez p2, :cond_8

    .line 137
    invoke-virtual/range {v27 .. v27}, Lcom/example/ui/PandalUiState;->getSelectedPandalId()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_6

    const/4 v3, 0x0

    if-eqz v28, :cond_5

    invoke-virtual/range {v28 .. v28}, Lcom/example/data/ZoneSection;->getPandals()Ljava/util/List;

    move-result-object v5

    if-eqz v5, :cond_5

    check-cast v5, Ljava/lang/Iterable;

    .local v5, "$this$any\\4":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 321
    .local v7, "$i$f$any\\4\\137":I
    instance-of v8, v5, Ljava/util/Collection;

    if-eqz v8, :cond_2

    move-object v8, v5

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_2

    move v5, v3

    goto :goto_2

    .line 322
    :cond_2
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_4

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .local v9, "element\\4":Ljava/lang/Object;
    move-object v11, v9

    check-cast v11, Lcom/example/data/PandalItem;

    .local v11, "it\\5":Lcom/example/data/PandalItem;
    const/4 v12, 0x0

    .line 137
    .local v12, "$i$a$-any-PandalViewModel$toggleZoneExpansion$1$targetPandalId$1\\5\\322\\2":I
    invoke-virtual {v11}, Lcom/example/data/PandalItem;->getId()Ljava/lang/String;

    move-result-object v14

    invoke-virtual/range {v27 .. v27}, Lcom/example/ui/PandalUiState;->getSelectedPandalId()Ljava/lang/String;

    move-result-object v15

    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    .line 322
    .end local v11    # "it\\5":Lcom/example/data/PandalItem;
    .end local v12    # "$i$a$-any-PandalViewModel$toggleZoneExpansion$1$targetPandalId$1\\5\\322\\2":I
    if-eqz v11, :cond_3

    move v5, v4

    goto :goto_2

    .line 323
    .end local v9    # "element\\4":Ljava/lang/Object;
    :cond_4
    move v5, v3

    .line 137
    .end local v5    # "$this$any\\4":Ljava/lang/Iterable;
    .end local v7    # "$i$f$any\\4\\137":I
    :goto_2
    if-ne v5, v4, :cond_5

    goto :goto_3

    :cond_5
    move v4, v3

    :goto_3
    if-eqz v4, :cond_6

    .line 138
    invoke-virtual/range {v27 .. v27}, Lcom/example/ui/PandalUiState;->getSelectedPandalId()Ljava/lang/String;

    move-result-object v6

    move-object v9, v6

    goto :goto_4

    .line 140
    :cond_6
    if-eqz v28, :cond_7

    invoke-virtual/range {v28 .. v28}, Lcom/example/data/ZoneSection;->getPandals()Ljava/util/List;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/example/data/PandalItem;

    if-eqz v3, :cond_7

    invoke-virtual {v3}, Lcom/example/data/PandalItem;->getId()Ljava/lang/String;

    move-result-object v6

    :cond_7
    move-object v9, v6

    goto :goto_4

    .line 136
    :cond_8
    move-object/from16 v9, p2

    :goto_4
    nop

    .line 146
    .local v9, "targetPandalId\\2":Ljava/lang/String;
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    .line 142
    nop

    .line 145
    nop

    .line 144
    nop

    .line 146
    nop

    .line 143
    nop

    .line 142
    const v24, 0x1ff87f

    const/16 v25, 0x0

    move-object v3, v2

    .end local v2    # "prevValue\\1":Ljava/lang/Object;
    .local v3, "prevValue\\1":Ljava/lang/Object;
    const/4 v2, 0x0

    move-object v4, v3

    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .local v4, "prevValue\\1":Ljava/lang/Object;
    const/4 v3, 0x0

    move-object v5, v4

    .end local v4    # "prevValue\\1":Ljava/lang/Object;
    .local v5, "prevValue\\1":Ljava/lang/Object;
    const/4 v4, 0x0

    move-object v6, v5

    .end local v5    # "prevValue\\1":Ljava/lang/Object;
    .local v6, "prevValue\\1":Ljava/lang/Object;
    const/4 v5, 0x0

    move-object v7, v6

    .end local v6    # "prevValue\\1":Ljava/lang/Object;
    .local v7, "prevValue\\1":Ljava/lang/Object;
    const/4 v6, 0x0

    move-object v8, v7

    .end local v7    # "prevValue\\1":Ljava/lang/Object;
    .local v8, "prevValue\\1":Ljava/lang/Object;
    const/4 v7, 0x0

    move-object v14, v8

    .end local v8    # "prevValue\\1":Ljava/lang/Object;
    .local v14, "prevValue\\1":Ljava/lang/Object;
    const/4 v8, 0x0

    move-object v15, v14

    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .local v15, "prevValue\\1":Ljava/lang/Object;
    const/4 v14, 0x0

    move-object/from16 v16, v15

    .end local v15    # "prevValue\\1":Ljava/lang/Object;
    .local v16, "prevValue\\1":Ljava/lang/Object;
    const/4 v15, 0x0

    move-object/from16 v17, v16

    .end local v16    # "prevValue\\1":Ljava/lang/Object;
    .local v17, "prevValue\\1":Ljava/lang/Object;
    const/16 v16, 0x0

    move-object/from16 v18, v17

    .end local v17    # "prevValue\\1":Ljava/lang/Object;
    .local v18, "prevValue\\1":Ljava/lang/Object;
    const/16 v17, 0x0

    move-object/from16 v19, v18

    .end local v18    # "prevValue\\1":Ljava/lang/Object;
    .local v19, "prevValue\\1":Ljava/lang/Object;
    const/16 v18, 0x0

    move-object/from16 v20, v19

    .end local v19    # "prevValue\\1":Ljava/lang/Object;
    .local v20, "prevValue\\1":Ljava/lang/Object;
    const/16 v19, 0x0

    move-object/from16 v21, v20

    .end local v20    # "prevValue\\1":Ljava/lang/Object;
    .local v21, "prevValue\\1":Ljava/lang/Object;
    const/16 v20, 0x0

    move-object/from16 v22, v21

    .end local v21    # "prevValue\\1":Ljava/lang/Object;
    .local v22, "prevValue\\1":Ljava/lang/Object;
    const/16 v21, 0x0

    move-object/from16 v23, v22

    .end local v22    # "prevValue\\1":Ljava/lang/Object;
    .local v23, "prevValue\\1":Ljava/lang/Object;
    const/16 v22, 0x0

    move-object/from16 v29, v23

    .end local v23    # "prevValue\\1":Ljava/lang/Object;
    .local v29, "prevValue\\1":Ljava/lang/Object;
    const/16 v23, 0x0

    move-object v0, v1

    move-object/from16 v1, v27

    move-object/from16 v54, v29

    .end local v27    # "state\\2":Lcom/example/ui/PandalUiState;
    .end local v29    # "prevValue\\1":Ljava/lang/Object;
    .local v0, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v1, "state\\2":Lcom/example/ui/PandalUiState;
    .local v54, "prevValue\\1":Ljava/lang/Object;
    invoke-static/range {v1 .. v25}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v2

    .end local v9    # "targetPandalId\\2":Ljava/lang/String;
    .end local v28    # "targetZone\\2":Lcom/example/data/ZoneSection;
    goto :goto_5

    .line 149
    .end local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v54    # "prevValue\\1":Ljava/lang/Object;
    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .restart local v2    # "prevValue\\1":Ljava/lang/Object;
    .restart local v27    # "state\\2":Lcom/example/ui/PandalUiState;
    :cond_9
    move-object v0, v1

    move-object/from16 v54, v2

    move-object/from16 v1, v27

    .end local v2    # "prevValue\\1":Ljava/lang/Object;
    .end local v27    # "state\\2":Lcom/example/ui/PandalUiState;
    .restart local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v1, "state\\2":Lcom/example/ui/PandalUiState;
    .restart local v54    # "prevValue\\1":Ljava/lang/Object;
    invoke-interface {v13, v10}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 150
    const v50, 0x1ffbff

    const/16 v51, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    move-object/from16 v39, v13

    .end local v1    # "state\\2":Lcom/example/ui/PandalUiState;
    .end local v13    # "current\\2":Ljava/util/Set;
    .restart local v27    # "state\\2":Lcom/example/ui/PandalUiState;
    .local v39, "current\\2":Ljava/util/Set;
    invoke-static/range {v27 .. v51}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v2

    .line 151
    .end local v27    # "state\\2":Lcom/example/ui/PandalUiState;
    .end local v39    # "current\\2":Ljava/util/Set;
    .restart local v1    # "state\\2":Lcom/example/ui/PandalUiState;
    .restart local v13    # "current\\2":Ljava/util/Set;
    :goto_5
    nop

    .line 319
    .end local v1    # "state\\2":Lcom/example/ui/PandalUiState;
    .end local v13    # "current\\2":Ljava/util/Set;
    .end local v52    # "$i$a$-update-PandalViewModel$toggleZoneExpansion$1\\2\\319\\0":I
    .end local v53    # "willExpand\\2":Z
    nop

    .line 324
    .local v2, "nextValue\\1":Ljava/lang/Object;
    move-object/from16 v3, v54

    .end local v54    # "prevValue\\1":Ljava/lang/Object;
    .restart local v3    # "prevValue\\1":Ljava/lang/Object;
    invoke-interface {v0, v3, v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 325
    nop

    .line 153
    .end local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v2    # "nextValue\\1":Ljava/lang/Object;
    .end local v3    # "prevValue\\1":Ljava/lang/Object;
    .end local v26    # "$i$f$update\\1\\130":I
    return-void

    .line 324
    .restart local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .restart local v2    # "nextValue\\1":Ljava/lang/Object;
    .restart local v3    # "prevValue\\1":Ljava/lang/Object;
    .restart local v26    # "$i$f$update\\1\\130":I
    :cond_a
    move-object v1, v0

    move-object/from16 v0, p0

    goto/16 :goto_0
.end method

.method public final unlockTheme2026QuickSlot()Z
    .locals 31

    .line 67
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/example/ui/PandalUiState;

    invoke-virtual {v1}, Lcom/example/ui/PandalUiState;->isTheme2026QuickSlotUnlocked()Z

    move-result v1

    .line 68
    .local v1, "wasAlreadyUnlocked":Z
    if-nez v1, :cond_1

    .line 69
    iget-object v2, v0, Lcom/example/ui/PandalViewModel;->prefs:Lcom/example/data/PandalPreferences;

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Lcom/example/data/PandalPreferences;->setTheme2026QuickSlotUnlocked(Z)V

    .line 70
    iget-object v2, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v2, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v3, 0x0

    .line 272
    .local v3, "$i$f$update\\1\\70":I
    :cond_0
    nop

    .line 273
    invoke-interface {v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v4

    .line 274
    .local v4, "prevValue\\1":Ljava/lang/Object;
    move-object v5, v4

    check-cast v5, Lcom/example/ui/PandalUiState;

    .local v5, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v30, 0x0

    .line 70
    .local v30, "$i$a$-update-PandalViewModel$unlockTheme2026QuickSlot$1\\2\\274\\0":I
    const v28, 0xfffff

    const/16 v29, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x1

    invoke-static/range {v5 .. v29}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v5

    .line 274
    .end local v5    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v30    # "$i$a$-update-PandalViewModel$unlockTheme2026QuickSlot$1\\2\\274\\0":I
    nop

    .line 275
    .local v5, "nextValue\\1":Ljava/lang/Object;
    invoke-interface {v2, v4, v5}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    .line 276
    nop

    .line 72
    .end local v2    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v3    # "$i$f$update\\1\\70":I
    .end local v4    # "prevValue\\1":Ljava/lang/Object;
    .end local v5    # "nextValue\\1":Ljava/lang/Object;
    :cond_1
    xor-int/lit8 v2, v1, 0x1

    return v2
.end method

.method public final updateFilterStatus(Lcom/example/ui/FilterStatus;)V
    .locals 31
    .param p1, "status"    # Lcom/example/ui/FilterStatus;

    const-string v0, "status"

    move-object/from16 v4, p1

    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v26, 0x0

    .line 287
    .local v26, "$i$f$update\\1\\88":I
    :goto_0
    nop

    .line 288
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v2

    .line 289
    .local v2, "prevValue\\1":Ljava/lang/Object;
    move-object v3, v1

    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v3, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    move-object v1, v2

    check-cast v1, Lcom/example/ui/PandalUiState;

    .local v1, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v27, 0x0

    .line 88
    .local v27, "$i$a$-update-PandalViewModel$updateFilterStatus$1\\2\\289\\0":I
    const v24, 0x1ffffb

    const/16 v25, 0x0

    move-object v5, v2

    .end local v2    # "prevValue\\1":Ljava/lang/Object;
    .local v5, "prevValue\\1":Ljava/lang/Object;
    const/4 v2, 0x0

    move-object v6, v3

    .end local v3    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v6, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v3, 0x0

    move-object v7, v5

    .end local v5    # "prevValue\\1":Ljava/lang/Object;
    .local v7, "prevValue\\1":Ljava/lang/Object;
    const/4 v5, 0x0

    move-object v8, v6

    .end local v6    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v8, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v6, 0x0

    move-object v9, v7

    .end local v7    # "prevValue\\1":Ljava/lang/Object;
    .local v9, "prevValue\\1":Ljava/lang/Object;
    const/4 v7, 0x0

    move-object v10, v8

    .end local v8    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v10, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v8, 0x0

    move-object v11, v9

    .end local v9    # "prevValue\\1":Ljava/lang/Object;
    .local v11, "prevValue\\1":Ljava/lang/Object;
    const/4 v9, 0x0

    move-object v12, v10

    .end local v10    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v12, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v10, 0x0

    move-object v14, v11

    move-object v13, v12

    .end local v11    # "prevValue\\1":Ljava/lang/Object;
    .end local v12    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v13, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v14, "prevValue\\1":Ljava/lang/Object;
    const-wide/16 v11, 0x0

    move-object v15, v13

    .end local v13    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v15, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v13, 0x0

    move-object/from16 v16, v14

    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .local v16, "prevValue\\1":Ljava/lang/Object;
    const/4 v14, 0x0

    move-object/from16 v17, v15

    .end local v15    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v17, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v15, 0x0

    move-object/from16 v18, v16

    .end local v16    # "prevValue\\1":Ljava/lang/Object;
    .local v18, "prevValue\\1":Ljava/lang/Object;
    const/16 v16, 0x0

    move-object/from16 v19, v17

    .end local v17    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v19, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v17, 0x0

    move-object/from16 v20, v18

    .end local v18    # "prevValue\\1":Ljava/lang/Object;
    .local v20, "prevValue\\1":Ljava/lang/Object;
    const/16 v18, 0x0

    move-object/from16 v21, v19

    .end local v19    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v21, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v19, 0x0

    move-object/from16 v22, v20

    .end local v20    # "prevValue\\1":Ljava/lang/Object;
    .local v22, "prevValue\\1":Ljava/lang/Object;
    const/16 v20, 0x0

    move-object/from16 v23, v21

    .end local v21    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v23, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v21, 0x0

    move-object/from16 v28, v22

    .end local v22    # "prevValue\\1":Ljava/lang/Object;
    .local v28, "prevValue\\1":Ljava/lang/Object;
    const/16 v22, 0x0

    move-object/from16 v29, v23

    .end local v23    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v29, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v23, 0x0

    move-object/from16 v30, v28

    move-object/from16 v0, v29

    .end local v28    # "prevValue\\1":Ljava/lang/Object;
    .end local v29    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v0, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v30, "prevValue\\1":Ljava/lang/Object;
    invoke-static/range {v1 .. v25}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v1

    .line 289
    .end local v1    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v27    # "$i$a$-update-PandalViewModel$updateFilterStatus$1\\2\\289\\0":I
    nop

    .line 290
    .local v1, "nextValue\\1":Ljava/lang/Object;
    move-object/from16 v14, v30

    .end local v30    # "prevValue\\1":Ljava/lang/Object;
    .restart local v14    # "prevValue\\1":Ljava/lang/Object;
    invoke-interface {v0, v14, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 291
    nop

    .line 89
    .end local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v1    # "nextValue\\1":Ljava/lang/Object;
    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .end local v26    # "$i$f$update\\1\\88":I
    return-void

    .line 290
    .restart local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .restart local v1    # "nextValue\\1":Ljava/lang/Object;
    .restart local v14    # "prevValue\\1":Ljava/lang/Object;
    .restart local v26    # "$i$f$update\\1\\88":I
    :cond_0
    move-object/from16 v4, p1

    move-object v1, v0

    move-object/from16 v0, p0

    goto :goto_0
.end method

.method public final updateSearchQuery(Ljava/lang/String;)V
    .locals 31
    .param p1, "query"    # Ljava/lang/String;

    const-string v0, "query"

    move-object/from16 v3, p1

    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/PandalViewModel;->_uiState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .local v1, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v26, 0x0

    .line 282
    .local v26, "$i$f$update\\1\\84":I
    :goto_0
    nop

    .line 283
    invoke-interface {v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->getValue()Ljava/lang/Object;

    move-result-object v2

    .line 284
    .local v2, "prevValue\\1":Ljava/lang/Object;
    move-object v4, v1

    .end local v1    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v4, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    move-object v1, v2

    check-cast v1, Lcom/example/ui/PandalUiState;

    .local v1, "it\\2":Lcom/example/ui/PandalUiState;
    const/16 v27, 0x0

    .line 84
    .local v27, "$i$a$-update-PandalViewModel$updateSearchQuery$1\\2\\284\\0":I
    const v24, 0x1ffffd

    const/16 v25, 0x0

    move-object v5, v2

    .end local v2    # "prevValue\\1":Ljava/lang/Object;
    .local v5, "prevValue\\1":Ljava/lang/Object;
    const/4 v2, 0x0

    move-object v6, v4

    .end local v4    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v6, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v4, 0x0

    move-object v7, v5

    .end local v5    # "prevValue\\1":Ljava/lang/Object;
    .local v7, "prevValue\\1":Ljava/lang/Object;
    const/4 v5, 0x0

    move-object v8, v6

    .end local v6    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v8, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v6, 0x0

    move-object v9, v7

    .end local v7    # "prevValue\\1":Ljava/lang/Object;
    .local v9, "prevValue\\1":Ljava/lang/Object;
    const/4 v7, 0x0

    move-object v10, v8

    .end local v8    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v10, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v8, 0x0

    move-object v11, v9

    .end local v9    # "prevValue\\1":Ljava/lang/Object;
    .local v11, "prevValue\\1":Ljava/lang/Object;
    const/4 v9, 0x0

    move-object v12, v10

    .end local v10    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v12, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v10, 0x0

    move-object v14, v11

    move-object v13, v12

    .end local v11    # "prevValue\\1":Ljava/lang/Object;
    .end local v12    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v13, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v14, "prevValue\\1":Ljava/lang/Object;
    const-wide/16 v11, 0x0

    move-object v15, v13

    .end local v13    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v15, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v13, 0x0

    move-object/from16 v16, v14

    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .local v16, "prevValue\\1":Ljava/lang/Object;
    const/4 v14, 0x0

    move-object/from16 v17, v15

    .end local v15    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v17, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/4 v15, 0x0

    move-object/from16 v18, v16

    .end local v16    # "prevValue\\1":Ljava/lang/Object;
    .local v18, "prevValue\\1":Ljava/lang/Object;
    const/16 v16, 0x0

    move-object/from16 v19, v17

    .end local v17    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v19, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v17, 0x0

    move-object/from16 v20, v18

    .end local v18    # "prevValue\\1":Ljava/lang/Object;
    .local v20, "prevValue\\1":Ljava/lang/Object;
    const/16 v18, 0x0

    move-object/from16 v21, v19

    .end local v19    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v21, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v19, 0x0

    move-object/from16 v22, v20

    .end local v20    # "prevValue\\1":Ljava/lang/Object;
    .local v22, "prevValue\\1":Ljava/lang/Object;
    const/16 v20, 0x0

    move-object/from16 v23, v21

    .end local v21    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v23, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v21, 0x0

    move-object/from16 v28, v22

    .end local v22    # "prevValue\\1":Ljava/lang/Object;
    .local v28, "prevValue\\1":Ljava/lang/Object;
    const/16 v22, 0x0

    move-object/from16 v29, v23

    .end local v23    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v29, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    const/16 v23, 0x0

    move-object/from16 v30, v28

    move-object/from16 v0, v29

    .end local v28    # "prevValue\\1":Ljava/lang/Object;
    .end local v29    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v0, "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .local v30, "prevValue\\1":Ljava/lang/Object;
    invoke-static/range {v1 .. v25}, Lcom/example/ui/PandalUiState;->copy$default(Lcom/example/ui/PandalUiState;Lcom/example/data/TrailType;Ljava/lang/String;Lcom/example/ui/FilterStatus;ZLjava/util/Set;Ljava/util/Set;Lcom/example/data/PandalItem;Ljava/lang/String;Ljava/lang/String;JLjava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZLcom/example/data/PandalItem;ZZLcom/example/ui/components/SettingsSubPage;ZILjava/lang/Object;)Lcom/example/ui/PandalUiState;

    move-result-object v1

    .line 284
    .end local v1    # "it\\2":Lcom/example/ui/PandalUiState;
    .end local v27    # "$i$a$-update-PandalViewModel$updateSearchQuery$1\\2\\284\\0":I
    nop

    .line 285
    .local v1, "nextValue\\1":Ljava/lang/Object;
    move-object/from16 v14, v30

    .end local v30    # "prevValue\\1":Ljava/lang/Object;
    .restart local v14    # "prevValue\\1":Ljava/lang/Object;
    invoke-interface {v0, v14, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 286
    nop

    .line 85
    .end local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .end local v1    # "nextValue\\1":Ljava/lang/Object;
    .end local v14    # "prevValue\\1":Ljava/lang/Object;
    .end local v26    # "$i$f$update\\1\\84":I
    return-void

    .line 285
    .restart local v0    # "$this$update\\1":Lkotlinx/coroutines/flow/MutableStateFlow;
    .restart local v1    # "nextValue\\1":Ljava/lang/Object;
    .restart local v14    # "prevValue\\1":Ljava/lang/Object;
    .restart local v26    # "$i$f$update\\1\\84":I
    :cond_0
    move-object/from16 v3, p1

    move-object v1, v0

    move-object/from16 v0, p0

    goto :goto_0
.end method
