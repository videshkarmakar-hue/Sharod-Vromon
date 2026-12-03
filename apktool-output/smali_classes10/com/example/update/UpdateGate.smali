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

    .line 59
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/example/update/UpdateGate;->LOCK:Ljava/lang/Object;

    .line 60
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v0, Lcom/example/update/UpdateGate;->MAIN:Landroid/os/Handler;

    .line 62
    const/4 v0, 0x0

    sput-boolean v0, Lcom/example/update/UpdateGate;->fetching:Z

    .line 63
    const-wide/16 v0, 0x0

    sput-wide v0, Lcom/example/update/UpdateGate;->lastCheckAt:J

    .line 64
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/example/update/UpdateGate;->activeDialog:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 66
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 67
    return-void
.end method

.method static synthetic access$000()Lcom/example/update/UpdateGate$Release;
    .registers 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 52
    invoke-static {}, Lcom/example/update/UpdateGate;->fetchLatest()Lcom/example/update/UpdateGate$Release;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$100()Ljava/lang/Object;
    .registers 1

    .line 52
    sget-object v0, Lcom/example/update/UpdateGate;->LOCK:Ljava/lang/Object;

    return-object v0
.end method

.method static synthetic access$202(Z)Z
    .registers 1

    .line 52
    sput-boolean p0, Lcom/example/update/UpdateGate;->fetching:Z

    return p0
.end method

.method static synthetic access$300(Landroid/content/Context;)J
    .registers 3

    .line 52
    invoke-static {p0}, Lcom/example/update/UpdateGate;->installedVersionCode(Landroid/content/Context;)J

    move-result-wide v0

    return-wide v0
.end method

.method static synthetic access$400(Landroid/app/Activity;Lcom/example/update/UpdateGate$Release;)V
    .registers 2

    .line 52
    invoke-static {p0, p1}, Lcom/example/update/UpdateGate;->showDialog(Landroid/app/Activity;Lcom/example/update/UpdateGate$Release;)V

    return-void
.end method

.method static synthetic access$500()Landroid/os/Handler;
    .registers 1

    .line 52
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

    .line 52
    invoke-static {p0, p1, p2, p3}, Lcom/example/update/UpdateGate;->download(Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;)V

    return-void
.end method

.method static synthetic access$700(Landroid/app/Activity;Ljava/io/File;)Ljava/lang/String;
    .registers 2

    .line 52
    invoke-static {p0, p1}, Lcom/example/update/UpdateGate;->validate(Landroid/app/Activity;Ljava/io/File;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$800(Landroid/app/Activity;)Z
    .registers 1

    .line 52
    invoke-static {p0}, Lcom/example/update/UpdateGate;->canInstall(Landroid/app/Activity;)Z

    move-result p0

    return p0
.end method

.method static synthetic access$900(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V
    .registers 4

    .line 52
    invoke-static {p0, p1, p2, p3}, Lcom/example/update/UpdateGate;->install(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V

    return-void
.end method

.method private static canInstall(Landroid/app/Activity;)Z
    .registers 4

    .line 555
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    const/4 v2, 0x1

    if-ge v0, v1, :cond_8

    .line 556
    return v2

    .line 559
    :cond_8
    :try_start_8
    invoke-virtual {p0}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/pm/PackageManager;->canRequestPackageInstalls()Z

    move-result p0
    :try_end_10
    .catchall {:try_start_8 .. :try_end_10} :catchall_11

    return p0

    .line 560
    :catchall_11
    move-exception p0

    .line 561
    return v2
.end method

.method public static check(Landroid/app/Activity;)V
    .registers 8

    .line 71
    if-eqz p0, :cond_58

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_9

    goto :goto_58

    .line 74
    :cond_9
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 75
    return-void

    .line 77
    :cond_10
    sget-object v0, Lcom/example/update/UpdateGate;->activeDialog:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlertDialog;

    .line 78
    if-eqz v0, :cond_21

    invoke-virtual {v0}, Landroid/app/AlertDialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_21

    .line 79
    return-void

    .line 81
    :cond_21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 82
    sget-object v2, Lcom/example/update/UpdateGate;->LOCK:Ljava/lang/Object;

    monitor-enter v2

    .line 83
    :try_start_28
    sget-boolean v3, Lcom/example/update/UpdateGate;->fetching:Z

    if-eqz v3, :cond_2e

    .line 84
    monitor-exit v2

    return-void

    .line 86
    :cond_2e
    sget-wide v3, Lcom/example/update/UpdateGate;->lastCheckAt:J

    sub-long v3, v0, v3

    const-wide/32 v5, 0x493e0

    cmp-long v3, v3, v5

    if-gez v3, :cond_3b

    .line 87
    monitor-exit v2

    return-void

    .line 89
    :cond_3b
    const/4 v3, 0x1

    sput-boolean v3, Lcom/example/update/UpdateGate;->fetching:Z

    .line 90
    sput-wide v0, Lcom/example/update/UpdateGate;->lastCheckAt:J

    .line 91
    monitor-exit v2
    :try_end_41
    .catchall {:try_start_28 .. :try_end_41} :catchall_55

    .line 93
    nop

    .line 94
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/example/update/UpdateGate$1;

    invoke-direct {v1, p0}, Lcom/example/update/UpdateGate$1;-><init>(Landroid/app/Activity;)V

    const-string p0, "update-gate-check"

    invoke-direct {v0, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 131
    invoke-virtual {v0, v3}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 132
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 133
    return-void

    .line 91
    :catchall_55
    move-exception p0

    :try_start_56
    monitor-exit v2
    :try_end_57
    .catchall {:try_start_56 .. :try_end_57} :catchall_55

    throw p0

    .line 72
    :cond_58
    :goto_58
    return-void
.end method

.method private static download(Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;)V
    .registers 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 443
    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p0

    check-cast p0, Ljava/net/HttpURLConnection;

    .line 444
    const/16 v0, 0x3a98

    invoke-virtual {p0, v0}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    .line 445
    const v0, 0xea60

    invoke-virtual {p0, v0}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 446
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 447
    const-string v0, "User-Agent"

    const-string v1, "Sharod-Vromon-Updater"

    invoke-virtual {p0, v0, v1}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 449
    :try_start_21
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v0

    .line 450
    const/16 v1, 0xc8

    if-ne v0, v1, :cond_84

    .line 453
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getContentLengthLong()J

    move-result-wide v0

    .line 454
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    .line 455
    new-instance v3, Ljava/io/FileOutputStream;

    invoke-direct {v3, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_36
    .catchall {:try_start_21 .. :try_end_36} :catchall_a3

    .line 457
    const/16 p1, 0x4000

    :try_start_38
    new-array p1, p1, [B

    .line 458
    const-wide/16 v4, 0x0

    move-wide v6, v4

    .line 460
    :goto_3d
    invoke-virtual {v2, p1}, Ljava/io/InputStream;->read([B)I

    move-result v8

    const/4 v9, -0x1

    if-eq v8, v9, :cond_65

    .line 461
    const/4 v10, 0x0

    invoke-virtual {v3, p1, v10, v8}, Ljava/io/FileOutputStream;->write([BII)V

    .line 462
    int-to-long v10, v8

    add-long/2addr v6, v10

    .line 463
    cmp-long v8, v0, v4

    if-lez v8, :cond_59

    .line 464
    const-wide/16 v8, 0x64

    mul-long v10, v6, v8

    div-long/2addr v10, v0

    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v8

    long-to-int v9, v8

    goto :goto_5a

    .line 465
    :cond_59
    nop

    .line 466
    :goto_5a
    sget-object v8, Lcom/example/update/UpdateGate;->MAIN:Landroid/os/Handler;

    new-instance v10, Lcom/example/update/UpdateGate$3;

    invoke-direct {v10, v9, p2, p3}, Lcom/example/update/UpdateGate$3;-><init>(ILandroid/widget/ProgressBar;Landroid/widget/TextView;)V

    invoke-virtual {v8, v10}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 476
    goto :goto_3d

    .line 477
    :cond_65
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->flush()V
    :try_end_68
    .catchall {:try_start_38 .. :try_end_68} :catchall_78

    .line 480
    :try_start_68
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_6b
    .catch Ljava/io/IOException; {:try_start_68 .. :try_end_6b} :catch_6c
    .catchall {:try_start_68 .. :try_end_6b} :catchall_a3

    .line 483
    goto :goto_6d

    .line 481
    :catch_6c
    move-exception p1

    .line 485
    :goto_6d
    :try_start_6d
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_70
    .catch Ljava/io/IOException; {:try_start_6d .. :try_end_70} :catch_71
    .catchall {:try_start_6d .. :try_end_70} :catchall_a3

    .line 488
    goto :goto_73

    .line 486
    :catch_71
    move-exception p1

    .line 489
    nop

    .line 491
    :goto_73
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 492
    nop

    .line 493
    return-void

    .line 479
    :catchall_78
    move-exception p1

    .line 480
    :try_start_79
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_7c
    .catch Ljava/io/IOException; {:try_start_79 .. :try_end_7c} :catch_7d
    .catchall {:try_start_79 .. :try_end_7c} :catchall_a3

    .line 483
    goto :goto_7e

    .line 481
    :catch_7d
    move-exception p2

    .line 485
    :goto_7e
    :try_start_7e
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_81
    .catch Ljava/io/IOException; {:try_start_7e .. :try_end_81} :catch_82
    .catchall {:try_start_7e .. :try_end_81} :catchall_a3

    .line 488
    goto :goto_83

    .line 486
    :catch_82
    move-exception p2

    .line 489
    :goto_83
    :try_start_83
    throw p1

    .line 451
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

    .line 491
    :catchall_a3
    move-exception p1

    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 492
    throw p1
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    .line 634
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

    .line 140
    const-string v0, ""

    new-instance v1, Ljava/net/URL;

    const-string v2, "https://api.github.com/repos/videshkarmakar-hue/Sharod-Vromon/releases/latest"

    invoke-direct {v1, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v1

    check-cast v1, Ljava/net/HttpURLConnection;

    .line 141
    const/16 v2, 0x2710

    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    .line 142
    const/16 v2, 0x3a98

    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 143
    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 144
    const-string v2, "Accept"

    const-string v3, "application/vnd.github+json"

    invoke-virtual {v1, v2, v3}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    const-string v2, "User-Agent"

    const-string v3, "Sharod-Vromon-Updater"

    invoke-virtual {v1, v2, v3}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 147
    :try_start_2b
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v2

    .line 148
    const/16 v3, 0xc8

    if-ne v2, v3, :cond_8e

    .line 151
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    invoke-static {v2}, Lcom/example/update/UpdateGate;->readAll(Ljava/io/InputStream;)Ljava/lang/String;

    move-result-object v2

    .line 152
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 154
    const-string v2, "tag_name"

    invoke-virtual {v3, v2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    .line 155
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_5a

    .line 156
    const-string v2, "name"

    invoke-virtual {v3, v2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    .line 158
    :cond_5a
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4
    :try_end_5e
    .catchall {:try_start_2b .. :try_end_5e} :catchall_a7

    const/4 v5, 0x0

    if-nez v4, :cond_66

    .line 159
    nop

    .line 169
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 159
    return-object v5

    .line 161
    :cond_66
    :try_start_66
    const-string v4, "body"

    invoke-virtual {v3, v4, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 162
    invoke-static {v0, v2}, Lcom/example/update/UpdateGate;->parseVersionCode(Ljava/lang/String;Ljava/lang/String;)J

    move-result-wide v6
    :try_end_70
    .catchall {:try_start_66 .. :try_end_70} :catchall_a7

    .line 163
    const-wide/16 v8, 0x0

    cmp-long v0, v6, v8

    if-gtz v0, :cond_7b

    .line 164
    nop

    .line 169
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 164
    return-object v5

    .line 166
    :cond_7b
    :try_start_7b
    const-string v0, "assets"

    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    invoke-static {v0}, Lcom/example/update/UpdateGate;->pickApkUrl(Lorg/json/JSONArray;)Ljava/lang/String;

    move-result-object v0

    .line 167
    new-instance v3, Lcom/example/update/UpdateGate$Release;

    invoke-direct {v3, v2, v6, v7, v0}, Lcom/example/update/UpdateGate$Release;-><init>(Ljava/lang/String;JLjava/lang/String;)V
    :try_end_8a
    .catchall {:try_start_7b .. :try_end_8a} :catchall_a7

    .line 169
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 167
    return-object v3

    .line 149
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

    .line 169
    :catchall_a7
    move-exception v0

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 170
    throw v0
.end method

.method private static install(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V
    .registers 10

    .line 567
    const/4 v0, 0x1

    :try_start_1
    const-string v1, "androidx.core.content.FileProvider"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 568
    const-string v2, "getUriForFile"

    const-class v3, Landroid/content/Context;

    const-class v4, Ljava/lang/String;

    const-class v5, Ljava/io/File;

    filled-new-array {v3, v4, v5}, [Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 570
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 571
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

    .line 570
    const/4 v2, 0x0

    invoke-virtual {v1, v2, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/net/Uri;

    .line 573
    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.intent.action.VIEW"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 574
    const-string v2, "application/vnd.android.package-archive"

    invoke-virtual {v1, p1, v2}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 575
    invoke-virtual {v1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 576
    const/high16 p1, 0x10000000

    invoke-virtual {v1, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 577
    invoke-virtual {p0, v1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 579
    invoke-virtual {p3, v0}, Landroid/widget/Button;->setEnabled(Z)V

    .line 580
    const-string p0, "INSTALL AGAIN"

    invoke-virtual {p3, p0}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 581
    const-string p0, "Complete the install in the system dialog to continue."

    invoke-virtual {p2, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_5d
    .catchall {:try_start_1 .. :try_end_5d} :catchall_5e

    .line 588
    goto :goto_a0

    .line 582
    :catchall_5e
    move-exception p0

    .line 583
    invoke-virtual {p3, v0}, Landroid/widget/Button;->setEnabled(Z)V

    .line 584
    const-string p1, "RETRY INSTALL"

    invoke-virtual {p3, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 585
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    .line 586
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Could not open the installer"

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 587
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

    .line 586
    invoke-virtual {p2, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 589
    :goto_a0
    return-void
.end method

.method private static installedVersionCode(Landroid/content/Context;)J
    .registers 3

    .line 597
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 598
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0

    .line 599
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

    .line 600
    :catchall_1c
    move-exception p0

    .line 601
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method private static installedVersionName(Landroid/content/Context;)Ljava/lang/String;
    .registers 3

    .line 607
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 608
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0

    .line 609
    iget-object v0, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    if-eqz v0, :cond_1c

    iget-object v0, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_1c

    .line 610
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_1b
    .catchall {:try_start_0 .. :try_end_1b} :catchall_1d

    return-object p0

    .line 614
    :cond_1c
    goto :goto_1e

    .line 612
    :catchall_1d
    move-exception p0

    .line 615
    :goto_1e
    const-string p0, "the current build"

    return-object p0
.end method

.method static synthetic lambda$showDialog$0(Landroid/content/DialogInterface;)V
    .registers 2

    .line 331
    new-instance p0, Ljava/lang/ref/WeakReference;

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object p0, Lcom/example/update/UpdateGate;->activeDialog:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method static synthetic lambda$showDialog$1(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .registers 3

    .line 341
    const/4 p0, 0x4

    if-ne p1, p0, :cond_b

    .line 342
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getAction()I

    move-result p0

    if-nez p0, :cond_b

    const/4 p0, 0x1

    goto :goto_c

    :cond_b
    const/4 p0, 0x0

    .line 341
    :goto_c
    return p0
.end method

.method static synthetic lambda$showDialog$2(Ljava/io/File;Landroid/app/Activity;Landroid/widget/TextView;Landroid/widget/Button;Landroid/app/AlertDialog;Lcom/example/update/UpdateGate$Release;Landroid/widget/ProgressBar;Landroid/view/View;)V
    .registers 14

    .line 351
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result p7

    if-eqz p7, :cond_2a

    invoke-virtual {p0}, Ljava/io/File;->length()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long p7, v0, v2

    if-lez p7, :cond_2a

    .line 352
    invoke-static {p1, p0}, Lcom/example/update/UpdateGate;->validate(Landroid/app/Activity;Ljava/io/File;)Ljava/lang/String;

    move-result-object p7

    .line 353
    if-nez p7, :cond_27

    .line 354
    invoke-static {p1}, Lcom/example/update/UpdateGate;->canInstall(Landroid/app/Activity;)Z

    move-result p5

    if-eqz p5, :cond_20

    .line 355
    invoke-static {p1, p0, p2, p3}, Lcom/example/update/UpdateGate;->install(Landroid/app/Activity;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V

    goto :goto_26

    .line 357
    :cond_20
    invoke-static {p1}, Lcom/example/update/UpdateGate;->openInstallPermission(Landroid/app/Activity;)V

    .line 358
    invoke-static {p1, p4, p0, p2, p3}, Lcom/example/update/UpdateGate;->watchInstallPermission(Landroid/app/Activity;Landroid/app/AlertDialog;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V

    .line 360
    :goto_26
    return-void

    .line 363
    :cond_27
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    .line 365
    :cond_2a
    iget-object v1, p5, Lcom/example/update/UpdateGate$Release;->apkUrl:Ljava/lang/String;

    move-object v2, p0

    move-object v0, p1

    move-object v4, p2

    move-object v5, p3

    move-object v3, p6

    invoke-static/range {v0 .. v5}, Lcom/example/update/UpdateGate;->startDownload(Landroid/app/Activity;Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;Landroid/widget/Button;)V

    .line 366
    return-void
.end method

.method private static makeText(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;
    .registers 6

    .line 620
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 621
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 622
    const/4 p0, 0x2

    int-to-float p1, p2

    invoke-virtual {v0, p0, p1}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 623
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 624
    const-string p0, "sans-serif"

    invoke-static {p0, p4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 625
    return-object v0
.end method

.method private static openInstallPermission(Landroid/app/Activity;)V
    .registers 4

    .line 545
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.settings.MANAGE_UNKNOWN_APP_SOURCES"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 546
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

    .line 547
    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_28
    .catchall {:try_start_0 .. :try_end_28} :catchall_29

    .line 551
    goto :goto_2a

    .line 548
    :catchall_29
    move-exception p0

    .line 552
    :goto_2a
    return-void
.end method

.method private static parseVersionCode(Ljava/lang/String;Ljava/lang/String;)J
    .registers 8

    .line 174
    nop

    .line 175
    const-string v0, "versionCode\\s*[:=]\\s*(\\d+)"

    const/4 v1, 0x2

    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    .line 176
    const-string v1, ""

    if-nez p0, :cond_d

    move-object p0, v1

    :cond_d
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    .line 177
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    move-result v0

    if-eqz v0, :cond_29

    .line 179
    const/4 v0, 0x1

    :try_start_18
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v2
    :try_end_20
    .catch Ljava/lang/NumberFormatException; {:try_start_18 .. :try_end_20} :catch_28

    .line 180
    const-wide/16 v4, 0x0

    cmp-long p0, v2, v4

    if-lez p0, :cond_27

    .line 181
    return-wide v2

    .line 185
    :cond_27
    goto :goto_29

    .line 183
    :catch_28
    move-exception p0

    .line 187
    :cond_29
    :goto_29
    const-string p0, "[^0-9]"

    invoke-virtual {p1, p0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 188
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    const-wide/16 v0, -0x1

    if-eqz p1, :cond_47

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    const/16 v2, 0x12

    if-le p1, v2, :cond_40

    goto :goto_47

    .line 192
    :cond_40
    :try_start_40
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide p0
    :try_end_44
    .catch Ljava/lang/NumberFormatException; {:try_start_40 .. :try_end_44} :catch_45

    return-wide p0

    .line 193
    :catch_45
    move-exception p0

    .line 194
    return-wide v0

    .line 189
    :cond_47
    :goto_47
    return-wide v0
.end method

.method private static pickApkUrl(Lorg/json/JSONArray;)Ljava/lang/String;
    .registers 7

    .line 199
    const/4 v0, 0x0

    if-nez p0, :cond_4

    .line 200
    return-object v0

    .line 202
    :cond_4
    nop

    .line 203
    const/4 v1, 0x0

    :goto_6
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-ge v1, v2, :cond_63

    .line 204
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v2

    .line 205
    if-nez v2, :cond_13

    .line 206
    goto :goto_60

    .line 208
    :cond_13
    const-string v3, "name"

    const-string v4, ""

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 209
    const-string v5, "browser_download_url"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 210
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    if-eqz v4, :cond_60

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_2e

    .line 211
    goto :goto_60

    .line 213
    :cond_2e
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v3

    .line 214
    const-string v4, ".apk"

    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_60

    const-string v4, "https://"

    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_43

    .line 215
    goto :goto_60

    .line 217
    :cond_43
    const-string v4, "unsigned"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_60

    const-string v4, "unaligned"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_54

    .line 218
    goto :goto_60

    .line 220
    :cond_54
    const-string v4, "signed"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_5d

    .line 221
    return-object v2

    .line 223
    :cond_5d
    if-nez v0, :cond_60

    .line 224
    move-object v0, v2

    .line 203
    :cond_60
    :goto_60
    add-int/lit8 v1, v1, 0x1

    goto :goto_6

    .line 227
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

    .line 232
    :try_start_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 233
    const/16 v1, 0x2000

    new-array v1, v1, [B

    .line 235
    :goto_9
    invoke-virtual {p0, v1}, Ljava/io/InputStream;->read([B)I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_15

    .line 236
    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3, v2}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_9

    .line 238
    :cond_15
    const-string v1, "UTF-8"

    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_1b
    .catchall {:try_start_0 .. :try_end_1b} :catchall_21

    .line 241
    :try_start_1b
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_1e
    .catch Ljava/io/IOException; {:try_start_1b .. :try_end_1e} :catch_1f

    .line 244
    goto :goto_20

    .line 242
    :catch_1f
    move-exception p0

    .line 238
    :goto_20
    return-object v0

    .line 240
    :catchall_21
    move-exception v0

    .line 241
    :try_start_22
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_25
    .catch Ljava/io/IOException; {:try_start_22 .. :try_end_25} :catch_26

    .line 244
    goto :goto_27

    .line 242
    :catch_26
    move-exception p0

    .line 245
    :goto_27
    throw v0
.end method

.method private static showDialog(Landroid/app/Activity;Lcom/example/update/UpdateGate$Release;)V
    .registers 18

    .line 253
    move-object/from16 v2, p0

    invoke-virtual {v2}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-ne v0, v1, :cond_16

    move v0, v3

    goto :goto_17

    :cond_16
    move v0, v4

    .line 255
    :goto_17
    const/4 v1, -0x1

    if-eqz v0, :cond_1e

    const v5, -0xeee5d5

    goto :goto_1f

    :cond_1e
    move v5, v1

    .line 256
    :goto_1f
    if-eqz v0, :cond_25

    const v6, -0x150f08

    goto :goto_28

    :cond_25
    const v6, -0xf4ede0

    .line 257
    :goto_28
    if-eqz v0, :cond_2e

    const v0, -0x604f38

    goto :goto_31

    :cond_2e
    const v0, -0xa5947e

    .line 260
    :goto_31
    new-instance v7, Ljava/io/File;

    invoke-virtual {v2}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v8

    const-string v9, "updates"

    invoke-direct {v7, v8, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 261
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    move-result v8

    if-nez v8, :cond_45

    .line 262
    invoke-virtual {v7}, Ljava/io/File;->mkdirs()Z

    .line 264
    :cond_45
    new-instance v8, Ljava/io/File;

    const-string v9, "update.apk"

    invoke-direct {v8, v7, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 266
    new-instance v7, Landroid/widget/LinearLayout;

    invoke-direct {v7, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 267
    invoke-virtual {v7, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 268
    const/16 v9, 0x18

    invoke-static {v2, v9}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v10

    const/16 v11, 0x16

    invoke-static {v2, v11}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v11

    invoke-static {v2, v9}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v9

    const/16 v12, 0x12

    invoke-static {v2, v12}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v13

    invoke-virtual {v7, v10, v11, v9, v13}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 269
    new-instance v9, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v9}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 270
    invoke-virtual {v9, v5}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 271
    const/4 v10, 0x0

    invoke-virtual {v9, v10}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 272
    invoke-virtual {v7, v9}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 274
    const-string v9, "APP UPDATE"

    const/16 v11, 0xb

    const v13, -0xbfa571

    invoke-static {v2, v9, v11, v13, v3}, Lcom/example/update/UpdateGate;->makeText(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v9

    .line 275
    const v11, 0x3e4ccccd    # 0.2f

    invoke-virtual {v9, v11}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 276
    invoke-static {}, Lcom/example/update/UpdateGate;->wrap()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v11

    invoke-virtual {v7, v9, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 278
    const-string v9, "Update required"

    const/16 v11, 0x1a

    invoke-static {v2, v9, v11, v6, v3}, Lcom/example/update/UpdateGate;->makeText(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v6

    .line 279
    const/16 v9, 0x8

    invoke-static {v2, v9}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v11

    const/16 v14, 0xa

    invoke-static {v2, v14}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v15

    invoke-virtual {v6, v4, v11, v4, v15}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 280
    invoke-static {}, Lcom/example/update/UpdateGate;->wrap()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v11

    invoke-virtual {v7, v6, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 282
    invoke-static {v2}, Lcom/example/update/UpdateGate;->installedVersionName(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    .line 283
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v15, "Version "

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    move-object/from16 v15, p1

    iget-object v10, v15, Lcom/example/update/UpdateGate$Release;->versionName:Ljava/lang/String;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, " is ready. You are on "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v10, ". Install it now to keep using the app."

    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/16 v10, 0xe

    invoke-static {v2, v6, v10, v0, v4}, Lcom/example/update/UpdateGate;->makeText(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v6

    .line 287
    const/4 v11, 0x3

    invoke-static {v2, v11}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v13

    int-to-float v13, v13

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-virtual {v6, v13, v11}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 288
    invoke-static {}, Lcom/example/update/UpdateGate;->wrap()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v11

    invoke-virtual {v7, v6, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 290
    new-instance v6, Landroid/widget/ProgressBar;

    const/4 v11, 0x0

    const v13, 0x1010078

    invoke-direct {v6, v2, v11, v13}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 292
    const/16 v11, 0x64

    invoke-virtual {v6, v11}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 293
    invoke-virtual {v6, v4}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 294
    invoke-virtual {v6, v9}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 295
    new-instance v11, Landroid/widget/LinearLayout$LayoutParams;

    .line 296
    const/4 v13, 0x4

    invoke-static {v2, v13}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v13

    invoke-direct {v11, v1, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 297
    invoke-static {v2, v12}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v13

    iput v13, v11, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 298
    invoke-virtual {v7, v6, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 300
    const-string v11, ""

    const/16 v13, 0xc

    invoke-static {v2, v11, v13, v0, v4}, Lcom/example/update/UpdateGate;->makeText(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v0

    .line 301
    invoke-virtual {v0, v9}, Landroid/widget/TextView;->setVisibility(I)V

    .line 302
    invoke-static {}, Lcom/example/update/UpdateGate;->wrap()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v9

    .line 303
    invoke-static {v2, v14}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v11

    iput v11, v9, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 304
    invoke-virtual {v7, v0, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 306
    new-instance v9, Landroid/widget/Button;

    invoke-direct {v9, v2}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 307
    const-string v11, "UPDATE NOW"

    invoke-virtual {v9, v11}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 308
    invoke-virtual {v9, v1}, Landroid/widget/Button;->setTextColor(I)V

    .line 309
    const/4 v11, 0x2

    const/high16 v13, 0x41500000    # 13.0f

    invoke-virtual {v9, v11, v13}, Landroid/widget/Button;->setTextSize(IF)V

    .line 310
    const-string v11, "sans-serif"

    invoke-static {v11, v3}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v3

    invoke-virtual {v9, v3}, Landroid/widget/Button;->setTypeface(Landroid/graphics/Typeface;)V

    .line 311
    invoke-virtual {v9, v4}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 312
    const v3, 0x3da3d70a    # 0.08f

    invoke-virtual {v9, v3}, Landroid/widget/Button;->setLetterSpacing(F)V

    .line 313
    invoke-virtual {v9, v4}, Landroid/widget/Button;->setMinHeight(I)V

    .line 314
    invoke-virtual {v9, v4}, Landroid/widget/Button;->setMinimumHeight(I)V

    .line 315
    invoke-static {v2, v12}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {v2, v10}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v11

    invoke-static {v2, v12}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v13

    invoke-static {v2, v10}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v10

    invoke-virtual {v9, v3, v11, v13, v10}, Landroid/widget/Button;->setPadding(IIII)V

    .line 316
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 317
    const v10, -0xbfa571

    invoke-virtual {v3, v10}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 318
    const/4 v10, 0x0

    invoke-virtual {v3, v10}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 319
    invoke-virtual {v9, v3}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 320
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v10, -0x2

    invoke-direct {v3, v1, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 323
    invoke-static {v2, v12}, Lcom/example/update/UpdateGate;->dp(Landroid/content/Context;I)I

    move-result v1

    iput v1, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 324
    invoke-virtual {v7, v9, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 326
    new-instance v1, Landroid/app/AlertDialog$Builder;

    invoke-direct {v1, v2}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 327
    invoke-virtual {v1, v7}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    .line 328
    invoke-virtual {v1, v4}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    .line 329
    invoke-virtual {v1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v1

    .line 330
    invoke-virtual {v1, v4}, Landroid/app/AlertDialog;->setCanceledOnTouchOutside(Z)V

    .line 331
    new-instance v3, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda0;

    invoke-direct {v3}, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda0;-><init>()V

    invoke-virtual {v1, v3}, Landroid/app/AlertDialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 332
    invoke-virtual {v1}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v3

    if-eqz v3, :cond_1d3

    .line 334
    invoke-virtual {v1}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v3

    new-instance v4, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v4, v5}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v3, v4}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 335
    invoke-virtual {v1}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v3

    const v4, 0x3f266666    # 0.65f

    invoke-virtual {v3, v4}, Landroid/view/Window;->setDimAmount(F)V

    .line 336
    invoke-virtual {v1}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v3

    const/4 v4, 0x3

    invoke-virtual {v3, v4}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 340
    :cond_1d3
    new-instance v3, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda1;

    invoke-direct {v3}, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda1;-><init>()V

    invoke-virtual {v1, v3}, Landroid/app/AlertDialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 344
    new-instance v3, Ljava/lang/ref/WeakReference;

    invoke-direct {v3, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v3, Lcom/example/update/UpdateGate;->activeDialog:Ljava/lang/ref/WeakReference;

    .line 347
    const-wide/16 v3, 0x0

    sput-wide v3, Lcom/example/update/UpdateGate;->lastCheckAt:J

    .line 348
    invoke-virtual {v1}, Landroid/app/AlertDialog;->show()V

    .line 350
    move-object v3, v0

    new-instance v0, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;

    move-object v5, v1

    move-object v7, v6

    move-object v1, v8

    move-object v4, v9

    move-object v6, v15

    invoke-direct/range {v0 .. v7}, Lcom/example/update/UpdateGate$$ExternalSyntheticLambda2;-><init>(Ljava/io/File;Landroid/app/Activity;Landroid/widget/TextView;Landroid/widget/Button;Landroid/app/AlertDialog;Lcom/example/update/UpdateGate$Release;Landroid/widget/ProgressBar;)V

    invoke-virtual {v4, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 367
    return-void
.end method

.method private static startDownload(Landroid/app/Activity;Ljava/lang/String;Ljava/io/File;Landroid/widget/ProgressBar;Landroid/widget/TextView;Landroid/widget/Button;)V
    .registers 16

    .line 372
    const/4 v0, 0x0

    invoke-virtual {p5, v0}, Landroid/widget/Button;->setEnabled(Z)V

    .line 373
    const-string v1, "DOWNLOADING"

    invoke-virtual {p5, v1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 374
    invoke-virtual {p3, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 375
    const/4 v1, 0x1

    invoke-virtual {p3, v1}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    .line 376
    invoke-virtual {p4, v0}, Landroid/widget/TextView;->setVisibility(I)V

    .line 377
    const-string v0, "Starting download..."

    invoke-virtual {p4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 379
    new-instance v4, Ljava/io/File;

    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v0

    const-string v2, "update.apk.part"

    invoke-direct {v4, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 380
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

    .line 437
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 438
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 439
    return-void
.end method

.method private static validate(Landroid/app/Activity;Ljava/io/File;)Ljava/lang/String;
    .registers 6

    .line 496
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_4d

    invoke-virtual {p1}, Ljava/io/File;->length()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_11

    goto :goto_4d

    .line 499
    :cond_11
    invoke-virtual {p0}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 500
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getPackageArchiveInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p1

    .line 501
    if-nez p1, :cond_23

    .line 502
    const-string p0, "The downloaded update file is not a valid APK."

    return-object p0

    .line 504
    :cond_23
    invoke-virtual {p0}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p1, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_32

    .line 505
    const-string p0, "The downloaded update belongs to a different app."

    return-object p0

    .line 507
    :cond_32
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_3d

    .line 508
    invoke-virtual {p1}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    move-result-wide v0

    goto :goto_40

    .line 509
    :cond_3d
    iget p1, p1, Landroid/content/pm/PackageInfo;->versionCode:I

    int-to-long v0, p1

    .line 510
    :goto_40
    invoke-static {p0}, Lcom/example/update/UpdateGate;->installedVersionCode(Landroid/content/Context;)J

    move-result-wide p0

    cmp-long p0, v0, p0

    if-gtz p0, :cond_4b

    .line 511
    const-string p0, "The downloaded build is not newer than the installed app."

    return-object p0

    .line 513
    :cond_4b
    const/4 p0, 0x0

    return-object p0

    .line 497
    :cond_4d
    :goto_4d
    const-string p0, "The downloaded update file is empty."

    return-object p0
.end method

.method private static watchInstallPermission(Landroid/app/Activity;Landroid/app/AlertDialog;Ljava/io/File;Landroid/widget/TextView;Landroid/widget/Button;)V
    .registers 13

    .line 519
    new-instance v7, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {v7, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 520
    const/4 v0, 0x0

    filled-new-array {v0}, [I

    move-result-object v6

    .line 521
    new-instance v0, Lcom/example/update/UpdateGate$4;

    move-object v2, p0

    move-object v1, p1

    move-object v5, p2

    move-object v4, p3

    move-object v3, p4

    invoke-direct/range {v0 .. v7}, Lcom/example/update/UpdateGate$4;-><init>(Landroid/app/AlertDialog;Landroid/app/Activity;Landroid/widget/Button;Landroid/widget/TextView;Ljava/io/File;[ILandroid/os/Handler;)V

    .line 540
    const-wide/16 p0, 0x320

    invoke-virtual {v7, v0, p0, p1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 541
    return-void
.end method

.method private static wrap()Landroid/widget/LinearLayout$LayoutParams;
    .registers 3

    .line 629
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    return-object v0
.end method
