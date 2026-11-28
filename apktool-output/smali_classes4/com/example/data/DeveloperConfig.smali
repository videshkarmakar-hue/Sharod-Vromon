.class public final Lcom/example/data/DeveloperConfig;
.super Ljava/lang/Object;
.source "DeveloperConfig.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\r\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/example/data/DeveloperConfig;",
        "",
        "<init>",
        "()V",
        "DEVELOPER_NAME",
        "",
        "DEVELOPER_CREDIT",
        "DEVELOPER_ROLE",
        "DEVELOPER_LOCATION",
        "BENGALI_CREDIT",
        "DEVELOPER_IMAGE_URL",
        "APP_ICON_URL",
        "BANNER_ART_URL",
        "WEBSITE_URL",
        "SPOTIFY_URL",
        "INSTAGRAM_URL",
        "YOUTUBE_URL",
        "FACEBOOK_URL",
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
.field public static final $stable:I = 0x0

.field public static final APP_ICON_URL:Ljava/lang/String; = "https://cdn.phototourl.com/member/2026-09-09-7a7cd440-af24-4332-bcc7-2714bc34a740.png"

.field public static final BANNER_ART_URL:Ljava/lang/String; = "https://cdn.phototourl.com/member/2026-09-16-52c30c1f-9739-4d84-89a4-6ec5d9fab446.png"

.field public static final BENGALI_CREDIT:Ljava/lang/String; = "\u09b6\u09be\u09b0\u09a6 \u09ad\u09cd\u09b0\u09ae\u09a3"

.field public static final DEVELOPER_CREDIT:Ljava/lang/String; = "Crafted by VIDESH KARMAKAR"

.field public static final DEVELOPER_IMAGE_URL:Ljava/lang/String; = "https://cdn.phototourl.com/member/2026-09-04-d1004851-9617-49cf-9be4-5a85592b48c8.png"

.field public static final DEVELOPER_LOCATION:Ljava/lang/String; = "Kolkata, West Bengal, India"

.field public static final DEVELOPER_NAME:Ljava/lang/String; = "Videsh Karmakar"

.field public static final DEVELOPER_ROLE:Ljava/lang/String; = "Lead Developer & Designer"

.field public static final FACEBOOK_URL:Ljava/lang/String; = "https://www.facebook.com/gfx.videsh"

.field public static final INSTAGRAM_URL:Ljava/lang/String; = "https://www.instagram.com/code.red_videsh/"

.field public static final INSTANCE:Lcom/example/data/DeveloperConfig;

.field public static final SPOTIFY_URL:Ljava/lang/String; = "https://open.spotify.com/artist/2eJEzi0mzJB60zVJf0OjWP"

.field public static final WEBSITE_URL:Ljava/lang/String; = "https://videshkarmakar.carrd.co/"

.field public static final YOUTUBE_URL:Ljava/lang/String; = "https://www.youtube.com/@videshkarmakar2000"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/example/data/DeveloperConfig;

    invoke-direct {v0}, Lcom/example/data/DeveloperConfig;-><init>()V

    sput-object v0, Lcom/example/data/DeveloperConfig;->INSTANCE:Lcom/example/data/DeveloperConfig;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
