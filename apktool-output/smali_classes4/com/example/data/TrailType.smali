.class public final enum Lcom/example/data/TrailType;
.super Ljava/lang/Enum;
.source "PandalData.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/example/data/TrailType;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0012\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B%\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\tj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013j\u0002\u0008\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/example/data/TrailType;",
        "",
        "title",
        "",
        "bengaliTitle",
        "iconName",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "getTitle",
        "()Ljava/lang/String;",
        "getBengaliTitle",
        "getIconName",
        "NORTH_KOLKATA",
        "SOUTH_KOLKATA",
        "KOLKATA_THEME_2026",
        "BONEDI_BARI",
        "METRO_ROUTES",
        "LOCAL_TRAINS",
        "KALYANI",
        "ABOUT",
        "HELP_FEEDBACK",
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
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lcom/example/data/TrailType;

.field public static final enum ABOUT:Lcom/example/data/TrailType;

.field public static final enum BONEDI_BARI:Lcom/example/data/TrailType;

.field public static final enum HELP_FEEDBACK:Lcom/example/data/TrailType;

.field public static final enum KALYANI:Lcom/example/data/TrailType;

.field public static final enum KOLKATA_THEME_2026:Lcom/example/data/TrailType;

.field public static final enum LOCAL_TRAINS:Lcom/example/data/TrailType;

.field public static final enum METRO_ROUTES:Lcom/example/data/TrailType;

.field public static final enum NORTH_KOLKATA:Lcom/example/data/TrailType;

.field public static final enum SOUTH_KOLKATA:Lcom/example/data/TrailType;


# instance fields
.field private final bengaliTitle:Ljava/lang/String;

.field private final iconName:Ljava/lang/String;

.field private final title:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Lcom/example/data/TrailType;
    .locals 9

    sget-object v0, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    sget-object v1, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    sget-object v2, Lcom/example/data/TrailType;->KOLKATA_THEME_2026:Lcom/example/data/TrailType;

    sget-object v3, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    sget-object v4, Lcom/example/data/TrailType;->METRO_ROUTES:Lcom/example/data/TrailType;

    sget-object v5, Lcom/example/data/TrailType;->LOCAL_TRAINS:Lcom/example/data/TrailType;

    sget-object v6, Lcom/example/data/TrailType;->KALYANI:Lcom/example/data/TrailType;

    sget-object v7, Lcom/example/data/TrailType;->ABOUT:Lcom/example/data/TrailType;

    sget-object v8, Lcom/example/data/TrailType;->HELP_FEEDBACK:Lcom/example/data/TrailType;

    filled-new-array/range {v0 .. v8}, [Lcom/example/data/TrailType;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 12

    .line 4
    new-instance v0, Lcom/example/data/TrailType;

    const-string v4, ""

    const-string v5, "north"

    const-string v1, "NORTH_KOLKATA"

    const/4 v2, 0x0

    const-string v3, "North Kolkata"

    invoke-direct/range {v0 .. v5}, Lcom/example/data/TrailType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    .line 5
    new-instance v1, Lcom/example/data/TrailType;

    const-string v5, ""

    const-string v6, "south"

    const-string v2, "SOUTH_KOLKATA"

    const/4 v3, 0x1

    const-string v4, "South Kolkata"

    invoke-direct/range {v1 .. v6}, Lcom/example/data/TrailType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v1, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    .line 6
    new-instance v2, Lcom/example/data/TrailType;

    const-string v6, ""

    const-string v7, "theme"

    const-string v3, "KOLKATA_THEME_2026"

    const/4 v4, 0x2

    const-string v5, "Kolkata Theme Pandal (2026)"

    invoke-direct/range {v2 .. v7}, Lcom/example/data/TrailType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v2, Lcom/example/data/TrailType;->KOLKATA_THEME_2026:Lcom/example/data/TrailType;

    .line 7
    new-instance v3, Lcom/example/data/TrailType;

    const-string v7, ""

    const-string v8, "heritage"

    const-string v4, "BONEDI_BARI"

    const/4 v5, 0x3

    const-string v6, "BONEDI BARIR PUJO"

    invoke-direct/range {v3 .. v8}, Lcom/example/data/TrailType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v3, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    .line 8
    new-instance v4, Lcom/example/data/TrailType;

    const-string v8, ""

    const-string v9, "metro"

    const-string v5, "METRO_ROUTES"

    const/4 v6, 0x4

    const-string v7, "Near Metro"

    invoke-direct/range {v4 .. v9}, Lcom/example/data/TrailType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v4, Lcom/example/data/TrailType;->METRO_ROUTES:Lcom/example/data/TrailType;

    .line 9
    new-instance v5, Lcom/example/data/TrailType;

    const-string v9, ""

    const-string v10, "train"

    const-string v6, "LOCAL_TRAINS"

    const/4 v7, 0x5

    const-string v8, "Local Train Guide"

    invoke-direct/range {v5 .. v10}, Lcom/example/data/TrailType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v5, Lcom/example/data/TrailType;->LOCAL_TRAINS:Lcom/example/data/TrailType;

    .line 10
    new-instance v6, Lcom/example/data/TrailType;

    const-string v10, ""

    const-string v11, "kalyani"

    const-string v7, "KALYANI"

    const/4 v8, 0x6

    const-string v9, "Kalyani Puja"

    invoke-direct/range {v6 .. v11}, Lcom/example/data/TrailType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v6, Lcom/example/data/TrailType;->KALYANI:Lcom/example/data/TrailType;

    .line 11
    new-instance v0, Lcom/example/data/TrailType;

    const-string v4, ""

    const-string v5, "about"

    const-string v1, "ABOUT"

    const/4 v2, 0x7

    const-string v3, "About Creator"

    invoke-direct/range {v0 .. v5}, Lcom/example/data/TrailType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/example/data/TrailType;->ABOUT:Lcom/example/data/TrailType;

    .line 12
    new-instance v1, Lcom/example/data/TrailType;

    const-string v5, ""

    const-string v6, "help"

    const-string v2, "HELP_FEEDBACK"

    const/16 v3, 0x8

    const-string v4, "Help & Improvement"

    invoke-direct/range {v1 .. v6}, Lcom/example/data/TrailType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    sput-object v1, Lcom/example/data/TrailType;->HELP_FEEDBACK:Lcom/example/data/TrailType;

    invoke-static {}, Lcom/example/data/TrailType;->$values()[Lcom/example/data/TrailType;

    move-result-object v0

    sput-object v0, Lcom/example/data/TrailType;->$VALUES:[Lcom/example/data/TrailType;

    sget-object v0, Lcom/example/data/TrailType;->$VALUES:[Lcom/example/data/TrailType;

    check-cast v0, [Ljava/lang/Enum;

    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->enumEntries([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    move-result-object v0

    sput-object v0, Lcom/example/data/TrailType;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p1, "$enum$name"    # Ljava/lang/String;
    .param p2, "$enum$ordinal"    # I
    .param p3, "title"    # Ljava/lang/String;
    .param p4, "bengaliTitle"    # Ljava/lang/String;
    .param p5, "iconName"    # Ljava/lang/String;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lcom/example/data/TrailType;->title:Ljava/lang/String;

    iput-object p4, p0, Lcom/example/data/TrailType;->bengaliTitle:Ljava/lang/String;

    iput-object p5, p0, Lcom/example/data/TrailType;->iconName:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .line 3
    and-int/lit8 p7, p6, 0x2

    const-string v0, ""

    if-eqz p7, :cond_0

    move-object p4, v0

    :cond_0
    and-int/lit8 p6, p6, 0x4

    if-eqz p6, :cond_1

    move-object p6, v0

    goto :goto_0

    :cond_1
    move-object p6, p5

    :goto_0
    move-object p5, p4

    move-object p4, p3

    move p3, p2

    move-object p2, p1

    move-object p1, p0

    invoke-direct/range {p1 .. p6}, Lcom/example/data/TrailType;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static getEntries()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Lcom/example/data/TrailType;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/example/data/TrailType;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/example/data/TrailType;
    .locals 1

    const-class v0, Lcom/example/data/TrailType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/example/data/TrailType;

    return-object v0
.end method

.method public static values()[Lcom/example/data/TrailType;
    .locals 1

    sget-object v0, Lcom/example/data/TrailType;->$VALUES:[Lcom/example/data/TrailType;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/example/data/TrailType;

    return-object v0
.end method


# virtual methods
.method public final getBengaliTitle()Ljava/lang/String;
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/example/data/TrailType;->bengaliTitle:Ljava/lang/String;

    return-object v0
.end method

.method public final getIconName()Ljava/lang/String;
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/example/data/TrailType;->iconName:Ljava/lang/String;

    return-object v0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/example/data/TrailType;->title:Ljava/lang/String;

    return-object v0
.end method
