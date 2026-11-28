.class public final Lcom/example/location/PandalDistanceHelper;
.super Ljava/lang/Object;
.source "PandalDistanceHelper.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0008\u001a\u00020\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/example/location/PandalDistanceHelper;",
        "",
        "<init>",
        "()V",
        "calculateTravelEstimate",
        "Lcom/example/location/TravelEstimate;",
        "fromLocation",
        "Landroid/location/Location;",
        "toPandal",
        "Lcom/example/data/PandalItem;",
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

.field public static final INSTANCE:Lcom/example/location/PandalDistanceHelper;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/example/location/PandalDistanceHelper;

    invoke-direct {v0}, Lcom/example/location/PandalDistanceHelper;-><init>()V

    sput-object v0, Lcom/example/location/PandalDistanceHelper;->INSTANCE:Lcom/example/location/PandalDistanceHelper;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final calculateTravelEstimate(Landroid/location/Location;Lcom/example/data/PandalItem;)Lcom/example/location/TravelEstimate;
    .locals 23
    .param p1, "fromLocation"    # Landroid/location/Location;
    .param p2, "toPandal"    # Lcom/example/data/PandalItem;

    move-object/from16 v0, p2

    const-string v1, "toPandal"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    sget-object v1, Lcom/example/location/PandalCoordinates;->INSTANCE:Lcom/example/location/PandalCoordinates;

    invoke-virtual {v1, v0}, Lcom/example/location/PandalCoordinates;->getCoordinates(Lcom/example/data/PandalItem;)Lcom/google/android/gms/maps/model/LatLng;

    move-result-object v1

    .line 33
    .local v1, "pandalCoord":Lcom/google/android/gms/maps/model/LatLng;
    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz p1, :cond_0

    move v4, v3

    goto :goto_0

    :cond_0
    move v4, v2

    :goto_0
    move v13, v4

    .line 34
    .local v13, "isRealGps":Z
    if-eqz p1, :cond_1

    invoke-virtual/range {p1 .. p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v4

    goto :goto_1

    :cond_1
    sget-object v4, Lcom/example/location/PandalCoordinates;->INSTANCE:Lcom/example/location/PandalCoordinates;

    invoke-virtual {v4}, Lcom/example/location/PandalCoordinates;->getKOLKATA_CENTER()Lcom/google/android/gms/maps/model/LatLng;

    move-result-object v4

    iget-wide v4, v4, Lcom/google/android/gms/maps/model/LatLng;->latitude:D

    :goto_1
    move-wide v14, v4

    .line 35
    .local v14, "startLat":D
    if-eqz p1, :cond_2

    invoke-virtual/range {p1 .. p1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v4

    goto :goto_2

    :cond_2
    sget-object v4, Lcom/example/location/PandalCoordinates;->INSTANCE:Lcom/example/location/PandalCoordinates;

    invoke-virtual {v4}, Lcom/example/location/PandalCoordinates;->getKOLKATA_CENTER()Lcom/google/android/gms/maps/model/LatLng;

    move-result-object v4

    iget-wide v4, v4, Lcom/google/android/gms/maps/model/LatLng;->longitude:D

    :goto_2
    move-wide/from16 v16, v4

    .line 37
    .local v16, "startLng":D
    new-array v4, v3, [F

    .line 38
    .local v4, "results":[F
    iget-wide v5, v1, Lcom/google/android/gms/maps/model/LatLng;->latitude:D

    iget-wide v7, v1, Lcom/google/android/gms/maps/model/LatLng;->longitude:D

    move-object/from16 v22, v4

    move-wide/from16 v18, v5

    move-wide/from16 v20, v7

    .end local v4    # "results":[F
    .local v22, "results":[F
    invoke-static/range {v14 .. v22}, Landroid/location/Location;->distanceBetween(DDDD[F)V

    .line 39
    aget v6, v22, v2

    .line 42
    .local v6, "straightDistance":F
    const v2, 0x3fa66666    # 1.3f

    mul-float v7, v6, v2

    .line 43
    .local v7, "routeDistance":F
    const/high16 v2, 0x447a0000    # 1000.0f

    div-float v2, v7, v2

    .line 45
    .local v2, "distanceKm":F
    const/high16 v4, 0x3f800000    # 1.0f

    cmpg-float v4, v2, v4

    if-gez v4, :cond_3

    .line 46
    invoke-static {v7}, Lkotlin/math/MathKt;->roundToInt(F)I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, " m"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    move-object v8, v4

    goto :goto_3

    .line 48
    :cond_3
    sget-object v4, Lkotlin/jvm/internal/StringCompanionObject;->INSTANCE:Lkotlin/jvm/internal/StringCompanionObject;

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v4

    const-string v5, "%.1f km"

    invoke-static {v5, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "format(...)"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v8, v4

    .line 45
    :goto_3
    nop

    .line 52
    .local v8, "distFormatted":Ljava/lang/String;
    const/high16 v4, 0x40800000    # 4.0f

    div-float v4, v2, v4

    const/high16 v5, 0x42700000    # 60.0f

    mul-float/2addr v4, v5

    invoke-static {v4}, Lkotlin/math/MathKt;->roundToInt(F)I

    move-result v4

    invoke-static {v4, v3}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v9

    .line 53
    .local v9, "walkMins":I
    const-string v3, " hr"

    const-string v4, " min"

    const-string v10, " hr "

    const-string v11, " mins"

    const/16 v12, 0x3c

    if-ge v9, v12, :cond_4

    .line 54
    move/from16 v18, v5

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    goto :goto_5

    .line 56
    :cond_4
    move/from16 v18, v5

    div-int/lit8 v5, v9, 0x3c

    .line 57
    .local v5, "h":I
    rem-int/lit8 v12, v9, 0x3c

    .line 58
    .local v12, "m":I
    new-instance v0, Ljava/lang/StringBuilder;

    if-nez v12, :cond_5

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    goto :goto_4

    :cond_5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    :goto_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    move-object v5, v0

    .line 53
    .end local v5    # "h":I
    .end local v12    # "m":I
    :goto_5
    nop

    .line 62
    .local v5, "walkFormatted":Ljava/lang/String;
    const/high16 v0, 0x41800000    # 16.0f

    div-float v0, v2, v0

    mul-float v0, v0, v18

    const/high16 v12, 0x40000000    # 2.0f

    add-float/2addr v0, v12

    invoke-static {v0}, Lkotlin/math/MathKt;->roundToInt(F)I

    move-result v0

    const/4 v12, 0x2

    invoke-static {v0, v12}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v0

    .line 63
    .local v0, "driveMins":I
    const/16 v12, 0x3c

    if-ge v0, v12, :cond_6

    .line 64
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    move-object v12, v3

    goto :goto_7

    .line 66
    :cond_6
    div-int/lit8 v11, v0, 0x3c

    .line 67
    .local v11, "h":I
    rem-int/lit8 v12, v0, 0x3c

    .line 68
    .restart local v12    # "m":I
    if-nez v12, :cond_7

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    goto :goto_6

    :cond_7
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    :goto_6
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    move-object v12, v3

    .line 63
    .end local v11    # "h":I
    .end local v12    # "m":I
    :goto_7
    nop

    .line 71
    .local v12, "driveFormatted":Ljava/lang/String;
    move-object v10, v5

    .end local v5    # "walkFormatted":Ljava/lang/String;
    .local v10, "walkFormatted":Ljava/lang/String;
    new-instance v5, Lcom/example/location/TravelEstimate;

    .line 72
    nop

    .line 73
    nop

    .line 74
    nop

    .line 75
    nop

    .line 76
    nop

    .line 77
    nop

    .line 78
    nop

    .line 79
    nop

    .line 71
    move v11, v0

    .end local v0    # "driveMins":I
    .local v11, "driveMins":I
    invoke-direct/range {v5 .. v13}, Lcom/example/location/TravelEstimate;-><init>(FFLjava/lang/String;ILjava/lang/String;ILjava/lang/String;Z)V

    return-object v5
.end method
