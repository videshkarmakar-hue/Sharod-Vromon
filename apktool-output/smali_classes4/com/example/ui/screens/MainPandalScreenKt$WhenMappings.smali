.class public final synthetic Lcom/example/ui/screens/MainPandalScreenKt$WhenMappings;
.super Ljava/lang/Object;
.source "MainPandalScreen.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/example/ui/screens/MainPandalScreenKt;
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

.field public static final synthetic $EnumSwitchMapping$1:[I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    invoke-static {}, Lcom/example/data/TrailType;->values()[Lcom/example/data/TrailType;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    const/4 v1, 0x1

    :try_start_0
    sget-object v2, Lcom/example/data/TrailType;->NORTH_KOLKATA:Lcom/example/data/TrailType;

    invoke-virtual {v2}, Lcom/example/data/TrailType;->ordinal()I

    move-result v2

    aput v1, v0, v2
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    :goto_0
    const/4 v2, 0x2

    :try_start_1
    sget-object v3, Lcom/example/data/TrailType;->SOUTH_KOLKATA:Lcom/example/data/TrailType;

    invoke-virtual {v3}, Lcom/example/data/TrailType;->ordinal()I

    move-result v3

    aput v2, v0, v3
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v3

    :goto_1
    const/4 v3, 0x3

    :try_start_2
    sget-object v4, Lcom/example/data/TrailType;->BONEDI_BARI:Lcom/example/data/TrailType;

    invoke-virtual {v4}, Lcom/example/data/TrailType;->ordinal()I

    move-result v4

    aput v3, v0, v4
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    move-exception v4

    :goto_2
    :try_start_3
    sget-object v4, Lcom/example/data/TrailType;->KALYANI:Lcom/example/data/TrailType;

    invoke-virtual {v4}, Lcom/example/data/TrailType;->ordinal()I

    move-result v4

    const/4 v5, 0x4

    aput v5, v0, v4
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_3

    :catch_3
    move-exception v4

    :goto_3
    :try_start_4
    sget-object v4, Lcom/example/data/TrailType;->KOLKATA_THEME_2026:Lcom/example/data/TrailType;

    invoke-virtual {v4}, Lcom/example/data/TrailType;->ordinal()I

    move-result v4

    const/4 v5, 0x5

    aput v5, v0, v4
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_4

    :catch_4
    move-exception v4

    :goto_4
    :try_start_5
    sget-object v4, Lcom/example/data/TrailType;->ABOUT:Lcom/example/data/TrailType;

    invoke-virtual {v4}, Lcom/example/data/TrailType;->ordinal()I

    move-result v4

    const/4 v5, 0x6

    aput v5, v0, v4
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    goto :goto_5

    :catch_5
    move-exception v4

    :goto_5
    :try_start_6
    sget-object v4, Lcom/example/data/TrailType;->HELP_FEEDBACK:Lcom/example/data/TrailType;

    invoke-virtual {v4}, Lcom/example/data/TrailType;->ordinal()I

    move-result v4

    const/4 v5, 0x7

    aput v5, v0, v4
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    goto :goto_6

    :catch_6
    move-exception v4

    :goto_6
    sput-object v0, Lcom/example/ui/screens/MainPandalScreenKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-static {}, Lcom/example/ui/FilterStatus;->values()[Lcom/example/ui/FilterStatus;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    :try_start_7
    sget-object v4, Lcom/example/ui/FilterStatus;->ALL:Lcom/example/ui/FilterStatus;

    invoke-virtual {v4}, Lcom/example/ui/FilterStatus;->ordinal()I

    move-result v4

    aput v1, v0, v4
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    goto :goto_7

    :catch_7
    move-exception v1

    :goto_7
    :try_start_8
    sget-object v1, Lcom/example/ui/FilterStatus;->PENDING:Lcom/example/ui/FilterStatus;

    invoke-virtual {v1}, Lcom/example/ui/FilterStatus;->ordinal()I

    move-result v1

    aput v2, v0, v1
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    goto :goto_8

    :catch_8
    move-exception v1

    :goto_8
    :try_start_9
    sget-object v1, Lcom/example/ui/FilterStatus;->VISITED:Lcom/example/ui/FilterStatus;

    invoke-virtual {v1}, Lcom/example/ui/FilterStatus;->ordinal()I

    move-result v1

    aput v3, v0, v1
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    goto :goto_9

    :catch_9
    move-exception v1

    :goto_9
    sput-object v0, Lcom/example/ui/screens/MainPandalScreenKt$WhenMappings;->$EnumSwitchMapping$1:[I

    return-void
.end method
