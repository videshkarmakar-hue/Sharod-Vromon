.class public final Lcom/example/data/ThemePandalRepository;
.super Ljava/lang/Object;
.source "ThemePandalData.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nThemePandalData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThemePandalData.kt\ncom/example/data/ThemePandalRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n1563#2:108\n1634#2,3:109\n*S KotlinDebug\n*F\n+ 1 ThemePandalData.kt\ncom/example/data/ThemePandalRepository\n*L\n104#1:108\n104#1:109,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R!\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00058FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000b\u0010\u0008\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/example/data/ThemePandalRepository;",
        "",
        "<init>",
        "()V",
        "themePandals2026",
        "",
        "Lcom/example/data/ThemePandalItem;",
        "getThemePandals2026",
        "()Ljava/util/List;",
        "asPandalItems",
        "Lcom/example/data/PandalItem;",
        "getAsPandalItems",
        "asPandalItems$delegate",
        "Lkotlin/Lazy;",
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

.field public static final INSTANCE:Lcom/example/data/ThemePandalRepository;

.field private static final asPandalItems$delegate:Lkotlin/Lazy;

.field private static final themePandals2026:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/data/ThemePandalItem;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 21

    new-instance v0, Lcom/example/data/ThemePandalRepository;

    invoke-direct {v0}, Lcom/example/data/ThemePandalRepository;-><init>()V

    sput-object v0, Lcom/example/data/ThemePandalRepository;->INSTANCE:Lcom/example/data/ThemePandalRepository;

    .line 28
    nop

    .line 29
    const/16 v0, 0x8

    new-array v1, v0, [Lcom/example/data/ThemePandalItem;

    new-instance v2, Lcom/example/data/ThemePandalItem;

    .line 30
    nop

    .line 31
    nop

    .line 29
    nop

    .line 32
    nop

    .line 33
    nop

    .line 34
    nop

    .line 35
    nop

    .line 36
    nop

    .line 29
    const/4 v11, 0x4

    const/4 v12, 0x0

    const-string v3, "theme_2026_samaj_sebi"

    const-string v4, "SAMAJ SEBI SANGHA"

    const/4 v5, 0x0

    const-string v6, "UTTAM KUMAR AT 100"

    const-string v7, "Ballygunge / Lake View Road"

    const-string v8, "Kalighat / Rabindra Sarobar"

    const-string v9, "Centenary tribute to Mahanayak Uttam Kumar featuring vintage cinema memorabilia, golden era nostalgic Kolkata art, and silver screen musical retrospectives."

    const-string v10, "Samaj Sebi Sangha, Lake View Road, Kolkata"

    invoke-direct/range {v2 .. v12}, Lcom/example/data/ThemePandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v3, 0x0

    aput-object v2, v1, v3

    .line 38
    new-instance v4, Lcom/example/data/ThemePandalItem;

    .line 39
    nop

    .line 40
    nop

    .line 38
    nop

    .line 41
    nop

    .line 42
    nop

    .line 43
    nop

    .line 44
    nop

    .line 45
    nop

    .line 38
    const/4 v13, 0x4

    const/4 v14, 0x0

    const-string v5, "theme_2026_sreebhumi"

    const-string v6, "SREEBHUMI SPORTING CLUB"

    const/4 v7, 0x0

    const-string v8, "RAJASTHAN\'s HAWA MAHAL"

    const-string v9, "Lake Town / VIP Road"

    const-string v10, "Dum Dum / Belgachia (VIP Road)"

    const-string v11, "Grand architectural recreation of Jaipur\'s famed Palace of Winds (Hawa Mahal) with intricate jharokha lattice work, pink sandstone aesthetics, and royal Chandannagar lighting."

    const-string v12, "Sreebhumi Sporting Club, VIP Road, Kolkata"

    invoke-direct/range {v4 .. v14}, Lcom/example/data/ThemePandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v2, 0x1

    aput-object v4, v1, v2

    .line 29
    nop

    .line 47
    new-instance v5, Lcom/example/data/ThemePandalItem;

    .line 48
    nop

    .line 49
    nop

    .line 47
    nop

    .line 50
    nop

    .line 51
    nop

    .line 52
    nop

    .line 53
    nop

    .line 54
    nop

    .line 47
    const/4 v14, 0x4

    const/4 v15, 0x0

    const-string v6, "theme_2026_alipore"

    const-string v7, "ALIPORE SARBOJANIN DURGOTSOB"

    const/4 v8, 0x0

    const-string v9, "RAMAYANA"

    const-string v10, "Alipore / Chetla"

    const-string v11, "Netaji Bhavan / Kalighat"

    const-string v12, "Epic depiction of the Valmiki Ramayana through handcrafted terracotta relief, Vedic temple spires, and dramatic mythological iconography."

    const-string v13, "Alipore Sarbojanin Durgotsob, Alipore, Kolkata"

    invoke-direct/range {v5 .. v15}, Lcom/example/data/ThemePandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v2, 0x2

    aput-object v5, v1, v2

    .line 29
    nop

    .line 56
    new-instance v6, Lcom/example/data/ThemePandalItem;

    .line 57
    nop

    .line 58
    nop

    .line 56
    nop

    .line 59
    nop

    .line 60
    nop

    .line 61
    nop

    .line 62
    nop

    .line 63
    nop

    .line 56
    const/4 v15, 0x4

    const/16 v16, 0x0

    const-string v7, "theme_2026_ekdalia"

    const-string v8, "EKDALIA EVERGREEN"

    const/4 v9, 0x0

    const-string v10, "SOMNATH TEMPLE"

    const-string v11, "Gariahat / Ballygunge"

    const-string v12, "Kalighat (Auto to Gariahat)"

    const-string v13, "Majestic classical replica of the historic Somnath Jyotirlinga Temple of Gujarat, celebrated for authentic traditional Pratima and illuminated German chandeliers."

    const-string v14, "Ekdalia Evergreen Club, Gariahat, Kolkata"

    invoke-direct/range {v6 .. v16}, Lcom/example/data/ThemePandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v2, 0x3

    aput-object v6, v1, v2

    .line 29
    nop

    .line 65
    new-instance v7, Lcom/example/data/ThemePandalItem;

    .line 66
    nop

    .line 67
    nop

    .line 65
    nop

    .line 68
    nop

    .line 69
    nop

    .line 70
    nop

    .line 71
    nop

    .line 72
    nop

    .line 65
    const/16 v16, 0x4

    const/16 v17, 0x0

    const-string v8, "theme_2026_santosh_mitra"

    const-string v9, "SANTOSH MITRA SQUARE"

    const/4 v10, 0x0

    const-string v11, "VANDEMATARAM"

    const-string v12, "Bowbazar / Sealdah"

    const-string v13, "Central / Sealdah"

    const-string v14, "Stirring nationalistic homage to Bankim Chandra Chattopadhyay\'s eternal anthem \'Vande Mataram\', combining immersive 3D acoustic projection, tricolor laser symphony, and heritage freedom struggle artistry."

    const-string v15, "Santosh Mitra Square, Bowbazar, Kolkata"

    invoke-direct/range {v7 .. v17}, Lcom/example/data/ThemePandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v2, 0x4

    aput-object v7, v1, v2

    .line 29
    nop

    .line 74
    new-instance v8, Lcom/example/data/ThemePandalItem;

    .line 75
    nop

    .line 76
    nop

    .line 74
    nop

    .line 77
    nop

    .line 78
    nop

    .line 79
    nop

    .line 80
    nop

    .line 81
    nop

    .line 74
    const/16 v17, 0x4

    const/16 v18, 0x0

    const-string v9, "theme_2026_kumartuli_park"

    const-string v10, "KUMARTULI PARK"

    const/4 v11, 0x0

    const-string v12, "O GANGA TUMI BOICHO KENO"

    const-string v13, "Kumartuli / Sovabazar"

    const-string v14, "Sovabazar Sutanuti"

    const-string v15, "Poignant visual translation of Dr. Bhupen Hazarika\'s legendary song, portraying the eternal flow of Maa Ganga, the soul of Kumartuli clay idol sculptors, and ecological river rejuvenation."

    const-string v16, "Kumartuli Park Sarbojanin, Sovabazar, Kolkata"

    invoke-direct/range {v8 .. v18}, Lcom/example/data/ThemePandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v2, 0x5

    aput-object v8, v1, v2

    .line 29
    nop

    .line 83
    new-instance v9, Lcom/example/data/ThemePandalItem;

    .line 84
    nop

    .line 85
    nop

    .line 83
    nop

    .line 86
    nop

    .line 87
    nop

    .line 88
    nop

    .line 89
    nop

    .line 90
    nop

    .line 83
    const/16 v18, 0x4

    const/16 v19, 0x0

    const-string v10, "theme_2026_chorebagan"

    const-string v11, "CHOREBAGAN SARBOJANIN"

    const/4 v12, 0x0

    const-string v13, "BEYOND SOUND"

    const-string v14, "Muktaram Babu Street / Girish Park"

    const-string v15, "Girish Park / MG Road"

    const-string v16, "Cutting-edge conceptual art exploring transcendental resonance beyond audible sound waves through sacred acoustics, tactile vibrations, and minimalist light sculptures."

    const-string v17, "Chorebagan Sarbojanin, Muktaram Babu Street, Kolkata"

    invoke-direct/range {v9 .. v19}, Lcom/example/data/ThemePandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v2, 0x6

    aput-object v9, v1, v2

    .line 29
    nop

    .line 92
    new-instance v10, Lcom/example/data/ThemePandalItem;

    .line 93
    nop

    .line 94
    nop

    .line 92
    nop

    .line 95
    nop

    .line 96
    nop

    .line 97
    nop

    .line 98
    nop

    .line 99
    nop

    .line 92
    const/16 v19, 0x4

    const/16 v20, 0x0

    const-string v11, "theme_2026_suruchi_sangha"

    const-string v12, "SURUCHI SANGHA"

    const/4 v13, 0x0

    const-string v14, "UTSYA"

    const-string v15, "New Alipore"

    const-string v16, "Kalighat / Majerhat"

    const-string v17, "Celebrating \'Utsya\' (The Origin / Source of Life and Art) with sustainable organic handicrafts, regional folk heritage, and an exuberant homage to universal cosmic energy."

    const-string v18, "Suruchi Sangha, New Alipore, Kolkata"

    invoke-direct/range {v10 .. v20}, Lcom/example/data/ThemePandalItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/4 v2, 0x7

    aput-object v10, v1, v2

    .line 29
    nop

    .line 28
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sput-object v1, Lcom/example/data/ThemePandalRepository;->themePandals2026:Ljava/util/List;

    .line 103
    new-instance v1, Lcom/example/data/ThemePandalRepository$$ExternalSyntheticLambda0;

    invoke-direct {v1}, Lcom/example/data/ThemePandalRepository$$ExternalSyntheticLambda0;-><init>()V

    invoke-static {v1}, Lkotlin/LazyKt;->lazy(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object v1

    sput-object v1, Lcom/example/data/ThemePandalRepository;->asPandalItems$delegate:Lkotlin/Lazy;

    sput v0, Lcom/example/data/ThemePandalRepository;->$stable:I

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static final asPandalItems_delegate$lambda$1()Ljava/util/List;
    .locals 9

    .line 104
    sget-object v0, Lcom/example/data/ThemePandalRepository;->themePandals2026:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$map\\1":Ljava/lang/Iterable;
    const/4 v1, 0x0

    .line 108
    .local v1, "$i$f$map\\1\\104":I
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v2, Ljava/util/Collection;

    .local v2, "destination\\2":Ljava/util/Collection;
    move-object v3, v0

    .local v3, "$this$mapTo\\2":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 109
    .local v4, "$i$f$mapTo\\2\\108":I
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 110
    .local v6, "item\\2":Ljava/lang/Object;
    move-object v7, v6

    check-cast v7, Lcom/example/data/ThemePandalItem;

    .local v7, "it\\3":Lcom/example/data/ThemePandalItem;
    const/4 v8, 0x0

    .line 104
    .local v8, "$i$a$-map-ThemePandalRepository$asPandalItems$2$1\\3\\110\\0":I
    invoke-virtual {v7}, Lcom/example/data/ThemePandalItem;->toPandalItem()Lcom/example/data/PandalItem;

    move-result-object v7

    .line 110
    .end local v7    # "it\\3":Lcom/example/data/ThemePandalItem;
    .end local v8    # "$i$a$-map-ThemePandalRepository$asPandalItems$2$1\\3\\110\\0":I
    invoke-interface {v2, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 111
    .end local v6    # "item\\2":Ljava/lang/Object;
    :cond_0
    nop

    .end local v2    # "destination\\2":Ljava/util/Collection;
    .end local v3    # "$this$mapTo\\2":Ljava/lang/Iterable;
    .end local v4    # "$i$f$mapTo\\2\\108":I
    check-cast v2, Ljava/util/List;

    .line 108
    nop

    .line 104
    .end local v0    # "$this$map\\1":Ljava/lang/Iterable;
    .end local v1    # "$i$f$map\\1\\104":I
    return-object v2
.end method


# virtual methods
.method public final getAsPandalItems()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/data/PandalItem;",
            ">;"
        }
    .end annotation

    .line 103
    sget-object v0, Lcom/example/data/ThemePandalRepository;->asPandalItems$delegate:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final getThemePandals2026()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/data/ThemePandalItem;",
            ">;"
        }
    .end annotation

    .line 28
    sget-object v0, Lcom/example/data/ThemePandalRepository;->themePandals2026:Ljava/util/List;

    return-object v0
.end method
