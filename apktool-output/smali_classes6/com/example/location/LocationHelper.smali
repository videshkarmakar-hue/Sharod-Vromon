.class public final Lcom/example/location/LocationHelper;
.super Ljava/lang/Object;
.source "LocationHelper.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\rJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000c\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000c\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000c\u001a\u00020\rR\u0019\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/example/location/LocationHelper;",
        "",
        "<init>",
        "()V",
        "REQUIRED_PERMISSIONS",
        "",
        "",
        "getREQUIRED_PERMISSIONS",
        "()[Ljava/lang/String;",
        "[Ljava/lang/String;",
        "hasFineLocationPermission",
        "",
        "context",
        "Landroid/content/Context;",
        "hasCoarseLocationPermission",
        "hasAnyLocationPermission",
        "isGpsEnabled",
        "isGooglePlayServicesAvailable",
        "determineLocationStatus",
        "Lcom/example/location/LocationStatus;",
        "isPermanentlyDenied",
        "openAppSettings",
        "",
        "openLocationSettings",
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

.field public static final INSTANCE:Lcom/example/location/LocationHelper;

.field private static final REQUIRED_PERMISSIONS:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/example/location/LocationHelper;

    invoke-direct {v0}, Lcom/example/location/LocationHelper;-><init>()V

    sput-object v0, Lcom/example/location/LocationHelper;->INSTANCE:Lcom/example/location/LocationHelper;

    .line 42
    nop

    .line 43
    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "android.permission.ACCESS_FINE_LOCATION"

    aput-object v2, v0, v1

    .line 44
    const-string v1, "android.permission.ACCESS_COARSE_LOCATION"

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 43
    nop

    .line 42
    sput-object v0, Lcom/example/location/LocationHelper;->REQUIRED_PERMISSIONS:[Ljava/lang/String;

    const/16 v0, 0x8

    sput v0, Lcom/example/location/LocationHelper;->$stable:I

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic determineLocationStatus$default(Lcom/example/location/LocationHelper;Landroid/content/Context;ZILjava/lang/Object;)Lcom/example/location/LocationStatus;
    .locals 0

    .line 85
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 87
    const/4 p2, 0x0

    .line 85
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/example/location/LocationHelper;->determineLocationStatus(Landroid/content/Context;Z)Lcom/example/location/LocationStatus;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final determineLocationStatus(Landroid/content/Context;Z)Lcom/example/location/LocationStatus;
    .locals 3
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "isPermanentlyDenied"    # Z

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    invoke-virtual {p0, p1}, Lcom/example/location/LocationHelper;->isGooglePlayServicesAvailable(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 90
    sget-object v0, Lcom/example/location/LocationStatus$PlayServicesUnavailable;->INSTANCE:Lcom/example/location/LocationStatus$PlayServicesUnavailable;

    check-cast v0, Lcom/example/location/LocationStatus;

    return-object v0

    .line 93
    :cond_0
    invoke-virtual {p0, p1}, Lcom/example/location/LocationHelper;->hasFineLocationPermission(Landroid/content/Context;)Z

    move-result v0

    .line 94
    .local v0, "hasFine":Z
    invoke-virtual {p0, p1}, Lcom/example/location/LocationHelper;->hasCoarseLocationPermission(Landroid/content/Context;)Z

    move-result v1

    .line 96
    .local v1, "hasCoarse":Z
    if-nez v0, :cond_2

    if-nez v1, :cond_2

    .line 97
    if-eqz p2, :cond_1

    sget-object v2, Lcom/example/location/LocationStatus$PermanentlyDenied;->INSTANCE:Lcom/example/location/LocationStatus$PermanentlyDenied;

    goto :goto_0

    :cond_1
    sget-object v2, Lcom/example/location/LocationStatus$Denied;->INSTANCE:Lcom/example/location/LocationStatus$Denied;

    :goto_0
    check-cast v2, Lcom/example/location/LocationStatus;

    return-object v2

    .line 100
    :cond_2
    invoke-virtual {p0, p1}, Lcom/example/location/LocationHelper;->isGpsEnabled(Landroid/content/Context;)Z

    move-result v2

    if-nez v2, :cond_3

    .line 101
    sget-object v2, Lcom/example/location/LocationStatus$GpsDisabled;->INSTANCE:Lcom/example/location/LocationStatus$GpsDisabled;

    check-cast v2, Lcom/example/location/LocationStatus;

    return-object v2

    .line 104
    :cond_3
    new-instance v2, Lcom/example/location/LocationStatus$Granted;

    invoke-direct {v2, v0}, Lcom/example/location/LocationStatus$Granted;-><init>(Z)V

    check-cast v2, Lcom/example/location/LocationStatus;

    return-object v2
.end method

.method public final getREQUIRED_PERMISSIONS()[Ljava/lang/String;
    .locals 1

    .line 42
    sget-object v0, Lcom/example/location/LocationHelper;->REQUIRED_PERMISSIONS:[Ljava/lang/String;

    return-object v0
.end method

.method public final hasAnyLocationPermission(Landroid/content/Context;)Z
    .locals 1
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    invoke-virtual {p0, p1}, Lcom/example/location/LocationHelper;->hasFineLocationPermission(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0, p1}, Lcom/example/location/LocationHelper;->hasCoarseLocationPermission(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public final hasCoarseLocationPermission(Landroid/content/Context;)Z
    .locals 1
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    nop

    .line 56
    nop

    .line 57
    nop

    .line 55
    const-string v0, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-static {p1, v0}, Landroidx/core/content/ContextCompat;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final hasFineLocationPermission(Landroid/content/Context;)Z
    .locals 1
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    nop

    .line 49
    nop

    .line 50
    nop

    .line 48
    const-string v0, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {p1, v0}, Landroidx/core/content/ContextCompat;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final isGooglePlayServicesAvailable(Landroid/content/Context;)Z
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    nop

    .line 77
    const/4 v0, 0x0

    :try_start_0
    invoke-static {}, Lcom/google/android/gms/common/GoogleApiAvailability;->getInstance()Lcom/google/android/gms/common/GoogleApiAvailability;

    move-result-object v1

    const-string v2, "getInstance(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .local v1, "availability":Lcom/google/android/gms/common/GoogleApiAvailability;
    invoke-virtual {v1, p1}, Lcom/google/android/gms/common/GoogleApiAvailability;->isGooglePlayServicesAvailable(Landroid/content/Context;)I

    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .local v2, "resultCode":I
    if-nez v2, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    .line 80
    .end local v1    # "availability":Lcom/google/android/gms/common/GoogleApiAvailability;
    .end local v2    # "resultCode":I
    :catch_0
    move-exception v1

    .line 81
    .local v1, "<unused var>":Ljava/lang/Exception;
    nop

    .line 76
    .end local v1    # "<unused var>":Ljava/lang/Exception;
    :cond_0
    :goto_0
    return v0
.end method

.method public final isGpsEnabled(Landroid/content/Context;)Z
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    nop

    .line 67
    const/4 v0, 0x0

    :try_start_0
    const-string v1, "location"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Landroid/location/LocationManager;

    if-eqz v2, :cond_0

    check-cast v1, Landroid/location/LocationManager;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_1

    .line 68
    return v0

    .line 69
    .local v1, "locationManager":Landroid/location/LocationManager;
    :cond_1
    invoke-static {v1}, Landroidx/core/location/LocationManagerCompat;->isLocationEnabled(Landroid/location/LocationManager;)Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .end local v1    # "locationManager":Landroid/location/LocationManager;
    goto :goto_1

    .line 70
    :catch_0
    move-exception v1

    .line 71
    .local v1, "<unused var>":Ljava/lang/Exception;
    nop

    .line 66
    .end local v1    # "<unused var>":Ljava/lang/Exception;
    :goto_1
    return v0
.end method

.method public final openAppSettings(Landroid/content/Context;)V
    .locals 7
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    nop

    .line 113
    const/high16 v0, 0x10000000

    :try_start_0
    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.settings.APPLICATION_DETAILS_SETTINGS"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    move-object v2, v1

    .local v2, "$this$openAppSettings_u24lambda_u240\\1":Landroid/content/Intent;
    const/4 v3, 0x0

    .line 114
    .local v3, "$i$a$-apply-LocationHelper$openAppSettings$intent$1\\1\\113\\0":I
    const-string v4, "package"

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    invoke-static {v4, v5, v6}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 115
    invoke-virtual {v2, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 116
    nop

    .line 113
    .end local v2    # "$this$openAppSettings_u24lambda_u240\\1":Landroid/content/Intent;
    .end local v3    # "$i$a$-apply-LocationHelper$openAppSettings$intent$1\\1\\113\\0":I
    nop

    .line 117
    .local v1, "intent":Landroid/content/Intent;
    invoke-virtual {p1, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .end local v1    # "intent":Landroid/content/Intent;
    goto :goto_0

    .line 118
    :catch_0
    move-exception v1

    .line 120
    .local v1, "<unused var>":Ljava/lang/Exception;
    new-instance v2, Landroid/content/Intent;

    const-string v3, "android.settings.SETTINGS"

    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    move-object v3, v2

    .local v3, "$this$openAppSettings_u24lambda_u241\\2":Landroid/content/Intent;
    const/4 v4, 0x0

    .line 121
    .local v4, "$i$a$-apply-LocationHelper$openAppSettings$fallbackIntent$1\\2\\120\\0":I
    invoke-virtual {v3, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 122
    nop

    .line 120
    .end local v3    # "$this$openAppSettings_u24lambda_u241\\2":Landroid/content/Intent;
    .end local v4    # "$i$a$-apply-LocationHelper$openAppSettings$fallbackIntent$1\\2\\120\\0":I
    nop

    .line 123
    .local v2, "fallbackIntent":Landroid/content/Intent;
    invoke-virtual {p1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 125
    .end local v1    # "<unused var>":Ljava/lang/Exception;
    .end local v2    # "fallbackIntent":Landroid/content/Intent;
    :goto_0
    return-void
.end method

.method public final openLocationSettings(Landroid/content/Context;)V
    .locals 5
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    nop

    .line 133
    const/high16 v0, 0x10000000

    :try_start_0
    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.settings.LOCATION_SOURCE_SETTINGS"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    move-object v2, v1

    .local v2, "$this$openLocationSettings_u24lambda_u242\\1":Landroid/content/Intent;
    const/4 v3, 0x0

    .line 134
    .local v3, "$i$a$-apply-LocationHelper$openLocationSettings$intent$1\\1\\133\\0":I
    invoke-virtual {v2, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 135
    nop

    .line 133
    .end local v2    # "$this$openLocationSettings_u24lambda_u242\\1":Landroid/content/Intent;
    .end local v3    # "$i$a$-apply-LocationHelper$openLocationSettings$intent$1\\1\\133\\0":I
    nop

    .line 136
    .local v1, "intent":Landroid/content/Intent;
    invoke-virtual {p1, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .end local v1    # "intent":Landroid/content/Intent;
    goto :goto_0

    .line 137
    :catch_0
    move-exception v1

    .line 138
    .local v1, "<unused var>":Ljava/lang/Exception;
    new-instance v2, Landroid/content/Intent;

    const-string v3, "android.settings.SETTINGS"

    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    move-object v3, v2

    .local v3, "$this$openLocationSettings_u24lambda_u243\\2":Landroid/content/Intent;
    const/4 v4, 0x0

    .line 139
    .local v4, "$i$a$-apply-LocationHelper$openLocationSettings$fallbackIntent$1\\2\\138\\0":I
    invoke-virtual {v3, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 140
    nop

    .line 138
    .end local v3    # "$this$openLocationSettings_u24lambda_u243\\2":Landroid/content/Intent;
    .end local v4    # "$i$a$-apply-LocationHelper$openLocationSettings$fallbackIntent$1\\2\\138\\0":I
    nop

    .line 141
    .local v2, "fallbackIntent":Landroid/content/Intent;
    invoke-virtual {p1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 143
    .end local v1    # "<unused var>":Ljava/lang/Exception;
    .end local v2    # "fallbackIntent":Landroid/content/Intent;
    :goto_0
    return-void
.end method
