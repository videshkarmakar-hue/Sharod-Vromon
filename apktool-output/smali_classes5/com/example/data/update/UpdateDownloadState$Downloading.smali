.class public final Lcom/example/data/update/UpdateDownloadState$Downloading;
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
    name = "Downloading"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\u0008\u0087\u0008\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/example/data/update/UpdateDownloadState$Downloading;",
        "Lcom/example/data/update/UpdateDownloadState;",
        "bytesDownloaded",
        "",
        "totalBytes",
        "percentage",
        "",
        "<init>",
        "(JJLjava/lang/Integer;)V",
        "getBytesDownloaded",
        "()J",
        "getTotalBytes",
        "getPercentage",
        "()Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "component1",
        "component2",
        "component3",
        "copy",
        "(JJLjava/lang/Integer;)Lcom/example/data/update/UpdateDownloadState$Downloading;",
        "equals",
        "",
        "other",
        "",
        "hashCode",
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
.field private final bytesDownloaded:J

.field private final percentage:Ljava/lang/Integer;

.field private final totalBytes:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(JJLjava/lang/Integer;)V
    .locals 0
    .param p1, "bytesDownloaded"    # J
    .param p3, "totalBytes"    # J
    .param p5, "percentage"    # Ljava/lang/Integer;

    .line 35
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 36
    iput-wide p1, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->bytesDownloaded:J

    .line 37
    iput-wide p3, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->totalBytes:J

    .line 38
    iput-object p5, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->percentage:Ljava/lang/Integer;

    .line 35
    return-void
.end method

.method public static synthetic copy$default(Lcom/example/data/update/UpdateDownloadState$Downloading;JJLjava/lang/Integer;ILjava/lang/Object;)Lcom/example/data/update/UpdateDownloadState$Downloading;
    .locals 6

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget-wide p1, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->bytesDownloaded:J

    :cond_0
    move-wide v1, p1

    and-int/lit8 p1, p6, 0x2

    if-eqz p1, :cond_1

    iget-wide p3, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->totalBytes:J

    :cond_1
    move-wide v3, p3

    and-int/lit8 p1, p6, 0x4

    if-eqz p1, :cond_2

    iget-object p5, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->percentage:Ljava/lang/Integer;

    :cond_2
    move-object v0, p0

    move-object v5, p5

    invoke-virtual/range {v0 .. v5}, Lcom/example/data/update/UpdateDownloadState$Downloading;->copy(JJLjava/lang/Integer;)Lcom/example/data/update/UpdateDownloadState$Downloading;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()J
    .locals 2

    iget-wide v0, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->bytesDownloaded:J

    return-wide v0
.end method

.method public final component2()J
    .locals 2

    iget-wide v0, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->totalBytes:J

    return-wide v0
.end method

.method public final component3()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->percentage:Ljava/lang/Integer;

    return-object v0
.end method

.method public final copy(JJLjava/lang/Integer;)Lcom/example/data/update/UpdateDownloadState$Downloading;
    .locals 6

    new-instance v0, Lcom/example/data/update/UpdateDownloadState$Downloading;

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, Lcom/example/data/update/UpdateDownloadState$Downloading;-><init>(JJLjava/lang/Integer;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/example/data/update/UpdateDownloadState$Downloading;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    move-object v1, p1

    check-cast v1, Lcom/example/data/update/UpdateDownloadState$Downloading;

    iget-wide v3, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->bytesDownloaded:J

    iget-wide v5, v1, Lcom/example/data/update/UpdateDownloadState$Downloading;->bytesDownloaded:J

    cmp-long v3, v3, v5

    if-eqz v3, :cond_2

    return v2

    :cond_2
    iget-wide v3, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->totalBytes:J

    iget-wide v5, v1, Lcom/example/data/update/UpdateDownloadState$Downloading;->totalBytes:J

    cmp-long v3, v3, v5

    if-eqz v3, :cond_3

    return v2

    :cond_3
    iget-object v3, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->percentage:Ljava/lang/Integer;

    iget-object v1, v1, Lcom/example/data/update/UpdateDownloadState$Downloading;->percentage:Ljava/lang/Integer;

    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getBytesDownloaded()J
    .locals 2

    .line 36
    iget-wide v0, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->bytesDownloaded:J

    return-wide v0
.end method

.method public final getPercentage()Ljava/lang/Integer;
    .locals 1

    .line 38
    iget-object v0, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->percentage:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getTotalBytes()J
    .locals 2

    .line 37
    iget-wide v0, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->totalBytes:J

    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    iget-wide v0, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->bytesDownloaded:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    mul-int/lit8 v1, v0, 0x1f

    iget-wide v2, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->totalBytes:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    add-int/2addr v1, v2

    mul-int/lit8 v0, v1, 0x1f

    iget-object v2, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->percentage:Ljava/lang/Integer;

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->percentage:Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_0
    add-int/2addr v0, v2

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    iget-wide v0, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->bytesDownloaded:J

    iget-wide v2, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->totalBytes:J

    iget-object v4, p0, Lcom/example/data/update/UpdateDownloadState$Downloading;->percentage:Ljava/lang/Integer;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Downloading(bytesDownloaded="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", totalBytes="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", percentage="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
