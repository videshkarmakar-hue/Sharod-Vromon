.class public final Lcom/example/data/update/UpdateManager;
.super Ljava/lang/Object;
.source "UpdateManager.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0018\u0010\u001f\u001a\u00020 2\u0008\u0008\u0002\u0010!\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\"J\u0012\u0010%\u001a\u0004\u0018\u00010\u000b2\u0006\u0010&\u001a\u00020\'H\u0002J\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020)J\u0008\u0010-\u001a\u0004\u0018\u00010.J\u0006\u0010/\u001a\u00020 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0086D\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0086D\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\rR\u0014\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0018\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u0018\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u001a\u00a8\u00060"
    }
    d2 = {
        "Lcom/example/data/update/UpdateManager;",
        "",
        "context",
        "Landroid/content/Context;",
        "repository",
        "Lcom/example/data/update/UpdateRepository;",
        "httpClient",
        "Lokhttp3/OkHttpClient;",
        "<init>",
        "(Landroid/content/Context;Lcom/example/data/update/UpdateRepository;Lokhttp3/OkHttpClient;)V",
        "currentVersionName",
        "",
        "getCurrentVersionName",
        "()Ljava/lang/String;",
        "currentVersionCode",
        "",
        "getCurrentVersionCode",
        "()J",
        "packageName",
        "getPackageName",
        "_checkState",
        "Lkotlinx/coroutines/flow/MutableStateFlow;",
        "Lcom/example/data/update/UpdateCheckState;",
        "checkState",
        "Lkotlinx/coroutines/flow/StateFlow;",
        "getCheckState",
        "()Lkotlinx/coroutines/flow/StateFlow;",
        "_downloadState",
        "Lcom/example/data/update/UpdateDownloadState;",
        "downloadState",
        "getDownloadState",
        "checkForUpdates",
        "",
        "url",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "downloadUpdate",
        "downloadUrl",
        "validateApk",
        "apkFile",
        "Ljava/io/File;",
        "launchInstaller",
        "",
        "apkUri",
        "Landroid/net/Uri;",
        "canRequestPackageInstalls",
        "getManageUnknownAppSourcesIntent",
        "Landroid/content/Intent;",
        "resetStates",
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
.field private final _checkState:Lkotlinx/coroutines/flow/MutableStateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/MutableStateFlow<",
            "Lcom/example/data/update/UpdateCheckState;",
            ">;"
        }
    .end annotation
.end field

.field private final _downloadState:Lkotlinx/coroutines/flow/MutableStateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/MutableStateFlow<",
            "Lcom/example/data/update/UpdateDownloadState;",
            ">;"
        }
    .end annotation
.end field

.field private final checkState:Lkotlinx/coroutines/flow/StateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/example/data/update/UpdateCheckState;",
            ">;"
        }
    .end annotation
.end field

.field private final context:Landroid/content/Context;

.field private final currentVersionCode:J

.field private final currentVersionName:Ljava/lang/String;

.field private final downloadState:Lkotlinx/coroutines/flow/StateFlow;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/example/data/update/UpdateDownloadState;",
            ">;"
        }
    .end annotation
.end field

.field private final httpClient:Lokhttp3/OkHttpClient;

.field private final packageName:Ljava/lang/String;

.field private final repository:Lcom/example/data/update/UpdateRepository;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x8

    sput v0, Lcom/example/data/update/UpdateManager;->$stable:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/example/data/update/UpdateRepository;Lokhttp3/OkHttpClient;)V
    .locals 6
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "repository"    # Lcom/example/data/update/UpdateRepository;
    .param p3, "httpClient"    # Lokhttp3/OkHttpClient;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "repository"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "httpClient"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    iput-object p1, p0, Lcom/example/data/update/UpdateManager;->context:Landroid/content/Context;

    .line 28
    iput-object p2, p0, Lcom/example/data/update/UpdateManager;->repository:Lcom/example/data/update/UpdateRepository;

    .line 29
    iput-object p3, p0, Lcom/example/data/update/UpdateManager;->httpClient:Lokhttp3/OkHttpClient;

    .line 36
    # Read the installed version at runtime: the build's own versionCode can never
    # drift from the APK that is actually installed, which is what made earlier
    # releases offer an update, download it, reject it as "not newer" and loop.
    const-string v0, "V5.1.1.3"

    const-wide/16 v2, 0x13f9


    :try_start_um
    iget-object v1, p0, Lcom/example/data/update/UpdateManager;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    iget-object v4, p0, Lcom/example/data/update/UpdateManager;->context:Landroid/content/Context;

    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    invoke-virtual {v1, v4, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v1

    iget-object v4, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    if-eqz v4, :cond_um_name

    move-object v0, v4

    :cond_um_name
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1c

    if-lt v4, v5, :cond_um_legacy

    invoke-virtual {v1}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    move-result-wide v4

    move-wide v2, v4

    goto :cond_um_version_done

    :cond_um_legacy
    iget v4, v1, Landroid/content/pm/PackageInfo;->versionCode:I

    int-to-long v4, v4

    move-wide v2, v4

    :cond_um_version_done
    :try_end_um
    .catch Ljava/lang/Exception; {:try_start_um .. :try_end_um} :catch_um

    :catch_um
    .line 36
    iput-object v0, p0, Lcom/example/data/update/UpdateManager;->currentVersionName:Ljava/lang/String;

    .line 37
    iput-wide v2, p0, Lcom/example/data/update/UpdateManager;->currentVersionCode:J

    .line 38
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "getPackageName(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/example/data/update/UpdateManager;->packageName:Ljava/lang/String;

    .line 40
    sget-object v0, Lcom/example/data/update/UpdateCheckState$Idle;->INSTANCE:Lcom/example/data/update/UpdateCheckState$Idle;

    invoke-static {v0}, Lkotlinx/coroutines/flow/StateFlowKt;->MutableStateFlow(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    iput-object v0, p0, Lcom/example/data/update/UpdateManager;->_checkState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .line 41
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->_checkState:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-static {v0}, Lkotlinx/coroutines/flow/FlowKt;->asStateFlow(Lkotlinx/coroutines/flow/MutableStateFlow;)Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v0

    iput-object v0, p0, Lcom/example/data/update/UpdateManager;->checkState:Lkotlinx/coroutines/flow/StateFlow;

    .line 43
    sget-object v0, Lcom/example/data/update/UpdateDownloadState$Idle;->INSTANCE:Lcom/example/data/update/UpdateDownloadState$Idle;

    invoke-static {v0}, Lkotlinx/coroutines/flow/StateFlowKt;->MutableStateFlow(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    iput-object v0, p0, Lcom/example/data/update/UpdateManager;->_downloadState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .line 44
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->_downloadState:Lkotlinx/coroutines/flow/MutableStateFlow;

    invoke-static {v0}, Lkotlinx/coroutines/flow/FlowKt;->asStateFlow(Lkotlinx/coroutines/flow/MutableStateFlow;)Lkotlinx/coroutines/flow/StateFlow;

    move-result-object v0

    iput-object v0, p0, Lcom/example/data/update/UpdateManager;->downloadState:Lkotlinx/coroutines/flow/StateFlow;

    .line 26
    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lcom/example/data/update/UpdateRepository;Lokhttp3/OkHttpClient;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 2

    .line 26
    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x1

    if-eqz p5, :cond_0

    .line 28
    new-instance p2, Lcom/example/data/update/UpdateRepository;

    const/4 p5, 0x0

    invoke-direct {p2, p5, v0, p5}, Lcom/example/data/update/UpdateRepository;-><init>(Lokhttp3/OkHttpClient;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 26
    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    .line 33
    nop

    .line 29
    new-instance p3, Lokhttp3/OkHttpClient$Builder;

    invoke-direct {p3}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 30
    const-wide/16 p4, 0xf

    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p3, p4, p5, v1}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    move-result-object p3

    .line 31
    const-wide/16 p4, 0x3c

    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p3, p4, p5, v1}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    move-result-object p3

    .line 32
    invoke-virtual {p3, v0}, Lokhttp3/OkHttpClient$Builder;->followRedirects(Z)Lokhttp3/OkHttpClient$Builder;

    move-result-object p3

    .line 33
    invoke-virtual {p3}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    move-result-object p3

    .line 26
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/example/data/update/UpdateManager;-><init>(Landroid/content/Context;Lcom/example/data/update/UpdateRepository;Lokhttp3/OkHttpClient;)V

    .line 34
    return-void
.end method

.method public static final synthetic access$getContext$p(Lcom/example/data/update/UpdateManager;)Landroid/content/Context;
    .locals 1
    .param p0, "$this"    # Lcom/example/data/update/UpdateManager;

    .line 26
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->context:Landroid/content/Context;

    return-object v0
.end method

.method public static final synthetic access$getHttpClient$p(Lcom/example/data/update/UpdateManager;)Lokhttp3/OkHttpClient;
    .locals 1
    .param p0, "$this"    # Lcom/example/data/update/UpdateManager;

    .line 26
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->httpClient:Lokhttp3/OkHttpClient;

    return-object v0
.end method

.method public static final synthetic access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;
    .locals 1
    .param p0, "$this"    # Lcom/example/data/update/UpdateManager;

    .line 26
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->_downloadState:Lkotlinx/coroutines/flow/MutableStateFlow;

    return-object v0
.end method

.method public static final synthetic access$validateApk(Lcom/example/data/update/UpdateManager;Ljava/io/File;)Ljava/lang/String;
    .locals 1
    .param p0, "$this"    # Lcom/example/data/update/UpdateManager;
    .param p1, "apkFile"    # Ljava/io/File;

    .line 26
    invoke-direct {p0, p1}, Lcom/example/data/update/UpdateManager;->validateApk(Ljava/io/File;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic checkForUpdates$default(Lcom/example/data/update/UpdateManager;Ljava/lang/String;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 49
    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    sget-object p1, Lcom/example/data/update/UpdateConfig;->INSTANCE:Lcom/example/data/update/UpdateConfig;

    invoke-virtual {p1}, Lcom/example/data/update/UpdateConfig;->getUPDATE_MANIFEST_URL()Ljava/lang/String;

    move-result-object p1

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/example/data/update/UpdateManager;->checkForUpdates(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final validateApk(Ljava/io/File;)Ljava/lang/String;
    .locals 7
    .param p1, "apkFile"    # Ljava/io/File;

    .line 218
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Ljava/io/File;->length()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-gtz v0, :cond_0

    goto/16 :goto_1

    .line 222
    :cond_0
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 223
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    .line 224
    nop

    .line 222
    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getPackageArchiveInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    if-nez v0, :cond_1

    .line 225
    const-string v0, "The downloaded update file is invalid."

    return-object v0

    .line 228
    .local v0, "packageInfo":Landroid/content/pm/PackageInfo;
    :cond_1
    iget-object v1, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    iget-object v2, p0, Lcom/example/data/update/UpdateManager;->context:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    .line 229
    iget-object v1, p0, Lcom/example/data/update/UpdateManager;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Package identity mismatch: Expected "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, ", got "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    return-object v1

    .line 232
    :cond_2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-lt v1, v2, :cond_3

    .line 233
    invoke-virtual {v0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    move-result-wide v1

    goto :goto_0

    .line 235
    :cond_3
    iget v1, v0, Landroid/content/pm/PackageInfo;->versionCode:I

    int-to-long v1, v1

    .line 232
    :goto_0
    nop

    .line 238
    .local v1, "apkVersionCode":J
    iget-wide v3, p0, Lcom/example/data/update/UpdateManager;->currentVersionCode:J

    cmp-long v3, v1, v3

    if-gtz v3, :cond_4

    .line 239
    iget-wide v3, p0, Lcom/example/data/update/UpdateManager;->currentVersionCode:J

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "The downloaded APK version ("

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, ") is not newer than current ("

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, ")."

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    return-object v3

    .line 242
    :cond_4
    const/4 v3, 0x0

    return-object v3

    .line 219
    .end local v0    # "packageInfo":Landroid/content/pm/PackageInfo;
    .end local v1    # "apkVersionCode":J
    :cond_5
    :goto_1
    const-string v0, "The downloaded update file is missing or empty."

    return-object v0
.end method


# virtual methods
.method public final canRequestPackageInstalls()Z
    .locals 2

    .line 266
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    .line 267
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/pm/PackageManager;->canRequestPackageInstalls()Z

    move-result v0

    goto :goto_0

    .line 269
    :cond_0
    const/4 v0, 0x1

    .line 266
    :goto_0
    return v0
.end method

.method public final checkForUpdates(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .param p1, "url"    # Ljava/lang/String;
    .param p2, "$completion"    # Lkotlin/coroutines/Continuation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/example/data/update/UpdateManager$checkForUpdates$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/example/data/update/UpdateManager$checkForUpdates$1;

    iget v1, v0, Lcom/example/data/update/UpdateManager$checkForUpdates$1;->label:I

    const/high16 v2, -0x80000000

    and-int/2addr v1, v2

    if-eqz v1, :cond_0

    iget v1, v0, Lcom/example/data/update/UpdateManager$checkForUpdates$1;->label:I

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/example/data/update/UpdateManager$checkForUpdates$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/example/data/update/UpdateManager$checkForUpdates$1;

    invoke-direct {v0, p0, p2}, Lcom/example/data/update/UpdateManager$checkForUpdates$1;-><init>(Lcom/example/data/update/UpdateManager;Lkotlin/coroutines/Continuation;)V

    .local v0, "$continuation":Lkotlin/coroutines/Continuation;
    :goto_0
    iget-object v1, v0, Lcom/example/data/update/UpdateManager$checkForUpdates$1;->result:Ljava/lang/Object;

    .local v1, "$result":Ljava/lang/Object;
    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v2

    .line 49
    iget v3, v0, Lcom/example/data/update/UpdateManager$checkForUpdates$1;->label:I

    packed-switch v3, :pswitch_data_0

    .end local v0    # "$continuation":Lkotlin/coroutines/Continuation;
    .end local v1    # "$result":Ljava/lang/Object;
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .restart local v0    # "$continuation":Lkotlin/coroutines/Continuation;
    .restart local v1    # "$result":Ljava/lang/Object;
    :pswitch_0
    iget-object v2, v0, Lcom/example/data/update/UpdateManager$checkForUpdates$1;->L$0:Ljava/lang/Object;

    move-object p1, v2

    check-cast p1, Ljava/lang/String;

    :try_start_0
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    move-object v2, v1

    check-cast v2, Lkotlin/Result;

    invoke-virtual {v2}, Lkotlin/Result;->unbox-impl()Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :pswitch_1
    invoke-static {v1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 50
    iget-object v3, p0, Lcom/example/data/update/UpdateManager;->_checkState:Lkotlinx/coroutines/flow/MutableStateFlow;

    sget-object v4, Lcom/example/data/update/UpdateCheckState$Checking;->INSTANCE:Lcom/example/data/update/UpdateCheckState$Checking;

    invoke-interface {v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 51
    nop

    .line 52
    :try_start_1
    iget-object v3, p0, Lcom/example/data/update/UpdateManager;->repository:Lcom/example/data/update/UpdateRepository;

    invoke-static {p1}, Lkotlin/coroutines/jvm/internal/SpillingKt;->nullOutSpilledVariable(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    iput-object v4, v0, Lcom/example/data/update/UpdateManager$checkForUpdates$1;->L$0:Ljava/lang/Object;

    const/4 v4, 0x1

    iput v4, v0, Lcom/example/data/update/UpdateManager$checkForUpdates$1;->label:I

    invoke-virtual {v3, p1, v0}, Lcom/example/data/update/UpdateRepository;->fetchUpdateManifest-gIAlu-s(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v2, :cond_1

    .line 49
    return-object v2

    .line 52
    :cond_1
    move-object v2, v3

    :goto_1
    nop

    .line 53
    .local v2, "result":Ljava/lang/Object;
    invoke-static {v2}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v3

    if-nez v3, :cond_3

    move-object v3, v2

    check-cast v3, Lcom/example/data/update/UpdateManifest;

    .local v3, "manifest\\1":Lcom/example/data/update/UpdateManifest;
    const/4 v4, 0x0

    .line 55
    .local v4, "$i$a$-fold-UpdateManager$checkForUpdates$2\\1\\53\\0":I
    invoke-virtual {v3}, Lcom/example/data/update/UpdateManifest;->getVersionCode()J

    move-result-wide v5

    iget-wide v7, p0, Lcom/example/data/update/UpdateManager;->currentVersionCode:J
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    cmp-long v5, v5, v7

    .line 62
    iget-object v6, p0, Lcom/example/data/update/UpdateManager;->_checkState:Lkotlinx/coroutines/flow/MutableStateFlow;

    .line 55
    if-lez v5, :cond_2

    .line 56
    :try_start_2
    new-instance v5, Lcom/example/data/update/UpdateCheckState$UpdateAvailable;

    .line 57
    nop

    .line 58
    iget-object v7, p0, Lcom/example/data/update/UpdateManager;->currentVersionName:Ljava/lang/String;

    .line 59
    iget-wide v8, p0, Lcom/example/data/update/UpdateManager;->currentVersionCode:J

    .line 56
    invoke-direct {v5, v3, v7, v8, v9}, Lcom/example/data/update/UpdateCheckState$UpdateAvailable;-><init>(Lcom/example/data/update/UpdateManifest;Ljava/lang/String;J)V

    invoke-interface {v6, v5}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    goto :goto_2

    .line 62
    :cond_2
    new-instance v5, Lcom/example/data/update/UpdateCheckState$UpToDate;

    .line 63
    iget-object v7, p0, Lcom/example/data/update/UpdateManager;->currentVersionName:Ljava/lang/String;

    .line 64
    iget-wide v8, p0, Lcom/example/data/update/UpdateManager;->currentVersionCode:J

    .line 62
    invoke-direct {v5, v7, v8, v9}, Lcom/example/data/update/UpdateCheckState$UpToDate;-><init>(Ljava/lang/String;J)V

    invoke-interface {v6, v5}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 67
    :goto_2
    nop

    .line 53
    .end local v3    # "manifest\\1":Lcom/example/data/update/UpdateManifest;
    .end local v4    # "$i$a$-fold-UpdateManager$checkForUpdates$2\\1\\53\\0":I
    goto :goto_3

    .local v3, "error\\2":Ljava/lang/Throwable;
    :cond_3
    const/4 v4, 0x0

    .line 69
    .local v4, "$i$a$-fold-UpdateManager$checkForUpdates$3\\2\\53\\0":I
    iget-object v5, p0, Lcom/example/data/update/UpdateManager;->_checkState:Lkotlinx/coroutines/flow/MutableStateFlow;

    new-instance v6, Lcom/example/data/update/UpdateCheckState$Error;

    .line 70
    invoke-virtual {v3}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_4

    const-string v7, "Unable to check for updates. Please check your internet connection and try again."

    .line 69
    :cond_4
    invoke-direct {v6, v7}, Lcom/example/data/update/UpdateCheckState$Error;-><init>(Ljava/lang/String;)V

    invoke-interface {v5, v6}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 72
    nop

    .line 53
    .end local v3    # "error\\2":Ljava/lang/Throwable;
    .end local v4    # "$i$a$-fold-UpdateManager$checkForUpdates$3\\2\\53\\0":I
    nop

    .end local v2    # "result":Ljava/lang/Object;
    goto :goto_3

    .line 76
    :catch_0
    move-exception v2

    .line 77
    .local v2, "e":Ljava/lang/Exception;
    iget-object v3, p0, Lcom/example/data/update/UpdateManager;->_checkState:Lkotlinx/coroutines/flow/MutableStateFlow;

    new-instance v4, Lcom/example/data/update/UpdateCheckState$Error;

    .line 78
    invoke-virtual {v2}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_5

    const-string v5, "An unexpected error occurred while checking for updates."

    .line 77
    :cond_5
    invoke-direct {v4, v5}, Lcom/example/data/update/UpdateCheckState$Error;-><init>(Ljava/lang/String;)V

    invoke-interface {v3, v4}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 81
    .end local v2    # "e":Ljava/lang/Exception;
    :goto_3
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v2

    .line 74
    :catch_1
    move-exception v2

    .line 75
    .local v2, "e":Ljava/util/concurrent/CancellationException;
    throw v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final downloadUpdate(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1, "downloadUrl"    # Ljava/lang/String;
    .param p2, "$completion"    # Lkotlin/coroutines/Continuation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 86
    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object v0

    check-cast v0, Lkotlin/coroutines/CoroutineContext;

    new-instance v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, v2}, Lcom/example/data/update/UpdateManager$downloadUpdate$2;-><init>(Ljava/lang/String;Lcom/example/data/update/UpdateManager;Lkotlin/coroutines/Continuation;)V

    check-cast v1, Lkotlin/jvm/functions/Function2;

    invoke-static {v0, v1, p2}, Lkotlinx/coroutines/BuildersKt;->withContext(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_0

    return-object v0

    :cond_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 210
    return-object v0
.end method

.method public final getCheckState()Lkotlinx/coroutines/flow/StateFlow;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/example/data/update/UpdateCheckState;",
            ">;"
        }
    .end annotation

    .line 41
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->checkState:Lkotlinx/coroutines/flow/StateFlow;

    return-object v0
.end method

.method public final getCurrentVersionCode()J
    .locals 2

    .line 37
    iget-wide v0, p0, Lcom/example/data/update/UpdateManager;->currentVersionCode:J

    return-wide v0
.end method

.method public final getCurrentVersionName()Ljava/lang/String;
    .locals 1

    .line 36
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->currentVersionName:Ljava/lang/String;

    return-object v0
.end method

.method public final getDownloadState()Lkotlinx/coroutines/flow/StateFlow;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/StateFlow<",
            "Lcom/example/data/update/UpdateDownloadState;",
            ">;"
        }
    .end annotation

    .line 44
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->downloadState:Lkotlinx/coroutines/flow/StateFlow;

    return-object v0
.end method

.method public final getManageUnknownAppSourcesIntent()Landroid/content/Intent;
    .locals 6

    .line 277
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    .line 278
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.settings.MANAGE_UNKNOWN_APP_SOURCES"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    move-object v1, v0

    .local v1, "$this$getManageUnknownAppSourcesIntent_u24lambda_u243\\1":Landroid/content/Intent;
    const/4 v2, 0x0

    .line 279
    .local v2, "$i$a$-apply-UpdateManager$getManageUnknownAppSourcesIntent$1\\1\\278\\0":I
    iget-object v3, p0, Lcom/example/data/update/UpdateManager;->context:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "package:"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 280
    const/high16 v3, 0x10000000

    invoke-virtual {v1, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 281
    nop

    .line 278
    .end local v1    # "$this$getManageUnknownAppSourcesIntent_u24lambda_u243\\1":Landroid/content/Intent;
    .end local v2    # "$i$a$-apply-UpdateManager$getManageUnknownAppSourcesIntent$1\\1\\278\\0":I
    goto :goto_0

    .line 283
    :cond_0
    const/4 v0, 0x0

    .line 277
    :goto_0
    return-object v0
.end method

.method public final getPackageName()Ljava/lang/String;
    .locals 1

    .line 38
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->packageName:Ljava/lang/String;

    return-object v0
.end method

.method public final launchInstaller(Landroid/net/Uri;)Z
    .locals 5
    .param p1, "apkUri"    # Landroid/net/Uri;

    const-string v0, "apkUri"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 249
    nop

    .line 250
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    move-object v1, v0

    .local v1, "$this$launchInstaller_u24lambda_u242\\1":Landroid/content/Intent;
    const/4 v2, 0x0

    .line 251
    .local v2, "$i$a$-apply-UpdateManager$launchInstaller$installIntent$1\\1\\250\\0":I
    const-string v3, "application/vnd.android.package-archive"

    invoke-virtual {v1, p1, v3}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 252
    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 253
    const/high16 v4, 0x10000000

    invoke-virtual {v1, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 254
    nop

    .line 250
    .end local v1    # "$this$launchInstaller_u24lambda_u242\\1":Landroid/content/Intent;
    .end local v2    # "$i$a$-apply-UpdateManager$launchInstaller$installIntent$1\\1\\250\\0":I
    nop

    .line 255
    .local v0, "installIntent":Landroid/content/Intent;
    iget-object v1, p0, Lcom/example/data/update/UpdateManager;->context:Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 256
    nop

    .end local v0    # "installIntent":Landroid/content/Intent;
    goto :goto_0

    .line 257
    :catch_0
    move-exception v0

    .line 258
    .local v0, "e":Ljava/lang/Exception;
    const/4 v3, 0x0

    .line 249
    .end local v0    # "e":Ljava/lang/Exception;
    :goto_0
    return v3
.end method

.method public final resetStates()V
    .locals 2

    .line 288
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->_checkState:Lkotlinx/coroutines/flow/MutableStateFlow;

    sget-object v1, Lcom/example/data/update/UpdateCheckState$Idle;->INSTANCE:Lcom/example/data/update/UpdateCheckState$Idle;

    invoke-interface {v0, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 289
    iget-object v0, p0, Lcom/example/data/update/UpdateManager;->_downloadState:Lkotlinx/coroutines/flow/MutableStateFlow;

    sget-object v1, Lcom/example/data/update/UpdateDownloadState$Idle;->INSTANCE:Lcom/example/data/update/UpdateDownloadState$Idle;

    invoke-interface {v0, v1}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 290
    return-void
.end method
