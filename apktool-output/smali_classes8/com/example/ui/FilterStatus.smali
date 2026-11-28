.class public final enum Lcom/example/ui/FilterStatus;
.super Ljava/lang/Enum;
.source "PandalViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/example/ui/FilterStatus;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0006\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/example/ui/FilterStatus;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "ALL",
        "PENDING",
        "VISITED",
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

.field private static final synthetic $VALUES:[Lcom/example/ui/FilterStatus;

.field public static final enum ALL:Lcom/example/ui/FilterStatus;

.field public static final enum PENDING:Lcom/example/ui/FilterStatus;

.field public static final enum VISITED:Lcom/example/ui/FilterStatus;


# direct methods
.method private static final synthetic $values()[Lcom/example/ui/FilterStatus;
    .locals 3

    sget-object v0, Lcom/example/ui/FilterStatus;->ALL:Lcom/example/ui/FilterStatus;

    sget-object v1, Lcom/example/ui/FilterStatus;->PENDING:Lcom/example/ui/FilterStatus;

    sget-object v2, Lcom/example/ui/FilterStatus;->VISITED:Lcom/example/ui/FilterStatus;

    filled-new-array {v0, v1, v2}, [Lcom/example/ui/FilterStatus;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 20
    new-instance v0, Lcom/example/ui/FilterStatus;

    const-string v1, "ALL"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/example/ui/FilterStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/example/ui/FilterStatus;->ALL:Lcom/example/ui/FilterStatus;

    .line 21
    new-instance v0, Lcom/example/ui/FilterStatus;

    const-string v1, "PENDING"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/example/ui/FilterStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/example/ui/FilterStatus;->PENDING:Lcom/example/ui/FilterStatus;

    .line 22
    new-instance v0, Lcom/example/ui/FilterStatus;

    const-string v1, "VISITED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/example/ui/FilterStatus;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/example/ui/FilterStatus;->VISITED:Lcom/example/ui/FilterStatus;

    invoke-static {}, Lcom/example/ui/FilterStatus;->$values()[Lcom/example/ui/FilterStatus;

    move-result-object v0

    sput-object v0, Lcom/example/ui/FilterStatus;->$VALUES:[Lcom/example/ui/FilterStatus;

    sget-object v0, Lcom/example/ui/FilterStatus;->$VALUES:[Lcom/example/ui/FilterStatus;

    check-cast v0, [Ljava/lang/Enum;

    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->enumEntries([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    move-result-object v0

    sput-object v0, Lcom/example/ui/FilterStatus;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .param p1, "$enum$name"    # Ljava/lang/String;
    .param p2, "$enum$ordinal"    # I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 19
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static getEntries()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Lcom/example/ui/FilterStatus;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/example/ui/FilterStatus;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/example/ui/FilterStatus;
    .locals 1

    const-class v0, Lcom/example/ui/FilterStatus;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/example/ui/FilterStatus;

    return-object v0
.end method

.method public static values()[Lcom/example/ui/FilterStatus;
    .locals 1

    sget-object v0, Lcom/example/ui/FilterStatus;->$VALUES:[Lcom/example/ui/FilterStatus;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/example/ui/FilterStatus;

    return-object v0
.end method
