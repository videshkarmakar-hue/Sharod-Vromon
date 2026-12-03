.class public final enum Lcom/example/ui/components/SettingsSubPage;
.super Ljava/lang/Enum;
.source "SettingsDialog.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/example/ui/components/SettingsSubPage;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\t\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/example/ui/components/SettingsSubPage;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "MAIN",
        "APP_DETAILS",
        "CHECK_UPDATES",
        "DEVELOPER_CREDITS",
        "ABOUT_APP",
        "CUSTOMIZATION",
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

.field private static final synthetic $VALUES:[Lcom/example/ui/components/SettingsSubPage;

.field public static final enum ABOUT_APP:Lcom/example/ui/components/SettingsSubPage;

.field public static final enum APP_DETAILS:Lcom/example/ui/components/SettingsSubPage;

.field public static final enum CHECK_UPDATES:Lcom/example/ui/components/SettingsSubPage;

.field public static final enum CUSTOMIZATION:Lcom/example/ui/components/SettingsSubPage;

.field public static final enum DEVELOPER_CREDITS:Lcom/example/ui/components/SettingsSubPage;

.field public static final enum MAIN:Lcom/example/ui/components/SettingsSubPage;


# direct methods
.method private static final synthetic $values()[Lcom/example/ui/components/SettingsSubPage;
    .locals 5

    sget-object v0, Lcom/example/ui/components/SettingsSubPage;->MAIN:Lcom/example/ui/components/SettingsSubPage;

    sget-object v1, Lcom/example/ui/components/SettingsSubPage;->APP_DETAILS:Lcom/example/ui/components/SettingsSubPage;

    sget-object v2, Lcom/example/ui/components/SettingsSubPage;->CHECK_UPDATES:Lcom/example/ui/components/SettingsSubPage;

    sget-object v3, Lcom/example/ui/components/SettingsSubPage;->DEVELOPER_CREDITS:Lcom/example/ui/components/SettingsSubPage;

    sget-object v4, Lcom/example/ui/components/SettingsSubPage;->ABOUT_APP:Lcom/example/ui/components/SettingsSubPage;

    sget-object v5, Lcom/example/ui/components/SettingsSubPage;->CUSTOMIZATION:Lcom/example/ui/components/SettingsSubPage;

    filled-new-array/range {v0 .. v5}, [Lcom/example/ui/components/SettingsSubPage;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 108
    new-instance v0, Lcom/example/ui/components/SettingsSubPage;

    const-string v1, "MAIN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/example/ui/components/SettingsSubPage;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/example/ui/components/SettingsSubPage;->MAIN:Lcom/example/ui/components/SettingsSubPage;

    .line 109
    new-instance v0, Lcom/example/ui/components/SettingsSubPage;

    const-string v1, "APP_DETAILS"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/example/ui/components/SettingsSubPage;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/example/ui/components/SettingsSubPage;->APP_DETAILS:Lcom/example/ui/components/SettingsSubPage;

    .line 110
    new-instance v0, Lcom/example/ui/components/SettingsSubPage;

    const-string v1, "CHECK_UPDATES"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/example/ui/components/SettingsSubPage;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/example/ui/components/SettingsSubPage;->CHECK_UPDATES:Lcom/example/ui/components/SettingsSubPage;

    .line 111
    new-instance v0, Lcom/example/ui/components/SettingsSubPage;

    const-string v1, "DEVELOPER_CREDITS"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/example/ui/components/SettingsSubPage;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/example/ui/components/SettingsSubPage;->DEVELOPER_CREDITS:Lcom/example/ui/components/SettingsSubPage;

    .line 112
    new-instance v0, Lcom/example/ui/components/SettingsSubPage;

    const-string v1, "ABOUT_APP"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lcom/example/ui/components/SettingsSubPage;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/example/ui/components/SettingsSubPage;->ABOUT_APP:Lcom/example/ui/components/SettingsSubPage;

    new-instance v0, Lcom/example/ui/components/SettingsSubPage;

    const-string v1, "CUSTOMIZATION"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lcom/example/ui/components/SettingsSubPage;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/example/ui/components/SettingsSubPage;->CUSTOMIZATION:Lcom/example/ui/components/SettingsSubPage;

    invoke-static {}, Lcom/example/ui/components/SettingsSubPage;->$values()[Lcom/example/ui/components/SettingsSubPage;

    move-result-object v0

    sput-object v0, Lcom/example/ui/components/SettingsSubPage;->$VALUES:[Lcom/example/ui/components/SettingsSubPage;

    sget-object v0, Lcom/example/ui/components/SettingsSubPage;->$VALUES:[Lcom/example/ui/components/SettingsSubPage;

    check-cast v0, [Ljava/lang/Enum;

    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->enumEntries([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    move-result-object v0

    sput-object v0, Lcom/example/ui/components/SettingsSubPage;->$ENTRIES:Lkotlin/enums/EnumEntries;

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

    .line 107
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static getEntries()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Lcom/example/ui/components/SettingsSubPage;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/example/ui/components/SettingsSubPage;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/example/ui/components/SettingsSubPage;
    .locals 1

    const-class v0, Lcom/example/ui/components/SettingsSubPage;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/example/ui/components/SettingsSubPage;

    return-object v0
.end method

.method public static values()[Lcom/example/ui/components/SettingsSubPage;
    .locals 1

    sget-object v0, Lcom/example/ui/components/SettingsSubPage;->$VALUES:[Lcom/example/ui/components/SettingsSubPage;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/example/ui/components/SettingsSubPage;

    return-object v0
.end method
