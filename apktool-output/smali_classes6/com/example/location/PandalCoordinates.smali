.class public final Lcom/example/location/PandalCoordinates;
.super Ljava/lang/Object;
.source "PandalCoordinates.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPandalCoordinates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PandalCoordinates.kt\ncom/example/location/PandalCoordinates\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0008\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u0007R\u0011\u0010\u000c\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u0007R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/example/location/PandalCoordinates;",
        "",
        "<init>",
        "()V",
        "KOLKATA_CENTER",
        "Lcom/google/android/gms/maps/model/LatLng;",
        "getKOLKATA_CENTER",
        "()Lcom/google/android/gms/maps/model/LatLng;",
        "NORTH_KOLKATA_CENTER",
        "getNORTH_KOLKATA_CENTER",
        "SOUTH_KOLKATA_CENTER",
        "getSOUTH_KOLKATA_CENTER",
        "KALYANI_CENTER",
        "getKALYANI_CENTER",
        "knownCoordinates",
        "",
        "",
        "getCoordinates",
        "pandal",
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

.field public static final INSTANCE:Lcom/example/location/PandalCoordinates;

.field private static final KALYANI_CENTER:Lcom/google/android/gms/maps/model/LatLng;

.field private static final KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

.field private static final NORTH_KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

.field private static final SOUTH_KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

.field private static final knownCoordinates:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/google/android/gms/maps/model/LatLng;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 15

    new-instance v0, Lcom/example/location/PandalCoordinates;

    invoke-direct {v0}, Lcom/example/location/PandalCoordinates;-><init>()V

    sput-object v0, Lcom/example/location/PandalCoordinates;->INSTANCE:Lcom/example/location/PandalCoordinates;

    .line 12
    new-instance v0, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v1, 0x40369295e9e1b08aL    # 22.5726

    const-wide v3, 0x4056174a2339c0ecL    # 88.3639

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    sput-object v0, Lcom/example/location/PandalCoordinates;->KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    .line 13
    new-instance v0, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v1, 0x403698f5c28f5c29L    # 22.5975

    const-wide v3, 0x4056177ced916873L    # 88.367

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    sput-object v0, Lcom/example/location/PandalCoordinates;->NORTH_KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    .line 14
    new-instance v0, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v1, 0x403684c2f837b4a2L    # 22.5186

    const-wide v5, 0x405616ecbfb15b57L    # 88.3582

    invoke-direct {v0, v1, v2, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    sput-object v0, Lcom/example/location/PandalCoordinates;->SOUTH_KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    .line 15
    new-instance v0, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v1, 0x4036f9a027525461L    # 22.9751

    const-wide v5, 0x40561bcd35a85879L    # 88.4344

    invoke-direct {v0, v1, v2, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    sput-object v0, Lcom/example/location/PandalCoordinates;->KALYANI_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    .line 17
    nop

    .line 19
    const/16 v0, 0x48

    new-array v0, v0, [Lkotlin/Pair;

    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40369a7ef9db22d1L    # 22.6035

    const-wide v7, 0x4056179a6b50b0f2L    # 88.3688

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v2, "Bagbazar Sarbojanin"

    invoke-static {v2, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 20
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403699374bc6a7f0L    # 22.5985

    const-wide v7, 0x4056173b645a1cacL    # 88.363

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v2, "Kumartuli Park"

    invoke-static {v2, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 19
    nop

    .line 21
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403699652bd3c361L    # 22.5992

    const-wide v9, 0x405617487fcb923aL    # 88.3638

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v2, "Kumartuli Sarbojanin"

    invoke-static {v2, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    .line 19
    nop

    .line 22
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036980346dc5d64L    # 22.5938

    const-wide v9, 0x405616fd21ff2e49L    # 88.3592

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v2, "Ahiritola Sarbojanin"

    invoke-static {v2, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x3

    aput-object v1, v0, v2

    .line 19
    nop

    .line 23
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403697ae147ae148L    # 22.5925

    const-wide v9, 0x4056171a9fbe76c9L    # 88.361

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v2, "Beniatola Sarbojanin"

    invoke-static {v2, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x4

    aput-object v1, v0, v2

    .line 19
    nop

    .line 24
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403698e219652bd4L    # 22.5972

    const-wide v9, 0x405617525460aa65L    # 88.3644

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v2, "Sovabazar Rajbari"

    invoke-static {v2, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x5

    aput-object v1, v0, v2

    .line 19
    nop

    .line 25
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40369851eb851eb8L    # 22.595

    const-wide v9, 0x405617c1bda5119dL    # 88.3712

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v2, "Hatibagan Sarbojanin"

    invoke-static {v2, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x6

    aput-object v1, v0, v2

    .line 19
    nop

    .line 26
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40369886594af4f1L    # 22.5958

    const-wide v9, 0x405617d70a3d70a4L    # 88.3725

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v2, "Hatibagan Nabin Pally"

    invoke-static {v2, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x7

    aput-object v1, v0, v2

    .line 19
    nop

    .line 27
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036981d7dbf4880L    # 22.5942

    const-wide v9, 0x405617ef9db22d0eL    # 88.374

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v2, "Nalin Sarkar Street"

    invoke-static {v2, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v2, 0x8

    aput-object v1, v0, v2

    .line 19
    nop

    .line 28
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403696fd21ff2e49L    # 22.5898

    const-wide v9, 0x405617c6a7ef9db2L    # 88.3715

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Kashi Bose Lane"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x9

    aput-object v1, v0, v5

    .line 19
    nop

    .line 29
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40369758e219652cL    # 22.5912

    const-wide v9, 0x4056189ba5e353f8L    # 88.3845

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Telengabagan Sarbojanin"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0xa

    aput-object v1, v0, v5

    .line 19
    nop

    .line 30
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403695a1cac08312L    # 22.5845

    const-wide v9, 0x4056180346dc5d64L    # 88.3752

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Maniktala Chaltabagan"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0xb

    aput-object v1, v0, v5

    .line 19
    nop

    .line 31
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403692fec56d5cfbL    # 22.5742

    const-wide v9, 0x405617645a1cac08L    # 88.3655

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "College Square"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0xc

    aput-object v1, v0, v5

    .line 19
    nop

    .line 32
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403694189374bc6aL    # 22.5785

    const-wide v9, 0x405617126e978d50L    # 88.3605

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Md. Ali Park"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0xd

    aput-object v1, v0, v5

    .line 19
    nop

    .line 33
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403691cac083126fL    # 22.5695

    const-wide v11, 0x405617851eb851ecL    # 88.3675

    invoke-direct {v1, v5, v6, v11, v12}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Santosh Mitra Square"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0xe

    aput-object v1, v0, v5

    .line 19
    nop

    .line 34
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036953f7ced9168L    # 22.583

    const-wide v11, 0x4056173333333333L    # 88.3625

    invoke-direct {v1, v5, v6, v11, v12}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Chorebagan Sarbojanin"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0xf

    aput-object v1, v0, v5

    .line 19
    nop

    .line 35
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403699a6b50b0f28L    # 22.6002

    const-wide v11, 0x405619c779a6b50bL    # 88.4028

    invoke-direct {v1, v5, v6, v11, v12}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Sreebhumi Sporting Club"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x10

    aput-object v1, v0, v5

    .line 19
    nop

    .line 36
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40369c083126e979L    # 22.6095

    const-wide v11, 0x40561a4dd2f1a9fcL    # 88.411

    invoke-direct {v1, v5, v6, v11, v12}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Dum Dum Park Bharat Chakra"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x11

    aput-object v1, v0, v5

    .line 19
    nop

    .line 37
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40369ba5e353f7cfL    # 22.608

    const-wide v11, 0x40561a6666666666L    # 88.4125

    invoke-direct {v1, v5, v6, v11, v12}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Dum Dum Park Tarun Sangha"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x12

    aput-object v1, v0, v5

    .line 19
    nop

    .line 38
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40369a3d70a3d70aL    # 22.6025

    const-wide v11, 0x405619fbe76c8b44L    # 88.406

    invoke-direct {v1, v5, v6, v11, v12}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Lake Town Adhibasi Brinda"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x13

    aput-object v1, v0, v5

    .line 19
    nop

    .line 41
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403687fcb923a29cL    # 22.5312

    const-wide v11, 0x405616f1a9fbe76dL    # 88.3585

    invoke-direct {v1, v5, v6, v11, v12}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Maddox Square"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x14

    aput-object v1, v0, v5

    .line 19
    nop

    .line 42
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403684395810624eL    # 22.5165

    const-wide v13, 0x405616e978d4fdf4L    # 88.358

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Samaj Sebi Sangha"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x15

    aput-object v1, v0, v5

    .line 19
    nop

    .line 43
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036876c8b439581L    # 22.529

    const-wide v13, 0x405615374bc6a7f0L    # 88.3315

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Alipore Sarbojanin Durgotsob"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x16

    aput-object v1, v0, v5

    .line 19
    nop

    .line 44
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403685810624dd2fL    # 22.5215

    const-wide v13, 0x4056176fd21ff2e5L    # 88.3662

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Ekdalia Evergreen"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x17

    aput-object v1, v0, v5

    .line 19
    nop

    .line 45
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403685aee631f8a1L    # 22.5222

    const-wide v13, 0x4056174bc6a7ef9eL    # 88.364

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Singhi Park"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x18

    aput-object v1, v0, v5

    .line 19
    nop

    .line 46
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40368645a1cac083L    # 22.5245

    const-wide v13, 0x4056172b020c49baL    # 88.362

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Ballygunge Cultural Association"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x19

    aput-object v1, v0, v5

    .line 19
    nop

    .line 47
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403684dd2f1a9fbeL    # 22.519

    const-wide v13, 0x405616d0e5604189L    # 88.3565

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Deshapriya Park"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x1a

    aput-object v1, v0, v5

    .line 19
    nop

    .line 48
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403685f06f694467L    # 22.5232

    const-wide v13, 0x4056171de69ad42cL    # 88.3612

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Tridhara Sammilani"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x1b

    aput-object v1, v0, v5

    .line 19
    nop

    .line 49
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403685604189374cL    # 22.521

    const-wide v13, 0x405617020c49ba5eL    # 88.3595

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Hindustan Park"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x1c

    aput-object v1, v0, v5

    .line 19
    nop

    .line 50
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403684bc6a7ef9dbL    # 22.5185

    const-wide v13, 0x405615fbe76c8b44L    # 88.3435

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Chetla Agrani Club"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x1d

    aput-object v1, v0, v5

    .line 19
    nop

    .line 51
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036822d0e560419L    # 22.5085

    const-wide v13, 0x405615844d013a93L    # 88.3362

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Suruchi Sangha"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x1e

    aput-object v1, v0, v5

    .line 19
    nop

    .line 52
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036828240b78034L    # 22.5098

    const-wide v13, 0x4056164dd2f1a9fcL    # 88.3485

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Mudiali Club"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x1f

    aput-object v1, v0, v5

    .line 19
    nop

    .line 53
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403682de00d1b717L    # 22.5112

    const-wide v9, 0x40561669ad42c3caL    # 88.3502

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Shib Mandir"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x20

    aput-object v1, v0, v5

    .line 19
    nop

    .line 54
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403683f7ced91687L    # 22.5155

    const-wide v9, 0x4056162d0e560419L    # 88.3465

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Badamtala Ashar Sangha"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x21

    aput-object v1, v0, v5

    .line 19
    nop

    .line 55
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403683c9eecbfb16L    # 22.5148

    const-wide v9, 0x405616219652bd3cL    # 88.3458

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "66 Pally"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x22

    aput-object v1, v0, v5

    .line 19
    nop

    .line 56
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403678f5c28f5c29L    # 22.4725

    const-wide v9, 0x40561795810624ddL    # 88.3685

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Naktala Udayan Sangha"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x23

    aput-object v1, v0, v5

    .line 19
    nop

    .line 57
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403681a9fbe76c8bL    # 22.5065

    invoke-direct {v1, v5, v6, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Babubagan Club"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x24

    aput-object v1, v0, v5

    .line 19
    nop

    .line 58
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403680e560418937L    # 22.5035

    invoke-direct {v1, v5, v6, v3, v4}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Selimpur Pally"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x25

    aput-object v1, v0, v5

    .line 19
    nop

    .line 59
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403680624dd2f1aaL    # 22.5015

    const-wide v7, 0x40561753f7ced917L    # 88.3645

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Jodhpur Park"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x26

    aput-object v1, v0, v5

    .line 19
    nop

    .line 60
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036878d4fdf3b64L    # 22.5295

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Bhowanipore 75 Palli"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x27

    aput-object v1, v0, v5

    .line 19
    nop

    .line 61
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036872b020c49baL    # 22.528

    const-wide v7, 0x405616353f7ced91L    # 88.347

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Bakul Bagan Sarbojanin"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x28

    aput-object v1, v0, v5

    .line 19
    nop

    .line 62
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40367f9db22d0e56L    # 22.4985

    const-wide v7, 0x405614624dd2f1aaL    # 88.3185

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Behala Club"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x29

    aput-object v1, v0, v5

    .line 19
    nop

    .line 63
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40367f1a9fbe76c9L    # 22.4965

    const-wide v7, 0x405614395810624eL    # 88.316

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Behala Nutan Dal"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x2a

    aput-object v1, v0, v5

    .line 19
    nop

    .line 64
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40367b851eb851ecL    # 22.4825

    const-wide v7, 0x40561428f5c28f5cL    # 88.315

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Barisha Club"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x2b

    aput-object v1, v0, v5

    .line 19
    nop

    .line 67
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036f9ba5e353f7dL    # 22.9755

    const-wide v7, 0x40561bda5119ce07L    # 88.4352

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Kalyani ITI More (Luminous Pandal)"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x2c

    aput-object v1, v0, v5

    .line 19
    nop

    .line 68
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036fa5e353f7ceeL    # 22.978

    const-wide v7, 0x40561b95810624ddL    # 88.431

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Kalyani Central Park (A9 Club)"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x2d

    aput-object v1, v0, v5

    .line 19
    nop

    .line 69
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036fb4395810625L    # 22.9815

    const-wide v7, 0x40561b6c8b439581L    # 88.4285

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Twin Lake Sarbojanin (B-Block)"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x2e

    aput-object v1, v0, v5

    .line 19
    nop

    .line 70
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036fbe76c8b4396L    # 22.984

    const-wide v7, 0x40561b3333333333L    # 88.425

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Kalyani B-9 Sarbojanin"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x2f

    aput-object v1, v0, v5

    .line 19
    nop

    .line 71
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036f8d4fdf3b646L    # 22.972

    const-wide v7, 0x40561c083126e979L    # 88.438

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Kalyani Rathtala Sarbojanin"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x30

    aput-object v1, v0, v5

    .line 19
    nop

    .line 72
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036f95810624dd3L    # 22.974

    const-wide v7, 0x40561b74bc6a7efaL    # 88.429

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Kalyani A-Block Sarbojanin"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x31

    aput-object v1, v0, v5

    .line 19
    nop

    .line 75
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403698e8a71de69bL    # 22.5973

    const-wide v7, 0x4056174f0d844d01L    # 88.3642

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Shovabazar Boro Rajbari"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x32

    aput-object v1, v0, v5

    .line 19
    nop

    .line 76
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x40369902de00d1b7L    # 22.5977

    const-wide v7, 0x40561758e219652cL    # 88.3648

    invoke-direct {v1, v5, v6, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Shovabazar Choto Rajbari"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x33

    aput-object v1, v0, v5

    .line 19
    nop

    .line 77
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x403697c1bda5119dL    # 22.5928

    const-wide v13, 0x40561762b6ae7d56L    # 88.3654

    invoke-direct {v1, v5, v6, v13, v14}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v5, "Darjipara Mitra Bari"

    invoke-static {v5, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v5, 0x34

    aput-object v1, v0, v5

    .line 19
    nop

    .line 78
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v5, 0x4036972b020c49baL    # 22.5905

    invoke-direct {v1, v5, v6, v3, v4}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Chhatu Babu Latu Babu Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x35

    aput-object v1, v0, v3

    .line 19
    nop

    .line 79
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x403696a7ef9db22dL    # 22.5885

    invoke-direct {v1, v3, v4, v9, v10}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Bholanath Dham Dutta Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x36

    aput-object v1, v0, v3

    .line 19
    nop

    .line 80
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x40369645a1cac083L    # 22.587

    const-wide v5, 0x405617be76c8b439L    # 88.371

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Maniktala Saha Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x37

    aput-object v1, v0, v3

    .line 19
    nop

    .line 81
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x403695e353f7ced9L    # 22.5855

    const-wide v5, 0x4056176c8b439581L    # 88.366

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Laha Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x38

    aput-object v1, v0, v3

    .line 19
    nop

    .line 82
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x4036958e219652bdL    # 22.5842

    const-wide v5, 0x4056174395810625L    # 88.3635

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Shamul Dhone Dutta Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x39

    aput-object v1, v0, v3

    .line 19
    nop

    .line 83
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x403696113404ea4bL    # 22.5862

    invoke-direct {v1, v3, v4, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Daw Bari Bandook Wala"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x3a

    aput-object v1, v0, v3

    .line 19
    nop

    .line 84
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x403695b573eab368L    # 22.5848

    const-wide v5, 0x40561722d0e56042L    # 88.3615

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Jorasanko Shib Krishna Daw Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x3b

    aput-object v1, v0, v3

    .line 19
    nop

    .line 85
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x4036966666666666L    # 22.5875

    const-wide v5, 0x40561774bc6a7efaL    # 88.3665

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Harakutir Ray Banerjee Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x3c

    aput-object v1, v0, v3

    .line 19
    nop

    .line 86
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x403697ef9db22d0eL    # 22.5935

    invoke-direct {v1, v3, v4, v11, v12}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Pathuriaghata Rajbari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x3d

    aput-object v1, v0, v3

    .line 19
    nop

    .line 87
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x40369532617c1bdaL    # 22.5828

    const-wide v5, 0x4056172e48e8a71eL    # 88.3622

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Chorbagan Sil Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x3e

    aput-object v1, v0, v3

    .line 19
    nop

    .line 88
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x403695604189374cL    # 22.5835

    const-wide v5, 0x4056173b645a1cacL    # 88.363

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Chorbagan Mitra Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x3f

    aput-object v1, v0, v3

    .line 19
    nop

    .line 89
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x40369487fcb923a3L    # 22.5802

    invoke-direct {v1, v3, v4, v7, v8}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Thanthania Dutta Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x40

    aput-object v1, v0, v3

    .line 19
    nop

    .line 90
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x40369395810624ddL    # 22.5765

    const-wide v5, 0x405617126e978d50L    # 88.3605

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Badan Chand Roy Bari (Kolutolla Rajbari)"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x41

    aput-object v1, v0, v3

    .line 19
    nop

    .line 91
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x403692d0e5604189L    # 22.5735

    const-wide v5, 0x4056172b020c49baL    # 88.362

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Ramgopal Saha Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x42

    aput-object v1, v0, v3

    .line 19
    nop

    .line 92
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x4036922d0e560419L    # 22.571

    const-wide v5, 0x4056173b645a1cacL    # 88.363

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Nilmoni Dutta Thakur Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x43

    aput-object v1, v0, v3

    .line 19
    nop

    .line 93
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x40369083126e978dL    # 22.5645

    const-wide v5, 0x405616c56d5cfaadL    # 88.3558

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Rani Rashmoni Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x44

    aput-object v1, v0, v3

    .line 19
    nop

    .line 94
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x403686e978d4fdf4L    # 22.527

    const-wide v5, 0x4056165e353f7ceeL    # 88.3495

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Mallick Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x45

    aput-object v1, v0, v3

    .line 19
    nop

    .line 95
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x40367be76c8b4396L    # 22.484

    const-wide v5, 0x4056140000000000L    # 88.3125

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Sabarna Roy Chowdhury Atchala Bari"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x46

    aput-object v1, v0, v3

    .line 19
    nop

    .line 96
    new-instance v1, Lcom/google/android/gms/maps/model/LatLng;

    const-wide v3, 0x40367c6a7ef9db23L    # 22.486

    const-wide v5, 0x405614189374bc6aL    # 88.314

    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    const-string v3, "Amarendra Bhavan Durga Puja (Roy Bari)"

    invoke-static {v3, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v3, 0x47

    aput-object v1, v0, v3

    .line 19
    nop

    .line 17
    invoke-static {v0}, Lkotlin/collections/MapsKt;->mapOf([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lcom/example/location/PandalCoordinates;->knownCoordinates:Ljava/util/Map;

    sput v2, Lcom/example/location/PandalCoordinates;->$stable:I

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getCoordinates(Lcom/example/data/PandalItem;)Lcom/google/android/gms/maps/model/LatLng;
    .locals 12
    .param p1, "pandal"    # Lcom/example/data/PandalItem;

    const-string v0, "pandal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    sget-object v0, Lcom/example/location/PandalCoordinates;->knownCoordinates:Ljava/util/Map;

    invoke-virtual {p1}, Lcom/example/data/PandalItem;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/maps/model/LatLng;

    if-eqz v0, :cond_0

    .line 127
    .local v0, "it\\1":Lcom/google/android/gms/maps/model/LatLng;
    const/4 v1, 0x0

    .line 100
    .local v1, "$i$a$-let-PandalCoordinates$getCoordinates$1\\1\\100\\0":I
    return-object v0

    .line 102
    .end local v0    # "it\\1":Lcom/google/android/gms/maps/model/LatLng;
    .end local v1    # "$i$a$-let-PandalCoordinates$getCoordinates$1\\1\\100\\0":I
    :cond_0
    sget-object v0, Lcom/example/location/PandalCoordinates;->knownCoordinates:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .local v2, "key":Ljava/lang/String;
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/maps/model/LatLng;

    .line 103
    .local v1, "latLng":Lcom/google/android/gms/maps/model/LatLng;
    invoke-virtual {p1}, Lcom/example/data/PandalItem;->getName()Ljava/lang/String;

    move-result-object v3

    check-cast v3, Ljava/lang/CharSequence;

    move-object v4, v2

    check-cast v4, Ljava/lang/CharSequence;

    const/4 v5, 0x1

    invoke-static {v3, v4, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_2

    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    invoke-virtual {p1}, Lcom/example/data/PandalItem;->getName()Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v3, v4, v5}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 104
    :cond_2
    return-object v1

    .line 109
    .end local v1    # "latLng":Lcom/google/android/gms/maps/model/LatLng;
    .end local v2    # "key":Ljava/lang/String;
    :cond_3
    invoke-virtual {p1}, Lcom/example/data/PandalItem;->getZone()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "toUpperCase(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .local v0, "zone":Ljava/lang/String;
    invoke-virtual {p1}, Lcom/example/data/PandalItem;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    .line 111
    .local v1, "hashCode":I
    rem-int/lit8 v2, v1, 0x64

    add-int/lit8 v2, v2, -0x32

    int-to-double v2, v2

    const-wide v4, 0x3f23a92a30553261L    # 1.5E-4

    mul-double/2addr v2, v4

    .line 112
    .local v2, "latJitter":D
    div-int/lit8 v6, v1, 0x64

    rem-int/lit8 v6, v6, 0x64

    add-int/lit8 v6, v6, -0x32

    int-to-double v6, v6

    mul-double/2addr v6, v4

    .line 114
    .local v6, "lngJitter":D
    nop

    .line 115
    move-object v4, v0

    check-cast v4, Ljava/lang/CharSequence;

    const-string v5, "KALYANI"

    check-cast v5, Ljava/lang/CharSequence;

    const/4 v8, 0x0

    const/4 v9, 0x2

    const/4 v10, 0x0

    invoke-static {v4, v5, v8, v9, v10}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7

    invoke-virtual {p1}, Lcom/example/data/PandalItem;->getTrailType()Lcom/example/data/TrailType;

    move-result-object v4

    sget-object v5, Lcom/example/data/TrailType;->KALYANI:Lcom/example/data/TrailType;

    if-ne v4, v5, :cond_4

    goto/16 :goto_1

    .line 117
    :cond_4
    move-object v4, v0

    check-cast v4, Ljava/lang/CharSequence;

    const-string v5, "SOUTH"

    check-cast v5, Ljava/lang/CharSequence;

    invoke-static {v4, v5, v8, v9, v10}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    move-object v4, v0

    check-cast v4, Ljava/lang/CharSequence;

    const-string v5, "GARIAHAT"

    check-cast v5, Ljava/lang/CharSequence;

    invoke-static {v4, v5, v8, v9, v10}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    move-object v4, v0

    check-cast v4, Ljava/lang/CharSequence;

    const-string v5, "BEHALA"

    check-cast v5, Ljava/lang/CharSequence;

    invoke-static {v4, v5, v8, v9, v10}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    .line 118
    move-object v4, v0

    check-cast v4, Ljava/lang/CharSequence;

    const-string v5, "CHETLA"

    check-cast v5, Ljava/lang/CharSequence;

    invoke-static {v4, v5, v8, v9, v10}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    move-object v4, v0

    check-cast v4, Ljava/lang/CharSequence;

    const-string v5, "BHOWANIPORE"

    check-cast v5, Ljava/lang/CharSequence;

    invoke-static {v4, v5, v8, v9, v10}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    move-object v4, v0

    check-cast v4, Ljava/lang/CharSequence;

    const-string v5, "ALIPORE"

    check-cast v5, Ljava/lang/CharSequence;

    invoke-static {v4, v5, v8, v9, v10}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    .line 119
    invoke-virtual {p1}, Lcom/example/data/PandalItem;->getTrailType()Lcom/example/data/TrailType;

    move-result-object v4

    sget-object v5, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    if-ne v4, v5, :cond_5

    goto :goto_0

    .line 122
    :cond_5
    new-instance v4, Lcom/google/android/gms/maps/model/LatLng;

    sget-object v5, Lcom/example/location/PandalCoordinates;->NORTH_KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    iget-wide v8, v5, Lcom/google/android/gms/maps/model/LatLng;->latitude:D

    add-double/2addr v8, v2

    sget-object v5, Lcom/example/location/PandalCoordinates;->NORTH_KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    iget-wide v10, v5, Lcom/google/android/gms/maps/model/LatLng;->longitude:D

    add-double/2addr v10, v6

    invoke-direct {v4, v8, v9, v10, v11}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    goto :goto_2

    .line 120
    :cond_6
    :goto_0
    new-instance v4, Lcom/google/android/gms/maps/model/LatLng;

    sget-object v5, Lcom/example/location/PandalCoordinates;->SOUTH_KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    iget-wide v8, v5, Lcom/google/android/gms/maps/model/LatLng;->latitude:D

    add-double/2addr v8, v2

    sget-object v5, Lcom/example/location/PandalCoordinates;->SOUTH_KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    iget-wide v10, v5, Lcom/google/android/gms/maps/model/LatLng;->longitude:D

    add-double/2addr v10, v6

    invoke-direct {v4, v8, v9, v10, v11}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    goto :goto_2

    .line 116
    :cond_7
    :goto_1
    new-instance v4, Lcom/google/android/gms/maps/model/LatLng;

    sget-object v5, Lcom/example/location/PandalCoordinates;->KALYANI_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    iget-wide v8, v5, Lcom/google/android/gms/maps/model/LatLng;->latitude:D

    add-double/2addr v8, v2

    sget-object v5, Lcom/example/location/PandalCoordinates;->KALYANI_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    iget-wide v10, v5, Lcom/google/android/gms/maps/model/LatLng;->longitude:D

    add-double/2addr v10, v6

    invoke-direct {v4, v8, v9, v10, v11}, Lcom/google/android/gms/maps/model/LatLng;-><init>(DD)V

    .line 114
    :goto_2
    return-object v4
.end method

.method public final getKALYANI_CENTER()Lcom/google/android/gms/maps/model/LatLng;
    .locals 1

    .line 15
    sget-object v0, Lcom/example/location/PandalCoordinates;->KALYANI_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    return-object v0
.end method

.method public final getKOLKATA_CENTER()Lcom/google/android/gms/maps/model/LatLng;
    .locals 1

    .line 12
    sget-object v0, Lcom/example/location/PandalCoordinates;->KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    return-object v0
.end method

.method public final getNORTH_KOLKATA_CENTER()Lcom/google/android/gms/maps/model/LatLng;
    .locals 1

    .line 13
    sget-object v0, Lcom/example/location/PandalCoordinates;->NORTH_KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    return-object v0
.end method

.method public final getSOUTH_KOLKATA_CENTER()Lcom/google/android/gms/maps/model/LatLng;
    .locals 1

    .line 14
    sget-object v0, Lcom/example/location/PandalCoordinates;->SOUTH_KOLKATA_CENTER:Lcom/google/android/gms/maps/model/LatLng;

    return-object v0
.end method
