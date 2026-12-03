.class public final Lcom/example/update/UpdateGate;
.super Ljava/lang/Object;
.source "UpdateGate.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/example/update/UpdateGate$Release;
    }
.end annotation


# static fields
.field private static final API_URL:Ljava/lang/String; = "https://api.github.com/repos/videshkarmakar-hue/Sharod-Vromon/releases/latest"

.field private static final CHECK_THROTTLE_MS:J = 0x493e0L

.field private static final LOCK:Ljava/lang/Object;

.field private static final MAIN:Landroid/os/Handler;

.field private static final USER_AGENT:Ljava/lang/String; = "Sharod-Vromon-Updater"

.field private static activeDialog:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/AlertDialog;",
            ">;"
        }
    .end annotation
.end field

.field private static volatile fetching:Z

.field private static volatile lastCheckAt:J


# direct methods
.method static constructor <clinit>()V
    .registers 2

    .line 60
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/example/update/UpdateGate;->LOCK:Ljava/lang/Object;

    .line 61
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v0, Lcom/example/update/UpdateGate;->MAIN:Landroid/os/Handler;

    .line 63
    const/4 v0, 0x0

    sput-boolean v0, Lcom/example/update/UpdateGate;->fetching:Z

    .line 64
    const-wide/16 v0, 0x0

    sput-wide v0, Lcom/example/update/UpdateGate;->lastCheckAt:J

    .line 65
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/example/update/UpdateGate;->activeDialog:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 67
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 68
    return-void
.end method

.method static synthetic access$000()Lcom/example/update/UpdateGate$Release;
    .registers 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 53
    invoke-static {}, Lcom/example/update/UpdateGate;->fetchLatest()Lcom/example/update/UpdateGate$Release;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$100()Ljava/lang/Object;
    .registers 1

    .line 53
    sget-object v0, Lcom/example/update/UpdateGate;->LOCK:Ljava/lang/Object;

    return-object v0
.end method

.method static synthetic access$202(Z)Z
    .registers 1

    .line 53
    sput-boolean p0, Lcom/example/update/UpdateGate;->fetching:Z

    return p0
.end method

.method static synthetic access$300(Landroid/content/Context;)J
    .registers 3

    .line 53
    invoke-static {p0}, Lcom/example/update/UpdateGate;->installedVersionCode(Landroid/content/Context;)J

    move-result-wide v0

    return-wide v0
.end method

.method static synthetic access$400(Landroid/app/Activity;Lcom/example/update/UpdateGate$Release;)V
    .registers 2

    .line 53
    invoke-static {p0, p1}, Lcom/example/update/UpdateGate;->showDialog(Landroid/app/Activity;Lcom/example/update/UpdateGate$Release;)V

    return-void
.end method

.method static synthetic access$500()Landroid/os/Handler;
    .registers 1

    .line 53
    sget-object v0, Lcom/example/update/UpdateGate;->MAIN:Landroid/os/Handler;

    return-object v0
.end method

.method static synthetic access$600(Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;)V
    .registers 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 53
    invoke-static {p0, p1, p2, p3}, Lcom/example/update/UpdateGate;->download(Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;)V

    return-void
.end method

.method static synthetic access$700(Landroid/app/Activity;Ljava/io/File;)Ljava/lang/String;
    .registers 2

    .line 53
    invoke-static {p0, p1}, Lcom/example/update/UpdateGate;->validate(Landroid/app/Activity;Ljava/io/File;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$800(Landroid/app/Activity;)Z
    .registers 1

    .line 53
    invoke-static {p0}, Lcom/example/update/UpdateGate;->canInstall(Landroid/app/Activity;)Z

    move-result p0

    return p0
.end method

.method static synthetic access$900(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V
    .registers 4

    .line 53
    invoke-static {p0, p1, p2, p3}, Lcom/example/update/UpdateGate;->install(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V

    return-void
.end method

.method private static canInstall(Landroid/app/Activity;)Z
    .registers 4

    .line 573
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    const/4 v2, 0x1

    if-ge v0, v1, :cond_8

    .line 574
    return v2

    .line 577
    :cond_8
    :try_start_8
    invoke-virtual {p0}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/pm/PackageManager;->canRequestPackageInstalls()Z

    move-result p0
    :try_end_10
    .catchall {:try_start_8 .. :try_end_10} :catchall_11

    return p0

    .line 578
    :catchall_11
    move-exception p0

    .line 579
    return v2
.end method

.method public static check(Landroid/app/Activity;)V
    .registers 8

    .line 78
    if-eqz p0, :cond_58

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_9

    goto :goto_58

    .line 81
    :cond_9
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 82
    return-void

    .line 84
    :cond_10
    sget-object v0, Lcom/example/update/UpdateGate;->activeDialog:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlertDialog;

    .line 85
    if-eqz v0, :cond_21

    invoke-virtual {v0}, Landroid/app/AlertDialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_21

    .line 86
    return-void

    .line 88
    :cond_21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 89
    sget-object v2, Lcom/example/update/UpdateGate;->LOCK:Ljava/lang/Object;

    monitor-enter v2

    .line 90
    :try_start_28
    sget-boolean v3, Lcom/example/update/UpdateGate;->fetching:Z

    if-eqz v3, :cond_2e

    .line 91
    monitor-exit v2

    return-void

    .line 93
    :cond_2e
    sget-wide v3, Lcom/example/update/UpdateGate;->lastCheckAt:J

    sub-long v3, v0, v3

    const-wide/32 v5, 0x493e0

    cmp-long v3, v3, v5

    if-gez v3, :cond_3b

    .line 94
    monitor-exit v2

    return-void

    .line 96
    :cond_3b
    const/4 v3, 0x1

    sput-boolean v3, Lcom/example/update/UpdateGate;->fetching:Z

    .line 97
    sput-wide v0, Lcom/example/update/UpdateGate;->lastCheckAt:J

    .line 98
    monitor-exit v2
    :try_end_41
    .catchall {:try_start_28 .. :try_end_41} :catchall_55

    .line 100
    nop

    .line 101
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/example/update/UpdateGate$1;

    invoke-direct {v1, p0}, Lcom/example/update/UpdateGate$1;-><init>(Landroid/app/Activity;)V

    const-string p0, "update-gate-check"

    invoke-direct {v0, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 138
    invoke-virtual {v0, v3}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 139
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 140
    return-void

    .line 98
    :catchall_55
    move-exception p0

    :try_start_56
    monitor-exit v2
    :try_end_57
    .catchall {:try_start_56 .. :try_end_57} :catchall_55

    throw p0

    .line 79
    :cond_58
    :goto_58
    return-void
.end method

.method public static checkNow(Landroid/app/Activity;)V
    .registers 3

    .line 72
    const-wide/16 v0, 0x0

    sput-wide v0, Lcom/example/update/UpdateGate;->lastCheckAt:J

    .line 73
    invoke-static {p0}, Lcom/example/update/UpdateGate;->check(Landroid/app/Activity;)V

    .line 74
    return-void
.end method

.method private static download(Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;)V
    .registers 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 461
    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p0

    check-cast p0, Ljava/net/HttpURLConnection;

    .line 462
    const/16 v0, 0x3a98

    invoke-virtual {p0, v0}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    .line 463
    const v0, 0xea60

    invoke-virtual {p0, v0}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 464
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 465
    const-string v0, "User-Agent"

    const-string v1, "Sharod-Vromon-Updater"

    invoke-virtual {p0, v0, v1}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 467
    :try_start_21
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v0

    .line 468
    const/16 v1, 0xc8

    if-ne v0, v1, :cond_84

    .line 471
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getContentLengthLong()J

    move-result-wide v0

    .line 472
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    .line 473
    new-instance v3, Ljava/io/FileOutputStream;

    invoke-direct {v3, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_36
    .catchall {:try_start_21 .. :try_end_36} :catchall_a3

    .line 475
    const/16 p1, 0x4000

    :try_start_38
    new-array p1, p1, [B

    .line 476
    const-wide/16 v4, 0x0

    move-wide v6, v4

    .line 478
    :goto_3d
    invoke-virtual {v2, p1}, Ljava/io/InputStream;->read([B)I

    move-result v8

    const/4 v9, -0x1

    if-eq v8, v9, :cond_65

    .line 479
    const/4 v10, 0x0

    invoke-virtual {v3, p1, v10, v8}, Ljava/io/FileOutputStream;->write([BII)V

    .line 480
    int-to-long v10, v8

    add-long/2addr v6, v10

    .line 481
    cmp-long v8, v0, v4

    if-lez v8, :cond_59

    .line 482
    const-wide/16 v8, 0x64

    mul-long v10, v6, v8

    div-long/2addr v10, v0

    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v8

    long-to-int v9, v8

    goto :goto_5a

    .line 483
    :cond_59
    nop

    .line 484
    :goto_5a
    sget-object v8, Lcom/example/update/UpdateGate;->MAIN:Landroid/os/Handler;

    new-instance v10, Lcom/example/update/UpdateGate$3;

    invoke-direct {v10, v9, p2, p3}, Lcom/example/update/UpdateGate$3;-><init>(ILandroid/widget/ProgressBar;Landroid/widget/TextView;)V

    invoke-virtual {v8, v10}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 494
    goto :goto_3d

    .line 495
    :cond_65
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->flush()V
    :try_end_68
    .catchall {:try_start_38 .. :try_end_68} :catchall_78

    .line 498
    :try_start_68
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_6b
    .catch Ljava/io/IOException; {:try_start_68 .. :try_end_6b} :catch_6c
    .catchall {:try_start_68 .. :try_end_6b} :catchall_a3

    .line 501
    goto :goto_6d

    .line 499
    :catch_6c
    move-exception p1

    .line 503
    :goto_6d
    :try_start_6d
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_70
    .catch Ljava/io/IOException; {:try_start_6d .. :try_end_70} :catch_71
    .catchall {:try_start_6d .. :try_end_70} :catchall_a3

    .line 506
    goto :goto_73

    .line 504
    :catch_71
    move-exception p1

    .line 507
    nop

    .line 509
    :goto_73
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 510
    nop

    .line 511
    return-void

    .line 497
    :catchall_78
    move-exception p1

    .line 498
    :try_start_79
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_7c
    .catch Ljava/io/IOException; {:try_start_79 .. :try_end_7c} :catch_7d
    .catchall {:try_start_79 .. :try_end_7c} :catchall_a3

    .line 501
    goto :goto_7e

    .line 499
    :catch_7d
    move-exception p2

    .line 503
    :goto_7e
    :try_start_7e
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_81
    .catch Ljava/io/IOException; {:try_start_7e .. :try_end_81} :catch_82
    .catchall {:try_start_7e .. :try_end_81} :catchall_a3

    .line 506
    goto :goto_83

    .line 504
    :catch_82
    move-exception p2

    .line 507
    :goto_83
    :try_start_83
    throw p1

    .line 469
    :cond_84
    new-instance p1, Ljava/io/IOException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Download failed (HTTP "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string p3, ")."

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_a3
    .catchall {:try_start_83 .. :try_end_a3} :catchall_a3

    .line 509
    :catchall_a3
    move-exception p1

    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 510
    throw p1
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    .line 652
    int-to-float p1, p1

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, p0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method private static fetchLatest()Lcom/example/update/UpdateGate$Release;
    .registers 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 147
    const-string v0, ""

    new-instance v1, Ljava/net/URL;

    const-string v2, "https://api.github.com/repos/videshkarmakar-hue/Sharod-Vromon/releases/latest"

    invoke-direct {v1, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v1

    check-cast v1, Ljava/net/HttpURLConnection;

    .line 148
    const/16 v2, 0x2710

    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    .line 149
    const/16 v2, 0x3a98

    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 150
    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 151
    const-string v2, "Accept"

    const-string v3, "application/vnd.github+json"

    invoke-virtual {v1, v2, v3}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    const-string v2, "User-Agent"

    const-string v3, "Sharod-Vromon-Updater"

    invoke-virtual {v1, v2, v3}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    :try_start_2b
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v2

    .line 155
    const/16 v3, 0xc8

    if-ne v2, v3, :cond_8e

    .line 158
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    invoke-static {v2}, Lcom/example/update/UpdateGate;->readAll(Ljava/io/InputStream;)Ljava/lang/String;

    move-result-object v2

    .line 159
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 161
    const-string v2, "tag_name"

    invoke-virtual {v3, v2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    .line 162
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_5a

    .line 163
    const-string v2, "name"

    invoke-virtual {v3, v2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    .line 165
    :cond_5a
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4
    :try_end_5e
    .catchall {:try_start_2b .. :try_end_5e} :catchall_a7

    const/4 v5, 0x0

    if-nez v4, :cond_66

    .line 166
    nop

    .line 176
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 166
    return-object v5

    .line 168
    :cond_66
    :try_start_66
    const-string v4, "body"

    invoke-virtual {v3, v4, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 169
    invoke-static {v0, v2}, Lcom/example/update/UpdateGate;->parseVersionCode(Ljava/lang/String;Ljava/lang/String;)J

    move-result-wide v6
    :try_end_70
    .catchall {:try_start_66 .. :try_end_70} :catchall_a7

    .line 170
    const-wide/16 v8, 0x0

    cmp-long v0, v6, v8

    if-gtz v0, :cond_7b

    .line 171
    nop

    .line 176
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 171
    return-object v5

    .line 173
    :cond_7b
    :try_start_7b
    const-string v0, "assets"

    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    invoke-static {v0}, Lcom/example/update/UpdateGate;->pickApkUrl(Lorg/json/JSONArray;)Ljava/lang/String;

    move-result-object v0

    .line 174
    new-instance v3, Lcom/example/update/UpdateGate$Release;

    invoke-direct {v3, v2, v6, v7, v0}, Lcom/example/update/UpdateGate$Release;-><init>(Ljava/lang/String;JLjava/lang/String;)V
    :try_end_8a
    .catchall {:try_start_7b .. :try_end_8a} :catchall_a7

    .line 176
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 174
    return-object v3

    .line 156
    :cond_8e
    :try_start_8e
    new-instance v0, Ljava/io/IOException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "HTTP "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_a7
    .catchall {:try_start_8e .. :try_end_a7} :catchall_a7

    .line 176
    :catchall_a7
    move-exception v0

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 177
    throw v0
.end method

.method private static install(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V
    .registers 10

    .line 585
    const/4 v0, 0x1

    :try_start_1
    const-string v1, "androidx.core.content.FileProvider"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 586
    const-string v2, "getUriForFile"

    const-class v3, Landroid/content/Context;

    const-class v4, Ljava/lang/String;

    const-class v5, Ljava/io/File;

    filled-new-array {v3, v4, v5}, [Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 588
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 589
    invoke-virtual {p0}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ".fileprovider"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    filled-new-array {p0, v2, p1}, [Ljava/lang/Object;

    move-result-object p1

    .line 588
    const/4 v2, 0x0

    invoke-virtual {v1, v2, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/net/Uri;

    .line 591
    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.intent.action.VIEW"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 592
    const-string v2, "application/vnd.android.package-archive"

    invoke-virtual {v1, p1, v2}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 593
    invoke-virtual {v1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 594
    const/high16 p1, 0x10000000

    invoke-virtual {v1, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 595
    invoke-virtual {p0, v1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 597
    invoke-virtual {p3, v0}, Landroid/widget/Button;->setEnabled(Z)V

    .line 598
    const-string p0, "Install again"

    invoke-virtual {p3, p0}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 599
    const-string p0, "Complete the install in the system dialog to continue."

    invoke-virtual {p2, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_5d
    .catchall {:try_start_1 .. :try_end_5d} :catchall_5e

    .line 606
    goto :goto_a0

    .line 600
    :catchall_5e
    move-exception p0

    .line 601
    invoke-virtual {p3, v0}, Landroid/widget/Button;->setEnabled(Z)V

    .line 602
    const-string p1, "Retry install"

    invoke-virtual {p3, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 603
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    .line 604
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Could not open the installer"

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 605
    if-eqz p0, :cond_93

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p3

    if-nez p3, :cond_7f

    goto :goto_93

    :cond_7f
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, ": "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p3

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    goto :goto_95

    :cond_93
    :goto_93
    const-string p0, "."

    :goto_95
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 604
    invoke-virtual {p2, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 607
    :goto_a0
    return-void
.end method

.method private static installedVersionCode(Landroid/content/Context;)J
    .registers 3

    .line 615
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 616
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0

    .line 617
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_18

    invoke-virtual {p0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    move-result-wide v0

    goto :goto_1b

    :cond_18
    iget p0, p0, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_1a
    .catchall {:try_start_0 .. :try_end_1a} :catchall_1c

    int-to-long v0, p0

    :goto_1b
    return-wide v0

    .line 618
    :catchall_1c
    move-exception p0

    .line 619
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method private static installedVersionName(Landroid/content/Context;)Ljava/lang/String;
    .registers 3

    .line 625
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 626
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0

    .line 627
    iget-object v0, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    if-eqz v0, :cond_1c

    iget-object v0, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_1c

    .line 628
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_1b
    .catchall {:try_start_0 .. :try_end_1b} :catchall_1d

    return-object p0

    .line 632
    :cond_1c
    goto :goto_1e

    .line 630
    :catchall_1d
    move-exception p0

    .line 633
    :goto_1e
    const-string p0, "the current build"

    return-object p0
.end method

.method static synthetic lambda$showDialog$0(Landroid/content/DialogInterface;)V
    .registers 2

    .line 348
    new-instance p0, Ljava/lang/ref/WeakReference;

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object p0, Lcom/example/update/UpdateGate;->activeDialog:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method static synthetic lambda$showDialog$1(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .registers 3

    .line 359
    const/4 p0, 0x4

    if-ne p1, p0, :cond_b

    .line 360
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getAction()I

    move-result p0

    if-nez p0, :cond_b

    const/4 p0, 0x1

    goto :goto_c

    :cond_b
    const/4 p0, 0x0

    .line 359
    :goto_c
    return p0
.end method

.method static synthetic lambda$showDialog$2(Ljava/io/File;Landroid/app/Activity;Landroid/widget/TextView;Landroid/widget/Button;Landroid/app/AlertDialog;Lcom/example/update/UpdateGate$Release;Landroid/widget/ProgressBar;Landroid/view/View;)V
    .registers 14

    .line 369
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result p7

    if-eqz p7, :cond_2a

    invoke-virtual {p0}, Ljava/io/File;->length()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long p7, v0, v2

    if-lez p7, :cond_2a

    .line 370
    invoke-static {p1, p0}, Lcom/example/update/UpdateGate;->validate(Landroid/app/Activity;Ljava/io/File;)Ljava/lang/String;

    move-result-object p7

    .line 371
    if-nez p7, :cond_27

    .line 372
    invoke-static {p1}, Lcom/example/update/UpdateGate;->canInstall(Landroid/app/Activity;)Z

    move-result p5

    if-eqz p5, :cond_20

    .line 373
    invoke-static {p1, p0, p2, p3}, Lcom/example/update/UpdateGate;->install(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V

    goto :goto_26

    .line 375
    :cond_20
    invoke-static {p1}, Lcom/example/update/UpdateGate;->openInstallPermission(Landroid/app/Activity;)V

    .line 376
    invoke-static {p1, p4, p0, p2, p3}, Lcom/example/update/UpdateGate;->watchInstallPermission(Landroid/app/Activity;Landroid/app/AlertDialog;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V

    .line 378
    :goto_26
    return-void

    .line 381
    :cond_27
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    .line 383
    :cond_2a
    iget-object v1, p5, Lcom/example/update/UpdateGate$Release;->apkUrl:Ljava/lang/String;

    move-object v2, p0

    move-object v0, p1

    move-object v4, p2

    move-object v5, p3

    move-object v3, p6

    invoke-static/range {v0 .. v5}, Lcom/example/update/UpdateGate;->startDownload(Landroid/app/Activity;Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;Landroid/widget/Button;)V

    .line 384
    return-void
.end method

.method private static makeText(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;
    .registers 6

    .line 638
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 639
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 640
    const/4 p0, 0x2

    int-to-float p1, p2

    invoke-virtual {v0, p0, p1}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 641
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 642
    const-string p0, "sans-serif"

    invoke-static {p0, p4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 643
    return-object v0
.end method

.method private static openInstallPermission(Landroid/app/Activity;)V
    .registers 4

    .line 563
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.settings.MANAGE_UNKNOWN_APP_SOURCES"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 564
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "package:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {p0}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 565
    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_28
    .catchall {:try_start_0 .. :try_end_28} :catchall_29

    .line 569
    goto :goto_2a

    .line 566
    :catchall_29
    move-exception p0

    .line 570
    :goto_2a
    return-void
.end method

.method private static parseVersionCode(Ljava/lang/String;Ljava/lang/String;)J
    .registers 8

    .line 181
    nop

    .line 182
    const-string v0, "versionCode\\s*[:=]\\s*(\\d+)"

    const/4 v1, 0x2

    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    .line 183
    const-string v1, ""

    if-nez p0, :cond_d

    move-object p0, v1

    :cond_d
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    .line 184
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    move-result v0

    if-eqz v0, :cond_29

    .line 186
    const/4 v0, 0x1

    :try_start_18
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v2
    :try_end_20
    .catch Ljava/lang/NumberFormatException; {:try_start_18 .. :try_end_20} :catch_28

    .line 187
    const-wide/16 v4, 0x0

    cmp-long p0, v2, v4

    if-lez p0, :cond_27

    .line 188
    return-wide v2

    .line 192
    :cond_27
    goto :goto_29

    .line 190
    :catch_28
    move-exception p0

    .line 194
    :cond_29
    :goto_29
    const-string p0, "[^0-9]"

    invoke-virtual {p1, p0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 195
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    const-wide/16 v0, -0x1

    if-eqz p1, :cond_47

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    const/16 v2, 0x12

    if-le p1, v2, :cond_40

    goto :goto_47

    .line 199
    :cond_40
    :try_start_40
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide p0
    :try_end_44
    .catch Ljava/lang/NumberFormatException; {:try_start_40 .. :try_end_44} :catch_45

    return-wide p0

    .line 200
    :catch_45
    move-exception p0

    .line 201
    return-wide v0

    .line 196
    :cond_47
    :goto_47
    return-wide v0
.end method

.method private static pickApkUrl(Lorg/json/JSONArray;)Ljava/lang/String;
    .registers 7

    .line 206
    const/4 v0, 0x0

    if-nez p0, :cond_4

    .line 207
    return-object v0

    .line 209
    :cond_4
    nop

    .line 210
    const/4 v1, 0x0

    :goto_6
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-ge v1, v2, :cond_63

    .line 211
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v2

    .line 212
    if-nez v2, :cond_13

    .line 213
    goto :goto_60

    .line 215
    :cond_13
    const-string v3, "name"

    const-string v4, ""

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 216
    const-string v5, "browser_download_url"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 217
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    if-eqz v4, :cond_60

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_2e

    .line 218
    goto :goto_60

    .line 220
    :cond_2e
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v3

    .line 221
    const-string v4, ".apk"

    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_60

    const-string v4, "https://"

    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_43

    .line 222
    goto :goto_60

    .line 224
    :cond_43
    const-string v4, "unsigned"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_60

    const-string v4, "unaligned"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_54

    .line 225
    goto :goto_60

    .line 227
    :cond_54
    const-string v4, "signed"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_5d

    .line 228
    return-object v2

    .line 230
    :cond_5d
    if-nez v0, :cond_60

    .line 231
    move-object v0, v2

    .line 210
    :cond_60
    :goto_60
    add-int/lit8 v1, v1, 0x1

    goto :goto_6

    .line 234
    :cond_63
    return-object v0
.end method

.method private static readAll(Ljava/io/InputStream;)Ljava/lang/String;
    .registers 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 239
    :try_start_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 240
    const/16 v1, 0x2000

    new-array v1, v1, [B

    .line 242
    :goto_9
    invoke-virtual {p0, v1}, Ljava/io/InputStream;->read([B)I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_15

    .line 243
    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3, v2}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_9

    .line 245
    :cond_15
    const-string v1, "UTF-8"

    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_1b
    .catchall {:try_start_0 .. :try_end_1b} :catchall_21

    .line 248
    :try_start_1b
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_1e
    .catch Ljava/io/IOException; {:try_start_1b .. :try_end_1e} :catch_1f

    .line 251
    goto :goto_20

    .line 249
    :catch_1f
    move-exception p0

    .line 245
    :goto_20
    return-object v0

    .line 247
    :catchall_21
    move-exception v0

    .line 248
    :try_start_22
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_25
    .catch Ljava/io/IOException; {:try_start_22 .. :try_end_25} :catch_26

    .line 251
    goto :goto_27

    .line 249
    :catch_26
    move-exception p0

    .line 252
    :goto_27
    throw v0
.end method

.method private static showDialog(Landroid/app/Activity;Lcom/example/update/UpdateGate$Release;)V
    .registers 18

    .line 260
    move-object/from16 v2, p0

    invoke-virtual {v2}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    const/4 v3, 0x1

    if-ne v0, v1, :cond_15

    move v0, v3

    goto :goto_16

    :cond_15
    const/4 v0, 0x0

    .line 262
    :goto_16
    const/4 v1, -0x1

    if-eqz v0, :cond_1d

    const v5, -0xdedac6

    goto :goto_1e

    :cond_1d
    move v5, v1

    .line 263
    :goto_1e
    if-eqz v0, :cond_24

    const v6, -0x121006

    goto :goto_27

    :cond_24
    const v6, -0xdfdbc3

    .line 264
    :goto_27
    if-eqz v0, :cond_2d

    const v7, -0x635c40

    goto :goto_30

    :cond_2d
    const v7, -0x756f5a

    .line 265
    :goto_30
    if-eqz v0, :cond_36

    const v8, -0x706c01

    goto :goto_39

    :cond_36
    const v8, -0xa4a011

    .line 267
    :goto_39
    new-instance v9, Ljava/io/File;

    invoke-virtual {v2}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v10

    const-string v11, "updates"

    invoke-direct {v9, v10, v11}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 268
    invoke-virtual {v9}, Ljava/io/File;->exists()Z

    move-result v10

    if-nez v10, :cond_4d

    .line 269
    invoke-virtual {v9}, Ljava/io/File;->mkdirs()Z

    .line 271
    :cond_4d
    new-instance v10, Ljava/io/File;

    const-string v11, "update.apk"

    invoke-direct {v10, v9, v11}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 273
    new-instance v9, Landroid/widget/FrameLayout;

    invoke-direct {v9, v2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 274
    const/16 v11, 0x12

    invoke-static {v2, v11}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v12

    invoke-static {v2, v11}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v13

    invoke-static {v2, v11}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v14

    invoke-static {v2, v11}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v15

    invoke-virtual {v9, v12, v13, v14, v15}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 276
    new-instance v12, Landroid/widget/LinearLayout;

    invoke-direct {v12, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 277
    invoke-virtual {v12, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 278
    const/16 v13, 0x16

    invoke-static {v2, v13}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v14

    invoke-static {v2, v13}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v15

    invoke-static {v2, v13}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v11

    const/16 v4, 0x14

    invoke-static {v2, v4}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-virtual {v12, v14, v15, v11, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 279
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v4}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 280
    invoke-virtual {v4, v5}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 281
    const/16 v5, 0x18

    invoke-static {v2, v5}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v4, v5}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 282
    invoke-virtual {v12, v4}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 283
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x2

    invoke-direct {v4, v1, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v9, v12, v4}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 286
    const-string v4, "UPDATE AVAILABLE"

    const/16 v11, 0xa

    invoke-static {v2, v4, v11, v8, v3}, Lcom/example/update/UpdateGate;->makeText(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v4

    .line 287
    const v14, 0x3e3851ec    # 0.18f

    invoke-virtual {v4, v14}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 288
    invoke-static {}, Lcom/example/update/UpdateGate;->wrap()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v14

    invoke-virtual {v12, v4, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 290
    const-string v4, "Update required"

    invoke-static {v2, v4, v13, v6, v3}, Lcom/example/update/UpdateGate;->makeText(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v3

    .line 291
    const/16 v4, 0x9

    invoke-static {v2, v4}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-static {v2, v4}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v4

    const/4 v13, 0x0

    invoke-virtual {v3, v13, v6, v13, v4}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 292
    invoke-static {}, Lcom/example/update/UpdateGate;->wrap()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v12, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 294
    invoke-static {v2}, Lcom/example/update/UpdateGate;->installedVersionName(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    .line 295
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Version "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    move-object/from16 v6, p1

    iget-object v13, v6, Lcom/example/update/UpdateGate$Release;->versionName:Ljava/lang/String;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v13, " is ready. You are on "

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, ". Install it now to keep using the app."

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/16 v4, 0xd

    const/4 v13, 0x0

    invoke-static {v2, v3, v4, v7, v13}, Lcom/example/update/UpdateGate;->makeText(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v3

    .line 299
    const/4 v4, 0x3

    invoke-static {v2, v4}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v13

    int-to-float v13, v13

    const/high16 v14, 0x3f800000    # 1.0f

    invoke-virtual {v3, v13, v14}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 300
    invoke-static {}, Lcom/example/update/UpdateGate;->wrap()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v13

    invoke-virtual {v12, v3, v13}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 302
    new-instance v3, Landroid/widget/ProgressBar;

    const/4 v13, 0x0

    const v14, 0x1010078

    invoke-direct {v3, v2, v13, v14}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 304
    const/16 v13, 0x64

    invoke-virtual {v3, v13}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 305
    const/4 v13, 0x0

    invoke-virtual {v3, v13}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 306
    const/16 v13, 0x8

    invoke-virtual {v3, v13}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 308
    :try_start_136
    invoke-static {v8}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v14

    invoke-virtual {v3, v14}, Landroid/widget/ProgressBar;->setProgressTintList(Landroid/content/res/ColorStateList;)V

    .line 309
    nop

    .line 310
    if-eqz v0, :cond_144

    const v0, -0xd1ccb0

    goto :goto_147

    :cond_144
    const v0, -0x19180e

    :goto_147
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 309
    invoke-virtual {v3, v0}, Landroid/widget/ProgressBar;->setProgressBackgroundTintList(Landroid/content/res/ColorStateList;)V
    :try_end_14e
    .catchall {:try_start_136 .. :try_end_14e} :catchall_14f

    goto :goto_150

    .line 311
    :catchall_14f
    move-exception v0

    :goto_150
    nop

    .line 312
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 313
    const/4 v14, 0x4

    invoke-static {v2, v14}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v14

    invoke-direct {v0, v1, v14}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 314
    const/16 v14, 0x12

    invoke-static {v2, v14}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v15

    iput v15, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 315
    invoke-virtual {v12, v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 317
    const-string v0, ""

    const/16 v14, 0xc

    const/4 v15, 0x0

    invoke-static {v2, v0, v14, v7, v15}, Lcom/example/update/UpdateGate;->makeText(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v0

    .line 318
    invoke-virtual {v0, v13}, Landroid/widget/TextView;->setVisibility(I)V

    .line 319
    invoke-static {}, Lcom/example/update/UpdateGate;->wrap()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    .line 320
    invoke-static {v2, v11}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v11

    iput v11, v7, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 321
    invoke-virtual {v12, v0, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 323
    new-instance v7, Landroid/widget/Button;

    invoke-direct {v7, v2}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 324
    const-string v11, "Update now"

    invoke-virtual {v7, v11}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 325
    invoke-virtual {v7, v1}, Landroid/widget/Button;->setTextColor(I)V

    .line 326
    const/4 v11, 0x2

    const/high16 v13, 0x41600000    # 14.0f

    invoke-virtual {v7, v11, v13}, Landroid/widget/Button;->setTextSize(IF)V

    .line 327
    const-string v11, "sans-serif-medium"

    const/4 v13, 0x0

    invoke-static {v11, v13}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v11

    invoke-virtual {v7, v11}, Landroid/widget/Button;->setTypeface(Landroid/graphics/Typeface;)V

    .line 328
    invoke-virtual {v7, v13}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 329
    const v11, 0x3c23d70a    # 0.01f

    invoke-virtual {v7, v11}, Landroid/widget/Button;->setLetterSpacing(F)V

    .line 330
    invoke-virtual {v7, v13}, Landroid/widget/Button;->setMinHeight(I)V

    .line 331
    invoke-virtual {v7, v13}, Landroid/widget/Button;->setMinimumHeight(I)V

    .line 332
    const/16 v14, 0x12

    invoke-static {v2, v14}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v11

    const/16 v13, 0xf

    invoke-static {v2, v13}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v15

    invoke-static {v2, v14}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v14

    invoke-static {v2, v13}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v13

    invoke-virtual {v7, v11, v15, v14, v13}, Landroid/widget/Button;->setPadding(IIII)V

    .line 333
    new-instance v11, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v11}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 334
    invoke-virtual {v11, v8}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 335
    const/16 v8, 0x10

    invoke-static {v2, v8}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v13

    int-to-float v13, v13

    invoke-virtual {v11, v13}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 336
    invoke-virtual {v7, v11}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 337
    new-instance v11, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v11, v1, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 340
    invoke-static {v2, v8}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v8

    iput v8, v11, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 341
    invoke-virtual {v12, v7, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 343
    new-instance v8, Landroid/app/AlertDialog$Builder;

    invoke-direct {v8, v2}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 344
    invoke-virtual {v8, v9}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v8

    .line 345
    const/4 v13, 0x0

    invoke-virtual {v8, v13}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v8

    .line 346
    invoke-virtual {v8}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v8

    .line 347
    invoke-virtual {v8, v13}, Landroid/app/AlertDialog;->setCanceledOnTouchOutside(Z)V

    .line 348
    new-instance v9, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda0;

    invoke-direct {v9}, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda0;-><init>()V

    invoke-virtual {v8, v9}, Landroid/app/AlertDialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 349
    invoke-virtual {v8}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v9

    if-eqz v9, :cond_22b

    .line 350
    invoke-virtual {v8}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v9

    new-instance v11, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v11, v13}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v9, v11}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 351
    invoke-virtual {v8}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v9

    const/high16 v11, 0x3f000000    # 0.5f

    invoke-virtual {v9, v11}, Landroid/view/Window;->setDimAmount(F)V

    .line 352
    invoke-virtual {v8}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v9

    invoke-virtual {v9, v1, v5}, Landroid/view/Window;->setLayout(II)V

    .line 354
    invoke-virtual {v8}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 358
    :cond_22b
    new-instance v1, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda1;

    invoke-direct {v1}, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda1;-><init>()V

    invoke-virtual {v8, v1}, Landroid/app/AlertDialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 362
    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, v8}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v1, Lcom/example/update/UpdateGate;->activeDialog:Ljava/lang/ref/WeakReference;

    .line 365
    const-wide/16 v4, 0x0

    sput-wide v4, Lcom/example/update/UpdateGate;->lastCheckAt:J

    .line 366
    invoke-virtual {v8}, Landroid/app/AlertDialog;->show()V

    .line 368
    move-object v4, v7

    move-object v7, v3

    move-object v3, v0

    new-instance v0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;

    move-object v5, v8

    move-object v1, v10

    invoke-direct/range {v0 .. v7}, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;-><init>(Ljava/io/File;Landroid/app/Activity;Landroid/widget/TextView;Landroid/widget/Button;Landroid/app/AlertDialog;Lcom/example/update/UpdateGate$Release;Landroid/widget/ProgressBar;)V

    invoke-virtual {v4, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 385
    return-void
.end method

.method private static startDownload(Landroid/app/Activity;Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;Landroid/widget/Button;)V
    .registers 16

    .line 390
    const/4 v0, 0x0

    invoke-virtual {p5, v0}, Landroid/widget/Button;->setEnabled(Z)V

    .line 391
    const-string v1, "Downloading..."

    invoke-virtual {p5, v1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 392
    invoke-virtual {p3, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 393
    const/4 v1, 0x1

    invoke-virtual {p3, v1}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    .line 394
    invoke-virtual {p4, v0}, Landroid/widget/TextView;->setVisibility(I)V

    .line 395
    const-string v0, "Starting download..."

    invoke-virtual {p4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 397
    new-instance v4, Ljava/io/File;

    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v0

    const-string v2, "update.apk.part"

    invoke-direct {v4, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 398
    new-instance v0, Ljava/lang/Thread;

    new-instance v2, Lcom/example/update/UpdateGate$2;

    move-object v8, p0

    move-object v3, p1

    move-object v7, p2

    move-object v5, p3

    move-object v6, p4

    move-object v9, p5

    invoke-direct/range {v2 .. v9}, Lcom/example/update/UpdateGate$2;-><init>(Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;Ljava/io/File;Landroid/app/Activity;Landroid/widget/Button;)V

    const-string p0, "update-gate-download"

    invoke-direct {v0, v2, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 455
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 456
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 457
    return-void
.end method

.method private static validate(Landroid/app/Activity;Ljava/io/File;)Ljava/lang/String;
    .registers 6

    .line 514
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_4d

    invoke-virtual {p1}, Ljava/io/File;->length()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_11

    goto :goto_4d

    .line 517
    :cond_11
    invoke-virtual {p0}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 518
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getPackageArchiveInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p1

    .line 519
    if-nez p1, :cond_23

    .line 520
    const-string p0, "The downloaded update file is not a valid APK."

    return-object p0

    .line 522
    :cond_23
    invoke-virtual {p0}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p1, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_32

    .line 523
    const-string p0, "The downloaded update belongs to a different app."

    return-object p0

    .line 525
    :cond_32
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_3d

    .line 526
    invoke-virtual {p1}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    move-result-wide v0

    goto :goto_40

    .line 527
    :cond_3d
    iget p1, p1, Landroid/content/pm/PackageInfo;->versionCode:I

    int-to-long v0, p1

    .line 528
    :goto_40
    invoke-static {p0}, Lcom/example/update/UpdateGate;->installedVersionCode(Landroid/content/Context;)J

    move-result-wide p0

    cmp-long p0, v0, p0

    if-gtz p0, :cond_4b

    .line 529
    const-string p0, "The downloaded build is not newer than the installed app."

    return-object p0

    .line 531
    :cond_4b
    const/4 p0, 0x0

    return-object p0

    .line 515
    :cond_4d
    :goto_4d
    const-string p0, "The downloaded update file is empty."

    return-object p0
.end method

.method private static watchInstallPermission(Landroid/app/Activity;Landroid/app/AlertDialog;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V
    .registers 13

    .line 537
    new-instance v7, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {v7, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 538
    const/4 v0, 0x0

    filled-new-array {v0}, [I

    move-result-object v6

    .line 539
    new-instance v0, Lcom/example/update/UpdateGate$4;

    move-object v2, p0

    move-object v1, p1

    move-object v5, p2

    move-object v4, p3

    move-object v3, p4

    invoke-direct/range {v0 .. v7}, Lcom/example/update/UpdateGate$4;-><init>(Landroid/app/AlertDialog;Landroid/app/Activity;Landroid/widget/Button;Landroid/widget/TextView;Ljava/io/File;[ILandroid/os/Handler;)V

    .line 558
    const-wide/16 p0, 0x320

    invoke-virtual {v7, v0, p0, p1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 559
    return-void
.end method

.method private static wrap()Landroid/widget/LinearLayout$LayoutParams;
    .registers 3

    .line 647
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    return-object v0
.end method
