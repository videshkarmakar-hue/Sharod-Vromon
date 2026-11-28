.class public final Lcom/example/location/LocationTracker;
.super Ljava/lang/Object;
.source "LocationHelper.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J6\u0010\u0010\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00110\u00132\u0018\u0008\u0002\u0010\u0015\u001a\u0012\u0012\u0008\u0012\u00060\u0016j\u0002`\u0017\u0012\u0004\u0012\u00020\u00110\u0013J6\u0010\u0018\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00110\u00132\u0018\u0008\u0002\u0010\u0015\u001a\u0012\u0012\u0008\u0012\u00060\u0016j\u0002`\u0017\u0012\u0004\u0012\u00020\u00110\u0013J$\u0010\u0019\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013J\u0006\u0010\u001d\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u0008\u0010\tR\u0010\u0010\u000c\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/example/location/LocationTracker;",
        "",
        "context",
        "Landroid/content/Context;",
        "<init>",
        "(Landroid/content/Context;)V",
        "fusedLocationClient",
        "Lcom/google/android/gms/location/FusedLocationProviderClient;",
        "getFusedLocationClient",
        "()Lcom/google/android/gms/location/FusedLocationProviderClient;",
        "fusedLocationClient$delegate",
        "Lkotlin/Lazy;",
        "locationCallback",
        "Lcom/google/android/gms/location/LocationCallback;",
        "cancellationTokenSource",
        "Lcom/google/android/gms/tasks/CancellationTokenSource;",
        "getCurrentLocation",
        "",
        "onSuccess",
        "Lkotlin/Function1;",
        "Landroid/location/Location;",
        "onError",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "getLastLocation",
        "startLocationUpdates",
        "intervalMs",
        "",
        "onLocationChanged",
        "stopLocationUpdates",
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
.field private cancellationTokenSource:Lcom/google/android/gms/tasks/CancellationTokenSource;

.field private final context:Landroid/content/Context;

.field private final fusedLocationClient$delegate:Lkotlin/Lazy;

.field private locationCallback:Lcom/google/android/gms/location/LocationCallback;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x8

    sput v0, Lcom/example/location/LocationTracker;->$stable:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/location/LocationTracker;->context:Landroid/content/Context;

    .line 151
    new-instance v0, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda0;

    invoke-direct {v0, p0}, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda0;-><init>(Lcom/example/location/LocationTracker;)V

    invoke-static {v0}, Lkotlin/LazyKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, Lcom/example/location/LocationTracker;->fusedLocationClient$delegate:Lkotlin/Lazy;

    .line 150
    return-void
.end method

.method static final fusedLocationClient_delegate$lambda$0(Lcom/example/location/LocationTracker;)Lcom/google/android/gms/location/FusedLocationProviderClient;
    .locals 2
    .param p0, "this$0"    # Lcom/example/location/LocationTracker;

    .line 152
    iget-object v0, p0, Lcom/example/location/LocationTracker;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/google/android/gms/location/LocationServices;->getFusedLocationProviderClient(Landroid/content/Context;)Lcom/google/android/gms/location/FusedLocationProviderClient;

    move-result-object v0

    const-string v1, "getFusedLocationProviderClient(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public static synthetic getCurrentLocation$default(Lcom/example/location/LocationTracker;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 0

    .line 162
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 164
    new-instance p2, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda8;

    invoke-direct {p2}, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda8;-><init>()V

    .line 162
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/example/location/LocationTracker;->getCurrentLocation(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method static final getCurrentLocation$lambda$1(Ljava/lang/Exception;)Lkotlin/Unit;
    .locals 1
    .param p0, "it"    # Ljava/lang/Exception;

    const-string v0, "it"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method static final getCurrentLocation$lambda$2(Lkotlin/jvm/functions/Function1;Lcom/example/location/LocationTracker;Lkotlin/jvm/functions/Function1;Landroid/location/Location;)Lkotlin/Unit;
    .locals 1
    .param p0, "$onSuccess"    # Lkotlin/jvm/functions/Function1;
    .param p1, "this$0"    # Lcom/example/location/LocationTracker;
    .param p2, "$onError"    # Lkotlin/jvm/functions/Function1;
    .param p3, "location"    # Landroid/location/Location;

    .line 184
    if-eqz p3, :cond_0

    .line 185
    invoke-interface {p0, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 188
    :cond_0
    invoke-virtual {p1, p0, p2}, Lcom/example/location/LocationTracker;->getLastLocation(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 190
    :goto_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method static final getCurrentLocation$lambda$3(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
    .locals 0
    .param p0, "$tmp0"    # Lkotlin/jvm/functions/Function1;
    .param p1, "p0"    # Ljava/lang/Object;

    .line 183
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method static final getCurrentLocation$lambda$4(Lkotlin/jvm/functions/Function1;Ljava/lang/Exception;)V
    .locals 1
    .param p0, "$onError"    # Lkotlin/jvm/functions/Function1;
    .param p1, "exception"    # Ljava/lang/Exception;

    const-string v0, "exception"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    return-void
.end method

.method private final getFusedLocationClient()Lcom/google/android/gms/location/FusedLocationProviderClient;
    .locals 1

    .line 151
    iget-object v0, p0, Lcom/example/location/LocationTracker;->fusedLocationClient$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/location/FusedLocationProviderClient;

    return-object v0
.end method

.method public static synthetic getLastLocation$default(Lcom/example/location/LocationTracker;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 0

    .line 204
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 206
    new-instance p2, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda1;

    invoke-direct {p2}, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda1;-><init>()V

    .line 204
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/example/location/LocationTracker;->getLastLocation(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method static final getLastLocation$lambda$5(Ljava/lang/Exception;)Lkotlin/Unit;
    .locals 1
    .param p0, "it"    # Ljava/lang/Exception;

    const-string v0, "it"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method static final getLastLocation$lambda$6(Lkotlin/jvm/functions/Function1;Landroid/location/Location;)Lkotlin/Unit;
    .locals 1
    .param p0, "$onSuccess"    # Lkotlin/jvm/functions/Function1;
    .param p1, "location"    # Landroid/location/Location;

    .line 216
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method static final getLastLocation$lambda$7(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
    .locals 0
    .param p0, "$tmp0"    # Lkotlin/jvm/functions/Function1;
    .param p1, "p0"    # Ljava/lang/Object;

    .line 215
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method static final getLastLocation$lambda$8(Lkotlin/jvm/functions/Function1;Ljava/lang/Exception;)V
    .locals 1
    .param p0, "$onError"    # Lkotlin/jvm/functions/Function1;
    .param p1, "exception"    # Ljava/lang/Exception;

    const-string v0, "exception"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 219
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    return-void
.end method

.method public static synthetic startLocationUpdates$default(Lcom/example/location/LocationTracker;JLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 0

    .line 232
    and-int/lit8 p4, p4, 0x1

    if-eqz p4, :cond_0

    .line 233
    const-wide/16 p1, 0x3a98

    .line 232
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/example/location/LocationTracker;->startLocationUpdates(JLkotlin/jvm/functions/Function1;)V

    return-void
.end method


# virtual methods
.method public final getCurrentLocation(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 5
    .param p1, "onSuccess"    # Lkotlin/jvm/functions/Function1;
    .param p2, "onError"    # Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/location/Location;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Exception;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "onSuccess"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onError"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    sget-object v0, Lcom/example/location/LocationHelper;->INSTANCE:Lcom/example/location/LocationHelper;

    iget-object v1, p0, Lcom/example/location/LocationTracker;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/example/location/LocationHelper;->hasAnyLocationPermission(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 167
    new-instance v0, Ljava/lang/SecurityException;

    const-string v1, "Location permission not granted"

    invoke-direct {v0, v1}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    return-void

    .line 171
    :cond_0
    nop

    .line 172
    :try_start_0
    sget-object v0, Lcom/example/location/LocationHelper;->INSTANCE:Lcom/example/location/LocationHelper;

    iget-object v1, p0, Lcom/example/location/LocationTracker;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/example/location/LocationHelper;->hasFineLocationPermission(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 173
    const/16 v0, 0x64

    goto :goto_0

    .line 175
    :cond_1
    const/16 v0, 0x66

    .line 172
    :goto_0
    nop

    .line 178
    .local v0, "priority":I
    iget-object v1, p0, Lcom/example/location/LocationTracker;->cancellationTokenSource:Lcom/google/android/gms/tasks/CancellationTokenSource;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lcom/google/android/gms/tasks/CancellationTokenSource;->cancel()V

    .line 179
    :cond_2
    new-instance v1, Lcom/google/android/gms/tasks/CancellationTokenSource;

    invoke-direct {v1}, Lcom/google/android/gms/tasks/CancellationTokenSource;-><init>()V

    .line 180
    .local v1, "cts":Lcom/google/android/gms/tasks/CancellationTokenSource;
    iput-object v1, p0, Lcom/example/location/LocationTracker;->cancellationTokenSource:Lcom/google/android/gms/tasks/CancellationTokenSource;

    .line 182
    invoke-direct {p0}, Lcom/example/location/LocationTracker;->getFusedLocationClient()Lcom/google/android/gms/location/FusedLocationProviderClient;

    move-result-object v2

    invoke-virtual {v1}, Lcom/google/android/gms/tasks/CancellationTokenSource;->getToken()Lcom/google/android/gms/tasks/CancellationToken;

    move-result-object v3

    invoke-interface {v2, v0, v3}, Lcom/google/android/gms/location/FusedLocationProviderClient;->getCurrentLocation(ILcom/google/android/gms/tasks/CancellationToken;)Lcom/google/android/gms/tasks/Task;

    move-result-object v2

    .line 183
    new-instance v3, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda5;

    invoke-direct {v3, p1, p0, p2}, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda5;-><init>(Lkotlin/jvm/functions/Function1;Lcom/example/location/LocationTracker;Lkotlin/jvm/functions/Function1;)V

    new-instance v4, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda6;

    invoke-direct {v4, v3}, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda6;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v2, v4}, Lcom/google/android/gms/tasks/Task;->addOnSuccessListener(Lcom/google/android/gms/tasks/OnSuccessListener;)Lcom/google/android/gms/tasks/Task;

    move-result-object v2

    .line 191
    new-instance v3, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda7;

    invoke-direct {v3, p2}, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda7;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v2, v3}, Lcom/google/android/gms/tasks/Task;->addOnFailureListener(Lcom/google/android/gms/tasks/OnFailureListener;)Lcom/google/android/gms/tasks/Task;

    move-result-object v2

    .line 171
    .end local v0    # "priority":I
    .end local v1    # "cts":Lcom/google/android/gms/tasks/CancellationTokenSource;
    nop

    .line 183
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    .line 196
    :catch_0
    move-exception v0

    .line 197
    .local v0, "e":Ljava/lang/Exception;
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 194
    .end local v0    # "e":Ljava/lang/Exception;
    :catch_1
    move-exception v0

    .line 195
    .local v0, "se":Ljava/lang/SecurityException;
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .end local v0    # "se":Ljava/lang/SecurityException;
    :goto_1
    return-void
.end method

.method public final getLastLocation(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 3
    .param p1, "onSuccess"    # Lkotlin/jvm/functions/Function1;
    .param p2, "onError"    # Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/location/Location;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Exception;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "onSuccess"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onError"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    sget-object v0, Lcom/example/location/LocationHelper;->INSTANCE:Lcom/example/location/LocationHelper;

    iget-object v1, p0, Lcom/example/location/LocationTracker;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/example/location/LocationHelper;->hasAnyLocationPermission(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 209
    new-instance v0, Ljava/lang/SecurityException;

    const-string v1, "Location permission not granted"

    invoke-direct {v0, v1}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    return-void

    .line 213
    :cond_0
    nop

    .line 214
    :try_start_0
    invoke-direct {p0}, Lcom/example/location/LocationTracker;->getFusedLocationClient()Lcom/google/android/gms/location/FusedLocationProviderClient;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/android/gms/location/FusedLocationProviderClient;->getLastLocation()Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    .line 215
    new-instance v1, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda2;

    invoke-direct {v1, p1}, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda2;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance v2, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda3;

    invoke-direct {v2, v1}, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda3;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0, v2}, Lcom/google/android/gms/tasks/Task;->addOnSuccessListener(Lcom/google/android/gms/tasks/OnSuccessListener;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    .line 218
    new-instance v1, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda4;

    invoke-direct {v1, p2}, Lcom/example/location/LocationTracker$$ExternalSyntheticLambda4;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v0, v1}, Lcom/google/android/gms/tasks/Task;->addOnFailureListener(Lcom/google/android/gms/tasks/OnFailureListener;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    .line 213
    nop

    .line 215
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 223
    :catch_0
    move-exception v0

    .line 224
    .local v0, "e":Ljava/lang/Exception;
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 221
    .end local v0    # "e":Ljava/lang/Exception;
    :catch_1
    move-exception v0

    .line 222
    .local v0, "se":Ljava/lang/SecurityException;
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .end local v0    # "se":Ljava/lang/SecurityException;
    :goto_0
    return-void
.end method

.method public final startLocationUpdates(JLkotlin/jvm/functions/Function1;)V
    .locals 6
    .param p1, "intervalMs"    # J
    .param p3, "onLocationChanged"    # Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/location/Location;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "onLocationChanged"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    sget-object v0, Lcom/example/location/LocationHelper;->INSTANCE:Lcom/example/location/LocationHelper;

    iget-object v1, p0, Lcom/example/location/LocationTracker;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/example/location/LocationHelper;->hasAnyLocationPermission(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 239
    :cond_0
    invoke-virtual {p0}, Lcom/example/location/LocationTracker;->stopLocationUpdates()V

    .line 241
    sget-object v0, Lcom/example/location/LocationHelper;->INSTANCE:Lcom/example/location/LocationHelper;

    iget-object v1, p0, Lcom/example/location/LocationTracker;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/example/location/LocationHelper;->hasFineLocationPermission(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 242
    const/16 v0, 0x64

    goto :goto_0

    .line 244
    :cond_1
    const/16 v0, 0x66

    .line 241
    :goto_0
    nop

    .line 247
    .local v0, "priority":I
    new-instance v1, Lcom/google/android/gms/location/LocationRequest$Builder;

    invoke-direct {v1, v0, p1, p2}, Lcom/google/android/gms/location/LocationRequest$Builder;-><init>(IJ)V

    .line 248
    const-wide/16 v2, 0x2

    div-long v4, p1, v2

    invoke-virtual {v1, v4, v5}, Lcom/google/android/gms/location/LocationRequest$Builder;->setMinUpdateIntervalMillis(J)Lcom/google/android/gms/location/LocationRequest$Builder;

    move-result-object v1

    .line 249
    mul-long/2addr v2, p1

    invoke-virtual {v1, v2, v3}, Lcom/google/android/gms/location/LocationRequest$Builder;->setMaxUpdateDelayMillis(J)Lcom/google/android/gms/location/LocationRequest$Builder;

    move-result-object v1

    .line 250
    invoke-virtual {v1}, Lcom/google/android/gms/location/LocationRequest$Builder;->build()Lcom/google/android/gms/location/LocationRequest;

    move-result-object v1

    const-string v2, "build(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 247
    nop

    .line 252
    .local v1, "locationRequest":Lcom/google/android/gms/location/LocationRequest;
    new-instance v2, Lcom/example/location/LocationTracker$startLocationUpdates$callback$1;

    invoke-direct {v2, p3}, Lcom/example/location/LocationTracker$startLocationUpdates$callback$1;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 257
    .local v2, "callback":Lcom/example/location/LocationTracker$startLocationUpdates$callback$1;
    move-object v3, v2

    check-cast v3, Lcom/google/android/gms/location/LocationCallback;

    iput-object v3, p0, Lcom/example/location/LocationTracker;->locationCallback:Lcom/google/android/gms/location/LocationCallback;

    .line 259
    nop

    .line 260
    :try_start_0
    invoke-direct {p0}, Lcom/example/location/LocationTracker;->getFusedLocationClient()Lcom/google/android/gms/location/FusedLocationProviderClient;

    move-result-object v3

    .line 261
    nop

    .line 262
    move-object v4, v2

    check-cast v4, Lcom/google/android/gms/location/LocationCallback;

    .line 263
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v5

    .line 260
    invoke-interface {v3, v1, v4, v5}, Lcom/google/android/gms/location/FusedLocationProviderClient;->requestLocationUpdates(Lcom/google/android/gms/location/LocationRequest;Lcom/google/android/gms/location/LocationCallback;Landroid/os/Looper;)Lcom/google/android/gms/tasks/Task;

    move-result-object v3

    .line 259
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    .line 268
    :catch_0
    move-exception v3

    .line 269
    .local v3, "<unused var>":Ljava/lang/Exception;
    invoke-virtual {p0}, Lcom/example/location/LocationTracker;->stopLocationUpdates()V

    goto :goto_1

    .line 265
    .end local v3    # "<unused var>":Ljava/lang/Exception;
    :catch_1
    move-exception v3

    .line 267
    .local v3, "se":Ljava/lang/SecurityException;
    invoke-virtual {p0}, Lcom/example/location/LocationTracker;->stopLocationUpdates()V

    .line 271
    .end local v3    # "se":Ljava/lang/SecurityException;
    :goto_1
    return-void
.end method

.method public final stopLocationUpdates()V
    .locals 4

    .line 277
    iget-object v0, p0, Lcom/example/location/LocationTracker;->cancellationTokenSource:Lcom/google/android/gms/tasks/CancellationTokenSource;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/gms/tasks/CancellationTokenSource;->cancel()V

    .line 278
    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/example/location/LocationTracker;->cancellationTokenSource:Lcom/google/android/gms/tasks/CancellationTokenSource;

    .line 280
    iget-object v1, p0, Lcom/example/location/LocationTracker;->locationCallback:Lcom/google/android/gms/location/LocationCallback;

    if-eqz v1, :cond_1

    .local v1, "callback\\1":Lcom/google/android/gms/location/LocationCallback;
    const/4 v2, 0x0

    .line 281
    .local v2, "$i$a$-let-LocationTracker$stopLocationUpdates$1\\1\\280\\0":I
    nop

    .line 282
    :try_start_0
    invoke-direct {p0}, Lcom/example/location/LocationTracker;->getFusedLocationClient()Lcom/google/android/gms/location/FusedLocationProviderClient;

    move-result-object v3

    invoke-interface {v3, v1}, Lcom/google/android/gms/location/FusedLocationProviderClient;->removeLocationUpdates(Lcom/google/android/gms/location/LocationCallback;)Lcom/google/android/gms/tasks/Task;

    move-result-object v3

    .line 281
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 283
    :catch_0
    move-exception v3

    .line 286
    :goto_0
    iput-object v0, p0, Lcom/example/location/LocationTracker;->locationCallback:Lcom/google/android/gms/location/LocationCallback;

    .line 287
    nop

    .line 280
    .end local v1    # "callback\\1":Lcom/google/android/gms/location/LocationCallback;
    .end local v2    # "$i$a$-let-LocationTracker$stopLocationUpdates$1\\1\\280\\0":I
    nop

    .line 288
    :cond_1
    return-void
.end method
