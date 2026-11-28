.class public final Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;
.super Ljava/lang/Object;
.source "UpdateState.kt"

# interfaces
.implements Lcom/example/data/update/UpdateDownloadState;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/example/data/update/UpdateDownloadState;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ReadyToInstall"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\t\u0010\u000c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;",
        "Lcom/example/data/update/UpdateDownloadState;",
        "apkUri",
        "Landroid/net/Uri;",
        "apkFile",
        "Ljava/io/File;",
        "<init>",
        "(Landroid/net/Uri;Ljava/io/File;)V",
        "getApkUri",
        "()Landroid/net/Uri;",
        "getApkFile",
        "()Ljava/io/File;",
        "component1",
        "component2",
        "copy",
        "equals",
        "",
        "other",
        "",
        "hashCode",
        "",
        "toString",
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


# instance fields
.field private final apkFile:Ljava/io/File;

.field private final apkUri:Landroid/net/Uri;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x8

    sput v0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->$stable:I

    return-void
.end method

.method public constructor <init>(Landroid/net/Uri;Ljava/io/File;)V
    .locals 1
    .param p1, "apkUri"    # Landroid/net/Uri;
    .param p2, "apkFile"    # Ljava/io/File;

    const-string v0, "apkUri"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "apkFile"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 46
    iput-object p1, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkUri:Landroid/net/Uri;

    .line 47
    iput-object p2, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkFile:Ljava/io/File;

    .line 45
    return-void
.end method

.method public static synthetic copy$default(Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;Landroid/net/Uri;Ljava/io/File;ILjava/lang/Object;)Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget-object p1, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkUri:Landroid/net/Uri;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkFile:Ljava/io/File;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->copy(Landroid/net/Uri;Ljava/io/File;)Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkUri:Landroid/net/Uri;

    return-object v0
.end method

.method public final component2()Ljava/io/File;
    .locals 1

    iget-object v0, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkFile:Ljava/io/File;

    return-object v0
.end method

.method public final copy(Landroid/net/Uri;Ljava/io/File;)Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;
    .locals 1

    const-string v0, "apkUri"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "apkFile"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;

    invoke-direct {v0, p1, p2}, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;-><init>(Landroid/net/Uri;Ljava/io/File;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    move-object v1, p1

    check-cast v1, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;

    iget-object v3, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkUri:Landroid/net/Uri;

    iget-object v4, v1, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkUri:Landroid/net/Uri;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    return v2

    :cond_2
    iget-object v3, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkFile:Ljava/io/File;

    iget-object v1, v1, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkFile:Ljava/io/File;

    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getApkFile()Ljava/io/File;
    .locals 1

    .line 47
    iget-object v0, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkFile:Ljava/io/File;

    return-object v0
.end method

.method public final getApkUri()Landroid/net/Uri;
    .locals 1

    .line 46
    iget-object v0, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkUri:Landroid/net/Uri;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkUri:Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->hashCode()I

    move-result v0

    mul-int/lit8 v1, v0, 0x1f

    iget-object v2, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkFile:Ljava/io/File;

    invoke-virtual {v2}, Ljava/io/File;->hashCode()I

    move-result v2

    add-int/2addr v1, v2

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkUri:Landroid/net/Uri;

    iget-object v1, p0, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;->apkFile:Ljava/io/File;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "ReadyToInstall(apkUri="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, ", apkFile="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
