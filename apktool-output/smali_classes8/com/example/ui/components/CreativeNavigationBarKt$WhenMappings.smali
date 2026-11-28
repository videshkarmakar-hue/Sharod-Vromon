.class public final synthetic Lcom/example/ui/components/CreativeNavigationBarKt$WhenMappings;
.super Ljava/lang/Object;
.source "CreativeNavigationBar.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/example/ui/components/CreativeNavigationBarKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1019
    name = "WhenMappings"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic $EnumSwitchMapping$0:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lcom/example/data/TrailType;->values()[Lcom/example/data/TrailType;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    :try_start_0
    sget-object v1, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    invoke-virtual {v1}, Lcom/example/data/TrailType;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    :goto_0
    :try_start_1
    sget-object v1, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    invoke-virtual {v1}, Lcom/example/data/TrailType;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v1

    :goto_1
    :try_start_2
    sget-object v1, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    invoke-virtual {v1}, Lcom/example/data/TrailType;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    move-exception v1

    :goto_2
    :try_start_3
    sget-object v1, Lcom/example/data/TrailType;->METRO_ROUTES:Lcom/example/data/TrailType;

    invoke-virtual {v1}, Lcom/example/data/TrailType;->ordinal()I

    move-result v1

    const/4 v2, 0x4

    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_3

    :catch_3
    move-exception v1

    :goto_3
    :try_start_4
    sget-object v1, Lcom/example/data/TrailType;->LOCAL_TRAINS:Lcom/example/data/TrailType;

    invoke-virtual {v1}, Lcom/example/data/TrailType;->ordinal()I

    move-result v1

    const/4 v2, 0x5

    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_4

    :catch_4
    move-exception v1

    :goto_4
    :try_start_5
    sget-object v1, Lcom/example/data/TrailType;->KOLKATA_THEME_2026:Lcom/example/data/TrailType;

    invoke-virtual {v1}, Lcom/example/data/TrailType;->ordinal()I

    move-result v1

    const/4 v2, 0x6

    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    goto :goto_5

    :catch_5
    move-exception v1

    :goto_5
    :try_start_6
    sget-object v1, Lcom/example/data/TrailType;->KALYANI:Lcom/example/data/TrailType;

    invoke-virtual {v1}, Lcom/example/data/TrailType;->ordinal()I

    move-result v1

    const/4 v2, 0x7

    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    goto :goto_6

    :catch_6
    move-exception v1

    :goto_6
    :try_start_7
    sget-object v1, Lcom/example/data/TrailType;->ABOUT:Lcom/example/data/TrailType;

    invoke-virtual {v1}, Lcom/example/data/TrailType;->ordinal()I

    move-result v1

    const/16 v2, 0x8

    aput v2, v0, v1
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    goto :goto_7

    :catch_7
    move-exception v1

    :goto_7
    :try_start_8
    sget-object v1, Lcom/example/data/TrailType;->HELP_FEEDBACK:Lcom/example/data/TrailType;

    invoke-virtual {v1}, Lcom/example/data/TrailType;->ordinal()I

    move-result v1

    const/16 v2, 0x9

    aput v2, v0, v1
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    goto :goto_8

    :catch_8
    move-exception v1

    :goto_8
    sput-object v0, Lcom/example/ui/components/CreativeNavigationBarKt$WhenMappings;->$EnumSwitchMapping$0:[I

    return-void
.end method
