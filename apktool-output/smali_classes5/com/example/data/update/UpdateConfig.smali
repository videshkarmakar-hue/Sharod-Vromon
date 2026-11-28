.class public final Lcom/example/data/update/UpdateConfig;
.super Ljava/lang/Object;
.source "UpdateConfig.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\t\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008\"\u0004\u0008\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\rX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/example/data/update/UpdateConfig;",
        "",
        "<init>",
        "()V",
        "PRIMARY_UPDATE_MANIFEST_URL",
        "",
        "UPDATE_MANIFEST_URL",
        "getUPDATE_MANIFEST_URL",
        "()Ljava/lang/String;",
        "setUPDATE_MANIFEST_URL",
        "(Ljava/lang/String;)V",
        "BACKUP_MANIFEST_URL",
        "CONNECT_TIMEOUT_SECONDS",
        "",
        "READ_TIMEOUT_SECONDS",
        "UPDATE_FILE_NAME",
        "TEMP_FILE_NAME",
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

.field public static final BACKUP_MANIFEST_URL:Ljava/lang/String; = "https://api.github.com/repos/videshkarmakar-hue/Sharod-Vromon/releases"

.field public static final CONNECT_TIMEOUT_SECONDS:J = 0xfL

.field public static final INSTANCE:Lcom/example/data/update/UpdateConfig;

.field public static final PRIMARY_UPDATE_MANIFEST_URL:Ljava/lang/String; = "https://api.github.com/repos/videshkarmakar-hue/Sharod-Vromon/releases/latest"

.field public static final READ_TIMEOUT_SECONDS:J = 0x1eL

.field public static final TEMP_FILE_NAME:Ljava/lang/String; = "update.apk.part"

.field public static final UPDATE_FILE_NAME:Ljava/lang/String; = "update.apk"

.field private static UPDATE_MANIFEST_URL:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/example/data/update/UpdateConfig;

    invoke-direct {v0}, Lcom/example/data/update/UpdateConfig;-><init>()V

    sput-object v0, Lcom/example/data/update/UpdateConfig;->INSTANCE:Lcom/example/data/update/UpdateConfig;

    .line 21
    const-string v0, "https://api.github.com/repos/videshkarmakar-hue/Sharod-Vromon/releases/latest"

    sput-object v0, Lcom/example/data/update/UpdateConfig;->UPDATE_MANIFEST_URL:Ljava/lang/String;

    const/16 v0, 0x8

    sput v0, Lcom/example/data/update/UpdateConfig;->$stable:I

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getUPDATE_MANIFEST_URL()Ljava/lang/String;
    .locals 1

    .line 21
    sget-object v0, Lcom/example/data/update/UpdateConfig;->UPDATE_MANIFEST_URL:Ljava/lang/String;

    return-object v0
.end method

.method public final setUPDATE_MANIFEST_URL(Ljava/lang/String;)V
    .locals 1
    .param p1, "<set-?>"    # Ljava/lang/String;

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    sput-object p1, Lcom/example/data/update/UpdateConfig;->UPDATE_MANIFEST_URL:Ljava/lang/String;

    return-void
.end method
