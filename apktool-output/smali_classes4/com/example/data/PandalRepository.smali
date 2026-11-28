.class public final Lcom/example/data/PandalRepository;
.super Ljava/lang/Object;
.source "PandalData.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPandalData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PandalData.kt\ncom/example/data/PandalRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1635:1\n1869#2,2:1636\n1869#2,2:1638\n1869#2,2:1640\n1#3:1642\n*S KotlinDebug\n*F\n+ 1 PandalData.kt\ncom/example/data/PandalRepository\n*L\n1624#1:1636,2\n1625#1:1638,2\n1626#1:1640,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005J\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u0005J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u001bR\u0017\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u0008R\u0017\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\u0008R\u0011\u0010\r\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u0008R\u0017\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0008\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/example/data/PandalRepository;",
        "",
        "<init>",
        "()V",
        "northKolkataZones",
        "",
        "Lcom/example/data/ZoneSection;",
        "getNorthKolkataZones",
        "()Ljava/util/List;",
        "southKolkataZones",
        "getSouthKolkataZones",
        "bonediBariZones",
        "getBonediBariZones",
        "kalyaniZone",
        "getKalyaniZone",
        "()Lcom/example/data/ZoneSection;",
        "metroParts",
        "Lcom/example/data/MetroPartData;",
        "getMetroParts",
        "localTrainRoutes",
        "Lcom/example/data/LocalTrainRouteData;",
        "getLocalTrainRoutes",
        "getAllZones",
        "getAllPandals",
        "Lcom/example/data/PandalItem;",
        "getPandalById",
        "id",
        "",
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

.field public static final INSTANCE:Lcom/example/data/PandalRepository;

.field private static final bonediBariZones:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/data/ZoneSection;",
            ">;"
        }
    .end annotation
.end field

.field private static final kalyaniZone:Lcom/example/data/ZoneSection;

.field private static final localTrainRoutes:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/data/LocalTrainRouteData;",
            ">;"
        }
    .end annotation
.end field

.field private static final metroParts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/data/MetroPartData;",
            ">;"
        }
    .end annotation
.end field

.field private static final northKolkataZones:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/data/ZoneSection;",
            ">;"
        }
    .end annotation
.end field

.field private static final southKolkataZones:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/data/ZoneSection;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 54

    new-instance v0, Lcom/example/data/PandalRepository;

    invoke-direct {v0}, Lcom/example/data/PandalRepository;-><init>()V

    sput-object v0, Lcom/example/data/PandalRepository;->INSTANCE:Lcom/example/data/PandalRepository;

    .line 197
    nop

    .line 198
    const/16 v0, 0xa

    new-array v1, v0, [Lcom/example/data/ZoneSection;

    new-instance v2, Lcom/example/data/ZoneSection;

    .line 199
    nop

    .line 200
    nop

    .line 201
    nop

    .line 202
    sget-object v6, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    .line 204
    const/4 v14, 0x5

    new-array v3, v14, [Lcom/example/data/PandalItem;

    new-instance v15, Lcom/example/data/PandalItem;

    sget-object v19, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v26, 0x3d0

    const/16 v27, 0x0

    const-string v16, "n_mani_1"

    const-string v17, "Chaltabagan Sarbojanin"

    const-string v18, "MANIKTALA"

    const/16 v20, 0x0

    const-string v21, "Maniktala Chaltabagan Durga Puja, Kolkata"

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-direct/range {v15 .. v27}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v16, 0x0

    aput-object v15, v3, v16

    .line 205
    new-instance v17, Lcom/example/data/PandalItem;

    sget-object v21, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v28, 0x3d0

    const/16 v29, 0x0

    const-string v18, "n_mani_2"

    const-string v19, "Chaltabagan Loha Patti"

    const-string v20, "MANIKTALA"

    const-string v23, "Chaltabagan Loha Patti Durga Puja, Maniktala, Kolkata"

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    invoke-direct/range {v17 .. v29}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v15, 0x1

    aput-object v17, v3, v15

    .line 204
    nop

    .line 206
    new-instance v18, Lcom/example/data/PandalItem;

    sget-object v22, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v29, 0x390

    const/16 v30, 0x0

    const-string v19, "n_mani_3"

    const-string v20, "Simla Bayam Samity"

    const-string v21, "MANIKTALA"

    const/16 v23, 0x0

    const-string v24, "Simla Byam Samity Durga Puja, Kolkata"

    const-string v25, "Historic 1920s traditional gym committee"

    const/16 v27, 0x0

    const/16 v28, 0x0

    invoke-direct/range {v18 .. v30}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v4, 0x2

    aput-object v18, v3, v4

    .line 204
    nop

    .line 207
    new-instance v19, Lcom/example/data/PandalItem;

    sget-object v23, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v30, 0x3d0

    const/16 v31, 0x0

    const-string v20, "n_mani_4"

    const-string v21, "Lala Bagan"

    const-string v22, "MANIKTALA"

    const/16 v24, 0x0

    const-string v25, "Lalabagan Sarbojanin Durga Puja, Kolkata"

    const/16 v28, 0x0

    const/16 v29, 0x0

    invoke-direct/range {v19 .. v31}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v5, 0x3

    aput-object v19, v3, v5

    .line 204
    nop

    .line 208
    new-instance v20, Lcom/example/data/PandalItem;

    sget-object v24, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v31, 0x3d0

    const/16 v32, 0x0

    const-string v21, "n_mani_5"

    const-string v22, "Kar Bagan"

    const-string v23, "MANIKTALA"

    const/16 v25, 0x0

    const-string v26, "Karbagan Sarbojanin Durga Puja, Kolkata"

    const/16 v29, 0x0

    const/16 v30, 0x0

    invoke-direct/range {v20 .. v32}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v7, 0x4

    aput-object v20, v3, v7

    .line 204
    nop

    .line 203
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    .line 198
    const/16 v12, 0x1e0

    const/4 v13, 0x0

    move v8, v7

    move-object v7, v3

    const-string v3, "north_maniktala"

    move v9, v4

    const-string v4, "MANIKTALA"

    move v10, v5

    const-string v5, "Code"

    move v11, v8

    const/4 v8, 0x0

    move/from16 v17, v9

    const/4 v9, 0x0

    move/from16 v18, v10

    const/4 v10, 0x0

    move/from16 v19, v11

    const/4 v11, 0x0

    move/from16 v20, v15

    move/from16 v15, v17

    move/from16 v0, v19

    move/from16 v17, v14

    move/from16 v14, v18

    invoke-direct/range {v2 .. v13}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v2, v1, v16

    .line 211
    new-instance v21, Lcom/example/data/ZoneSection;

    .line 212
    nop

    .line 213
    nop

    .line 214
    nop

    .line 215
    sget-object v25, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    .line 217
    const/4 v2, 0x7

    new-array v3, v2, [Lcom/example/data/PandalItem;

    new-instance v26, Lcom/example/data/PandalItem;

    sget-object v30, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v37, 0x3d0

    const/16 v38, 0x0

    const-string v27, "n_ulta_1"

    const-string v28, "Ultadanga Pallyshree"

    const-string v29, "ULTADANGA"

    const/16 v31, 0x0

    const-string v32, "Ultadanga Pallyshree Durga Puja, Kolkata"

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    invoke-direct/range {v26 .. v38}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v3, v16

    .line 218
    new-instance v27, Lcom/example/data/PandalItem;

    sget-object v31, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v38, 0x3d0

    const/16 v39, 0x0

    const-string v28, "n_ulta_2"

    const-string v29, "Ultadanga Sangrami"

    const-string v30, "ULTADANGA"

    const/16 v32, 0x0

    const-string v33, "Ultadanga Sangrami Durga Puja, Kolkata"

    const/16 v36, 0x0

    const/16 v37, 0x0

    invoke-direct/range {v27 .. v39}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v27, v3, v20

    .line 217
    nop

    .line 219
    new-instance v28, Lcom/example/data/PandalItem;

    sget-object v32, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v39, 0x3d0

    const/16 v40, 0x0

    const-string v29, "n_ulta_3"

    const-string v30, "Ultadanga Yuba Brindra"

    const-string v31, "ULTADANGA"

    const/16 v33, 0x0

    const-string v34, "Ultadanga Yuba Brinda Durga Puja, Kolkata"

    const/16 v37, 0x0

    const/16 v38, 0x0

    invoke-direct/range {v28 .. v40}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v3, v15

    .line 217
    nop

    .line 220
    new-instance v29, Lcom/example/data/PandalItem;

    sget-object v33, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v40, 0x3d0

    const/16 v41, 0x0

    const-string v30, "n_ulta_4"

    const-string v31, "Telenga Bagan Sarbojanin"

    const-string v32, "ULTADANGA"

    const/16 v34, 0x0

    const-string v35, "Telengabagan Sarbojanin Durgotsab, Kolkata"

    const/16 v38, 0x0

    const/16 v39, 0x0

    invoke-direct/range {v29 .. v41}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v3, v14

    .line 217
    nop

    .line 221
    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v41, 0x3d0

    const/16 v42, 0x0

    const-string v31, "n_ulta_5"

    const-string v32, "Gouriberia Sarbojanin"

    const-string v33, "ULTADANGA"

    const/16 v35, 0x0

    const-string v36, "Gouriberia Sarbojanin Durga Puja, Kolkata"

    const/16 v39, 0x0

    const/16 v40, 0x0

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v3, v0

    .line 217
    nop

    .line 222
    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v42, 0x3d0

    const/16 v43, 0x0

    const-string v32, "n_ulta_6"

    const-string v33, "Golaghat Sarbojanin"

    const-string v34, "ULTADANGA"

    const/16 v36, 0x0

    const-string v37, "Golaghat Sarbojanin Durga Puja, Kolkata"

    const/16 v40, 0x0

    const/16 v41, 0x0

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v3, v17

    .line 217
    nop

    .line 223
    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v43, 0x3d0

    const/16 v44, 0x0

    const-string v33, "n_ulta_7"

    const-string v34, "Karbagan Sarbojanin Durga Puja"

    const-string v35, "ULTADANGA"

    const/16 v37, 0x0

    const-string v38, "Karbagan Sarbojanin Durga Puja, Ultadanga, Kolkata"

    const/16 v41, 0x0

    const/16 v42, 0x0

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v4, 0x6

    aput-object v32, v3, v4

    .line 217
    nop

    .line 216
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v26

    .line 211
    const/16 v31, 0x1e0

    const/16 v32, 0x0

    const-string v22, "north_ultadanga"

    const-string v23, "ULTADANGA"

    const-string v24, "Code"

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    invoke-direct/range {v21 .. v32}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v21, v1, v20

    .line 198
    nop

    .line 226
    new-instance v22, Lcom/example/data/ZoneSection;

    .line 227
    nop

    .line 228
    nop

    .line 229
    nop

    .line 230
    sget-object v26, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    .line 232
    new-instance v27, Lcom/example/data/PandalItem;

    sget-object v31, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v38, 0x390

    const-string v28, "n_bagui_1"

    const-string v29, "Praffulakanan"

    const-string v30, "BAGUIHATI"

    const-string v33, "Prafulla Kanan Durga Puja, Baguiati, Kolkata"

    const-string v34, "VIP Road corridor crowd attraction"

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    invoke-direct/range {v27 .. v39}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 231
    invoke-static/range {v27 .. v27}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v27

    .line 226
    const/16 v32, 0x1e0

    const/16 v33, 0x0

    const-string v23, "north_baguihati"

    const-string v24, "BAGUIHATI"

    const-string v25, "Code"

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    invoke-direct/range {v22 .. v33}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v22, v1, v15

    .line 198
    nop

    .line 235
    new-instance v23, Lcom/example/data/ZoneSection;

    .line 236
    nop

    .line 237
    nop

    .line 238
    nop

    .line 239
    sget-object v27, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    .line 241
    new-array v3, v0, [Lcom/example/data/PandalItem;

    new-instance v28, Lcom/example/data/PandalItem;

    sget-object v32, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v39, 0x3d0

    const-string v29, "n_kakur_1"

    const-string v30, "Kakurgachi Yubak Brindra"

    const-string v31, "KAKURGACHI"

    const-string v34, "Kankurgachi Yubak Brinda Durga Puja, Kolkata"

    const/16 v37, 0x0

    const/16 v38, 0x0

    invoke-direct/range {v28 .. v40}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v3, v16

    .line 242
    new-instance v29, Lcom/example/data/PandalItem;

    sget-object v33, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v40, 0x3d0

    const-string v30, "n_kakur_2"

    const-string v31, "Kakurgachi Mitali Sangha"

    const-string v32, "KAKURGACHI"

    const/16 v34, 0x0

    const-string v35, "Kankurgachi Mitali Sangha Durga Puja, Kolkata"

    const/16 v38, 0x0

    const/16 v39, 0x0

    invoke-direct/range {v29 .. v41}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v3, v20

    .line 241
    nop

    .line 243
    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v41, 0x3d0

    const/16 v42, 0x0

    const-string v31, "n_kakur_3"

    const-string v32, "Beleghata 33 Pally"

    const-string v33, "KAKURGACHI"

    const/16 v35, 0x0

    const-string v36, "Beliaghata 33 Pally Durga Puja, Kolkata"

    const/16 v39, 0x0

    const/16 v40, 0x0

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v3, v15

    .line 241
    nop

    .line 244
    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v42, 0x3d0

    const/16 v43, 0x0

    const-string v32, "n_kakur_4"

    const-string v33, "Beleghata Sandhani"

    const-string v34, "KAKURGACHI"

    const/16 v36, 0x0

    const-string v37, "Beliaghata Sandhani Club Durga Puja, Kolkata"

    const/16 v40, 0x0

    const/16 v41, 0x0

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v3, v14

    .line 241
    nop

    .line 240
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v28

    .line 235
    const/16 v33, 0x1e0

    const/16 v34, 0x0

    const-string v24, "north_kakurgachi"

    const-string v25, "KAKURGACHI"

    const-string v26, "Code"

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    invoke-direct/range {v23 .. v34}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v23, v1, v14

    .line 198
    nop

    .line 247
    new-instance v24, Lcom/example/data/ZoneSection;

    .line 248
    nop

    .line 249
    nop

    .line 250
    nop

    .line 251
    sget-object v28, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    .line 253
    new-array v3, v0, [Lcom/example/data/PandalItem;

    new-instance v29, Lcom/example/data/PandalItem;

    sget-object v33, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v40, 0x3d0

    const/16 v41, 0x0

    const-string v30, "n_ahiri_1"

    const-string v31, "Shobhabajar Rajbari"

    const-string v32, "AHIRITOLA"

    const-string v35, "Shobhabazar Rajbari Durga Puja, Kolkata"

    const/16 v37, 0x0

    const/16 v39, 0x0

    invoke-direct/range {v29 .. v41}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v3, v16

    .line 254
    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v41, 0x3d0

    const/16 v42, 0x0

    const-string v31, "n_ahiri_2"

    const-string v32, "Ahiritola Sarbojanin"

    const-string v33, "AHIRITOLA"

    const/16 v35, 0x0

    const-string v36, "Ahiritola Sarbojanin Durgotsab, Kolkata"

    const/16 v39, 0x0

    const/16 v40, 0x0

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v3, v20

    .line 253
    nop

    .line 255
    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v42, 0x3d0

    const-string v32, "n_ahiri_3"

    const-string v33, "Ahiritola Jubak Brindra"

    const-string v34, "AHIRITOLA"

    const/16 v36, 0x0

    const-string v37, "Ahiritola Jubak Brinda Durga Puja, Kolkata"

    const/16 v40, 0x0

    const/16 v41, 0x0

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v3, v15

    .line 253
    nop

    .line 256
    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v43, 0x3d0

    const-string v33, "n_ahiri_4"

    const-string v34, "Shobhabajar Sarbojanin"

    const-string v35, "AHIRITOLA"

    const/16 v37, 0x0

    const-string v38, "Shobhabazar Sarbojanin Durga Puja, Kolkata"

    const/16 v41, 0x0

    const/16 v42, 0x0

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v32, v3, v14

    .line 253
    nop

    .line 252
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 247
    const/16 v34, 0x1e0

    const/16 v35, 0x0

    const-string v25, "north_ahiritola"

    const-string v26, "AHIRITOLA"

    const-string v27, "Code"

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    invoke-direct/range {v24 .. v35}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v24, v1, v0

    .line 198
    nop

    .line 259
    new-instance v25, Lcom/example/data/ZoneSection;

    .line 260
    nop

    .line 261
    nop

    .line 262
    nop

    .line 263
    sget-object v29, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    .line 265
    new-array v3, v15, [Lcom/example/data/PandalItem;

    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v41, 0x3d0

    const/16 v42, 0x0

    const-string v31, "n_bara_1"

    const-string v32, "Baranagar Netaji Colony Low Land"

    const-string v33, "BARANAGAR & SINTHI MORE"

    const-string v36, "Netaji Colony Lowland Durga Puja, Baranagar, Kolkata"

    const/16 v38, 0x0

    const/16 v40, 0x0

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v3, v16

    .line 266
    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v42, 0x3d0

    const/16 v43, 0x0

    const-string v32, "n_bara_2"

    const-string v33, "Baranagar Dada Bhai Sangha"

    const-string v34, "BARANAGAR & SINTHI MORE"

    const/16 v36, 0x0

    const-string v37, "Baranagar Dadabhai Sangha Durga Puja, Kolkata"

    const/16 v40, 0x0

    const/16 v41, 0x0

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v3, v20

    .line 265
    nop

    .line 264
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 259
    const/16 v35, 0x1e0

    const-string v26, "north_baranagar"

    const-string v27, "BARANAGAR & SINTHI MORE"

    const-string v28, "Code"

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    invoke-direct/range {v25 .. v36}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v25, v1, v17

    .line 198
    nop

    .line 269
    new-instance v26, Lcom/example/data/ZoneSection;

    .line 270
    nop

    .line 271
    nop

    .line 272
    nop

    .line 273
    sget-object v30, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    .line 275
    new-array v3, v14, [Lcom/example/data/PandalItem;

    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const-string v32, "n_mgr_1"

    const-string v33, "Santosh Mitra Square"

    const-string v34, "MAHATMA GANDHI ROAD"

    const-string v37, "Santosh Mitra Square Durga Puja, Kolkata"

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v3, v16

    .line 276
    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v43, 0x3d0

    const-string v33, "n_mgr_2"

    const-string v34, "Collage Square"

    const-string v35, "MAHATMA GANDHI ROAD"

    const/16 v37, 0x0

    const-string v38, "College Square Durga Puja, Kolkata"

    const/16 v41, 0x0

    const/16 v42, 0x0

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v32, v3, v20

    .line 275
    nop

    .line 277
    new-instance v33, Lcom/example/data/PandalItem;

    sget-object v37, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v44, 0x3d0

    const/16 v45, 0x0

    const-string v34, "n_mgr_3"

    const-string v35, "MD Ali Park"

    const-string v36, "MAHATMA GANDHI ROAD"

    const/16 v38, 0x0

    const-string v39, "Md Ali Park Durga Puja, Kolkata"

    const/16 v42, 0x0

    const/16 v43, 0x0

    invoke-direct/range {v33 .. v45}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v33, v3, v15

    .line 275
    nop

    .line 274
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 269
    const/16 v36, 0x1e0

    const/16 v37, 0x0

    const-string v27, "north_mgroad"

    const-string v28, "MAHATMA GANDHI ROAD"

    const-string v29, "Code"

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    invoke-direct/range {v26 .. v37}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v1, v4

    .line 198
    nop

    .line 280
    new-instance v27, Lcom/example/data/ZoneSection;

    .line 281
    nop

    .line 282
    nop

    .line 283
    nop

    .line 284
    sget-object v31, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    .line 286
    const/16 v3, 0xa

    new-array v5, v3, [Lcom/example/data/PandalItem;

    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v43, 0x3d0

    const/16 v44, 0x0

    const-string v33, "n_dum_1"

    const-string v34, "Sreebhuumi Sporting Club"

    const-string v35, "DUMDUM & LAKE TOWN"

    const-string v38, "Sreebhumi Sporting Club Durga Puja, Lake Town, Kolkata"

    const/16 v39, 0x0

    const/16 v42, 0x0

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v32, v5, v16

    .line 287
    new-instance v33, Lcom/example/data/PandalItem;

    sget-object v37, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v44, 0x3d0

    const-string v34, "n_dum_2"

    const-string v35, "Dakhhindari Youth"

    const-string v36, "DUMDUM & LAKE TOWN"

    const/16 v38, 0x0

    const-string v39, "Dakshindari Youth Club Durga Puja, Kolkata"

    const/16 v42, 0x0

    const/16 v43, 0x0

    invoke-direct/range {v33 .. v45}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v33, v5, v20

    .line 286
    nop

    .line 288
    new-instance v34, Lcom/example/data/PandalItem;

    sget-object v38, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v45, 0x3d0

    const/16 v46, 0x0

    const-string v35, "n_dum_3"

    const-string v36, "Dumdum Park Sarbojanin"

    const-string v37, "DUMDUM & LAKE TOWN"

    const/16 v39, 0x0

    const-string v40, "Dumdum Park Sarbojanin Durga Puja, Kolkata"

    const/16 v43, 0x0

    const/16 v44, 0x0

    invoke-direct/range {v34 .. v46}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v34, v5, v15

    .line 286
    nop

    .line 289
    new-instance v35, Lcom/example/data/PandalItem;

    sget-object v39, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v46, 0x3d0

    const/16 v47, 0x0

    const-string v36, "n_dum_4"

    const-string v37, "Dumdum Park Tarun Sangha"

    const-string v38, "DUMDUM & LAKE TOWN"

    const/16 v40, 0x0

    const-string v41, "Dum Dum Park Tarun Sangha Durga Puja, Kolkata"

    const/16 v44, 0x0

    const/16 v45, 0x0

    invoke-direct/range {v35 .. v47}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v35, v5, v14

    .line 286
    nop

    .line 290
    new-instance v36, Lcom/example/data/PandalItem;

    sget-object v40, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v47, 0x3d0

    const/16 v48, 0x0

    const-string v37, "n_dum_5"

    const-string v38, "Dumdum Tarun Dol"

    const-string v39, "DUMDUM & LAKE TOWN"

    const/16 v41, 0x0

    const-string v42, "Dumdum Park Tarun Dal Durga Puja, Kolkata"

    const/16 v45, 0x0

    const/16 v46, 0x0

    invoke-direct/range {v36 .. v48}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v36, v5, v0

    .line 286
    nop

    .line 291
    new-instance v37, Lcom/example/data/PandalItem;

    sget-object v41, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v48, 0x3d0

    const/16 v49, 0x0

    const-string v38, "n_dum_6"

    const-string v39, "Dumdum Park Yubak Brindra"

    const-string v40, "DUMDUM & LAKE TOWN"

    const/16 v42, 0x0

    const-string v43, "Dumdum Park Yubak Brinda Durga Puja, Kolkata"

    const/16 v46, 0x0

    const/16 v47, 0x0

    invoke-direct/range {v37 .. v49}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v37, v5, v17

    .line 286
    nop

    .line 292
    new-instance v38, Lcom/example/data/PandalItem;

    sget-object v42, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v49, 0x3d0

    const/16 v50, 0x0

    const-string v39, "n_dum_7"

    const-string v40, "Dumdum Park Bharat Chakra"

    const-string v41, "DUMDUM & LAKE TOWN"

    const/16 v43, 0x0

    const-string v44, "Dum Dum Park Bharat Chakra Durga Puja, Kolkata"

    const/16 v47, 0x0

    const/16 v48, 0x0

    invoke-direct/range {v38 .. v50}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v38, v5, v4

    .line 286
    nop

    .line 293
    new-instance v39, Lcom/example/data/PandalItem;

    sget-object v43, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v50, 0x3d0

    const/16 v51, 0x0

    const-string v40, "n_dum_8"

    const-string v41, "Dakhhinpara Durgautsav Committee"

    const-string v42, "DUMDUM & LAKE TOWN"

    const/16 v44, 0x0

    const-string v45, "Dakshinpara Durgotsav Committee, Dumdum, Kolkata"

    const/16 v48, 0x0

    const/16 v49, 0x0

    invoke-direct/range {v39 .. v51}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v39, v5, v2

    .line 286
    nop

    .line 294
    new-instance v40, Lcom/example/data/PandalItem;

    sget-object v44, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v51, 0x3d0

    const/16 v52, 0x0

    const-string v41, "n_dum_9"

    const-string v42, "Laketown Adhibasi Brindra"

    const-string v43, "DUMDUM & LAKE TOWN"

    const/16 v45, 0x0

    const-string v46, "Lake Town Adhibasi Brinda Durga Puja, Kolkata"

    const/16 v49, 0x0

    const/16 v50, 0x0

    invoke-direct/range {v40 .. v52}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v3, 0x8

    aput-object v40, v5, v3

    .line 286
    nop

    .line 295
    new-instance v41, Lcom/example/data/PandalItem;

    sget-object v45, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v52, 0x3d0

    const/16 v53, 0x0

    const-string v42, "n_dum_10"

    const-string v43, "Laketown Netaji Sporting Club"

    const-string v44, "DUMDUM & LAKE TOWN"

    const/16 v46, 0x0

    const-string v47, "Lake Town Netaji Sporting Club Durga Puja, Kolkata"

    const/16 v50, 0x0

    const/16 v51, 0x0

    invoke-direct/range {v41 .. v53}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v6, 0x9

    aput-object v41, v5, v6

    .line 286
    nop

    .line 285
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 280
    const/16 v37, 0x1e0

    const/16 v38, 0x0

    const-string v28, "north_dumdum"

    const-string v29, "DUMDUM & LAKE TOWN"

    const-string v30, "Code"

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    invoke-direct/range {v27 .. v38}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v27, v1, v2

    .line 198
    nop

    .line 298
    new-instance v28, Lcom/example/data/ZoneSection;

    .line 299
    nop

    .line 300
    nop

    .line 301
    nop

    .line 302
    sget-object v32, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    .line 304
    new-array v5, v6, [Lcom/example/data/PandalItem;

    new-instance v33, Lcom/example/data/PandalItem;

    sget-object v37, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v44, 0x3d0

    const/16 v45, 0x0

    const-string v34, "n_shobh_1"

    const-string v35, "Kumartuli Park Sarbojan"

    const-string v36, "SHOBHABAJAR & GIRISH PARK"

    const-string v39, "Kumartuli Park Durga Puja, Kolkata"

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    invoke-direct/range {v33 .. v45}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v33, v5, v16

    .line 305
    new-instance v34, Lcom/example/data/PandalItem;

    sget-object v38, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v45, 0x3d0

    const-string v35, "n_shobh_2"

    const-string v36, "Kumartuli Sarbojanin"

    const-string v37, "SHOBHABAJAR & GIRISH PARK"

    const/16 v39, 0x0

    const-string v40, "Kumartuli Sarbojanin Durgotsab, Kolkata"

    const/16 v43, 0x0

    const/16 v44, 0x0

    invoke-direct/range {v34 .. v46}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v34, v5, v20

    .line 304
    nop

    .line 306
    new-instance v35, Lcom/example/data/PandalItem;

    sget-object v39, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v46, 0x3d0

    const/16 v47, 0x0

    const-string v36, "n_shobh_3"

    const-string v37, "Jagat Mukherjee Park"

    const-string v38, "SHOBHABAJAR & GIRISH PARK"

    const/16 v40, 0x0

    const-string v41, "Jagat Mukherjee Park Durga Puja, Kolkata"

    const/16 v44, 0x0

    const/16 v45, 0x0

    invoke-direct/range {v35 .. v47}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v35, v5, v15

    .line 304
    nop

    .line 307
    new-instance v36, Lcom/example/data/PandalItem;

    sget-object v40, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v47, 0x3d0

    const-string v37, "n_shobh_4"

    const-string v38, "Beniatola"

    const-string v39, "SHOBHABAJAR & GIRISH PARK"

    const/16 v41, 0x0

    const-string v42, "Beniatola Sarbojanin Durga Puja, Kolkata"

    const/16 v45, 0x0

    const/16 v46, 0x0

    invoke-direct/range {v36 .. v48}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v36, v5, v14

    .line 304
    nop

    .line 308
    new-instance v37, Lcom/example/data/PandalItem;

    sget-object v41, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v48, 0x3d0

    const-string v38, "n_shobh_5"

    const-string v39, "Bagbazar Sarbojanin"

    const-string v40, "SHOBHABAJAR & GIRISH PARK"

    const/16 v42, 0x0

    const-string v43, "Baghbazar Sarbojanin Durgotsav, Kolkata"

    const/16 v46, 0x0

    const/16 v47, 0x0

    invoke-direct/range {v37 .. v49}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v37, v5, v0

    .line 304
    nop

    .line 309
    new-instance v38, Lcom/example/data/PandalItem;

    sget-object v42, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v49, 0x3d0

    const-string v39, "n_shobh_6"

    const-string v40, "Pathuriaghata"

    const-string v41, "SHOBHABAJAR & GIRISH PARK"

    const/16 v43, 0x0

    const-string v44, "Pathuriaghata Pancher Palli Durga Puja, Kolkata"

    const/16 v47, 0x0

    const/16 v48, 0x0

    invoke-direct/range {v38 .. v50}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v38, v5, v17

    .line 304
    nop

    .line 310
    new-instance v39, Lcom/example/data/PandalItem;

    sget-object v43, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v50, 0x3d0

    const/16 v51, 0x0

    const-string v40, "n_shobh_7"

    const-string v41, "Chhorbagan Sarbojanin"

    const-string v42, "SHOBHABAJAR & GIRISH PARK"

    const/16 v44, 0x0

    const-string v45, "Chorbagan Sarbojanin Durga Puja, Kolkata"

    const/16 v48, 0x0

    const/16 v49, 0x0

    invoke-direct/range {v39 .. v51}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v39, v5, v4

    .line 304
    nop

    .line 311
    new-instance v40, Lcom/example/data/PandalItem;

    sget-object v44, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v51, 0x3d0

    const/16 v52, 0x0

    const-string v41, "n_shobh_8"

    const-string v42, "Tala Prattya"

    const-string v43, "SHOBHABAJAR & GIRISH PARK"

    const/16 v45, 0x0

    const-string v46, "Tala Prattoy Durga Puja Art, Kolkata"

    const/16 v49, 0x0

    const/16 v50, 0x0

    invoke-direct/range {v40 .. v52}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v40, v5, v2

    .line 304
    nop

    .line 312
    new-instance v41, Lcom/example/data/PandalItem;

    sget-object v45, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v52, 0x3d0

    const-string v42, "n_shobh_9"

    const-string v43, "Tala Barowari"

    const-string v44, "SHOBHABAJAR & GIRISH PARK"

    const/16 v46, 0x0

    const-string v47, "Tala Barowari Durgotsab, Kolkata"

    const/16 v50, 0x0

    const/16 v51, 0x0

    invoke-direct/range {v41 .. v53}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v41, v5, v3

    .line 304
    nop

    .line 303
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v33

    .line 298
    const/16 v38, 0x1e0

    const/16 v39, 0x0

    const-string v29, "north_shobha_girish"

    const-string v30, "SHOBHABAJAR & GIRISH PARK"

    const-string v31, "Code"

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    invoke-direct/range {v28 .. v39}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v1, v3

    .line 198
    nop

    .line 315
    new-instance v29, Lcom/example/data/ZoneSection;

    .line 316
    nop

    .line 317
    nop

    .line 318
    nop

    .line 319
    sget-object v33, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    .line 321
    new-array v5, v4, [Lcom/example/data/PandalItem;

    new-instance v34, Lcom/example/data/PandalItem;

    sget-object v38, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v45, 0x3d0

    const-string v35, "n_shyam_1"

    const-string v36, "Hatibagan Sarbojanin"

    const-string v37, "SHYAMBAJAR & HATIBAGAN"

    const-string v40, "Hatibagan Sarbojanin Durga Puja, Kolkata"

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    invoke-direct/range {v34 .. v46}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v34, v5, v16

    .line 322
    new-instance v35, Lcom/example/data/PandalItem;

    sget-object v39, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v46, 0x3d0

    const/16 v47, 0x0

    const-string v36, "n_shyam_2"

    const-string v37, "Hatibagan Nobin Pally"

    const-string v38, "SHYAMBAJAR & HATIBAGAN"

    const/16 v40, 0x0

    const-string v41, "Hatibagan Nabin Pally Durga Puja, Kolkata"

    const/16 v44, 0x0

    const/16 v45, 0x0

    invoke-direct/range {v35 .. v47}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v35, v5, v20

    .line 321
    nop

    .line 323
    new-instance v36, Lcom/example/data/PandalItem;

    sget-object v40, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v47, 0x3d0

    const-string v37, "n_shyam_3"

    const-string v38, "Nalin Sarkar Street"

    const-string v39, "SHYAMBAJAR & HATIBAGAN"

    const/16 v41, 0x0

    const-string v42, "Nalin Sarkar Street Durga Puja, Kolkata"

    const/16 v45, 0x0

    const/16 v46, 0x0

    invoke-direct/range {v36 .. v48}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v36, v5, v15

    .line 321
    nop

    .line 324
    new-instance v37, Lcom/example/data/PandalItem;

    sget-object v41, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v48, 0x3d0

    const-string v38, "n_shyam_4"

    const-string v39, "Kashibose Lane"

    const-string v40, "SHYAMBAJAR & HATIBAGAN"

    const/16 v42, 0x0

    const-string v43, "Kashi Bose Lane Durga Puja, Kolkata"

    const/16 v46, 0x0

    const/16 v47, 0x0

    invoke-direct/range {v37 .. v49}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v37, v5, v14

    .line 321
    nop

    .line 325
    new-instance v38, Lcom/example/data/PandalItem;

    sget-object v42, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v49, 0x3d0

    const-string v39, "n_shyam_5"

    const-string v40, "Sikdar Bagan"

    const-string v41, "SHYAMBAJAR & HATIBAGAN"

    const/16 v43, 0x0

    const-string v44, "Sikdar Bagan Sadharan Durgotsav, Kolkata"

    const/16 v47, 0x0

    const/16 v48, 0x0

    invoke-direct/range {v38 .. v50}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v38, v5, v0

    .line 321
    nop

    .line 326
    new-instance v39, Lcom/example/data/PandalItem;

    sget-object v43, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v50, 0x3d0

    const/16 v51, 0x0

    const-string v40, "n_shyam_6"

    const-string v41, "Bidhan Sarani Atlas"

    const-string v42, "SHYAMBAJAR & HATIBAGAN"

    const/16 v44, 0x0

    const-string v45, "Bidhan Sarani Atlas Club Durga Puja, Kolkata"

    const/16 v48, 0x0

    const/16 v49, 0x0

    invoke-direct/range {v39 .. v51}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v39, v5, v17

    .line 321
    nop

    .line 320
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v34

    .line 315
    const/16 v39, 0x1e0

    const/16 v40, 0x0

    const-string v30, "north_shyambajar"

    const-string v31, "SHYAMBAJAR & HATIBAGAN"

    const-string v32, "Code"

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    invoke-direct/range {v29 .. v40}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v1, v6

    .line 198
    nop

    .line 197
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sput-object v1, Lcom/example/data/PandalRepository;->northKolkataZones:Ljava/util/List;

    .line 332
    nop

    .line 333
    const/16 v1, 0xd

    new-array v5, v1, [Lcom/example/data/ZoneSection;

    new-instance v21, Lcom/example/data/ZoneSection;

    .line 334
    nop

    .line 335
    nop

    .line 336
    nop

    .line 337
    sget-object v25, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 339
    new-array v7, v4, [Lcom/example/data/PandalItem;

    new-instance v26, Lcom/example/data/PandalItem;

    sget-object v30, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v37, 0x3d0

    const-string v27, "s_khi_1"

    const-string v28, "75 Pally"

    const-string v29, "KHIDIRPUR"

    const/16 v31, 0x0

    const-string v32, "75 Pally Durga Puja, Khidirpur, Kolkata"

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v36, 0x0

    invoke-direct/range {v26 .. v38}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v7, v16

    .line 340
    new-instance v27, Lcom/example/data/PandalItem;

    sget-object v31, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v38, 0x3d0

    const/16 v39, 0x0

    const-string v28, "s_khi_2"

    const-string v29, "25 Pally"

    const-string v30, "KHIDIRPUR"

    const/16 v32, 0x0

    const-string v33, "25 Pally Durga Puja, Kidderpore, Kolkata"

    const/16 v36, 0x0

    const/16 v37, 0x0

    invoke-direct/range {v27 .. v39}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v27, v7, v20

    .line 339
    nop

    .line 341
    new-instance v28, Lcom/example/data/PandalItem;

    sget-object v32, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v39, 0x3d0

    const-string v29, "s_khi_3"

    const-string v30, "Nabarag"

    const-string v31, "KHIDIRPUR"

    const/16 v33, 0x0

    const-string v34, "Nabarag Club Durga Puja, Kidderpore, Kolkata"

    const/16 v37, 0x0

    const/16 v38, 0x0

    invoke-direct/range {v28 .. v40}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v7, v15

    .line 339
    nop

    .line 342
    new-instance v29, Lcom/example/data/PandalItem;

    sget-object v33, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v40, 0x3d0

    const/16 v41, 0x0

    const-string v30, "s_khi_4"

    const-string v31, "Kabi Tritha"

    const-string v32, "KHIDIRPUR"

    const/16 v34, 0x0

    const-string v35, "Kabi Tirtha Durga Puja, Kidderpore, Kolkata"

    const/16 v38, 0x0

    const/16 v39, 0x0

    invoke-direct/range {v29 .. v41}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v7, v14

    .line 339
    nop

    .line 343
    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v41, 0x3d0

    const/16 v42, 0x0

    const-string v31, "s_khi_5"

    const-string v32, "Yubak Sangha"

    const-string v33, "KHIDIRPUR"

    const/16 v35, 0x0

    const-string v36, "Yubak Sangha Durga Puja, Kidderpore, Kolkata"

    const/16 v39, 0x0

    const/16 v40, 0x0

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v7, v0

    .line 339
    nop

    .line 344
    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v42, 0x3d0

    const/16 v43, 0x0

    const-string v32, "s_khi_6"

    const-string v33, "Pally Sharadiya"

    const-string v34, "KHIDIRPUR"

    const/16 v36, 0x0

    const-string v37, "Pally Sharadiya Durga Puja, Kidderpore, Kolkata"

    const/16 v40, 0x0

    const/16 v41, 0x0

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v7, v17

    .line 339
    nop

    .line 338
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v26

    .line 333
    const/16 v31, 0x1e0

    const/16 v32, 0x0

    const-string v22, "south_khidirpur"

    const-string v23, "KHIDIRPUR"

    const-string v24, "ME01/01E"

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    invoke-direct/range {v21 .. v32}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v21, v5, v16

    .line 347
    new-instance v22, Lcom/example/data/ZoneSection;

    .line 348
    nop

    .line 349
    nop

    .line 350
    nop

    .line 351
    sget-object v26, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 353
    new-array v7, v4, [Lcom/example/data/PandalItem;

    new-instance v27, Lcom/example/data/PandalItem;

    sget-object v31, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v38, 0x3d0

    const-string v28, "s_beh_1"

    const-string v29, "SB Park Thakur Pukur"

    const-string v30, "BEHALA"

    const-string v33, "SB Park Durga Puja, Thakurpukur, Behala, Kolkata"

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v37, 0x0

    invoke-direct/range {v27 .. v39}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v27, v7, v16

    .line 354
    new-instance v28, Lcom/example/data/PandalItem;

    sget-object v32, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v39, 0x3d0

    const-string v29, "s_beh_2"

    const-string v30, "Friends Club"

    const-string v31, "BEHALA"

    const/16 v33, 0x0

    const-string v34, "Behala Friends Club Durga Puja, Kolkata"

    const/16 v37, 0x0

    const/16 v38, 0x0

    invoke-direct/range {v28 .. v40}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v7, v20

    .line 353
    nop

    .line 355
    new-instance v29, Lcom/example/data/PandalItem;

    sget-object v33, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v40, 0x3d0

    const/16 v41, 0x0

    const-string v30, "s_beh_3"

    const-string v31, "Barisha Club"

    const-string v32, "BEHALA"

    const/16 v34, 0x0

    const-string v35, "Barisha Club Durga Puja, Kolkata"

    const/16 v38, 0x0

    const/16 v39, 0x0

    invoke-direct/range {v29 .. v41}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v7, v15

    .line 353
    nop

    .line 356
    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v41, 0x3d0

    const/16 v42, 0x0

    const-string v31, "s_beh_4"

    const-string v32, "Barisha Sarbojanin"

    const-string v33, "BEHALA"

    const/16 v35, 0x0

    const-string v36, "Barisha Sarbojanin Durgotsab, Behala, Kolkata"

    const/16 v39, 0x0

    const/16 v40, 0x0

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v7, v14

    .line 353
    nop

    .line 357
    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v42, 0x3d0

    const-string v32, "s_beh_5"

    const-string v33, "Behala Tarun Dol"

    const-string v34, "BEHALA"

    const/16 v36, 0x0

    const-string v37, "Behala Tarun Dal Durga Puja, Kolkata"

    const/16 v40, 0x0

    const/16 v41, 0x0

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v7, v0

    .line 353
    nop

    .line 358
    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v43, 0x3d0

    const-string v33, "s_beh_6"

    const-string v34, "Behala Notun Dol"

    const-string v35, "BEHALA"

    const/16 v37, 0x0

    const-string v38, "Behala Nutan Dal Durga Puja, Kolkata"

    const/16 v41, 0x0

    const/16 v42, 0x0

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v32, v7, v17

    .line 353
    nop

    .line 352
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v27

    .line 347
    const/16 v32, 0x1e0

    const/16 v33, 0x0

    const-string v23, "south_behala"

    const-string v24, "BEHALA"

    const-string v25, "Code"

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    invoke-direct/range {v22 .. v33}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v22, v5, v20

    .line 333
    nop

    .line 361
    new-instance v23, Lcom/example/data/ZoneSection;

    .line 362
    nop

    .line 363
    nop

    .line 364
    nop

    .line 365
    sget-object v27, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 367
    new-array v7, v15, [Lcom/example/data/PandalItem;

    new-instance v28, Lcom/example/data/PandalItem;

    sget-object v32, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v39, 0x3d0

    const-string v29, "s_nalip_1"

    const-string v30, "Suruchi Sangha"

    const-string v31, "NEW ALIPORE"

    const-string v34, "Suruchi Sangha Durga Puja, New Alipore, Kolkata"

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v38, 0x0

    invoke-direct/range {v28 .. v40}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v7, v16

    .line 368
    new-instance v29, Lcom/example/data/PandalItem;

    sget-object v33, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v40, 0x3d0

    const-string v30, "s_nalip_2"

    const-string v31, "Buro Shibtola"

    const-string v32, "NEW ALIPORE"

    const/16 v34, 0x0

    const-string v35, "Buroshibtala Durga Puja, New Alipore, Kolkata"

    const/16 v38, 0x0

    const/16 v39, 0x0

    invoke-direct/range {v29 .. v41}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v7, v20

    .line 367
    nop

    .line 366
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v28

    .line 361
    const/16 v33, 0x1e0

    const-string v24, "south_newalipore"

    const-string v25, "NEW ALIPORE"

    const-string v26, "Code"

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    invoke-direct/range {v23 .. v34}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v23, v5, v15

    .line 333
    nop

    .line 371
    new-instance v24, Lcom/example/data/ZoneSection;

    .line 372
    nop

    .line 373
    nop

    .line 374
    nop

    .line 375
    sget-object v28, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 377
    new-array v7, v0, [Lcom/example/data/PandalItem;

    new-instance v29, Lcom/example/data/PandalItem;

    sget-object v33, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const-string v30, "s_hari_1"

    const-string v31, "41 Pally"

    const-string v32, "HARIDEBPUR"

    const-string v35, "41 Pally Durga Puja, Haridebpur, Kolkata"

    invoke-direct/range {v29 .. v41}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v7, v16

    .line 378
    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v41, 0x3d0

    const/16 v42, 0x0

    const-string v31, "s_hari_2"

    const-string v32, "Ajay Sanghati"

    const-string v33, "HARIDEBPUR"

    const/16 v35, 0x0

    const-string v36, "Ajeya Sanghati Durga Puja, Haridebpur, Kolkata"

    const/16 v39, 0x0

    const/16 v40, 0x0

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v7, v20

    .line 377
    nop

    .line 379
    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v42, 0x3d0

    const/16 v43, 0x0

    const-string v32, "s_hari_3"

    const-string v33, "Vivekananda Park Athletic Club"

    const-string v34, "HARIDEBPUR"

    const/16 v36, 0x0

    const-string v37, "Vivekananda Park Athletic Club Durga Puja, Haridebpur, Kolkata"

    const/16 v40, 0x0

    const/16 v41, 0x0

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v7, v15

    .line 377
    nop

    .line 380
    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v43, 0x3d0

    const-string v33, "s_hari_4"

    const-string v34, "Vivekananda Sporting Club"

    const-string v35, "HARIDEBPUR"

    const/16 v37, 0x0

    const-string v38, "Vivekananda Sporting Club Durga Puja, Haridebpur, Kolkata"

    const/16 v41, 0x0

    const/16 v42, 0x0

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v32, v7, v14

    .line 377
    nop

    .line 376
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 371
    const/16 v34, 0x1e0

    const/16 v35, 0x0

    const-string v25, "south_haridebpur"

    const-string v26, "HARIDEBPUR"

    const-string v27, "Code"

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    invoke-direct/range {v24 .. v35}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v24, v5, v14

    .line 333
    nop

    .line 383
    new-instance v25, Lcom/example/data/ZoneSection;

    .line 384
    nop

    .line 385
    nop

    .line 386
    nop

    .line 387
    sget-object v29, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 389
    new-array v7, v2, [Lcom/example/data/PandalItem;

    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v41, 0x3d0

    const/16 v42, 0x0

    const-string v31, "s_dhak_1"

    const-string v32, "Santosh Pur Pally Mangal Samity"

    const-string v33, "DHAKURIA & JODHPUR PARK"

    const-string v36, "Santoshpur Pally Mangal Samity Durga Puja, Kolkata"

    const/16 v38, 0x0

    const/16 v40, 0x0

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v7, v16

    .line 390
    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v42, 0x3d0

    const/16 v43, 0x0

    const-string v32, "s_dhak_2"

    const-string v33, "Santosh Pur Trikon Park"

    const-string v34, "DHAKURIA & JODHPUR PARK"

    const/16 v36, 0x0

    const-string v37, "Santoshpur Trikon Park Durga Puja, Kolkata"

    const/16 v40, 0x0

    const/16 v41, 0x0

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v7, v20

    .line 389
    nop

    .line 391
    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v43, 0x3d0

    const-string v33, "s_dhak_3"

    const-string v34, "Santosh Pur Lake Pally"

    const-string v35, "DHAKURIA & JODHPUR PARK"

    const/16 v37, 0x0

    const-string v38, "Santoshpur Lake Pally Durga Puja, Kolkata"

    const/16 v41, 0x0

    const/16 v42, 0x0

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v32, v7, v15

    .line 389
    nop

    .line 392
    new-instance v33, Lcom/example/data/PandalItem;

    sget-object v37, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v44, 0x3d0

    const/16 v45, 0x0

    const-string v34, "s_dhak_4"

    const-string v35, "Jodhpur Park"

    const-string v36, "DHAKURIA & JODHPUR PARK"

    const/16 v38, 0x0

    const-string v39, "Jodhpur Park Durga Puja, Kolkata"

    const/16 v42, 0x0

    const/16 v43, 0x0

    invoke-direct/range {v33 .. v45}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v33, v7, v14

    .line 389
    nop

    .line 393
    new-instance v34, Lcom/example/data/PandalItem;

    sget-object v38, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v45, 0x3d0

    const-string v35, "s_dhak_5"

    const-string v36, "Babu Bagan"

    const-string v37, "DHAKURIA & JODHPUR PARK"

    const/16 v39, 0x0

    const-string v40, "Babu Bagan Club Durga Puja, Dhakuria, Kolkata"

    const/16 v43, 0x0

    const/16 v44, 0x0

    invoke-direct/range {v34 .. v46}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v34, v7, v0

    .line 389
    nop

    .line 394
    new-instance v35, Lcom/example/data/PandalItem;

    sget-object v39, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v46, 0x3d0

    const-string v36, "s_dhak_6"

    const-string v37, "Salimpur"

    const-string v38, "DHAKURIA & JODHPUR PARK"

    const/16 v40, 0x0

    const-string v41, "Selimpur Pally Durga Puja, Kolkata"

    const/16 v44, 0x0

    const/16 v45, 0x0

    invoke-direct/range {v35 .. v47}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v35, v7, v17

    .line 389
    nop

    .line 395
    new-instance v36, Lcom/example/data/PandalItem;

    sget-object v40, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v47, 0x3d0

    const-string v37, "s_dhak_7"

    const-string v38, "95 Pally"

    const-string v39, "DHAKURIA & JODHPUR PARK"

    const/16 v41, 0x0

    const-string v42, "95 Pally Durga Puja, Jodhpur Park, Kolkata"

    const/16 v45, 0x0

    const/16 v46, 0x0

    invoke-direct/range {v36 .. v48}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v36, v7, v4

    .line 389
    nop

    .line 388
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 383
    const/16 v35, 0x1e0

    const/16 v36, 0x0

    const-string v26, "south_dhakuria"

    const-string v27, "DHAKURIA & JODHPUR PARK"

    const-string v28, "Code"

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    invoke-direct/range {v25 .. v36}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v25, v5, v0

    .line 333
    nop

    .line 398
    new-instance v26, Lcom/example/data/ZoneSection;

    .line 399
    nop

    .line 400
    nop

    .line 401
    nop

    .line 402
    sget-object v30, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 404
    new-array v7, v0, [Lcom/example/data/PandalItem;

    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v42, 0x3d0

    const-string v32, "s_nak_1"

    const-string v33, "Naktala Udayan Sangha"

    const-string v34, "NAKTALA"

    const-string v37, "Naktala Udayan Sangha Durga Puja, Kolkata"

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v7, v16

    .line 405
    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v43, 0x3d0

    const-string v33, "s_nak_2"

    const-string v34, "Kendua Shanti Sangha"

    const-string v35, "NAKTALA"

    const/16 v37, 0x0

    const-string v38, "Kendua Shanti Sangha Durga Puja, Garia, Kolkata"

    const/16 v41, 0x0

    const/16 v42, 0x0

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v32, v7, v20

    .line 404
    nop

    .line 406
    new-instance v33, Lcom/example/data/PandalItem;

    sget-object v37, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v44, 0x3d0

    const-string v34, "s_nak_3"

    const-string v35, "Naba Durga"

    const-string v36, "NAKTALA"

    const/16 v38, 0x0

    const-string v39, "Naba Durga Durga Puja, Kolkata"

    const/16 v42, 0x0

    const/16 v43, 0x0

    invoke-direct/range {v33 .. v45}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v33, v7, v15

    .line 404
    nop

    .line 407
    new-instance v34, Lcom/example/data/PandalItem;

    sget-object v38, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v45, 0x3d0

    const/16 v46, 0x0

    const-string v35, "s_nak_4"

    const-string v36, "Pancha Durga"

    const-string v37, "NAKTALA"

    const/16 v39, 0x0

    const-string v40, "Kamdahari Purbapara Pancha Durga, Kolkata"

    const/16 v43, 0x0

    const/16 v44, 0x0

    invoke-direct/range {v34 .. v46}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v34, v7, v14

    .line 404
    nop

    .line 403
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 398
    const/16 v36, 0x1e0

    const/16 v37, 0x0

    const-string v27, "south_naktala"

    const-string v28, "NAKTALA"

    const-string v29, "Code"

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    invoke-direct/range {v26 .. v37}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v5, v17

    .line 333
    nop

    .line 410
    new-instance v27, Lcom/example/data/ZoneSection;

    .line 411
    nop

    .line 412
    nop

    .line 413
    nop

    .line 414
    sget-object v31, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 416
    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v43, 0x3d0

    const/16 v44, 0x0

    const-string v33, "s_ball_1"

    const-string v34, "Ballygunge Cultural"

    const-string v35, "BALLYGUNGE"

    const-string v38, "Ballygunge Cultural Association Durga Puja, Kolkata"

    const/16 v40, 0x0

    const/16 v42, 0x0

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 415
    invoke-static/range {v32 .. v32}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 410
    const/16 v37, 0x1e0

    const/16 v38, 0x0

    const-string v28, "south_ballygunge"

    const-string v29, "BALLYGUNGE"

    const-string v30, "Code"

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    invoke-direct/range {v27 .. v38}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v27, v5, v4

    .line 333
    nop

    .line 419
    new-instance v28, Lcom/example/data/ZoneSection;

    .line 420
    nop

    .line 421
    nop

    .line 422
    nop

    .line 423
    sget-object v32, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 425
    new-instance v33, Lcom/example/data/PandalItem;

    sget-object v37, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v44, 0x3d0

    const/16 v45, 0x0

    const-string v34, "s_tally_1"

    const-string v35, "Mudiali Club"

    const-string v36, "TALLYGUNGE"

    const-string v39, "Mudiali Club Durga Puja, Tollygunge, Kolkata"

    const/16 v42, 0x0

    const/16 v43, 0x0

    invoke-direct/range {v33 .. v45}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 424
    invoke-static/range {v33 .. v33}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v33

    .line 419
    const/16 v38, 0x1e0

    const/16 v39, 0x0

    const-string v29, "south_tallygunge"

    const-string v30, "TALLYGUNGE"

    const-string v31, "Code"

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    invoke-direct/range {v28 .. v39}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v5, v2

    .line 333
    nop

    .line 428
    new-instance v29, Lcom/example/data/ZoneSection;

    .line 429
    nop

    .line 430
    nop

    .line 431
    nop

    .line 432
    sget-object v33, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 434
    new-array v7, v2, [Lcom/example/data/PandalItem;

    new-instance v34, Lcom/example/data/PandalItem;

    sget-object v38, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v45, 0x3d0

    const-string v35, "s_bhaw_1"

    const-string v36, "Bhawanipur Sarbojanin"

    const-string v37, "BHAWANIPUR"

    const-string v40, "Bhawanipur Sarbojanin Durga Puja, Kolkata"

    const/16 v43, 0x0

    const/16 v44, 0x0

    invoke-direct/range {v34 .. v46}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v34, v7, v16

    .line 435
    new-instance v35, Lcom/example/data/PandalItem;

    sget-object v39, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v46, 0x3d0

    const/16 v47, 0x0

    const-string v36, "s_bhaw_2"

    const-string v37, "Bhawanipur 75 Pally"

    const-string v38, "BHAWANIPUR"

    const/16 v40, 0x0

    const-string v41, "Bhawanipur 75 Pally Durga Puja, Kolkata"

    const/16 v44, 0x0

    const/16 v45, 0x0

    invoke-direct/range {v35 .. v47}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v35, v7, v20

    .line 434
    nop

    .line 436
    new-instance v36, Lcom/example/data/PandalItem;

    sget-object v40, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v47, 0x3d0

    const-string v37, "s_bhaw_3"

    const-string v38, "Rupchand Kundu Lane"

    const-string v39, "BHAWANIPUR"

    const/16 v41, 0x0

    const-string v42, "Rupchand Kundu Lane Durga Puja, Bhowanipore, Kolkata"

    const/16 v45, 0x0

    const/16 v46, 0x0

    invoke-direct/range {v36 .. v48}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v36, v7, v15

    .line 434
    nop

    .line 437
    new-instance v37, Lcom/example/data/PandalItem;

    sget-object v41, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v48, 0x3d0

    const/16 v49, 0x0

    const-string v38, "s_bhaw_4"

    const-string v39, "Abasar"

    const-string v40, "BHAWANIPUR"

    const/16 v42, 0x0

    const-string v43, "Abasar Sarbojanin Durga Puja, Bhowanipore, Kolkata"

    const/16 v46, 0x0

    const/16 v47, 0x0

    invoke-direct/range {v37 .. v49}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v37, v7, v14

    .line 434
    nop

    .line 438
    new-instance v38, Lcom/example/data/PandalItem;

    sget-object v42, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v49, 0x3d0

    const/16 v50, 0x0

    const-string v39, "s_bhaw_5"

    const-string v40, "Sadhin Sangha"

    const-string v41, "BHAWANIPUR"

    const/16 v43, 0x0

    const-string v44, "Bhowanipur Swadhin Sangha Durga Puja, Kolkata"

    const/16 v47, 0x0

    const/16 v48, 0x0

    invoke-direct/range {v38 .. v50}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v38, v7, v0

    .line 434
    nop

    .line 439
    new-instance v39, Lcom/example/data/PandalItem;

    sget-object v43, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v50, 0x3d0

    const-string v40, "s_bhaw_6"

    const-string v41, "Bakul Bagan"

    const-string v42, "BHAWANIPUR"

    const/16 v44, 0x0

    const-string v45, "Bakul Bagan Sarbojanin Durga Puja, Kolkata"

    const/16 v48, 0x0

    const/16 v49, 0x0

    invoke-direct/range {v39 .. v51}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v39, v7, v17

    .line 434
    nop

    .line 440
    new-instance v40, Lcom/example/data/PandalItem;

    sget-object v44, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v51, 0x3d0

    const/16 v52, 0x0

    const-string v41, "s_bhaw_7"

    const-string v42, "Madox Square"

    const-string v43, "BHAWANIPUR"

    const/16 v45, 0x0

    const-string v46, "Maddox Square Durga Puja, Kolkata"

    const/16 v49, 0x0

    const/16 v50, 0x0

    invoke-direct/range {v40 .. v52}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v40, v7, v4

    .line 434
    nop

    .line 433
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v34

    .line 428
    const/16 v39, 0x1e0

    const/16 v40, 0x0

    const-string v30, "south_bhawanipur"

    const-string v31, "BHAWANIPUR"

    const-string v32, "Code"

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    invoke-direct/range {v29 .. v40}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v5, v3

    .line 333
    nop

    .line 443
    new-instance v30, Lcom/example/data/ZoneSection;

    .line 444
    nop

    .line 445
    nop

    .line 446
    nop

    .line 447
    sget-object v34, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 449
    new-array v7, v14, [Lcom/example/data/PandalItem;

    new-instance v35, Lcom/example/data/PandalItem;

    sget-object v39, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v46, 0x3d0

    const-string v36, "s_chet_1"

    const-string v37, "Chetla Agrani"

    const-string v38, "CHETLA"

    const-string v41, "Chetla Agrani Club Durga Puja, Kolkata"

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    invoke-direct/range {v35 .. v47}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v35, v7, v16

    .line 450
    new-instance v36, Lcom/example/data/PandalItem;

    sget-object v40, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v47, 0x3d0

    const-string v37, "s_chet_2"

    const-string v38, "Akal Bodhan"

    const-string v39, "CHETLA"

    const/16 v41, 0x0

    const-string v42, "Akal Bodhan Durga Puja, Chetla, Kolkata"

    const/16 v45, 0x0

    const/16 v46, 0x0

    invoke-direct/range {v36 .. v48}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v36, v7, v20

    .line 449
    nop

    .line 451
    new-instance v37, Lcom/example/data/PandalItem;

    sget-object v41, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v48, 0x3d0

    const-string v38, "s_chet_3"

    const-string v39, "Alipore Sarbojanin"

    const-string v40, "CHETLA"

    const/16 v42, 0x0

    const-string v43, "Alipore 78 Pally Club Durga Puja, Kolkata"

    const/16 v46, 0x0

    const/16 v47, 0x0

    invoke-direct/range {v37 .. v49}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v37, v7, v15

    .line 449
    nop

    .line 448
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v35

    .line 443
    const/16 v40, 0x1e0

    const/16 v41, 0x0

    const-string v31, "south_chetla"

    const-string v32, "CHETLA"

    const-string v33, "Code"

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    invoke-direct/range {v30 .. v41}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v5, v6

    .line 333
    nop

    .line 454
    new-instance v31, Lcom/example/data/ZoneSection;

    .line 455
    nop

    .line 456
    nop

    .line 457
    nop

    .line 458
    sget-object v35, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 460
    new-array v7, v14, [Lcom/example/data/PandalItem;

    new-instance v36, Lcom/example/data/PandalItem;

    sget-object v40, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v47, 0x3d0

    const/16 v48, 0x0

    const-string v37, "s_desh_1"

    const-string v38, "Deshopriyo Park"

    const-string v39, "DESHOPRIYO"

    const-string v42, "Deshapriya Park Durga Puja, Kolkata"

    const/16 v43, 0x0

    const/16 v46, 0x0

    invoke-direct/range {v36 .. v48}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v36, v7, v16

    .line 461
    new-instance v37, Lcom/example/data/PandalItem;

    sget-object v41, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v48, 0x3d0

    const-string v38, "s_desh_2"

    const-string v39, "Somaj Sebi"

    const-string v40, "DESHOPRIYO"

    const/16 v42, 0x0

    const-string v43, "Samaj Sebi Sangha Durga Puja, Kolkata"

    const/16 v46, 0x0

    const/16 v47, 0x0

    invoke-direct/range {v37 .. v49}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v37, v7, v20

    .line 460
    nop

    .line 462
    new-instance v38, Lcom/example/data/PandalItem;

    sget-object v42, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v49, 0x3d0

    const/16 v50, 0x0

    const-string v39, "s_desh_3"

    const-string v40, "Tridhara"

    const-string v41, "DESHOPRIYO"

    const/16 v43, 0x0

    const-string v44, "Tridhara Sammilani Durga Puja, Kolkata"

    const/16 v47, 0x0

    const/16 v48, 0x0

    invoke-direct/range {v38 .. v50}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v38, v7, v15

    .line 460
    nop

    .line 459
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v36

    .line 454
    const/16 v41, 0x1e0

    const/16 v42, 0x0

    const-string v32, "south_deshopriyo"

    const-string v33, "DESHOPRIYO"

    const-string v34, "Code"

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    invoke-direct/range {v31 .. v42}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v18, 0xa

    aput-object v31, v5, v18

    .line 333
    nop

    .line 465
    new-instance v32, Lcom/example/data/ZoneSection;

    .line 466
    nop

    .line 467
    nop

    .line 468
    nop

    .line 469
    sget-object v36, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 471
    new-array v7, v0, [Lcom/example/data/PandalItem;

    new-instance v37, Lcom/example/data/PandalItem;

    sget-object v41, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v48, 0x3d0

    const/16 v49, 0x0

    const-string v38, "s_gari_1"

    const-string v39, "Ekdalia Evergreen"

    const-string v40, "GARIAHAT"

    const-string v43, "Ekdalia Evergreen Club Durga Puja, Kolkata"

    const/16 v44, 0x0

    const/16 v47, 0x0

    invoke-direct/range {v37 .. v49}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v37, v7, v16

    .line 472
    new-instance v38, Lcom/example/data/PandalItem;

    sget-object v42, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v49, 0x3d0

    const-string v39, "s_gari_2"

    const-string v40, "Singhi Park"

    const-string v41, "GARIAHAT"

    const/16 v43, 0x0

    const-string v44, "Singhi Park Sarbojanin Durga Puja, Kolkata"

    const/16 v47, 0x0

    const/16 v48, 0x0

    invoke-direct/range {v38 .. v50}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v38, v7, v20

    .line 471
    nop

    .line 473
    new-instance v39, Lcom/example/data/PandalItem;

    sget-object v43, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v50, 0x3d0

    const/16 v51, 0x0

    const-string v40, "s_gari_3"

    const-string v41, "Hindustan Club"

    const-string v42, "GARIAHAT"

    const/16 v44, 0x0

    const-string v45, "Hindustan Club Durga Puja, Gariahat, Kolkata"

    const/16 v48, 0x0

    const/16 v49, 0x0

    invoke-direct/range {v39 .. v51}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v39, v7, v15

    .line 471
    nop

    .line 474
    new-instance v40, Lcom/example/data/PandalItem;

    sget-object v44, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v51, 0x3d0

    const-string v41, "s_gari_4"

    const-string v42, "Hindustan Sarbojanin"

    const-string v43, "GARIAHAT"

    const/16 v45, 0x0

    const-string v46, "Hindusthan Park Sarbojanin Durga Puja, Kolkata"

    const/16 v49, 0x0

    const/16 v50, 0x0

    invoke-direct/range {v40 .. v52}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v40, v7, v14

    .line 471
    nop

    .line 470
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v37

    .line 465
    const/16 v42, 0x1e0

    const/16 v43, 0x0

    const-string v33, "south_gariahat"

    const-string v34, "GARIAHAT"

    const-string v35, "Code"

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    invoke-direct/range {v32 .. v43}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v7, 0xb

    aput-object v32, v5, v7

    .line 333
    nop

    .line 477
    new-instance v33, Lcom/example/data/ZoneSection;

    .line 478
    nop

    .line 479
    nop

    .line 480
    nop

    .line 481
    sget-object v37, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 483
    new-array v8, v0, [Lcom/example/data/PandalItem;

    new-instance v38, Lcom/example/data/PandalItem;

    sget-object v42, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v49, 0x3d0

    const/16 v50, 0x0

    const-string v39, "s_rash_1"

    const-string v40, "66 Pally"

    const-string v41, "RASHBIHARI AVENUE"

    const-string v44, "66 Palli Durga Puja, Rashbehari, Kolkata"

    const/16 v46, 0x0

    const/16 v48, 0x0

    invoke-direct/range {v38 .. v50}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v38, v8, v16

    .line 484
    new-instance v39, Lcom/example/data/PandalItem;

    sget-object v43, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v50, 0x3d0

    const/16 v51, 0x0

    const-string v40, "s_rash_2"

    const-string v41, "Badamtala Ashar Sangha"

    const-string v42, "RASHBIHARI AVENUE"

    const/16 v44, 0x0

    const-string v45, "Badamtala Ashar Sangha Durga Puja, Kolkata"

    const/16 v48, 0x0

    const/16 v49, 0x0

    invoke-direct/range {v39 .. v51}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v39, v8, v20

    .line 483
    nop

    .line 485
    new-instance v40, Lcom/example/data/PandalItem;

    sget-object v44, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v51, 0x3d0

    const-string v41, "s_rash_3"

    const-string v42, "Nepal Bhattacharya Street"

    const-string v43, "RASHBIHARI AVENUE"

    const/16 v45, 0x0

    const-string v46, "Nepal Bhattacharjee Street Durga Puja, Kolkata"

    const/16 v49, 0x0

    const/16 v50, 0x0

    invoke-direct/range {v40 .. v52}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v40, v8, v15

    .line 483
    nop

    .line 486
    new-instance v41, Lcom/example/data/PandalItem;

    sget-object v45, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    const/16 v52, 0x3d0

    const-string v42, "s_rash_4"

    const-string v43, "Shib Mandir"

    const-string v44, "RASHBIHARI AVENUE"

    const/16 v46, 0x0

    const-string v47, "Shib Mandir Durga Puja, Rashbehari Avenue, Kolkata"

    const/16 v50, 0x0

    const/16 v51, 0x0

    invoke-direct/range {v41 .. v53}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v41, v8, v14

    .line 483
    nop

    .line 482
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v38

    .line 477
    const/16 v43, 0x1e0

    const/16 v44, 0x0

    const-string v34, "south_rashbihari"

    const-string v35, "RASHBIHARI AVENUE"

    const-string v36, "Code"

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    invoke-direct/range {v33 .. v44}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v8, 0xc

    aput-object v33, v5, v8

    .line 333
    nop

    .line 332
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    sput-object v5, Lcom/example/data/PandalRepository;->southKolkataZones:Ljava/util/List;

    .line 492
    nop

    .line 493
    new-array v5, v4, [Lcom/example/data/ZoneSection;

    .line 497
    sget-object v25, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    .line 501
    new-array v9, v0, [Lcom/example/data/PandalItem;

    new-instance v26, Lcom/example/data/PandalItem;

    sget-object v30, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v37, 0x180

    const/16 v38, 0x0

    const-string v27, "b_shova_1"

    const-string v28, "Shovabazar Boro Rajbari"

    const-string v29, "SHOVA BAZAR"

    const-string v31, "Shobhabazar Sutanuti Metro"

    const-string v32, "Shovabazar Boro Rajbari Durga Puja, Raja Nabakrishna Street, Kolkata"

    const-string v33, "Founded in 1757 by Raja Nabakrishna Deb. Celebrated courtyard natmandir, Ekchala pratima with daker saaj, and historic cannon firing."

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x1

    invoke-direct/range {v26 .. v38}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v9, v16

    .line 502
    new-instance v27, Lcom/example/data/PandalItem;

    sget-object v31, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v38, 0x180

    const-string v28, "b_shova_2"

    const-string v29, "Shovabazar Choto Rajbari"

    const-string v30, "SHOVA BAZAR"

    const-string v32, "Shobhabazar Sutanuti Metro"

    const-string v33, "Shovabazar Choto Rajbari Durga Puja, 36 Raja Nabakrishna Street, Kolkata"

    const-string v34, "Started by Raja Rajkrishna Deb in 1790. Splendid arched thakur dalan, pristine silver decorations, and ceremonial rituals."

    const/16 v36, 0x0

    const/16 v37, 0x1

    invoke-direct/range {v27 .. v39}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v27, v9, v20

    .line 501
    nop

    .line 503
    new-instance v28, Lcom/example/data/PandalItem;

    sget-object v32, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v39, 0x380

    const-string v29, "b_shova_3"

    const-string v30, "Darjipara Mitra Bari"

    const-string v31, "SHOVA BAZAR"

    const-string v33, "Shobhabazar Sutanuti Metro"

    const-string v34, "Darjipara Mitra Bari Durga Puja, Nilmoni Mitra Street, Kolkata"

    const-string v35, "Commenced in 1807 by Radhakrishna Mitra. Majestic mansion courtyard with towering Belgian glass chandeliers and traditional Devi worship."

    const/16 v37, 0x0

    const/16 v38, 0x0

    invoke-direct/range {v28 .. v40}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v9, v15

    .line 501
    nop

    .line 504
    new-instance v29, Lcom/example/data/PandalItem;

    sget-object v33, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v40, 0x180

    const-string v30, "b_shova_4"

    const-string v31, "Chhatu Babu Latu Babu Bari"

    const-string v32, "SHOVA BAZAR"

    const-string v34, "Shobhabazar Sutanuti / Girish Park Metro"

    const-string v35, "Chhatu Babu Latu Babu Durga Puja, Ramdulal Nibas, Beadon Street, Kolkata"

    const-string v36, "Started in 1770 by Ramdulal Dey (Deb Sarkar) at Ramdulal Nibas. Uniquely flanked by Jaya and Bijoya atop swans with peacock motifs."

    const/16 v38, 0x0

    const/16 v39, 0x1

    invoke-direct/range {v29 .. v41}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v9, v14

    .line 501
    nop

    .line 500
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v26

    .line 493
    new-instance v21, Lcom/example/data/ZoneSection;

    .line 494
    nop

    .line 495
    nop

    .line 496
    nop

    .line 497
    nop

    .line 500
    nop

    .line 498
    nop

    .line 499
    nop

    .line 493
    const/16 v31, 0x180

    const/16 v32, 0x0

    const-string v22, "bonedi_shova_bazar"

    const-string v23, "SHOVA BAZAR"

    const-string v24, "Code"

    const-string v27, "Exit Shobhabazar Sutanuti Metro (Gate 1 or 2). Walk along BK Paul Ave into Raja Nabakrishna Street and Beadon Street. Rickshaws & e-rickshaws available."

    const-string v28, "Sovabazar Rajbari Kolkata Durga Puja"

    const/16 v29, 0x0

    const/16 v30, 0x0

    invoke-direct/range {v21 .. v32}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v21, v5, v16

    .line 511
    sget-object v26, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    .line 515
    new-array v9, v3, [Lcom/example/data/PandalItem;

    new-instance v27, Lcom/example/data/PandalItem;

    sget-object v31, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v38, 0x380

    const/16 v39, 0x0

    const-string v28, "b_girish_1"

    const-string v29, "Bholanath Dham Dutta Bari"

    const-string v30, "GIRISH PARK"

    const-string v32, "Girish Park Metro"

    const-string v33, "Bholanath Dham Dutta Bari Durga Puja, Beadon Row, Girish Park, Kolkata"

    const-string v34, "Centuries-old heritage thakur dalan at Beadon Row; tranquil family puja maintaining devout Vaishnav tradition."

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    invoke-direct/range {v27 .. v39}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v27, v9, v16

    .line 516
    new-instance v28, Lcom/example/data/PandalItem;

    sget-object v32, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v39, 0x380

    const/16 v40, 0x0

    const-string v29, "b_girish_2"

    const-string v30, "Maniktala Saha Bari"

    const-string v31, "GIRISH PARK"

    const-string v33, "Girish Park Metro"

    const-string v34, "Maniktala Saha Bari Durga Puja, Gouribari Lane, Girish Park, Kolkata"

    const-string v35, "Historic business family heritage puja known for copper vessel offerings and serene traditional ambiance."

    const/16 v37, 0x0

    const/16 v38, 0x0

    invoke-direct/range {v28 .. v40}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v9, v20

    .line 515
    nop

    .line 517
    new-instance v29, Lcom/example/data/PandalItem;

    sget-object v33, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v40, 0x180

    const-string v30, "b_girish_3"

    const-string v31, "Laha Bari"

    const-string v32, "GIRISH PARK"

    const-string v34, "Girish Park / MG Road Metro"

    const-string v35, "Laha Bari Durga Puja, Bidhan Sarani, Girish Park, Kolkata"

    const-string v36, "Celebrated since 18th century by the illustrious Laha family. Features unique Shiva-Durga lap idol without Mahishasuramardini warfare depiction."

    const/16 v38, 0x0

    const/16 v39, 0x1

    invoke-direct/range {v29 .. v41}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v9, v15

    .line 515
    nop

    .line 518
    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v41, 0x380

    const-string v31, "b_girish_4"

    const-string v32, "Shamul Dhone Dutta Bari"

    const-string v33, "GIRISH PARK"

    const-string v35, "Girish Park Metro"

    const-string v36, "Shamul Dhone Dutta Bari Durga Puja, 59 Muktaram Babu Street, Kolkata"

    const-string v37, "Neo-classical architecture mansion at 59 Muktaram Babu Street, built in 1882 with cast iron railings, arched natmandir, and grand traditional bhog."

    const/16 v39, 0x0

    const/16 v40, 0x0

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v9, v14

    .line 515
    nop

    .line 519
    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v42, 0x180

    const/16 v43, 0x0

    const-string v32, "b_girish_5"

    const-string v33, "Daw Bari Bandook Wala"

    const-string v34, "GIRISH PARK"

    const-string v36, "Girish Park Metro"

    const-string v37, "Bandookwala Daw Bari Durga Puja, Vivekananda Road, Girish Park, Kolkata"

    const-string v38, "Famous for ancestral gun trading lineage; traditional gun salutes fired during Sandhi Puja and exquisite golden ornaments."

    const/16 v40, 0x0

    const/16 v41, 0x1

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v9, v0

    .line 515
    nop

    .line 520
    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v43, 0x180

    const-string v33, "b_girish_6"

    const-string v34, "Jorasanko Shib Krishna Daw Bari"

    const-string v35, "GIRISH PARK"

    const-string v37, "Girish Park Metro"

    const-string v38, "Jorasanko Shib Krishna Daw Bari Durga Puja, 12 Shib Krishna Daw Lane, Kolkata"

    const-string v39, "Commenced in 1840 by Gokul Chandra Daw and popularized by Shib Krishna Daw. World-famous for European jewelry, dazzling daker saaj, and grand courtyard."

    const/16 v41, 0x0

    const/16 v42, 0x1

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v32, v9, v17

    .line 515
    nop

    .line 521
    new-instance v33, Lcom/example/data/PandalItem;

    sget-object v37, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v44, 0x380

    const/16 v45, 0x0

    const-string v34, "b_girish_7"

    const-string v35, "Harakutir Ray Banerjee Bari"

    const-string v36, "GIRISH PARK"

    const-string v38, "Girish Park Metro"

    const-string v39, "Harakutir Ray Banerjee Bari Durga Puja, Simla Street, Girish Park, Kolkata"

    const-string v40, "Distinguished heritage home in historic Simla with ornate wooden balconies and devotion-filled family traditions."

    const/16 v42, 0x0

    const/16 v43, 0x0

    invoke-direct/range {v33 .. v45}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v33, v9, v4

    .line 515
    nop

    .line 522
    new-instance v34, Lcom/example/data/PandalItem;

    sget-object v38, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v45, 0x180

    const-string v35, "b_girish_8"

    const-string v36, "Pathuriaghata Rajbari"

    const-string v37, "GIRISH PARK"

    const-string v39, "Girish Park / Shobhabazar Metro"

    const-string v40, "Pathuriaghata Rajbari Durga Puja, Prasanna Kumar Tagore Street, Kolkata"

    const-string v41, "Palace of the Tagore / Ghosh family with classical Corinthian pillars, sweeping Belgian glass mirrors, and glorious ancestral rituals."

    const/16 v43, 0x0

    const/16 v44, 0x1

    invoke-direct/range {v34 .. v46}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v34, v9, v2

    .line 515
    nop

    .line 514
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v27

    .line 507
    new-instance v22, Lcom/example/data/ZoneSection;

    .line 508
    nop

    .line 509
    nop

    .line 510
    nop

    .line 511
    nop

    .line 514
    nop

    .line 512
    nop

    .line 513
    nop

    .line 507
    const/16 v32, 0x180

    const/16 v33, 0x0

    const-string v23, "bonedi_girish_park"

    const-string v24, "GIRISH PARK"

    const-string v25, "Code"

    const-string v28, "Girish Park Metro station is the central hub. Muktaram Babu Street, Beadon Row, and Vivekananda Road are easily accessible on foot or by cycle rickshaw."

    const-string v29, "Girish Park Bonedi Bari Durga Puja Kolkata"

    const/16 v30, 0x0

    const/16 v31, 0x0

    invoke-direct/range {v22 .. v33}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v22, v5, v20

    .line 493
    nop

    .line 529
    sget-object v27, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    .line 533
    new-array v9, v14, [Lcom/example/data/PandalItem;

    new-instance v28, Lcom/example/data/PandalItem;

    sget-object v32, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v39, 0x180

    const/16 v40, 0x0

    const-string v29, "b_mgr_1"

    const-string v30, "Chorbagan Sil Bari"

    const-string v31, "MG ROAD"

    const-string v33, "Mahatma Gandhi Road Metro"

    const-string v34, "Chorbagan Seal Bari Durga Puja, 127 Chittaranjan Avenue, Muktaram Babu Street, Kolkata"

    const-string v35, "Commenced in 1856 by Motilal Seal family. Magnificent silver throne (sinhasan) and silver umbrella for the Devi, grand thakur dalan."

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x1

    invoke-direct/range {v28 .. v40}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v9, v16

    .line 534
    new-instance v29, Lcom/example/data/PandalItem;

    sget-object v33, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v40, 0x380

    const/16 v41, 0x0

    const-string v30, "b_mgr_2"

    const-string v31, "Chorbagan Mitra Bari"

    const-string v32, "MG ROAD"

    const-string v34, "Mahatma Gandhi Road Metro"

    const-string v35, "Chorbagan Mitra Bari Durga Puja, Muktaram Babu Street, Kolkata"

    const-string v36, "Distinguished aristocratic lineage celebrating Durga Puja with pure Vedic rites, handmade naivedya, and historic courtyard warmth."

    const/16 v38, 0x0

    const/16 v39, 0x0

    invoke-direct/range {v29 .. v41}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v9, v20

    .line 533
    nop

    .line 535
    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v41, 0x180

    const-string v31, "b_mgr_3"

    const-string v32, "Thanthania Dutta Bari"

    const-string v33, "MG ROAD"

    const-string v35, "Mahatma Gandhi Road Metro"

    const-string v36, "Thanthania Dutta Bari Durga Puja, College Street, MG Road, Kolkata"

    const-string v37, "Established in 1855 by Dwarkanath Dutta near Thanthania Kali Temple. Features Lord Shiva sitting behind Durga on the same brass singhasan."

    const/16 v39, 0x0

    const/16 v40, 0x1

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v9, v15

    .line 533
    nop

    .line 532
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v28

    .line 525
    new-instance v23, Lcom/example/data/ZoneSection;

    .line 526
    nop

    .line 527
    nop

    .line 528
    nop

    .line 529
    nop

    .line 532
    nop

    .line 530
    nop

    .line 531
    nop

    .line 525
    const/16 v33, 0x180

    const/16 v34, 0x0

    const-string v24, "bonedi_mg_road"

    const-string v25, "MG ROAD"

    const-string v26, "Code"

    const-string v29, "Alight at Mahatma Gandhi Road Metro Station. College Street, Thanthania Kali Bari, and Muktaram Babu Street are within 3-7 minutes walking distance."

    const-string v30, "Thanthania Dutta Bari MG Road Kolkata Durga Puja"

    const/16 v31, 0x0

    const/16 v32, 0x0

    invoke-direct/range {v23 .. v34}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v23, v5, v15

    .line 493
    nop

    .line 542
    sget-object v28, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    .line 546
    new-array v9, v0, [Lcom/example/data/PandalItem;

    new-instance v29, Lcom/example/data/PandalItem;

    sget-object v33, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v40, 0x380

    const/16 v41, 0x0

    const-string v30, "b_cent_1"

    const-string v31, "Badan Chand Roy Bari (Kolutolla Rajbari)"

    const-string v32, "CENTRAL"

    const-string v34, "Central Metro"

    const-string v35, "Badan Chand Roy Bari Durga Puja, Colootola, Central Kolkata"

    const-string v36, "Celebrated since 1858 by Badan Chand Roy at Colootola. Classic terracotta brickwork thakur dalan, revered Ekchala pratima."

    const/16 v37, 0x0

    const/16 v39, 0x0

    invoke-direct/range {v29 .. v41}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v9, v16

    .line 547
    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v41, 0x380

    const-string v31, "b_cent_2"

    const-string v32, "Ramgopal Saha Bari"

    const-string v33, "CENTRAL"

    const-string v35, "Central / Chandni Chowk Metro"

    const-string v36, "Ramgopal Saha Bari Durga Puja, Bowbazar, Central Kolkata"

    const-string v37, "Prominent 19th-century merchant house puja known for its majestic copper artifacts, royal decor, and deep spiritual reverence."

    const/16 v39, 0x0

    const/16 v40, 0x0

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v9, v20

    .line 546
    nop

    .line 548
    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v42, 0x380

    const-string v32, "b_cent_3"

    const-string v33, "Nilmoni Dutta Thakur Bari"

    const-string v34, "CENTRAL"

    const-string v36, "Central Metro"

    const-string v37, "Nilmoni Dutta Thakur Bari Durga Puja, Central Kolkata"

    const-string v38, "Ancestral home steeped in spiritual bhakti; preserved traditional chants, earthen lamp illumination, and sacred naivedya."

    const/16 v40, 0x0

    const/16 v41, 0x0

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v9, v15

    .line 546
    nop

    .line 549
    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v43, 0x180

    const/16 v44, 0x0

    const-string v33, "b_cent_4"

    const-string v34, "Rani Rashmoni Bari"

    const-string v35, "CENTRAL"

    const-string v37, "Central / Esplanade Metro"

    const-string v38, "Rani Rashmoni Bari Durga Puja, 13 SN Banerjee Road, Janbazar, Kolkata"

    const-string v39, "Commenced in late 18th century by Pritaram Marik and immortalized by Lokmata Rani Rashmoni. Sri Ramakrishna Paramahamsa himself worshipped here."

    const/16 v41, 0x0

    const/16 v42, 0x1

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v32, v9, v14

    .line 546
    nop

    .line 545
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 538
    new-instance v24, Lcom/example/data/ZoneSection;

    .line 539
    nop

    .line 540
    nop

    .line 541
    nop

    .line 542
    nop

    .line 545
    nop

    .line 543
    nop

    .line 544
    nop

    .line 538
    const/16 v34, 0x180

    const/16 v35, 0x0

    const-string v25, "bonedi_central"

    const-string v26, "CENTRAL"

    const-string v27, "Code"

    const-string v30, "Central & Esplanade Metro stations connect directly to Bowbazar, Janbazar, and SN Banerjee Road. Very close to heritage tram tracks."

    const-string v31, "Rani Rashmoni Bari Janbazar Central Kolkata Durga Puja"

    const/16 v32, 0x0

    const/16 v33, 0x0

    invoke-direct/range {v24 .. v35}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v24, v5, v14

    .line 493
    nop

    .line 556
    sget-object v29, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    .line 560
    new-instance v30, Lcom/example/data/PandalItem;

    sget-object v34, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v41, 0x180

    const/16 v42, 0x0

    const-string v31, "b_bhow_1"

    const-string v32, "Mallick Bari"

    const-string v33, "BHOWANIPORE"

    const-string v35, "Netaji Bhavan Metro"

    const-string v36, "Mallick Bari Durga Puja, Mohini Mohan Road, Bhowanipore, Kolkata"

    const-string v37, "Lineage dating back to 15th century and celebrated at Mohini Mohan Road since 1925. Ancestral puja of Bengali cinema legends Ranjit Mallick & Koel Mallick."

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x1

    invoke-direct/range {v30 .. v42}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 559
    invoke-static/range {v30 .. v30}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 552
    new-instance v25, Lcom/example/data/ZoneSection;

    .line 553
    nop

    .line 554
    nop

    .line 555
    nop

    .line 556
    nop

    .line 559
    nop

    .line 557
    nop

    .line 558
    nop

    .line 552
    const/16 v35, 0x180

    const/16 v36, 0x0

    const-string v26, "bonedi_bhowanipore"

    const-string v27, "BHOWANIPORE"

    const-string v28, "Code"

    const-string v31, "Alight at Netaji Bhavan Metro Station (Gate 2) and walk 4 minutes to Mohini Mohan Road, Bhowanipore."

    const-string v32, "Mallick Bari Durga Puja Bhowanipore Kolkata"

    const/16 v33, 0x0

    const/16 v34, 0x0

    invoke-direct/range {v25 .. v36}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v25, v5, v0

    .line 493
    nop

    .line 567
    sget-object v30, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    .line 571
    new-array v9, v15, [Lcom/example/data/PandalItem;

    new-instance v31, Lcom/example/data/PandalItem;

    sget-object v35, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v42, 0x180

    const/16 v43, 0x0

    const-string v32, "b_beha_1"

    const-string v33, "Sabarna Roy Chowdhury Atchala Bari"

    const-string v34, "BEHALA"

    const-string v36, "Behala Chowrasta Metro / Taratala Metro"

    const-string v37, "Sabarna Roy Chowdhury Atchala Bari Durga Puja, Barisha, Behala, Kolkata"

    const-string v38, "Kolkata\'s OLDEST Durga Puja, started in 1610 by Laksmikanta Majumdar Roy Chowdhury. Historic zamindars of Sutanuti, Govindapur & Kalikata; red-hued Durga with Trishul."

    const/16 v40, 0x0

    const/16 v41, 0x1

    invoke-direct/range {v31 .. v43}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v9, v16

    .line 572
    new-instance v32, Lcom/example/data/PandalItem;

    sget-object v36, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    const/16 v43, 0x380

    const-string v33, "b_beha_2"

    const-string v34, "Amarendra Bhavan Durga Puja (Roy Bari)"

    const-string v35, "BEHALA"

    const-string v37, "Behala Chowrasta Metro"

    const-string v38, "Amarendra Bhavan Roy Bari Durga Puja, Barisha, Behala, Kolkata"

    const-string v39, "Grand heritage home of the venerable Roy Chowdhury zamindar dynasty; celebrated for aristocratic pomp, customary drums, and age-old thakur dalan devotion."

    const/16 v41, 0x0

    const/16 v42, 0x0

    invoke-direct/range {v32 .. v44}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v32, v9, v20

    .line 571
    nop

    .line 570
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 563
    new-instance v26, Lcom/example/data/ZoneSection;

    .line 564
    nop

    .line 565
    nop

    .line 566
    nop

    .line 567
    nop

    .line 570
    nop

    .line 568
    nop

    .line 569
    nop

    .line 563
    const/16 v36, 0x180

    const/16 v37, 0x0

    const-string v27, "bonedi_behala"

    const-string v28, "BEHALA"

    const-string v29, "Code"

    const-string v32, "Purple Line Metro to Behala Chowrasta, or auto-rickshaws from Taratala. The Barisha heritage compound is a short stroll from Diamond Harbour Road."

    const-string v33, "Sabarna Roy Chowdhury Atchala Bari Barisha Behala Durga Puja"

    const/16 v34, 0x0

    const/16 v35, 0x0

    invoke-direct/range {v26 .. v37}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v5, v17

    .line 493
    nop

    .line 492
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    sput-object v5, Lcom/example/data/PandalRepository;->bonediBariZones:Ljava/util/List;

    .line 578
    nop

    .line 582
    sget-object v25, Lcom/example/data/TrailType;->KALYANI:Lcom/example/data/TrailType;

    .line 586
    new-array v5, v14, [Lcom/example/data/PandalItem;

    new-instance v26, Lcom/example/data/PandalItem;

    .line 587
    nop

    .line 588
    nop

    .line 589
    nop

    .line 590
    sget-object v30, Lcom/example/data/TrailType;->KALYANI:Lcom/example/data/TrailType;

    .line 586
    nop

    .line 591
    nop

    .line 592
    nop

    .line 586
    const/16 v37, 0x390

    const/16 v38, 0x0

    const-string v27, "kal_1"

    const-string v28, "Luminous Club (ITI More)"

    const-string v29, "Kalyani ITI More"

    const/16 v31, 0x0

    const-string v32, "Luminous Club ITI More Kalyani Durga Puja"

    const-string v33, "Famous mega-structure grand theme pandal"

    const/16 v36, 0x0

    invoke-direct/range {v26 .. v38}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v5, v16

    .line 594
    new-instance v27, Lcom/example/data/PandalItem;

    .line 595
    nop

    .line 596
    nop

    .line 597
    nop

    .line 598
    sget-object v31, Lcom/example/data/TrailType;->KALYANI:Lcom/example/data/TrailType;

    .line 594
    nop

    .line 599
    nop

    .line 600
    nop

    .line 594
    const/16 v38, 0x390

    const/16 v39, 0x0

    const-string v28, "kal_2"

    const-string v29, "Kalyani - Rath Tala"

    const-string v30, "Kalyani Rath Tala"

    const/16 v32, 0x0

    const-string v33, "Rath Tala Durga Puja Kalyani Nadia"

    const-string v34, "Iconic classic pandal near central Kalyani"

    const/16 v36, 0x0

    const/16 v37, 0x0

    invoke-direct/range {v27 .. v39}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v27, v5, v20

    .line 586
    nop

    .line 602
    new-instance v28, Lcom/example/data/PandalItem;

    .line 603
    nop

    .line 604
    nop

    .line 605
    nop

    .line 606
    sget-object v32, Lcom/example/data/TrailType;->KALYANI:Lcom/example/data/TrailType;

    .line 602
    nop

    .line 607
    nop

    .line 608
    nop

    .line 602
    const/16 v39, 0x390

    const-string v29, "kal_3"

    const-string v30, "A-9 Squre Park"

    const-string v31, "Kalyani A-9 Block"

    const/16 v33, 0x0

    const-string v34, "A9 Square Park Durga Puja Kalyani"

    const-string v35, "Vibrant park premise with illuminated artwork"

    const/16 v37, 0x0

    const/16 v38, 0x0

    invoke-direct/range {v28 .. v40}, Lcom/example/data/PandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v5, v15

    .line 586
    nop

    .line 585
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v26

    .line 578
    new-instance v21, Lcom/example/data/ZoneSection;

    .line 579
    nop

    .line 580
    nop

    .line 581
    nop

    .line 582
    nop

    .line 585
    nop

    .line 583
    nop

    .line 584
    nop

    .line 578
    const/16 v31, 0x180

    const/16 v32, 0x0

    const-string v22, "kalyani_zone"

    const-string v23, "KALYANI PUJA"

    const-string v24, "Nadia Trail"

    const-string v27, "Take Sealdah-Kalyani Main line local train to Kalyani Station. Autos and Totos are available from Station to ITI More, Rath Tala & A-9 Square."

    const-string v28, "Kalyani ITI More Durga Puja Nadia"

    const/16 v29, 0x0

    const/16 v30, 0x0

    invoke-direct/range {v21 .. v32}, Lcom/example/data/ZoneSection;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/TrailType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v21, Lcom/example/data/PandalRepository;->kalyaniZone:Lcom/example/data/ZoneSection;

    .line 614
    nop

    .line 615
    move/from16 v5, v17

    new-array v9, v5, [Lcom/example/data/MetroPartData;

    new-instance v5, Lcom/example/data/MetroPartData;

    .line 616
    nop

    .line 617
    nop

    .line 618
    nop

    .line 620
    const/16 v10, 0x12

    new-array v10, v10, [Lcom/example/data/MetroStationData;

    new-instance v21, Lcom/example/data/MetroStationData;

    .line 621
    nop

    .line 622
    nop

    .line 624
    nop

    .line 623
    const-string v11, "Dakshineswar Domestic Area Durga puja"

    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v24

    .line 620
    nop

    .line 626
    nop

    .line 620
    const/16 v27, 0x8

    const/16 v28, 0x0

    const-string v22, "Dakshineswar"

    const-string v23, "Code"

    const/16 v25, 0x0

    const-string v26, "Dakshineswar Metro Station, Kolkata"

    invoke-direct/range {v21 .. v28}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v21, v10, v16

    .line 628
    new-instance v22, Lcom/example/data/MetroStationData;

    .line 629
    nop

    .line 630
    nop

    .line 632
    new-array v11, v15, [Ljava/lang/String;

    const-string v12, "Rabindranagar Yubak Brinda Durga Puja"

    aput-object v12, v11, v16

    .line 633
    const-string v12, "Manasbag"

    aput-object v12, v11, v20

    .line 632
    nop

    .line 631
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v25

    .line 628
    nop

    .line 635
    nop

    .line 628
    const/16 v28, 0x8

    const-string v23, "Baranagar"

    const-string v24, "Code"

    const/16 v26, 0x0

    const-string v27, "Baranagar Metro Station, Kolkata"

    invoke-direct/range {v22 .. v29}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v22, v10, v20

    .line 620
    nop

    .line 637
    new-instance v23, Lcom/example/data/MetroStationData;

    .line 638
    nop

    .line 639
    nop

    .line 641
    new-array v11, v15, [Ljava/lang/String;

    const-string v12, "Nawpara Dada Bhai Sangha"

    aput-object v12, v11, v16

    .line 642
    const-string v12, "Netaji Colony Lowland Durgotsav Committee"

    aput-object v12, v11, v20

    .line 641
    nop

    .line 640
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v26

    .line 637
    nop

    .line 644
    nop

    .line 637
    const/16 v29, 0x8

    const-string v24, "Noapara"

    const-string v25, "Code"

    const/16 v27, 0x0

    const-string v28, "Noapara Metro Station, Kolkata"

    invoke-direct/range {v23 .. v30}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v23, v10, v15

    .line 620
    nop

    .line 646
    new-instance v24, Lcom/example/data/MetroStationData;

    .line 647
    nop

    .line 648
    nop

    .line 650
    new-array v11, v4, [Ljava/lang/String;

    const-string v12, "Sinthi Bandhudal"

    aput-object v12, v11, v16

    .line 651
    const-string v12, "Dum Dum Tarun Dal"

    aput-object v12, v11, v20

    .line 650
    nop

    .line 652
    const-string v12, "Dum Dum Park Sarbojanin"

    aput-object v12, v11, v15

    .line 650
    nop

    .line 653
    const-string v12, "Dum Dum Park Bharat Chakra"

    aput-object v12, v11, v14

    .line 650
    nop

    .line 654
    const-string v12, "Dum Dum Park Tarun Sangha"

    aput-object v12, v11, v0

    .line 650
    nop

    .line 655
    const-string v12, "Dum Dum Park Yubak Brinda"

    const/16 v17, 0x5

    aput-object v12, v11, v17

    .line 650
    nop

    .line 649
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v27

    .line 646
    nop

    .line 657
    nop

    .line 646
    const/16 v30, 0x8

    const/16 v31, 0x0

    const-string v25, "Dum Dum"

    const-string v26, "Code"

    const/16 v28, 0x0

    const-string v29, "Dum Dum Metro Station, Kolkata"

    invoke-direct/range {v24 .. v31}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v24, v10, v14

    .line 620
    nop

    .line 659
    new-instance v25, Lcom/example/data/MetroStationData;

    .line 660
    nop

    .line 661
    nop

    .line 663
    new-array v11, v4, [Ljava/lang/String;

    const-string v12, "Belgachia Sadharon Durgotsav"

    aput-object v12, v11, v16

    .line 664
    const-string v12, "Tala Prattoy Durga Puja Art"

    aput-object v12, v11, v20

    .line 663
    nop

    .line 665
    const-string v12, "Tala Park 15 Pally"

    aput-object v12, v11, v15

    .line 663
    nop

    .line 666
    const-string v12, "Paikpara 31 Pally Sadharan Durgotsab Samity"

    aput-object v12, v11, v14

    .line 663
    nop

    .line 667
    const-string v12, "Tala Palli Sadharan Durgotsab Samity"

    aput-object v12, v11, v0

    .line 663
    nop

    .line 668
    const-string v12, "Tala Barowari"

    const/16 v17, 0x5

    aput-object v12, v11, v17

    .line 663
    nop

    .line 662
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v28

    .line 659
    nop

    .line 670
    nop

    .line 659
    const/16 v31, 0x8

    const-string v26, "Belgachia"

    const-string v27, "Code"

    const/16 v29, 0x0

    const-string v30, "Belgachia Metro Station, Kolkata"

    invoke-direct/range {v25 .. v32}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v25, v10, v0

    .line 620
    nop

    .line 672
    new-instance v26, Lcom/example/data/MetroStationData;

    .line 673
    nop

    .line 674
    nop

    .line 676
    new-array v11, v3, [Ljava/lang/String;

    const-string v12, "Baghbazar Sarbojanin Durgotsab"

    aput-object v12, v11, v16

    .line 677
    const-string v12, "Baghbazar Pally"

    aput-object v12, v11, v20

    .line 676
    nop

    .line 678
    const-string v12, "Jagat Mukherjee Park"

    aput-object v12, v11, v15

    .line 676
    nop

    .line 679
    const-string v12, "Kumartuli Sarbojanin"

    aput-object v12, v11, v14

    .line 676
    nop

    .line 680
    const-string v12, "Kumartuli Park"

    aput-object v12, v11, v0

    .line 676
    nop

    .line 681
    const-string v12, "Hatkhola Gosain Para"

    const/16 v17, 0x5

    aput-object v12, v11, v17

    .line 676
    nop

    .line 682
    const-string v12, "Bidhan Nagar Atlas Club"

    aput-object v12, v11, v4

    .line 676
    nop

    .line 683
    const-string v12, "Sikdar Bagan Durgotsav"

    aput-object v12, v11, v2

    .line 676
    nop

    .line 675
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 672
    nop

    .line 685
    nop

    .line 672
    const/16 v32, 0x8

    const-string v27, "Shyambazar"

    const-string v28, "Code"

    const/16 v30, 0x0

    const-string v31, "Shyambazar Metro Station, Kolkata"

    invoke-direct/range {v26 .. v33}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v17, 0x5

    aput-object v26, v10, v17

    .line 620
    nop

    .line 687
    new-instance v27, Lcom/example/data/MetroStationData;

    .line 688
    nop

    .line 689
    nop

    .line 691
    const/16 v11, 0xa

    new-array v12, v11, [Ljava/lang/String;

    const-string v11, "Ahiritola Sarbojonin"

    aput-object v11, v12, v16

    .line 692
    const-string v11, "Ahiritola Yuvak Brinda"

    aput-object v11, v12, v20

    .line 691
    nop

    .line 693
    const-string v11, "Shobhabazar Rajbari"

    aput-object v11, v12, v15

    .line 691
    nop

    .line 694
    const-string v11, "Darjipara Sarbojonin"

    aput-object v11, v12, v14

    .line 691
    nop

    .line 695
    const-string v11, "Kashi Bose Lane"

    aput-object v11, v12, v0

    .line 691
    nop

    .line 696
    const-string v11, "Hatibagan Nabin Pally"

    const/16 v17, 0x5

    aput-object v11, v12, v17

    .line 691
    nop

    .line 697
    const-string v11, "Gouriberia Sarbojonin"

    aput-object v11, v12, v4

    .line 691
    nop

    .line 698
    const-string v11, "Telengabagan"

    aput-object v11, v12, v2

    .line 691
    nop

    .line 699
    const-string v11, "Ultadanga Bidhan Sangha"

    aput-object v11, v12, v3

    .line 691
    nop

    .line 700
    const-string v11, "Karbagan"

    aput-object v11, v12, v6

    .line 691
    nop

    .line 690
    invoke-static {v12}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 687
    nop

    .line 702
    nop

    .line 687
    const/16 v33, 0x8

    const/16 v34, 0x0

    const-string v28, "Shobhabazar"

    const-string v29, "Code"

    const/16 v31, 0x0

    const-string v32, "Shobhabazar Sutanuti Metro Station, Kolkata"

    invoke-direct/range {v27 .. v34}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v27, v10, v4

    .line 620
    nop

    .line 704
    new-instance v28, Lcom/example/data/MetroStationData;

    .line 705
    nop

    .line 706
    nop

    .line 708
    new-array v11, v8, [Ljava/lang/String;

    const-string v12, "Pathuriaghata Pancher Pally"

    aput-object v12, v11, v16

    .line 709
    const-string v12, "Jorasanko Sadharan"

    aput-object v12, v11, v20

    .line 708
    nop

    .line 710
    const-string v12, "Jorashanko Saater Palli"

    aput-object v12, v11, v15

    .line 708
    nop

    .line 711
    const-string v13, "Chorbagan Sarbojonin"

    aput-object v13, v11, v14

    .line 708
    nop

    .line 712
    const-string v13, "Simla Byam Samity"

    aput-object v13, v11, v0

    .line 708
    nop

    .line 713
    const-string v13, "Chaltabagan Sarbojanin"

    const/16 v17, 0x5

    aput-object v13, v11, v17

    .line 708
    nop

    .line 714
    const-string v13, "Chaltabagan Loha Patty"

    aput-object v13, v11, v4

    .line 708
    nop

    .line 715
    const-string v13, "Rammohan Smriti Sangha"

    aput-object v13, v11, v2

    .line 708
    nop

    .line 716
    const-string v13, "Brindaban Matri Mandir"

    aput-object v13, v11, v3

    .line 708
    nop

    .line 717
    const-string v13, "Ram Mohan Sammilani"

    aput-object v13, v11, v6

    .line 708
    nop

    .line 718
    const-string v13, "Lalabagan Sarbojonin"

    const/16 v18, 0xa

    aput-object v13, v11, v18

    .line 708
    nop

    .line 719
    const-string v13, "Lalabagan Nabankur"

    aput-object v13, v11, v7

    .line 708
    nop

    .line 707
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 704
    nop

    .line 721
    nop

    .line 704
    const/16 v34, 0x8

    const/16 v35, 0x0

    const-string v29, "Girish Park"

    const-string v30, "Code"

    const/16 v32, 0x0

    const-string v33, "Girish Park Metro Station, Kolkata"

    invoke-direct/range {v28 .. v35}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v10, v2

    .line 620
    nop

    .line 723
    new-instance v29, Lcom/example/data/MetroStationData;

    .line 724
    nop

    .line 725
    nop

    .line 727
    new-array v11, v14, [Ljava/lang/String;

    const-string v13, "Md. Ali Park Youth Association"

    aput-object v13, v11, v16

    .line 728
    const-string v13, "College Square"

    aput-object v13, v11, v20

    .line 727
    nop

    .line 729
    const-string v13, "Kanai Dhar Lane"

    aput-object v13, v11, v15

    .line 727
    nop

    .line 726
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 723
    nop

    .line 731
    nop

    .line 723
    const/16 v35, 0x8

    const-string v30, "MG Road / Central"

    const-string v31, "Code"

    const/16 v33, 0x0

    const-string v34, "Mahatma Gandhi Road Metro Station, Kolkata"

    invoke-direct/range {v29 .. v36}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v10, v3

    .line 620
    nop

    .line 733
    new-instance v21, Lcom/example/data/MetroStationData;

    .line 734
    nop

    .line 735
    nop

    .line 737
    new-array v11, v15, [Ljava/lang/String;

    const-string v13, "Wellington Nagarik Kalyan Samity"

    aput-object v13, v11, v16

    .line 738
    const-string v19, "Raja Subodh Mullick Square"

    aput-object v19, v11, v20

    .line 737
    nop

    .line 736
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v24

    .line 733
    nop

    .line 740
    nop

    .line 733
    const/16 v27, 0x8

    const/16 v28, 0x0

    const-string v22, "Chandni"

    const-string v23, "Code"

    const/16 v25, 0x0

    const-string v26, "Chandni Chowk Metro Station, Kolkata"

    invoke-direct/range {v21 .. v28}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v21, v10, v6

    .line 620
    nop

    .line 742
    new-instance v22, Lcom/example/data/MetroStationData;

    .line 743
    nop

    .line 744
    nop

    .line 746
    move/from16 v19, v1

    const/4 v11, 0x5

    new-array v1, v11, [Ljava/lang/String;

    const-string v11, "75 pally"

    aput-object v11, v1, v16

    .line 747
    const-string v11, "Bhowanipur Swadhin Sangha"

    aput-object v11, v1, v20

    .line 746
    nop

    .line 748
    const-string v11, "22 Pally Northern Park"

    aput-object v11, v1, v15

    .line 746
    nop

    .line 749
    const-string v11, "Chakraberia Sarbojanin"

    aput-object v11, v1, v14

    .line 746
    nop

    .line 750
    const-string v11, "Padmapukur Youth Association"

    aput-object v11, v1, v0

    .line 746
    nop

    .line 745
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v25

    .line 742
    nop

    .line 752
    nop

    .line 742
    const/16 v28, 0x8

    const/16 v29, 0x0

    const-string v23, "Netaji Bhawan"

    const-string v24, "Code"

    const/16 v26, 0x0

    const-string v27, "Netaji Bhavan Metro Station, Kolkata"

    invoke-direct/range {v22 .. v29}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v11, 0xa

    aput-object v22, v10, v11

    .line 620
    nop

    .line 754
    new-instance v23, Lcom/example/data/MetroStationData;

    .line 755
    nop

    .line 756
    nop

    .line 758
    new-array v1, v11, [Ljava/lang/String;

    const-string v11, "Hazra Park Sarbojonin"

    aput-object v11, v1, v16

    .line 759
    const-string v11, "Abasar Sarbojanin"

    aput-object v11, v1, v20

    .line 758
    nop

    .line 760
    const-string v11, "Bakul Bagan"

    aput-object v11, v1, v15

    .line 758
    nop

    .line 761
    const-string v11, "Maddox Square"

    aput-object v11, v1, v14

    .line 758
    nop

    .line 762
    const-string v11, "Hazra Udayan Sangha"

    aput-object v11, v1, v0

    .line 758
    nop

    .line 763
    const-string v11, "64 Pally"

    const/16 v17, 0x5

    aput-object v11, v1, v17

    .line 758
    nop

    .line 764
    const-string v11, "Sanghasree"

    aput-object v11, v1, v4

    .line 758
    nop

    .line 765
    const-string v11, "Kalighat Sree Sangha"

    aput-object v11, v1, v2

    .line 758
    nop

    .line 766
    const-string v11, "Kalighat Milan Sangha"

    aput-object v11, v1, v3

    .line 758
    nop

    .line 767
    const-string v11, "Alipore 78 Pally Club"

    aput-object v11, v1, v6

    .line 758
    nop

    .line 757
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v26

    .line 754
    nop

    .line 769
    nop

    .line 754
    const/16 v29, 0x8

    const/16 v30, 0x0

    const-string v24, "Jatin Das Park"

    const-string v25, "Code"

    const/16 v27, 0x0

    const-string v28, "Jatin Das Park Metro Station, Kolkata"

    invoke-direct/range {v23 .. v30}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v23, v10, v7

    .line 620
    nop

    .line 771
    new-instance v24, Lcom/example/data/MetroStationData;

    .line 772
    nop

    .line 773
    nop

    .line 775
    const/16 v1, 0xe

    new-array v1, v1, [Ljava/lang/String;

    const-string v11, "Badamtala Ashar Sangha"

    aput-object v11, v1, v16

    .line 776
    const-string v11, "66 Palli"

    aput-object v11, v1, v20

    .line 775
    nop

    .line 777
    const-string v11, "Nepal Bhattacharjee Street"

    aput-object v11, v1, v15

    .line 775
    nop

    .line 778
    const-string v11, "Chetla Agrani Club"

    aput-object v11, v1, v14

    .line 775
    nop

    .line 779
    const-string v11, "Pratapaditya Road Tricone Park"

    aput-object v11, v1, v0

    .line 775
    nop

    .line 780
    const-string v11, "Deshapriya Park"

    const/16 v17, 0x5

    aput-object v11, v1, v17

    .line 775
    nop

    .line 781
    const-string v11, "Tridhara Sammilani"

    aput-object v11, v1, v4

    .line 775
    nop

    .line 782
    const-string v11, "Hindustan Club"

    aput-object v11, v1, v2

    .line 775
    nop

    .line 783
    const-string v11, "Singhi Park"

    aput-object v11, v1, v3

    .line 775
    nop

    .line 784
    const-string v11, "Ekdalia Evergreen"

    aput-object v11, v1, v6

    .line 775
    nop

    .line 785
    const-string v11, "Hindustan Park Purbachal Club"

    const/16 v18, 0xa

    aput-object v11, v1, v18

    .line 775
    nop

    .line 786
    const-string v11, "Hindusthan Park Sarbojanin"

    aput-object v11, v1, v7

    .line 775
    nop

    .line 787
    const-string v11, "Samaj Sebi Sangha"

    aput-object v11, v1, v8

    .line 775
    nop

    .line 788
    const-string v11, "Ballygunge Cultural Association"

    aput-object v11, v1, v19

    .line 775
    nop

    .line 774
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v27

    .line 790
    nop

    .line 791
    nop

    .line 771
    const-string v25, "Kalighat"

    const-string v26, "Code"

    const-string v28, "Take Gariahat auto for exploring Ekdalia areas. Take chetla auto to reach Chetla Agrani."

    const-string v29, "Kalighat Metro Station, Kolkata"

    invoke-direct/range {v24 .. v29}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    aput-object v24, v10, v8

    .line 620
    nop

    .line 793
    new-instance v25, Lcom/example/data/MetroStationData;

    .line 794
    nop

    .line 795
    nop

    .line 797
    new-array v1, v3, [Ljava/lang/String;

    const-string v8, "Mudiali Club"

    aput-object v8, v1, v16

    .line 798
    const-string v8, "Shibmandir Sarbojanin"

    aput-object v8, v1, v20

    .line 797
    nop

    .line 799
    const-string v8, "Pally Mangal Samity"

    aput-object v8, v1, v15

    .line 797
    nop

    .line 800
    const-string v8, "Jodhpur Park"

    aput-object v8, v1, v14

    .line 797
    nop

    .line 801
    const-string v8, "95 Pally"

    aput-object v8, v1, v0

    .line 797
    nop

    .line 802
    const-string v8, "Babubagan Club"

    const/16 v17, 0x5

    aput-object v8, v1, v17

    .line 797
    nop

    .line 803
    const-string v8, "Selimpur Pally"

    aput-object v8, v1, v4

    .line 797
    nop

    .line 804
    const-string v8, "Suruchi Sangha"

    aput-object v8, v1, v2

    .line 797
    nop

    .line 796
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v28

    .line 806
    nop

    .line 807
    nop

    .line 793
    const-string v26, "Rabindra Sarobar"

    const-string v27, "Code"

    const-string v29, "Take South City Bound Auto for exploring Jodhpur Park Puja. Take Tolly Phari Auto to Taratala to reach Suruchi Sangha."

    const-string v30, "Rabindra Sarobar Metro Station, Kolkata"

    invoke-direct/range {v25 .. v30}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    aput-object v25, v10, v19

    .line 620
    nop

    .line 809
    new-instance v26, Lcom/example/data/MetroStationData;

    .line 810
    nop

    .line 811
    nop

    .line 813
    new-array v1, v15, [Ljava/lang/String;

    const-string v11, "Atlanta Club"

    aput-object v11, v1, v16

    .line 814
    const-string v11, "Ashok Nagar Park"

    aput-object v11, v1, v20

    .line 813
    nop

    .line 812
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 809
    nop

    .line 816
    nop

    .line 809
    const/16 v32, 0x8

    const-string v27, "Tollygunge"

    const-string v28, "Code"

    const/16 v30, 0x0

    const-string v31, "Mahanayak Uttam Kumar Metro Station, Kolkata"

    invoke-direct/range {v26 .. v33}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v1, 0xe

    aput-object v26, v10, v1

    .line 620
    nop

    .line 818
    new-instance v27, Lcom/example/data/MetroStationData;

    .line 819
    nop

    .line 820
    nop

    .line 822
    new-array v1, v2, [Ljava/lang/String;

    const-string v11, "41 Pally"

    aput-object v11, v1, v16

    .line 823
    const-string v11, "Vivekananda Park Athletic Club"

    aput-object v11, v1, v20

    .line 822
    nop

    .line 824
    const-string v11, "Ajeya Sanghati"

    aput-object v11, v1, v15

    .line 822
    nop

    .line 825
    const-string v11, "Haridevpur New Sporting Club"

    aput-object v11, v1, v14

    .line 822
    nop

    .line 826
    const-string v11, "Vivekananda Sporting Club"

    aput-object v11, v1, v0

    .line 822
    nop

    .line 827
    const-string v11, "Pally Unnayan Samity"

    const/16 v17, 0x5

    aput-object v11, v1, v17

    .line 822
    nop

    .line 828
    const-string v11, "Putiary Club"

    aput-object v11, v1, v4

    .line 822
    nop

    .line 821
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 818
    nop

    .line 830
    nop

    .line 818
    const/16 v33, 0x8

    const/16 v34, 0x0

    const-string v28, "Netaji (Kudghat)"

    const-string v29, "Code"

    const/16 v31, 0x0

    const-string v32, "Netaji Metro Station, Kudghat, Kolkata"

    invoke-direct/range {v27 .. v34}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v1, 0xf

    aput-object v27, v10, v1

    .line 620
    nop

    .line 832
    new-instance v28, Lcom/example/data/MetroStationData;

    .line 833
    nop

    .line 834
    nop

    .line 836
    nop

    .line 835
    const-string v1, "Naktala Udayan Sangha"

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 832
    nop

    .line 838
    nop

    .line 832
    const/16 v34, 0x8

    const/16 v35, 0x0

    const-string v29, "Gitanjali (Kudghat)"

    const-string v30, "Code"

    const/16 v32, 0x0

    const-string v33, "Gitanjali Metro Station, Naktala, Kolkata"

    invoke-direct/range {v28 .. v35}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v1, 0x10

    aput-object v28, v10, v1

    .line 620
    nop

    .line 840
    new-instance v29, Lcom/example/data/MetroStationData;

    .line 841
    nop

    .line 842
    nop

    .line 844
    new-array v1, v2, [Ljava/lang/String;

    const-string v11, "Kamdahari Purbapara (Pancha Durga)"

    aput-object v11, v1, v16

    .line 845
    const-string v11, "Naba Durga"

    aput-object v11, v1, v20

    .line 844
    nop

    .line 846
    const-string v11, "Jatra Suru Sangha"

    aput-object v11, v1, v15

    .line 844
    nop

    .line 847
    const-string v19, "Kendua Shanti Sangha"

    aput-object v19, v1, v14

    .line 844
    nop

    .line 848
    const-string v21, "Baishnabghata Patuli Upanagari"

    aput-object v21, v1, v0

    .line 844
    nop

    .line 849
    const-string v22, "Patuli Central Club"

    const/16 v17, 0x5

    aput-object v22, v1, v17

    .line 844
    nop

    .line 850
    const-string v23, "Patuli Sporting Club"

    aput-object v23, v1, v4

    .line 844
    nop

    .line 843
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 840
    nop

    .line 852
    nop

    .line 840
    const/16 v35, 0x8

    const-string v30, "Kavi Nazrul"

    const-string v31, "Code"

    const/16 v33, 0x0

    const-string v34, "Kavi Nazrul Metro Station, Garia, Kolkata"

    invoke-direct/range {v29 .. v36}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v1, 0x11

    aput-object v29, v10, v1

    .line 620
    nop

    .line 619
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 615
    const-string v10, "Puja\'s Near Metro Station: Part 1"

    move/from16 v24, v6

    const-string v6, "Blue Line (Dakshineswar to Kavi Nazrul)"

    move/from16 v7, v20

    invoke-direct {v5, v7, v10, v6, v1}, Lcom/example/data/MetroPartData;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    aput-object v5, v9, v16

    .line 856
    new-instance v1, Lcom/example/data/MetroPartData;

    .line 857
    nop

    .line 858
    nop

    .line 859
    nop

    .line 861
    new-array v5, v4, [Lcom/example/data/MetroStationData;

    new-instance v26, Lcom/example/data/MetroStationData;

    .line 862
    nop

    .line 861
    nop

    .line 864
    nop

    .line 863
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 861
    nop

    .line 866
    nop

    .line 861
    const/16 v32, 0xa

    const-string v27, "Majerhat"

    const/16 v28, 0x0

    const/16 v30, 0x0

    const-string v31, "Majerhat Metro Station, Kolkata"

    invoke-direct/range {v26 .. v33}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v5, v16

    .line 868
    new-instance v27, Lcom/example/data/MetroStationData;

    .line 869
    nop

    .line 868
    nop

    .line 871
    new-array v6, v14, [Ljava/lang/String;

    const-string v7, "Behala 29 Palli"

    aput-object v7, v6, v16

    .line 872
    const-string v7, "Behala Young Men\'s Association"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 871
    nop

    .line 873
    const-string v7, "Behala Buroshibtala"

    aput-object v7, v6, v15

    .line 871
    nop

    .line 870
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 868
    nop

    .line 875
    nop

    .line 868
    const/16 v33, 0xa

    const/16 v34, 0x0

    const-string v28, "Taratala"

    const/16 v29, 0x0

    const/16 v31, 0x0

    const-string v32, "Taratala Metro Station, Kolkata"

    invoke-direct/range {v27 .. v34}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v20, 0x1

    aput-object v27, v5, v20

    .line 861
    nop

    .line 877
    new-instance v28, Lcom/example/data/MetroStationData;

    .line 878
    nop

    .line 877
    nop

    .line 880
    const/4 v6, 0x5

    new-array v7, v6, [Ljava/lang/String;

    const-string v6, "Behala Club"

    aput-object v6, v7, v16

    .line 881
    const-string v6, "Debdaru Fatak"

    const/16 v20, 0x1

    aput-object v6, v7, v20

    .line 880
    nop

    .line 882
    const-string v6, "Behala Nutan Dangha"

    aput-object v6, v7, v15

    .line 880
    nop

    .line 883
    const-string v6, "Behala Friends"

    aput-object v6, v7, v14

    .line 880
    nop

    .line 884
    const-string v6, "Behala Nutan Dal"

    aput-object v6, v7, v0

    .line 880
    nop

    .line 879
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 877
    nop

    .line 886
    nop

    .line 877
    const/16 v34, 0xa

    const/16 v35, 0x0

    const-string v29, "Behala Bazar"

    const/16 v30, 0x0

    const/16 v32, 0x0

    const-string v33, "Behala Bazar Metro Station, Kolkata"

    invoke-direct/range {v28 .. v35}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v5, v15

    .line 861
    nop

    .line 888
    new-instance v29, Lcom/example/data/MetroStationData;

    .line 889
    nop

    .line 888
    nop

    .line 891
    new-array v6, v15, [Ljava/lang/String;

    const-string v7, "Barisha Netaji Sangha"

    aput-object v7, v6, v16

    .line 892
    const-string v7, "Barisha Club"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 891
    nop

    .line 890
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 888
    nop

    .line 894
    nop

    .line 888
    const/16 v35, 0xa

    const-string v30, "Behala Chowrasta"

    const/16 v31, 0x0

    const/16 v33, 0x0

    const-string v34, "Behala Chowrasta Metro Station, Kolkata"

    invoke-direct/range {v29 .. v36}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v5, v14

    .line 861
    nop

    .line 896
    new-instance v30, Lcom/example/data/MetroStationData;

    .line 897
    nop

    .line 896
    nop

    .line 899
    new-array v6, v14, [Ljava/lang/String;

    const-string v7, "Barisha Sarbojanin Durgotsab"

    aput-object v7, v6, v16

    .line 900
    const-string v7, "Barisha Sabuj Sathi Club"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 899
    nop

    .line 901
    const-string v7, "Behala Udayan Pally"

    aput-object v7, v6, v15

    .line 899
    nop

    .line 898
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v33

    .line 896
    nop

    .line 903
    nop

    .line 896
    const/16 v36, 0xa

    const-string v31, "Behala Sakherbazar"

    const/16 v32, 0x0

    const/16 v34, 0x0

    const-string v35, "Sakherbazar Metro Station, Behala, Kolkata"

    invoke-direct/range {v30 .. v37}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v5, v0

    .line 861
    nop

    .line 905
    new-instance v31, Lcom/example/data/MetroStationData;

    .line 906
    nop

    .line 905
    nop

    .line 908
    nop

    .line 907
    const-string v6, "SB Park"

    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v34

    .line 910
    nop

    .line 911
    nop

    .line 905
    const/16 v37, 0x2

    const/16 v38, 0x0

    const-string v32, "Thakurpukur"

    const/16 v33, 0x0

    const-string v35, "To explore the Pujos of Barisha, Behala and Thakurpukur, you can always count on Kolkata\'s beloved public buses and our trusty share autos to get you around."

    const-string v36, "Thakurpukur Metro Station, Kolkata"

    invoke-direct/range {v31 .. v38}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v17, 0x5

    aput-object v31, v5, v17

    .line 861
    nop

    .line 860
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    .line 856
    const-string v6, "Puja\'s Near Metro Station: Part 2"

    const-string v7, "Purple Line (Majerhat, Taratala, Behala, Thakurpukur)"

    invoke-direct {v1, v15, v6, v7, v5}, Lcom/example/data/MetroPartData;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    const/16 v20, 0x1

    aput-object v1, v9, v20

    .line 615
    nop

    .line 915
    new-instance v1, Lcom/example/data/MetroPartData;

    .line 916
    nop

    .line 917
    nop

    .line 918
    nop

    .line 920
    new-array v5, v4, [Lcom/example/data/MetroStationData;

    new-instance v26, Lcom/example/data/MetroStationData;

    .line 921
    nop

    .line 920
    nop

    .line 923
    new-array v6, v15, [Ljava/lang/String;

    aput-object v13, v6, v16

    .line 924
    const-string v7, "Raja Subodh Mullick Square"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 923
    nop

    .line 922
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 920
    nop

    .line 926
    nop

    .line 920
    const/16 v32, 0xa

    const-string v27, "Esplanade"

    const/16 v28, 0x0

    const/16 v30, 0x0

    const-string v31, "Esplanade Metro Station, Kolkata"

    invoke-direct/range {v26 .. v33}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v5, v16

    .line 928
    new-instance v27, Lcom/example/data/MetroStationData;

    .line 929
    nop

    .line 928
    nop

    .line 931
    const/4 v6, 0x5

    new-array v7, v6, [Ljava/lang/String;

    const-string v6, "Santosh Mitra Square"

    aput-object v6, v7, v16

    .line 932
    const-string v6, "Kanai Dhar Lane"

    const/16 v20, 0x1

    aput-object v6, v7, v20

    .line 931
    nop

    .line 933
    const-string v6, "College Squuare"

    aput-object v6, v7, v15

    .line 931
    nop

    .line 934
    const-string v6, "MD Ali Park Youth Association"

    aput-object v6, v7, v14

    .line 931
    nop

    .line 935
    const-string v6, "Sealdah Athletic"

    aput-object v6, v7, v0

    .line 931
    nop

    .line 930
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 928
    nop

    .line 937
    nop

    .line 928
    const/16 v33, 0xa

    const/16 v34, 0x0

    const-string v28, "Sealdah"

    const/16 v29, 0x0

    const/16 v31, 0x0

    const-string v32, "Sealdah Metro Station, Kolkata"

    invoke-direct/range {v27 .. v34}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v20, 0x1

    aput-object v27, v5, v20

    .line 920
    nop

    .line 939
    new-instance v28, Lcom/example/data/MetroStationData;

    .line 940
    nop

    .line 939
    nop

    .line 942
    new-array v6, v4, [Ljava/lang/String;

    const-string v7, "Beliaghata 33 No. Palli Basi Brinda"

    aput-object v7, v6, v16

    .line 943
    const-string v7, "Beliaghata Nabamilan"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 942
    nop

    .line 944
    const-string v7, "Sandhani"

    aput-object v7, v6, v15

    .line 942
    nop

    .line 945
    const-string v7, "Kankurgachi Yuvak Brinda"

    aput-object v7, v6, v14

    .line 942
    nop

    .line 946
    const-string v7, "Mitali Sangha"

    aput-object v7, v6, v0

    .line 942
    nop

    .line 947
    const-string v7, "Swapnar Bagan"

    const/16 v17, 0x5

    aput-object v7, v6, v17

    .line 942
    nop

    .line 941
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 939
    nop

    .line 949
    nop

    .line 939
    const/16 v34, 0xa

    const/16 v35, 0x0

    const-string v29, "Phoolbagan"

    const/16 v30, 0x0

    const/16 v32, 0x0

    const-string v33, "Phoolbagan Metro Station, Kolkata"

    invoke-direct/range {v28 .. v35}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v5, v15

    .line 920
    nop

    .line 951
    new-instance v29, Lcom/example/data/MetroStationData;

    .line 952
    nop

    .line 951
    nop

    .line 954
    new-array v6, v14, [Ljava/lang/String;

    const-string v7, "FD Block"

    aput-object v7, v6, v16

    .line 955
    const-string v7, "EC Block"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 954
    nop

    .line 956
    const-string v7, "Labony"

    aput-object v7, v6, v15

    .line 954
    nop

    .line 953
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 951
    nop

    .line 958
    nop

    .line 951
    const/16 v35, 0xa

    const/16 v36, 0x0

    const-string v30, "City Center"

    const/16 v31, 0x0

    const/16 v33, 0x0

    const-string v34, "City Centre Metro Station, Salt Lake, Kolkata"

    invoke-direct/range {v29 .. v36}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v5, v14

    .line 920
    nop

    .line 960
    new-instance v30, Lcom/example/data/MetroStationData;

    .line 961
    nop

    .line 960
    nop

    .line 963
    nop

    .line 962
    const-string v6, "AE Part 1"

    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v33

    .line 960
    nop

    .line 965
    nop

    .line 960
    const/16 v36, 0xa

    const/16 v37, 0x0

    const-string v31, "Central Park"

    const/16 v32, 0x0

    const/16 v34, 0x0

    const-string v35, "Central Park Metro Station, Salt Lake, Kolkata"

    invoke-direct/range {v30 .. v37}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v5, v0

    .line 920
    nop

    .line 967
    new-instance v31, Lcom/example/data/MetroStationData;

    .line 968
    nop

    .line 967
    nop

    .line 970
    new-array v6, v14, [Ljava/lang/String;

    const-string v7, "BJ Block"

    aput-object v7, v6, v16

    .line 971
    const-string v7, "AJ Block"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 970
    nop

    .line 972
    const-string v7, "AK Block"

    aput-object v7, v6, v15

    .line 970
    nop

    .line 969
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v34

    .line 974
    nop

    .line 975
    nop

    .line 967
    const/16 v37, 0x2

    const-string v32, "Karunamoyee"

    const/16 v33, 0x0

    const-string v35, "You can get share auto and bus to reach New Town Sarbojonin from Karunamoyee."

    const-string v36, "Karunamoyee Metro Station, Salt Lake, Kolkata"

    invoke-direct/range {v31 .. v38}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v17, 0x5

    aput-object v31, v5, v17

    .line 920
    nop

    .line 919
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    .line 915
    const-string v6, "Puja\'s Near Metro Station: Part 3"

    const-string v7, "Green Line & Salt Lake (Esplanade, Sealdah to Karunamoyee)"

    invoke-direct {v1, v14, v6, v7, v5}, Lcom/example/data/MetroPartData;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    aput-object v1, v9, v15

    .line 615
    nop

    .line 979
    new-instance v1, Lcom/example/data/MetroPartData;

    .line 980
    nop

    .line 981
    nop

    .line 982
    nop

    .line 984
    const/4 v6, 0x5

    new-array v5, v6, [Lcom/example/data/MetroStationData;

    new-instance v26, Lcom/example/data/MetroStationData;

    .line 985
    nop

    .line 984
    nop

    .line 987
    new-array v7, v6, [Ljava/lang/String;

    aput-object v21, v7, v16

    .line 988
    const/16 v20, 0x1

    aput-object v22, v7, v20

    .line 987
    nop

    .line 989
    aput-object v23, v7, v15

    .line 987
    nop

    .line 990
    aput-object v11, v7, v14

    .line 987
    nop

    .line 991
    aput-object v19, v7, v0

    .line 987
    nop

    .line 986
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 984
    nop

    .line 993
    nop

    .line 984
    const/16 v32, 0xa

    const-string v27, "M Kavi Subhash"

    const/16 v28, 0x0

    const/16 v30, 0x0

    const-string v31, "Kavi Subhash Metro Station, Kolkata"

    invoke-direct/range {v26 .. v33}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v5, v16

    .line 995
    new-instance v27, Lcom/example/data/MetroStationData;

    .line 996
    nop

    .line 995
    nop

    .line 998
    new-array v6, v0, [Ljava/lang/String;

    const-string v7, "Baghajatin Tarun Sangha"

    aput-object v7, v6, v16

    .line 999
    const-string v7, "Maitri Sansad Club"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 998
    nop

    .line 1000
    const-string v7, "Vivekananda Milan Sangha"

    aput-object v7, v6, v15

    .line 998
    nop

    .line 1001
    const-string v7, "Baghajatin B & C"

    aput-object v7, v6, v14

    .line 998
    nop

    .line 997
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 995
    nop

    .line 1003
    nop

    .line 995
    const/16 v33, 0xa

    const/16 v34, 0x0

    const-string v28, "M Satyajit Ray (Metropolis)"

    const/16 v29, 0x0

    const/16 v31, 0x0

    const-string v32, "Satyajit Ray Metro Station, Kolkata"

    invoke-direct/range {v27 .. v34}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v20, 0x1

    aput-object v27, v5, v20

    .line 984
    nop

    .line 1005
    new-instance v28, Lcom/example/data/MetroStationData;

    .line 1006
    nop

    .line 1005
    nop

    .line 1008
    new-array v6, v0, [Ljava/lang/String;

    const-string v7, "Santoshpur Lake Pally"

    aput-object v7, v6, v16

    .line 1009
    const-string v7, "Santoshpur Avenue South"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1008
    nop

    .line 1010
    const-string v7, "Santoshpur Trikon Park"

    aput-object v7, v6, v15

    .line 1008
    nop

    .line 1011
    const-string v7, "Shyamapally Shyama Sangha"

    aput-object v7, v6, v14

    .line 1008
    nop

    .line 1007
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1005
    nop

    .line 1013
    nop

    .line 1005
    const/16 v34, 0xa

    const/16 v35, 0x0

    const-string v29, "M Jyotirindra Nandi (Mukundapur)"

    const/16 v30, 0x0

    const/16 v32, 0x0

    const-string v33, "Jyotirindra Nandi Metro Station, Mukundapur, Kolkata"

    invoke-direct/range {v28 .. v35}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v5, v15

    .line 984
    nop

    .line 1015
    new-instance v29, Lcom/example/data/MetroStationData;

    .line 1016
    nop

    .line 1015
    nop

    .line 1018
    nop

    .line 1017
    const-string v6, "Purbachal Shakti Sangha"

    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1015
    nop

    .line 1020
    nop

    .line 1015
    const/16 v35, 0xa

    const/16 v36, 0x0

    const-string v30, "M Kavi Sukanta (Kalikapur)"

    const/16 v31, 0x0

    const/16 v33, 0x0

    const-string v34, "Kavi Sukanta Metro Station, Kalikapur, Kolkata"

    invoke-direct/range {v29 .. v36}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v5, v14

    .line 984
    nop

    .line 1022
    new-instance v30, Lcom/example/data/MetroStationData;

    .line 1023
    nop

    .line 1022
    nop

    .line 1025
    new-array v6, v14, [Ljava/lang/String;

    const-string v7, "Bosepukur Talbagan"

    aput-object v7, v6, v16

    .line 1026
    const-string v7, "Bosepukur Sitala Mandir"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1025
    nop

    .line 1027
    const-string v7, "Rajdanga Naba Uday Sangha"

    aput-object v7, v6, v15

    .line 1025
    nop

    .line 1024
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v33

    .line 1029
    nop

    .line 1030
    nop

    .line 1022
    const/16 v36, 0x2

    const/16 v37, 0x0

    const-string v31, "M Hemanta Mukhopadhyay (Ruby)"

    const/16 v32, 0x0

    const-string v34, "To explore the Pujos you can always count on Kolkata\'s beloved trusty share autos, Totos and e-rickshaws, which are available from the metro stations."

    const-string v35, "Hemanta Mukhopadhyay Metro Station, Ruby, Kolkata"

    invoke-direct/range {v30 .. v37}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v5, v0

    .line 984
    nop

    .line 983
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    .line 979
    const-string v6, "Puja\'s Near Metro Station: Part 4 (Orange Line - EM Bypass)"

    const-string v7, "Kavi Subhash to Ruby (EM Bypass)"

    invoke-direct {v1, v0, v6, v7, v5}, Lcom/example/data/MetroPartData;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    aput-object v1, v9, v14

    .line 615
    nop

    .line 1034
    new-instance v1, Lcom/example/data/MetroPartData;

    .line 1035
    nop

    .line 1036
    nop

    .line 1037
    nop

    .line 1039
    new-array v5, v14, [Lcom/example/data/MetroStationData;

    new-instance v26, Lcom/example/data/MetroStationData;

    .line 1040
    nop

    .line 1039
    nop

    .line 1042
    new-array v6, v15, [Ljava/lang/String;

    const-string v7, "Netaji Colony Lowland"

    aput-object v7, v6, v16

    .line 1043
    const-string v7, "Naupara Dadabhai Sangha"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1042
    nop

    .line 1041
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 1039
    nop

    .line 1045
    nop

    .line 1039
    const/16 v32, 0xa

    const/16 v33, 0x0

    const-string v27, "Noapara"

    const/16 v28, 0x0

    const/16 v30, 0x0

    const-string v31, "Noapara Metro Station, Kolkata"

    invoke-direct/range {v26 .. v33}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v5, v16

    .line 1047
    new-instance v27, Lcom/example/data/MetroStationData;

    .line 1048
    nop

    .line 1047
    nop

    .line 1050
    new-array v6, v2, [Ljava/lang/String;

    const-string v7, "Dum Dum Mall Palli Club*"

    aput-object v7, v6, v16

    .line 1051
    const-string v7, "Arjunpur Amra Sobai*"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1050
    nop

    .line 1052
    const-string v7, "Nager Bazar Jessore Road Adhibasi Brinda"

    aput-object v7, v6, v15

    .line 1050
    nop

    .line 1053
    const-string v7, "Dumdum Park Bharat Chakra"

    aput-object v7, v6, v14

    .line 1050
    nop

    .line 1054
    const-string v7, "Dumdum Park Tarun Dal"

    aput-object v7, v6, v0

    .line 1050
    nop

    .line 1055
    const-string v7, "Dumdum Park Tarun Sangha"

    const/16 v17, 0x5

    aput-object v7, v6, v17

    .line 1050
    nop

    .line 1056
    const-string v7, "Dumdum Park Sarbojonin"

    aput-object v7, v6, v4

    .line 1050
    nop

    .line 1049
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 1058
    nop

    .line 1059
    nop

    .line 1047
    const/16 v33, 0x2

    const/16 v34, 0x0

    const-string v28, "Dumdum Cantonment"

    const/16 v29, 0x0

    const-string v31, "(*You can also get down at Jessore Road metro)\n(You can get bus from Jessore Road to Dumdum Park)"

    const-string v32, "Dum Dum Cantonment Metro Station, Kolkata"

    invoke-direct/range {v27 .. v34}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v20, 0x1

    aput-object v27, v5, v20

    .line 1039
    nop

    .line 1061
    new-instance v28, Lcom/example/data/MetroStationData;

    .line 1062
    nop

    .line 1061
    nop

    .line 1064
    nop

    .line 1063
    const-string v6, "Nabapally Sporting Club"

    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1066
    nop

    .line 1067
    nop

    .line 1061
    const/16 v34, 0x2

    const/16 v35, 0x0

    const-string v29, "Jai Hind (Airport)"

    const/16 v30, 0x0

    const-string v32, "(To explore the Pujos in this region, you can count on Kolkata\'s beloved trusty share autos, Totos and erickshaws., which are available from the metro stations)"

    const-string v33, "Jai Hind Metro Station, Kolkata Airport"

    invoke-direct/range {v28 .. v35}, Lcom/example/data/MetroStationData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v5, v15

    .line 1039
    nop

    .line 1038
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    .line 1034
    const-string v6, "Puja\'s Near Metro Station: Part 5 (Yellow Line)"

    const-string v7, "Noapara to Jai Hind (Airport) & Dumdum Cantonment"

    const/4 v10, 0x5

    invoke-direct {v1, v10, v6, v7, v5}, Lcom/example/data/MetroPartData;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    aput-object v1, v9, v0

    .line 615
    nop

    .line 614
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sput-object v1, Lcom/example/data/PandalRepository;->metroParts:Ljava/util/List;

    .line 1074
    nop

    .line 1075
    new-array v1, v0, [Lcom/example/data/LocalTrainRouteData;

    new-instance v26, Lcom/example/data/LocalTrainRouteData;

    .line 1076
    nop

    .line 1077
    nop

    .line 1078
    nop

    .line 1079
    nop

    .line 1081
    new-array v5, v4, [Lcom/example/data/TrainStationData;

    new-instance v27, Lcom/example/data/TrainStationData;

    .line 1082
    nop

    .line 1084
    new-instance v28, Lcom/example/data/TrainPlatformExitGroup;

    .line 1085
    nop

    .line 1087
    new-array v6, v14, [Ljava/lang/String;

    const-string v7, "Adarshanagar Sorbojanin"

    aput-object v7, v6, v16

    .line 1088
    const-string v7, "Tarapukur Paschimpally"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1087
    nop

    .line 1089
    const-string v7, "Tarapukur Adi Sarbajanin"

    aput-object v7, v6, v15

    .line 1087
    nop

    .line 1086
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 1084
    const/16 v32, 0x4

    const/16 v33, 0x0

    const-string v29, "Exit from Platform 4"

    const/16 v31, 0x0

    invoke-direct/range {v28 .. v33}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1083
    invoke-static/range {v28 .. v28}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 1081
    nop

    .line 1093
    nop

    .line 1081
    const/16 v33, 0xc

    const/16 v34, 0x0

    const-string v28, "Agarpara"

    const/16 v30, 0x0

    const-string v32, "Agarpara Railway Station, Kolkata"

    invoke-direct/range {v27 .. v34}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v27, v5, v16

    .line 1095
    new-instance v28, Lcom/example/data/TrainStationData;

    .line 1096
    nop

    .line 1098
    new-array v6, v15, [Lcom/example/data/TrainPlatformExitGroup;

    new-instance v29, Lcom/example/data/TrainPlatformExitGroup;

    .line 1099
    nop

    .line 1101
    new-array v7, v15, [Ljava/lang/String;

    const-string v9, "Udayan Sangha Club"

    aput-object v9, v7, v16

    .line 1102
    const-string v9, "Bijoypur Sarbojanin Durga"

    const/16 v20, 0x1

    aput-object v9, v7, v20

    .line 1101
    nop

    .line 1100
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1098
    const/16 v33, 0x4

    const-string v30, "Exit from Platform 4"

    const/16 v32, 0x0

    invoke-direct/range {v29 .. v34}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v6, v16

    .line 1105
    new-instance v30, Lcom/example/data/TrainPlatformExitGroup;

    .line 1106
    nop

    .line 1108
    new-array v7, v14, [Ljava/lang/String;

    const-string v9, "Sodepur Deep Prangan"

    aput-object v9, v7, v16

    .line 1109
    const-string v9, "Sahid Colony"

    const/16 v20, 0x1

    aput-object v9, v7, v20

    .line 1108
    nop

    .line 1110
    const-string v9, "Sodepur Nabodaya Sangha"

    aput-object v9, v7, v15

    .line 1108
    nop

    .line 1107
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1105
    const/16 v34, 0x4

    const-string v31, "Exit from Platform 1"

    const/16 v33, 0x0

    invoke-direct/range {v30 .. v35}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v20, 0x1

    aput-object v30, v6, v20

    .line 1098
    nop

    .line 1097
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 1095
    nop

    .line 1114
    nop

    .line 1095
    const/16 v34, 0xc

    const-string v29, "Sodepur"

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-string v33, "Sodepur Railway Station, Kolkata"

    invoke-direct/range {v28 .. v35}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v20, 0x1

    aput-object v28, v5, v20

    .line 1081
    nop

    .line 1116
    new-instance v29, Lcom/example/data/TrainStationData;

    .line 1117
    nop

    .line 1119
    new-instance v30, Lcom/example/data/TrainPlatformExitGroup;

    .line 1120
    nop

    .line 1122
    const/4 v6, 0x5

    new-array v7, v6, [Ljava/lang/String;

    const-string v6, "Manasbag"

    aput-object v6, v7, v16

    .line 1123
    const-string v6, "Amrita Nagar"

    const/16 v20, 0x1

    aput-object v6, v7, v20

    .line 1122
    nop

    .line 1124
    const-string v6, "Rabindranagar Yubak Brinda (Dunlop)"

    aput-object v6, v7, v15

    .line 1122
    nop

    .line 1125
    const-string v6, "Bani Manidir\u2019"

    aput-object v6, v7, v14

    .line 1122
    nop

    .line 1126
    const-string v6, "Mahua Club"

    aput-object v6, v7, v0

    .line 1122
    nop

    .line 1121
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1119
    const/16 v34, 0x4

    const-string v31, "Exit from Platform 1"

    const/16 v33, 0x0

    invoke-direct/range {v30 .. v35}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1118
    invoke-static/range {v30 .. v30}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1116
    nop

    .line 1130
    nop

    .line 1116
    const/16 v35, 0xc

    const/16 v36, 0x0

    const-string v30, "Belgharia"

    const/16 v32, 0x0

    const-string v34, "Belgharia Railway Station, Kolkata"

    invoke-direct/range {v29 .. v36}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v5, v15

    .line 1081
    nop

    .line 1132
    new-instance v30, Lcom/example/data/TrainStationData;

    .line 1133
    nop

    .line 1135
    new-array v6, v15, [Lcom/example/data/TrainPlatformExitGroup;

    new-instance v31, Lcom/example/data/TrainPlatformExitGroup;

    .line 1136
    nop

    .line 1138
    new-array v7, v14, [Ljava/lang/String;

    const-string v9, "Sinthi Bandhudal"

    aput-object v9, v7, v16

    .line 1139
    const-string v9, "Sinthi Munshir Bagan"

    const/16 v20, 0x1

    aput-object v9, v7, v20

    .line 1138
    nop

    .line 1140
    const-string v9, "Sinthi Agragami"

    aput-object v9, v7, v15

    .line 1138
    nop

    .line 1137
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v33

    .line 1135
    const/16 v35, 0x4

    const-string v32, "Exit from Platform 1"

    const/16 v34, 0x0

    invoke-direct/range {v31 .. v36}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v31, v6, v16

    .line 1143
    new-instance v7, Lcom/example/data/TrainPlatformExitGroup;

    .line 1144
    nop

    .line 1146
    new-array v9, v3, [Ljava/lang/String;

    const-string v10, "Nager Bazar Jessore Road Adhibasi Brinda"

    aput-object v10, v9, v16

    .line 1147
    const-string v10, "Laha Colony Bibek Sangha"

    const/16 v20, 0x1

    aput-object v10, v9, v20

    .line 1146
    nop

    .line 1148
    const-string v10, "Yuva Sangha"

    aput-object v10, v9, v15

    .line 1146
    nop

    .line 1149
    const-string v10, "Dum Dum Tarun Dal*"

    aput-object v10, v9, v14

    .line 1146
    nop

    .line 1150
    const-string v10, "Dum Dum Park Sarbojonin*"

    aput-object v10, v9, v0

    .line 1146
    nop

    .line 1151
    const-string v10, "Dum Dum Park Bharat Chakra*"

    const/16 v17, 0x5

    aput-object v10, v9, v17

    .line 1146
    nop

    .line 1152
    const-string v10, "Dum Dum Park Tarun Sangha*"

    aput-object v10, v9, v4

    .line 1146
    nop

    .line 1153
    const-string v10, "Dum Dum Park Yubak Brinda*"

    aput-object v10, v9, v2

    .line 1146
    nop

    .line 1145
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    .line 1155
    nop

    .line 1143
    const-string v10, "Exit from Platform 1"

    move/from16 v38, v3

    const-string v3, "(*Patipukur railway station is closer)"

    invoke-direct {v7, v10, v9, v3}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1135
    nop

    .line 1134
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1132
    nop

    .line 1158
    nop

    .line 1132
    const/16 v36, 0xc

    const-string v31, "Dumdum Jn"

    const/16 v33, 0x0

    const-string v35, "Dum Dum Junction Railway Station, Kolkata"

    invoke-direct/range {v30 .. v37}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v5, v14

    .line 1081
    nop

    .line 1160
    new-instance v39, Lcom/example/data/TrainStationData;

    .line 1161
    nop

    .line 1163
    new-array v3, v0, [Lcom/example/data/TrainPlatformExitGroup;

    new-instance v27, Lcom/example/data/TrainPlatformExitGroup;

    .line 1164
    nop

    .line 1166
    const/16 v6, 0xb

    new-array v7, v6, [Ljava/lang/String;

    const-string v6, "Ultadanga Bidhan Sangha"

    aput-object v6, v7, v16

    .line 1167
    const-string v6, "Kabiraj Bagan"

    const/16 v20, 0x1

    aput-object v6, v7, v20

    .line 1166
    nop

    .line 1168
    const-string v6, "Telengabagan"

    aput-object v6, v7, v15

    .line 1166
    nop

    .line 1169
    const-string v6, "Karbagan"

    aput-object v6, v7, v14

    .line 1166
    nop

    .line 1170
    const-string v6, "Gouriberia Sarbajonin"

    aput-object v6, v7, v0

    .line 1166
    nop

    .line 1171
    const-string v6, "Nalin Sarkar Street"

    const/16 v17, 0x5

    aput-object v6, v7, v17

    .line 1166
    nop

    .line 1172
    const-string v6, "Hatibagan Sarbojonin"

    aput-object v6, v7, v4

    .line 1166
    nop

    .line 1173
    const-string v6, "Hatibagan Nabinpally"

    aput-object v6, v7, v2

    .line 1166
    nop

    .line 1174
    const-string v6, "Sikdarbagan"

    aput-object v6, v7, v38

    .line 1166
    nop

    .line 1175
    const-string v6, "Kashi Bose Lane"

    aput-object v6, v7, v24

    .line 1166
    nop

    .line 1176
    const-string v6, "Lalabagan Nabankur"

    const/16 v18, 0xa

    aput-object v6, v7, v18

    .line 1166
    nop

    .line 1165
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 1163
    const/16 v31, 0x4

    const/16 v32, 0x0

    const-string v28, "Exit from Platform 1"

    const/16 v30, 0x0

    invoke-direct/range {v27 .. v32}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v27, v3, v16

    .line 1179
    new-instance v28, Lcom/example/data/TrainPlatformExitGroup;

    .line 1180
    nop

    .line 1182
    const/16 v6, 0xa

    new-array v7, v6, [Ljava/lang/String;

    const-string v6, "Ultadanga Sangrami"

    aput-object v6, v7, v16

    .line 1183
    const-string v6, "Golaghata Sammilani"

    const/16 v20, 0x1

    aput-object v6, v7, v20

    .line 1182
    nop

    .line 1184
    const-string v6, "Dakshindari Youth"

    aput-object v6, v7, v15

    .line 1182
    nop

    .line 1185
    const-string v6, "Kankurgachi Chalantika Durgotsav"

    aput-object v6, v7, v14

    .line 1182
    nop

    .line 1186
    const-string v6, "Mitali Sangha"

    aput-object v6, v7, v0

    .line 1182
    nop

    .line 1187
    const-string v6, "AB AC Block Durga Puja"

    const/16 v17, 0x5

    aput-object v6, v7, v17

    .line 1182
    nop

    .line 1188
    const-string v6, "AE Part 1"

    aput-object v6, v7, v4

    .line 1182
    nop

    .line 1189
    const-string v6, "FD Block"

    aput-object v6, v7, v2

    .line 1182
    nop

    .line 1190
    const-string v6, "EC Block"

    aput-object v6, v7, v38

    .line 1182
    nop

    .line 1191
    const-string v6, "Labony"

    aput-object v6, v7, v24

    .line 1182
    nop

    .line 1181
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 1179
    const/16 v32, 0x4

    const-string v29, "Exit from Platform 1"

    const/16 v31, 0x0

    invoke-direct/range {v28 .. v33}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v20, 0x1

    aput-object v28, v3, v20

    .line 1163
    nop

    .line 1194
    new-instance v29, Lcom/example/data/TrainPlatformExitGroup;

    .line 1195
    nop

    .line 1197
    const/4 v6, 0x5

    new-array v7, v6, [Ljava/lang/String;

    const-string v6, "14 Pally Udayan Sangha"

    aput-object v6, v7, v16

    .line 1198
    const-string v6, "Santosh Mitra Square"

    aput-object v6, v7, v20

    .line 1197
    nop

    .line 1199
    const-string v6, "College Square"

    aput-object v6, v7, v15

    .line 1197
    nop

    .line 1200
    const-string v6, "MD Ali Park Youth Association"

    aput-object v6, v7, v14

    .line 1197
    nop

    .line 1201
    aput-object v13, v7, v0

    .line 1197
    nop

    .line 1196
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1194
    const/16 v33, 0x4

    const-string v30, "Exit towards \'BRS Hospital\'"

    const/16 v32, 0x0

    invoke-direct/range {v29 .. v34}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v3, v15

    .line 1163
    nop

    .line 1204
    new-instance v30, Lcom/example/data/TrainPlatformExitGroup;

    .line 1205
    nop

    .line 1207
    const/4 v6, 0x5

    new-array v7, v6, [Ljava/lang/String;

    const-string v6, "Sealdah Railway Athletic Club"

    aput-object v6, v7, v16

    .line 1208
    const-string v6, "Chorebagan"

    const/16 v20, 0x1

    aput-object v6, v7, v20

    .line 1207
    nop

    .line 1209
    aput-object v12, v7, v15

    .line 1207
    nop

    .line 1210
    const-string v6, "Simla Byam Samiti"

    aput-object v6, v7, v14

    .line 1207
    nop

    .line 1211
    const-string v6, "Chaltabagan Sarbojonin"

    aput-object v6, v7, v0

    .line 1207
    nop

    .line 1206
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1204
    const/16 v34, 0x4

    const/16 v35, 0x0

    const-string v31, "Exit from Platform 1( MG Road)"

    const/16 v33, 0x0

    invoke-direct/range {v30 .. v35}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v3, v14

    .line 1163
    nop

    .line 1162
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v41

    .line 1160
    nop

    .line 1215
    nop

    .line 1160
    const/16 v45, 0xc

    const-string v40, "Bidhan Nagar Road"

    const/16 v42, 0x0

    const/16 v43, 0x0

    const-string v44, "Bidhannagar Road Railway Station, Ultadanga, Kolkata"

    invoke-direct/range {v39 .. v46}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v39, v5, v0

    .line 1081
    nop

    .line 1217
    new-instance v27, Lcom/example/data/TrainStationData;

    .line 1218
    nop

    .line 1220
    new-instance v28, Lcom/example/data/TrainPlatformExitGroup;

    .line 1221
    nop

    .line 1223
    new-array v3, v14, [Ljava/lang/String;

    const-string v6, "Chaltabagan Lohapatty"

    aput-object v6, v3, v16

    .line 1224
    const-string v6, "Brindavan matri Mandir"

    const/16 v20, 0x1

    aput-object v6, v3, v20

    .line 1223
    nop

    .line 1225
    const-string v6, "Ram Mohan Smriti Sangha"

    aput-object v6, v3, v15

    .line 1223
    nop

    .line 1222
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 1220
    const/16 v32, 0x4

    const-string v29, "Exit from Platform 1( MG Road)"

    const/16 v31, 0x0

    invoke-direct/range {v28 .. v33}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1219
    invoke-static/range {v28 .. v28}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 1217
    nop

    .line 1229
    nop

    .line 1217
    const/16 v33, 0xc

    const/16 v34, 0x0

    const-string v28, "Sealdah"

    const/16 v30, 0x0

    const-string v32, "Sealdah Railway Station, Kolkata"

    invoke-direct/range {v27 .. v34}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v17, 0x5

    aput-object v27, v5, v17

    .line 1081
    nop

    .line 1080
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1233
    new-array v3, v15, [Ljava/lang/String;

    const-string v5, "All the pujas listed are within a 4 km radius of the station."

    aput-object v5, v3, v16

    .line 1234
    const-string v5, "Getting around is easy, you can find buses, auto-rickshaws and cycle rickshaws right from the station."

    const/16 v20, 0x1

    aput-object v5, v3, v20

    .line 1233
    nop

    .line 1232
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1075
    const/16 v27, 0x1

    const-string v28, "Shodpur > Sealdah"

    const-string v29, "Sodepur > Sealdah"

    const-string v30, "Sealdah Main Line (Agarpara, Sodepur, Belgharia, Dumdum, Bidhannagar, Sealdah)"

    invoke-direct/range {v26 .. v32}, Lcom/example/data/LocalTrainRouteData;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    aput-object v26, v1, v16

    .line 1237
    new-instance v27, Lcom/example/data/LocalTrainRouteData;

    .line 1238
    nop

    .line 1239
    nop

    .line 1240
    nop

    .line 1241
    nop

    .line 1243
    new-array v3, v4, [Lcom/example/data/TrainStationData;

    new-instance v28, Lcom/example/data/TrainStationData;

    .line 1244
    nop

    .line 1246
    new-array v5, v15, [Lcom/example/data/TrainPlatformExitGroup;

    new-instance v29, Lcom/example/data/TrainPlatformExitGroup;

    .line 1247
    nop

    .line 1249
    move/from16 v6, v24

    new-array v7, v6, [Ljava/lang/String;

    const-string v6, "Ekdalia Evergreen"

    aput-object v6, v7, v16

    .line 1250
    const-string v6, "21 Pally"

    const/16 v20, 0x1

    aput-object v6, v7, v20

    .line 1249
    nop

    .line 1251
    const-string v6, "Singhi Park"

    aput-object v6, v7, v15

    .line 1249
    nop

    .line 1252
    const-string v6, "Hindustan Club"

    aput-object v6, v7, v14

    .line 1249
    nop

    .line 1253
    const-string v6, "Hindustan Park"

    aput-object v6, v7, v0

    .line 1249
    nop

    .line 1254
    const-string v6, "Hindustan Park Purbachal Club"

    const/16 v17, 0x5

    aput-object v6, v7, v17

    .line 1249
    nop

    .line 1255
    const-string v6, "Tridhara"

    aput-object v6, v7, v4

    .line 1249
    nop

    .line 1256
    const-string v6, "Desapriya Park"

    aput-object v6, v7, v2

    .line 1249
    nop

    .line 1257
    const-string v6, "71 Palli Baishakhi Sarbojanin"

    aput-object v6, v7, v38

    .line 1249
    nop

    .line 1248
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1246
    const/16 v33, 0x4

    const-string v30, "Main Exit (Gariahat / South Kolkata)"

    const/16 v32, 0x0

    invoke-direct/range {v29 .. v34}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v5, v16

    .line 1260
    new-instance v30, Lcom/example/data/TrainPlatformExitGroup;

    .line 1261
    nop

    .line 1263
    new-array v6, v14, [Ljava/lang/String;

    const-string v7, "Bosepukur Talbagan"

    aput-object v7, v6, v16

    .line 1264
    const-string v7, "Bosepukur SitalaMandir"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1263
    nop

    .line 1265
    const-string v7, "Rajdanga Nabodaya Sangha"

    aput-object v7, v6, v15

    .line 1263
    nop

    .line 1262
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1260
    const/16 v34, 0x4

    const-string v31, "Exit Towards Kasba"

    const/16 v33, 0x0

    invoke-direct/range {v30 .. v35}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v20, 0x1

    aput-object v30, v5, v20

    .line 1246
    nop

    .line 1245
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 1243
    nop

    .line 1269
    nop

    .line 1243
    const/16 v34, 0xc

    const-string v29, "Ballygunge Jn"

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-string v33, "Ballygunge Junction Railway Station, Kolkata"

    invoke-direct/range {v28 .. v35}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v3, v16

    .line 1271
    new-instance v29, Lcom/example/data/TrainStationData;

    .line 1272
    nop

    .line 1274
    new-instance v30, Lcom/example/data/TrainPlatformExitGroup;

    .line 1275
    nop

    .line 1277
    nop

    .line 1276
    const-string v5, "Park Circus Sabojonin"

    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1274
    const/16 v34, 0x4

    const-string v31, "Main Exit"

    const/16 v33, 0x0

    invoke-direct/range {v30 .. v35}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1273
    invoke-static/range {v30 .. v30}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1271
    nop

    .line 1281
    nop

    .line 1271
    const/16 v35, 0xc

    const/16 v36, 0x0

    const-string v30, "Park Circus"

    const/16 v32, 0x0

    const-string v34, "Park Circus Railway Station, Kolkata"

    invoke-direct/range {v29 .. v36}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v20, 0x1

    aput-object v29, v3, v20

    .line 1243
    nop

    .line 1283
    new-instance v30, Lcom/example/data/TrainStationData;

    .line 1284
    nop

    .line 1286
    new-instance v31, Lcom/example/data/TrainPlatformExitGroup;

    .line 1287
    nop

    .line 1289
    new-array v5, v15, [Ljava/lang/String;

    const-string v6, "Samaj Sebi"

    aput-object v6, v5, v16

    .line 1290
    const-string v6, "Ballygunge Cultural"

    const/16 v20, 0x1

    aput-object v6, v5, v20

    .line 1289
    nop

    .line 1288
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v33

    .line 1286
    const/16 v35, 0x4

    const-string v32, "Main Exit"

    const/16 v34, 0x0

    invoke-direct/range {v31 .. v36}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1285
    invoke-static/range {v31 .. v31}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1283
    nop

    .line 1294
    nop

    .line 1283
    const/16 v36, 0xc

    const-string v31, "Lake Garden"

    const/16 v33, 0x0

    const-string v35, "Lake Gardens Railway Station, Kolkata"

    invoke-direct/range {v30 .. v37}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v3, v15

    .line 1243
    nop

    .line 1296
    new-instance v39, Lcom/example/data/TrainStationData;

    .line 1297
    nop

    .line 1299
    new-instance v28, Lcom/example/data/TrainPlatformExitGroup;

    .line 1300
    nop

    .line 1302
    new-array v5, v2, [Ljava/lang/String;

    const-string v6, "Shib Mandir"

    aput-object v6, v5, v16

    .line 1303
    const-string v6, "Mudiali"

    const/16 v20, 0x1

    aput-object v6, v5, v20

    .line 1302
    nop

    .line 1304
    const-string v6, "Bengal United Club"

    aput-object v6, v5, v15

    .line 1302
    nop

    .line 1305
    const-string v6, "Pratapaditya Road Tricone Park"

    aput-object v6, v5, v14

    .line 1302
    nop

    .line 1306
    const-string v6, "Badamtala Ashar Sangha"

    aput-object v6, v5, v0

    .line 1302
    nop

    .line 1307
    const-string v6, "66 Palli"

    const/16 v17, 0x5

    aput-object v6, v5, v17

    .line 1302
    nop

    .line 1308
    const-string v6, "Nepal Bhattacharjee Street"

    aput-object v6, v5, v4

    .line 1302
    nop

    .line 1301
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 1299
    const/16 v32, 0x4

    const-string v29, "Main Exit"

    const/16 v31, 0x0

    invoke-direct/range {v28 .. v33}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1298
    invoke-static/range {v28 .. v28}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v41

    .line 1296
    nop

    .line 1312
    nop

    .line 1296
    const-string v40, "Tollygunge"

    const-string v44, "Tollygunge Railway Station, Kolkata"

    invoke-direct/range {v39 .. v46}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v39, v3, v14

    .line 1243
    nop

    .line 1314
    new-instance v28, Lcom/example/data/TrainStationData;

    .line 1315
    nop

    .line 1317
    new-instance v29, Lcom/example/data/TrainPlatformExitGroup;

    .line 1318
    nop

    .line 1320
    new-array v5, v0, [Ljava/lang/String;

    aput-object v8, v5, v16

    .line 1321
    const-string v6, "Chetla Agrani Club"

    const/16 v20, 0x1

    aput-object v6, v5, v20

    .line 1320
    nop

    .line 1322
    const-string v6, "Behala Buroshibtala"

    aput-object v6, v5, v15

    .line 1320
    nop

    .line 1323
    const-string v6, "Behala Youngmen\'s Association"

    aput-object v6, v5, v14

    .line 1320
    nop

    .line 1319
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1317
    const/16 v33, 0x4

    const-string v30, "Main Exit"

    const/16 v32, 0x0

    invoke-direct/range {v29 .. v34}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1316
    invoke-static/range {v29 .. v29}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 1314
    nop

    .line 1327
    nop

    .line 1314
    const/16 v34, 0xc

    const/16 v35, 0x0

    const-string v29, "New Alipur"

    const/16 v31, 0x0

    const-string v33, "New Alipore Railway Station, Kolkata"

    invoke-direct/range {v28 .. v35}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v3, v0

    .line 1243
    nop

    .line 1329
    new-instance v29, Lcom/example/data/TrainStationData;

    .line 1330
    nop

    .line 1332
    new-instance v5, Lcom/example/data/TrainPlatformExitGroup;

    .line 1333
    nop

    .line 1335
    new-array v6, v2, [Ljava/lang/String;

    const-string v7, "Behala 29 Palli"

    aput-object v7, v6, v16

    .line 1336
    const-string v7, "Behala Club"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1335
    nop

    .line 1337
    const-string v7, "Debdaru Fatak"

    aput-object v7, v6, v15

    .line 1335
    nop

    .line 1338
    const-string v7, "Behala Friends"

    aput-object v7, v6, v14

    .line 1335
    nop

    .line 1339
    const-string v7, "Behala Nutan Dal"

    aput-object v7, v6, v0

    .line 1335
    nop

    .line 1340
    const-string v7, "Behala Nutan Sangha"

    const/16 v17, 0x5

    aput-object v7, v6, v17

    .line 1335
    nop

    .line 1341
    const-string v7, "Behala Adarsha Pally"

    aput-object v7, v6, v4

    .line 1335
    nop

    .line 1334
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    .line 1332
    const/4 v9, 0x4

    const/4 v10, 0x0

    const-string v6, "Main Exit (Behala Side)"

    const/4 v8, 0x0

    invoke-direct/range {v5 .. v10}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1331
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1329
    nop

    .line 1345
    nop

    .line 1329
    const/16 v35, 0xc

    const/16 v36, 0x0

    const-string v30, "Majerhat"

    const/16 v33, 0x0

    const-string v34, "Majerhat Railway Station, Kolkata"

    invoke-direct/range {v29 .. v36}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v17, 0x5

    aput-object v29, v3, v17

    .line 1243
    nop

    .line 1242
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1349
    new-array v3, v15, [Ljava/lang/String;

    const-string v5, "All the pujas listed are within a 4 km radius of the station."

    aput-object v5, v3, v16

    .line 1350
    const-string v5, "Getting around is easy, you can find buses, and auto-rickshaws from the main road."

    const/16 v20, 0x1

    aput-object v5, v3, v20

    .line 1349
    nop

    .line 1348
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v33

    .line 1237
    const/16 v28, 0x2

    const-string v29, "PARK CIRCUS > MAJERHAT"

    const-string v30, "Park Circus > Majerhat"

    const-string v31, "Sealdah South & Budge Budge Line (Ballygunge, Park Circus, Lake Garden, Tollygunge, New Alipur, Majerhat)"

    invoke-direct/range {v27 .. v33}, Lcom/example/data/LocalTrainRouteData;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    aput-object v27, v1, v20

    .line 1075
    nop

    .line 1353
    new-instance v28, Lcom/example/data/LocalTrainRouteData;

    .line 1354
    nop

    .line 1355
    nop

    .line 1356
    nop

    .line 1357
    nop

    .line 1359
    const/4 v6, 0x5

    new-array v3, v6, [Lcom/example/data/TrainStationData;

    new-instance v29, Lcom/example/data/TrainStationData;

    .line 1360
    nop

    .line 1362
    new-instance v5, Lcom/example/data/TrainPlatformExitGroup;

    .line 1363
    nop

    .line 1365
    new-array v6, v15, [Ljava/lang/String;

    const-string v7, "Dhakuria Sarbojanin Durgotsab"

    aput-object v7, v6, v16

    .line 1366
    const-string v7, "Purbachal Shakti Sangha"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1365
    nop

    .line 1364
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    .line 1362
    const-string v6, "Exit from Platform 2"

    invoke-direct/range {v5 .. v10}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1361
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1359
    nop

    .line 1370
    nop

    .line 1359
    const-string v30, "Dhakuria"

    const/16 v32, 0x0

    const/16 v33, 0x0

    const-string v34, "Dhakuria Railway Station, Kolkata"

    invoke-direct/range {v29 .. v36}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v3, v16

    .line 1372
    new-instance v30, Lcom/example/data/TrainStationData;

    .line 1373
    nop

    .line 1375
    new-instance v5, Lcom/example/data/TrainPlatformExitGroup;

    .line 1376
    nop

    .line 1378
    new-array v6, v4, [Ljava/lang/String;

    const-string v7, "Shyamapally Shyama Sangha"

    aput-object v7, v6, v16

    .line 1379
    const-string v7, "Tarun Sathi"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1378
    nop

    .line 1380
    const-string v7, "Santoshpur Trikon Park"

    aput-object v7, v6, v15

    .line 1378
    nop

    .line 1381
    const-string v7, "Santoshpur Avenue South"

    aput-object v7, v6, v14

    .line 1378
    nop

    .line 1382
    const-string v7, "Santoshpur Lake Pally"

    aput-object v7, v6, v0

    .line 1378
    nop

    .line 1383
    const-string v7, "Jadavpur Athletic Club"

    const/16 v17, 0x5

    aput-object v7, v6, v17

    .line 1378
    nop

    .line 1377
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    .line 1375
    const-string v6, "Main Exit"

    invoke-direct/range {v5 .. v10}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1374
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1372
    nop

    .line 1387
    nop

    .line 1388
    nop

    .line 1372
    const/16 v36, 0x4

    const-string v31, "Jadavpur"

    const-string v34, "(You can get auto or bus near 8B Bus stop)"

    const-string v35, "Jadavpur Railway Station, 8B Bus Stand, Kolkata"

    invoke-direct/range {v30 .. v37}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v20, 0x1

    aput-object v30, v3, v20

    .line 1359
    nop

    .line 1390
    new-instance v39, Lcom/example/data/TrainStationData;

    .line 1391
    nop

    .line 1393
    new-instance v5, Lcom/example/data/TrainPlatformExitGroup;

    .line 1394
    nop

    .line 1396
    new-array v6, v0, [Ljava/lang/String;

    const-string v7, "Maitri Sansad Club"

    aput-object v7, v6, v16

    .line 1397
    const-string v7, "Baghajatin Tarun Sangha"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1396
    nop

    .line 1398
    const-string v7, "Vivekananda Milan Sangha"

    aput-object v7, v6, v15

    .line 1396
    nop

    .line 1399
    const-string v7, "Baghajatin B & C Durga Puja"

    aput-object v7, v6, v14

    .line 1396
    nop

    .line 1395
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    .line 1393
    const-string v6, "Exit Towards Platform 1"

    invoke-direct/range {v5 .. v10}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1392
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v41

    .line 1390
    nop

    .line 1403
    nop

    .line 1390
    const-string v40, "Baghajatin"

    const-string v44, "Baghajatin Railway Station, Kolkata"

    invoke-direct/range {v39 .. v46}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v39, v3, v15

    .line 1359
    nop

    .line 1405
    new-instance v29, Lcom/example/data/TrainStationData;

    .line 1406
    nop

    .line 1408
    new-instance v5, Lcom/example/data/TrainPlatformExitGroup;

    .line 1409
    nop

    .line 1411
    new-array v6, v4, [Ljava/lang/String;

    aput-object v21, v6, v16

    .line 1412
    const/16 v20, 0x1

    aput-object v23, v6, v20

    .line 1411
    nop

    .line 1413
    aput-object v22, v6, v15

    .line 1411
    nop

    .line 1414
    aput-object v19, v6, v14

    .line 1411
    nop

    .line 1415
    aput-object v11, v6, v0

    .line 1411
    nop

    .line 1416
    const-string v7, "Raipur Club"

    const/16 v17, 0x5

    aput-object v7, v6, v17

    .line 1411
    nop

    .line 1410
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    .line 1408
    const-string v6, "Exit Towards Platform 1"

    invoke-direct/range {v5 .. v10}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1407
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1405
    nop

    .line 1420
    nop

    .line 1405
    const/16 v35, 0xc

    const/16 v36, 0x0

    const-string v30, "New Garia"

    const/16 v32, 0x0

    const-string v34, "New Garia Railway Station, Kolkata"

    invoke-direct/range {v29 .. v36}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v3, v14

    .line 1359
    nop

    .line 1422
    new-instance v30, Lcom/example/data/TrainStationData;

    .line 1423
    nop

    .line 1425
    new-instance v5, Lcom/example/data/TrainPlatformExitGroup;

    .line 1426
    nop

    .line 1428
    new-array v6, v14, [Ljava/lang/String;

    const-string v7, "Milan Sangha - Naba Durga"

    aput-object v7, v6, v16

    .line 1429
    const-string v7, "Kamdahari Purbapara - Pancha Durga"

    const/16 v20, 0x1

    aput-object v7, v6, v20

    .line 1428
    nop

    .line 1430
    const-string v7, "Subhashpally Sarbojonin"

    aput-object v7, v6, v15

    .line 1428
    nop

    .line 1427
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    .line 1425
    const-string v6, "Exit Towards Platform 1"

    invoke-direct/range {v5 .. v10}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1424
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1422
    nop

    .line 1434
    nop

    .line 1422
    const/16 v36, 0xc

    const-string v31, "Garia"

    const/16 v34, 0x0

    const-string v35, "Garia Railway Station, Kolkata"

    invoke-direct/range {v30 .. v37}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v3, v0

    .line 1359
    nop

    .line 1358
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v33

    .line 1438
    new-array v3, v15, [Ljava/lang/String;

    const-string v5, "All the pujas listed are within a 4 km radius of the station."

    aput-object v5, v3, v16

    .line 1439
    const-string v5, "Getting around is easy, you can find auto-rickshaws, totos and buses directly outside stations."

    const/16 v20, 0x1

    aput-object v5, v3, v20

    .line 1438
    nop

    .line 1437
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v34

    .line 1353
    const/16 v29, 0x3

    const-string v30, "DHAKURIA > GARIA"

    const-string v31, "Dhakuria > Garia"

    const-string v32, "Sealdah South Line (Dhakuria, Jadavpur, Baghajatin, New Garia, Garia)"

    invoke-direct/range {v28 .. v34}, Lcom/example/data/LocalTrainRouteData;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    aput-object v28, v1, v15

    .line 1075
    nop

    .line 1442
    new-instance v5, Lcom/example/data/LocalTrainRouteData;

    .line 1443
    nop

    .line 1444
    nop

    .line 1445
    nop

    .line 1446
    nop

    .line 1448
    const/16 v6, 0x9

    new-array v3, v6, [Lcom/example/data/TrainStationData;

    new-instance v26, Lcom/example/data/TrainStationData;

    .line 1449
    nop

    .line 1451
    new-instance v6, Lcom/example/data/TrainPlatformExitGroup;

    .line 1452
    nop

    .line 1454
    new-array v7, v2, [Ljava/lang/String;

    const-string v8, "Nutan Palli Pradeep Sangha"

    aput-object v8, v7, v16

    .line 1455
    const-string v8, "Sreepalli Welfare Association"

    const/16 v20, 0x1

    aput-object v8, v7, v20

    .line 1454
    nop

    .line 1456
    const-string v8, "Sreebhumi Sporting Club*"

    aput-object v8, v7, v15

    .line 1454
    nop

    .line 1457
    const-string v8, "Laketown Adibasi Brinda"

    aput-object v8, v7, v14

    .line 1454
    nop

    .line 1458
    const-string v8, "Laketown Netaji Sporting Club"

    aput-object v8, v7, v0

    .line 1454
    nop

    .line 1459
    const-string v8, "Basak Bagan"

    const/16 v17, 0x5

    aput-object v8, v7, v17

    .line 1454
    nop

    .line 1460
    const-string v8, "Patipukur Adi Sarbojonin"

    aput-object v8, v7, v4

    .line 1454
    nop

    .line 1453
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    .line 1451
    const/4 v10, 0x4

    const/4 v11, 0x0

    const-string v7, "Exit from Patipukur Football Ground"

    const/4 v9, 0x0

    invoke-direct/range {v6 .. v11}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1450
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v28

    .line 1448
    nop

    .line 1464
    nop

    .line 1448
    const/16 v32, 0xc

    const/16 v33, 0x0

    const-string v27, "DUMDUM (Part 1)"

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-string v31, "Dum Dum Railway Station, Patipukur, Kolkata"

    invoke-direct/range {v26 .. v33}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v26, v3, v16

    .line 1466
    new-instance v27, Lcom/example/data/TrainStationData;

    .line 1467
    nop

    .line 1469
    new-instance v6, Lcom/example/data/TrainPlatformExitGroup;

    .line 1470
    nop

    .line 1472
    new-array v7, v2, [Ljava/lang/String;

    const-string v8, "Dum Dum Park Tarun Sangha"

    aput-object v8, v7, v16

    .line 1473
    const-string v8, "Dum Dum Park Bharat Chakra"

    const/16 v20, 0x1

    aput-object v8, v7, v20

    .line 1472
    nop

    .line 1474
    const-string v8, "Dum Dum Park Sarbojonin"

    aput-object v8, v7, v15

    .line 1472
    nop

    .line 1475
    const-string v8, "Dum Dum Tarun Dal"

    aput-object v8, v7, v14

    .line 1472
    nop

    .line 1476
    const-string v8, "Prafullakanan Paschim Adhibasi Brinda*"

    aput-object v8, v7, v0

    .line 1472
    nop

    .line 1477
    const-string v8, "Masterda Smriti Sangho*"

    const/16 v17, 0x5

    aput-object v8, v7, v17

    .line 1472
    nop

    .line 1478
    const-string v8, "Dum Dum Park Yubak Brinda*"

    aput-object v8, v7, v4

    .line 1472
    nop

    .line 1471
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    .line 1480
    nop

    .line 1469
    const-string v8, "Exit Towards Belgachia Road"

    const-string v9, "(*Can be reached from Bidhan Nagar road too.)"

    invoke-direct {v6, v8, v7, v9}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    .line 1468
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 1466
    nop

    .line 1483
    nop

    .line 1466
    const/16 v33, 0xc

    const/16 v34, 0x0

    const-string v28, "Patipukur"

    const/16 v31, 0x0

    const-string v32, "Patipukur Railway Station, Kolkata"

    invoke-direct/range {v27 .. v34}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v20, 0x1

    aput-object v27, v3, v20

    .line 1448
    nop

    .line 1485
    new-instance v28, Lcom/example/data/TrainStationData;

    .line 1486
    nop

    .line 1488
    new-instance v6, Lcom/example/data/TrainPlatformExitGroup;

    .line 1489
    nop

    .line 1491
    new-array v7, v4, [Ljava/lang/String;

    const-string v8, "Belgachia Sadharon*"

    aput-object v8, v7, v16

    .line 1492
    const-string v8, "Tala Prattoy*"

    const/16 v20, 0x1

    aput-object v8, v7, v20

    .line 1491
    nop

    .line 1493
    const-string v8, "Tala Park 15 Pally*"

    aput-object v8, v7, v15

    .line 1491
    nop

    .line 1494
    const-string v8, "Paikpara 31 Pally Sadharan*"

    aput-object v8, v7, v14

    .line 1491
    nop

    .line 1495
    const-string v8, "Tala Barowari"

    aput-object v8, v7, v0

    .line 1491
    nop

    .line 1496
    const-string v8, "Tala Palli Sadharan"

    const/16 v17, 0x5

    aput-object v8, v7, v17

    .line 1491
    nop

    .line 1490
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    .line 1498
    nop

    .line 1488
    const-string v8, "Main Exit"

    const-string v9, "(*Almost same distance from both the station)"

    invoke-direct {v6, v8, v7, v9}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    .line 1487
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v30

    .line 1485
    nop

    .line 1501
    nop

    .line 1485
    const/16 v34, 0xc

    const/16 v35, 0x0

    const-string v29, "Tala"

    const/16 v32, 0x0

    const-string v33, "Tala Railway Station, Kolkata"

    invoke-direct/range {v28 .. v35}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v28, v3, v15

    .line 1448
    nop

    .line 1503
    new-instance v29, Lcom/example/data/TrainStationData;

    .line 1504
    nop

    .line 1506
    new-instance v6, Lcom/example/data/TrainPlatformExitGroup;

    .line 1507
    nop

    .line 1509
    const/4 v10, 0x5

    new-array v7, v10, [Ljava/lang/String;

    const-string v8, "Ahiritola Sarbojonin"

    aput-object v8, v7, v16

    .line 1510
    const-string v8, "Ahiritola Yuvak Brinda"

    const/16 v20, 0x1

    aput-object v8, v7, v20

    .line 1509
    nop

    .line 1511
    const-string v8, "2 er Pally"

    aput-object v8, v7, v15

    .line 1509
    nop

    .line 1512
    const-string v8, "Hatkhola Gosaipara"

    aput-object v8, v7, v14

    .line 1509
    nop

    .line 1513
    const-string v8, "Shobhabazar (Sovabazar) Beniatola"

    aput-object v8, v7, v0

    .line 1509
    nop

    .line 1508
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    .line 1515
    nop

    .line 1506
    const-string v8, "Main Exit"

    const-string v9, "(*Almost same distance from both the station)"

    invoke-direct {v6, v8, v7, v9}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    .line 1505
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    .line 1503
    nop

    .line 1518
    nop

    .line 1503
    const/16 v35, 0xc

    const/16 v36, 0x0

    const-string v30, "Shobhabazar Ahiritola"

    const/16 v33, 0x0

    const-string v34, "Sovabazar Ahiritola Railway Station, Kolkata"

    invoke-direct/range {v29 .. v36}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v29, v3, v14

    .line 1448
    nop

    .line 1520
    new-instance v30, Lcom/example/data/TrainStationData;

    .line 1521
    nop

    .line 1523
    new-instance v6, Lcom/example/data/TrainPlatformExitGroup;

    .line 1524
    nop

    .line 1526
    const/16 v7, 0xb

    new-array v7, v7, [Ljava/lang/String;

    const-string v8, "Bidhan Nagar Atlas Club*"

    aput-object v8, v7, v16

    .line 1527
    const-string v8, "Sikdar Bagan Durgotsav*"

    const/16 v20, 0x1

    aput-object v8, v7, v20

    .line 1526
    nop

    .line 1528
    const-string v8, "Nalin Sarkar Street*"

    aput-object v8, v7, v15

    .line 1526
    nop

    .line 1529
    const-string v8, "Hatibagan Nabin Pally*"

    aput-object v8, v7, v14

    .line 1526
    nop

    .line 1530
    const-string v8, "Hatibagan Sarbojonin*"

    aput-object v8, v7, v0

    .line 1526
    nop

    .line 1531
    const-string v8, "Kashi Bose Lane*"

    const/16 v17, 0x5

    aput-object v8, v7, v17

    .line 1526
    nop

    .line 1532
    const-string v8, "Darjipara*"

    aput-object v8, v7, v4

    .line 1526
    nop

    .line 1533
    const-string v8, "Baghbazar Sarbojonin Durgotsab"

    aput-object v8, v7, v2

    .line 1526
    nop

    .line 1534
    const-string v8, "Baghbazar Pally"

    aput-object v8, v7, v38

    .line 1526
    nop

    .line 1535
    const-string v8, "Jagat Mukherjee Park"

    const/16 v24, 0x9

    aput-object v8, v7, v24

    .line 1526
    nop

    .line 1536
    const-string v8, "Kumartuli Sarbojonin"

    const/16 v18, 0xa

    aput-object v8, v7, v18

    .line 1526
    nop

    .line 1525
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    .line 1523
    const/4 v10, 0x4

    const-string v7, "Main Exit"

    const/4 v9, 0x0

    invoke-direct/range {v6 .. v11}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1522
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v32

    .line 1520
    nop

    .line 1540
    nop

    .line 1520
    const/16 v36, 0xc

    const-string v31, "Bagbazar"

    const/16 v34, 0x0

    const-string v35, "Bagbazar Railway Station, Kolkata"

    invoke-direct/range {v30 .. v37}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v30, v3, v0

    .line 1448
    nop

    .line 1542
    new-instance v21, Lcom/example/data/TrainStationData;

    .line 1543
    nop

    .line 1545
    new-instance v6, Lcom/example/data/TrainPlatformExitGroup;

    .line 1546
    nop

    .line 1548
    nop

    .line 1547
    const-string v7, "MD Ali Park"

    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    .line 1545
    const-string v7, "Main Exit"

    invoke-direct/range {v6 .. v11}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1544
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v23

    .line 1542
    nop

    .line 1552
    nop

    .line 1542
    const/16 v27, 0xc

    const/16 v28, 0x0

    const-string v22, "Barrabazar"

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-string v26, "Burra Bazar Railway Station, Kolkata"

    invoke-direct/range {v21 .. v28}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v17, 0x5

    aput-object v21, v3, v17

    .line 1448
    nop

    .line 1554
    new-instance v22, Lcom/example/data/TrainStationData;

    .line 1555
    nop

    .line 1557
    new-instance v6, Lcom/example/data/TrainPlatformExitGroup;

    .line 1558
    nop

    .line 1560
    new-array v7, v4, [Ljava/lang/String;

    const-string v8, "Jorabagan Chhatra sanghati"

    aput-object v8, v7, v16

    .line 1561
    const-string v8, "Pathuriaghata Pancher Pally"

    const/16 v20, 0x1

    aput-object v8, v7, v20

    .line 1560
    nop

    .line 1562
    const-string v8, "Jorasanko Sadharan Durgotsav Samity"

    aput-object v8, v7, v15

    .line 1560
    nop

    .line 1563
    aput-object v12, v7, v14

    .line 1560
    nop

    .line 1564
    const-string v8, "Chorbagan Sarbojonin"

    aput-object v8, v7, v0

    .line 1560
    nop

    .line 1565
    const-string v8, "Machua Bazar Sarbojanik"

    const/16 v17, 0x5

    aput-object v8, v7, v17

    .line 1560
    nop

    .line 1559
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    .line 1557
    const-string v7, "Main Exit"

    invoke-direct/range {v6 .. v11}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1556
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v24

    .line 1554
    nop

    .line 1569
    nop

    .line 1554
    const/16 v28, 0xc

    const/16 v29, 0x0

    const-string v23, "BBD Bag"

    const/16 v26, 0x0

    const-string v27, "BBD Bag Railway Station, Kolkata"

    invoke-direct/range {v22 .. v29}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v22, v3, v4

    .line 1448
    nop

    .line 1571
    new-instance v6, Lcom/example/data/TrainStationData;

    .line 1572
    nop

    .line 1574
    new-instance v7, Lcom/example/data/TrainPlatformExitGroup;

    .line 1575
    nop

    .line 1577
    new-array v8, v2, [Ljava/lang/String;

    const-string v9, "75 Pally Khidderpore"

    aput-object v9, v8, v16

    .line 1578
    const-string v9, "Jubak Sangha Club"

    const/16 v20, 0x1

    aput-object v9, v8, v20

    .line 1577
    nop

    .line 1579
    const-string v9, "Pally Saradiya Club"

    aput-object v9, v8, v15

    .line 1577
    nop

    .line 1580
    const-string v9, "Udayan Kidderpore"

    aput-object v9, v8, v14

    .line 1577
    nop

    .line 1581
    const-string v9, "74 Pally"

    aput-object v9, v8, v0

    .line 1577
    nop

    .line 1582
    const-string v9, "25 Pally"

    const/16 v17, 0x5

    aput-object v9, v8, v17

    .line 1577
    nop

    .line 1583
    const-string v9, "Kidderpore Sarbojonin"

    aput-object v9, v8, v4

    .line 1577
    nop

    .line 1576
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    .line 1574
    const/4 v11, 0x4

    const/4 v12, 0x0

    const-string v8, "Main Exit"

    const/4 v10, 0x0

    invoke-direct/range {v7 .. v12}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1573
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    .line 1571
    nop

    .line 1587
    nop

    .line 1571
    const/16 v12, 0xc

    const/4 v13, 0x0

    const-string v7, "(Eden garden - Prinsep Ghat) Khidirpur"

    const/4 v9, 0x0

    const-string v11, "Khidirpur Railway Station, Prinsep Ghat, Kolkata"

    invoke-direct/range {v6 .. v13}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v6, v3, v2

    .line 1448
    nop

    .line 1589
    new-instance v21, Lcom/example/data/TrainStationData;

    .line 1590
    nop

    .line 1592
    new-instance v6, Lcom/example/data/TrainPlatformExitGroup;

    .line 1593
    nop

    .line 1595
    new-array v2, v4, [Ljava/lang/String;

    const-string v4, "Sandhani"

    aput-object v4, v2, v16

    .line 1596
    const-string v4, "Nabamilani"

    const/16 v20, 0x1

    aput-object v4, v2, v20

    .line 1595
    nop

    .line 1597
    const-string v4, "33 Pally"

    aput-object v4, v2, v15

    .line 1595
    nop

    .line 1598
    const-string v4, "Kankurgachi Jubak Brinda"

    aput-object v4, v2, v14

    .line 1595
    nop

    .line 1599
    const-string v4, "Swapnar Bagan"

    aput-object v4, v2, v0

    .line 1595
    nop

    .line 1600
    const-string v0, "Mitali Sangha"

    const/16 v17, 0x5

    aput-object v0, v2, v17

    .line 1595
    nop

    .line 1594
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    .line 1592
    const/4 v10, 0x4

    const/4 v11, 0x0

    const-string v7, "Main Exit"

    invoke-direct/range {v6 .. v11}, Lcom/example/data/TrainPlatformExitGroup;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 1591
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v23

    .line 1589
    nop

    .line 1604
    nop

    .line 1589
    const/16 v27, 0xc

    const/16 v28, 0x0

    const-string v22, "BIDHANNAGAR"

    const/16 v24, 0x0

    const-string v26, "Bidhannagar Road Station, Ultadanga, Kolkata"

    invoke-direct/range {v21 .. v28}, Lcom/example/data/TrainStationData;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    aput-object v21, v3, v38

    .line 1448
    nop

    .line 1447
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    .line 1608
    nop

    .line 1607
    const-string v0, "Circular railway provides scenic & swift connectivity along the Hooghly riverfront ghats and North Kolkata heritage pujas."

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->listOf(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    .line 1442
    const/4 v6, 0x4

    const-string v7, "DUMDUM > CIRCULAR RAILWAY & BIDHANNAGAR"

    const-string v8, "Dumdum > Circular Railway & Bidhannagar"

    const-string v9, "Dumdum, Patipukur, Tala, Sovabazar, Bagbazar, Burrabazar, BBD Bag, Khidirpur & Bidhannagar"

    invoke-direct/range {v5 .. v11}, Lcom/example/data/LocalTrainRouteData;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    aput-object v5, v1, v14

    .line 1075
    nop

    .line 1074
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/example/data/PandalRepository;->localTrainRoutes:Ljava/util/List;

    sput v38, Lcom/example/data/PandalRepository;->$stable:I

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 194
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getAllPandals()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/data/PandalItem;",
            ">;"
        }
    .end annotation

    .line 1623
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast v0, Ljava/util/List;

    .line 1624
    .local v0, "list":Ljava/util/List;
    sget-object v1, Lcom/example/data/PandalRepository;->northKolkataZones:Ljava/util/List;

    check-cast v1, Ljava/lang/Iterable;

    .local v1, "$this$forEach\\1":Ljava/lang/Iterable;
    const/4 v2, 0x0

    .line 1636
    .local v2, "$i$f$forEach\\1\\1624":I
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .local v4, "element\\1":Ljava/lang/Object;
    move-object v5, v4

    check-cast v5, Lcom/example/data/ZoneSection;

    .local v5, "it\\2":Lcom/example/data/ZoneSection;
    const/4 v6, 0x0

    .line 1624
    .local v6, "$i$a$-forEach-PandalRepository$getAllPandals$1\\2\\1636\\0":I
    invoke-virtual {v5}, Lcom/example/data/ZoneSection;->getPandals()Ljava/util/List;

    move-result-object v7

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v0, v7}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1636
    .end local v5    # "it\\2":Lcom/example/data/ZoneSection;
    .end local v6    # "$i$a$-forEach-PandalRepository$getAllPandals$1\\2\\1636\\0":I
    nop

    .end local v4    # "element\\1":Ljava/lang/Object;
    goto :goto_0

    .line 1637
    :cond_0
    nop

    .line 1625
    .end local v1    # "$this$forEach\\1":Ljava/lang/Iterable;
    .end local v2    # "$i$f$forEach\\1\\1624":I
    sget-object v1, Lcom/example/data/PandalRepository;->southKolkataZones:Ljava/util/List;

    check-cast v1, Ljava/lang/Iterable;

    .local v1, "$this$forEach\\3":Ljava/lang/Iterable;
    const/4 v2, 0x0

    .line 1638
    .local v2, "$i$f$forEach\\3\\1625":I
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .local v4, "element\\3":Ljava/lang/Object;
    move-object v5, v4

    check-cast v5, Lcom/example/data/ZoneSection;

    .local v5, "it\\4":Lcom/example/data/ZoneSection;
    const/4 v6, 0x0

    .line 1625
    .local v6, "$i$a$-forEach-PandalRepository$getAllPandals$2\\4\\1638\\0":I
    invoke-virtual {v5}, Lcom/example/data/ZoneSection;->getPandals()Ljava/util/List;

    move-result-object v7

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v0, v7}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1638
    .end local v5    # "it\\4":Lcom/example/data/ZoneSection;
    .end local v6    # "$i$a$-forEach-PandalRepository$getAllPandals$2\\4\\1638\\0":I
    nop

    .end local v4    # "element\\3":Ljava/lang/Object;
    goto :goto_1

    .line 1639
    :cond_1
    nop

    .line 1626
    .end local v1    # "$this$forEach\\3":Ljava/lang/Iterable;
    .end local v2    # "$i$f$forEach\\3\\1625":I
    sget-object v1, Lcom/example/data/PandalRepository;->bonediBariZones:Ljava/util/List;

    check-cast v1, Ljava/lang/Iterable;

    .local v1, "$this$forEach\\5":Ljava/lang/Iterable;
    const/4 v2, 0x0

    .line 1640
    .local v2, "$i$f$forEach\\5\\1626":I
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .local v4, "element\\5":Ljava/lang/Object;
    move-object v5, v4

    check-cast v5, Lcom/example/data/ZoneSection;

    .local v5, "it\\6":Lcom/example/data/ZoneSection;
    const/4 v6, 0x0

    .line 1626
    .local v6, "$i$a$-forEach-PandalRepository$getAllPandals$3\\6\\1640\\0":I
    invoke-virtual {v5}, Lcom/example/data/ZoneSection;->getPandals()Ljava/util/List;

    move-result-object v7

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v0, v7}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1640
    .end local v5    # "it\\6":Lcom/example/data/ZoneSection;
    .end local v6    # "$i$a$-forEach-PandalRepository$getAllPandals$3\\6\\1640\\0":I
    nop

    .end local v4    # "element\\5":Ljava/lang/Object;
    goto :goto_2

    .line 1641
    :cond_2
    nop

    .line 1627
    .end local v1    # "$this$forEach\\5":Ljava/lang/Iterable;
    .end local v2    # "$i$f$forEach\\5\\1626":I
    sget-object v1, Lcom/example/data/PandalRepository;->kalyaniZone:Lcom/example/data/ZoneSection;

    invoke-virtual {v1}, Lcom/example/data/ZoneSection;->getPandals()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1628
    return-object v0
.end method

.method public final getAllZones()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/data/ZoneSection;",
            ">;"
        }
    .end annotation

    .line 1614
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast v0, Ljava/util/List;

    .line 1615
    .local v0, "list":Ljava/util/List;
    sget-object v1, Lcom/example/data/PandalRepository;->northKolkataZones:Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1616
    sget-object v1, Lcom/example/data/PandalRepository;->southKolkataZones:Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1617
    sget-object v1, Lcom/example/data/PandalRepository;->bonediBariZones:Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1618
    sget-object v1, Lcom/example/data/PandalRepository;->kalyaniZone:Lcom/example/data/ZoneSection;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1619
    return-object v0
.end method

.method public final getBonediBariZones()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/data/ZoneSection;",
            ">;"
        }
    .end annotation

    .line 492
    sget-object v0, Lcom/example/data/PandalRepository;->bonediBariZones:Ljava/util/List;

    return-object v0
.end method

.method public final getKalyaniZone()Lcom/example/data/ZoneSection;
    .locals 1

    .line 578
    sget-object v0, Lcom/example/data/PandalRepository;->kalyaniZone:Lcom/example/data/ZoneSection;

    return-object v0
.end method

.method public final getLocalTrainRoutes()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/data/LocalTrainRouteData;",
            ">;"
        }
    .end annotation

    .line 1074
    sget-object v0, Lcom/example/data/PandalRepository;->localTrainRoutes:Ljava/util/List;

    return-object v0
.end method

.method public final getMetroParts()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/data/MetroPartData;",
            ">;"
        }
    .end annotation

    .line 614
    sget-object v0, Lcom/example/data/PandalRepository;->metroParts:Ljava/util/List;

    return-object v0
.end method

.method public final getNorthKolkataZones()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/data/ZoneSection;",
            ">;"
        }
    .end annotation

    .line 197
    sget-object v0, Lcom/example/data/PandalRepository;->northKolkataZones:Ljava/util/List;

    return-object v0
.end method

.method public final getPandalById(Ljava/lang/String;)Lcom/example/data/PandalItem;
    .locals 5
    .param p1, "id"    # Ljava/lang/String;

    const-string v0, "id"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1632
    invoke-virtual {p0}, Lcom/example/data/PandalRepository;->getAllPandals()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/example/data/PandalItem;

    .line 1642
    .local v2, "it\\2":Lcom/example/data/PandalItem;
    const/4 v3, 0x0

    .line 1632
    .local v3, "$i$a$-find-PandalRepository$getPandalById$1\\2\\1632\\0":I
    invoke-virtual {v2}, Lcom/example/data/PandalItem;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    .end local v2    # "it\\2":Lcom/example/data/PandalItem;
    .end local v3    # "$i$a$-find-PandalRepository$getPandalById$1\\2\\1632\\0":I
    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    check-cast v1, Lcom/example/data/PandalItem;

    return-object v1
.end method

.method public final getSouthKolkataZones()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/data/ZoneSection;",
            ">;"
        }
    .end annotation

    .line 332
    sget-object v0, Lcom/example/data/PandalRepository;->southKolkataZones:Ljava/util/List;

    return-object v0
.end method
