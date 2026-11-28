.class final Lcom/example/data/update/UpdateManager$downloadUpdate$2;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "UpdateManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/data/update/UpdateManager;->downloadUpdate(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/CoroutineScope;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlinx/coroutines/CoroutineScope;"
    }
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.example.data.update.UpdateManager$downloadUpdate$2"
    f = "UpdateManager.kt"
    i = {}
    l = {}
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field final synthetic $downloadUrl:Ljava/lang/String;

.field label:I

.field final synthetic this$0:Lcom/example/data/update/UpdateManager;


# direct methods
.method constructor <init>(Ljava/lang/String;Lcom/example/data/update/UpdateManager;Lkotlin/coroutines/Continuation;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/example/data/update/UpdateManager;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/example/data/update/UpdateManager$downloadUpdate$2;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->$downloadUrl:Ljava/lang/String;

    iput-object p2, p0, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    new-instance v0, Lcom/example/data/update/UpdateManager$downloadUpdate$2;

    iget-object v1, p0, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->$downloadUrl:Ljava/lang/String;

    iget-object v2, p0, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-direct {v0, v1, v2, p2}, Lcom/example/data/update/UpdateManager$downloadUpdate$2;-><init>(Ljava/lang/String;Lcom/example/data/update/UpdateManager;Lkotlin/coroutines/Continuation;)V

    check-cast v0, Lkotlin/coroutines/Continuation;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lkotlinx/coroutines/CoroutineScope;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invoke(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/CoroutineScope;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object v0

    check-cast v0, Lcom/example/data/update/UpdateManager$downloadUpdate$2;

    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {v0, v1}, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 31
    .param p1, "$result"    # Ljava/lang/Object;

    move-object/from16 v1, p0

    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->getCOROUTINE_SUSPENDED()Ljava/lang/Object;

    .line 86
    iget v0, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->label:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 87
    iget-object v0, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->$downloadUrl:Ljava/lang/String;

    const-string v2, "https://"

    const/4 v3, 0x1

    invoke-static {v0, v2, v3}, Lkotlin/text/StringsKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_0

    .line 88
    iget-object v0, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v0}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    new-instance v2, Lcom/example/data/update/UpdateDownloadState$Error;

    const-string v3, "Security error: Insecure update download URL rejected."

    invoke-direct {v2, v3}, Lcom/example/data/update/UpdateDownloadState$Error;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 89
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0

    .line 92
    :cond_0
    new-instance v0, Ljava/io/File;

    iget-object v2, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v2}, Lcom/example/data/update/UpdateManager;->access$getContext$p(Lcom/example/data/update/UpdateManager;)Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v2

    const-string v3, "updates"

    invoke-direct {v0, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v2, v0

    .line 93
    .local v2, "updatesDir":Ljava/io/File;
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_1

    .line 94
    invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z

    .line 97
    :cond_1
    new-instance v0, Ljava/io/File;

    const-string v3, "update.apk.part"

    invoke-direct {v0, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v3, v0

    .line 98
    .local v3, "tempFile":Ljava/io/File;
    new-instance v0, Ljava/io/File;

    const-string v4, "update.apk"

    invoke-direct {v0, v2, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v4, v0

    .line 101
    .local v4, "finalFile":Ljava/io/File;
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 102
    :cond_2
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v4}, Ljava/io/File;->delete()Z

    .line 104
    :cond_3
    iget-object v0, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v0}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    new-instance v5, Lcom/example/data/update/UpdateDownloadState$Downloading;

    .line 105
    nop

    .line 106
    nop

    .line 107
    nop

    .line 104
    const-wide/16 v6, 0x0

    const-wide/16 v8, -0x1

    const/4 v10, 0x0

    invoke-direct/range {v5 .. v10}, Lcom/example/data/update/UpdateDownloadState$Downloading;-><init>(JJLjava/lang/Integer;)V

    invoke-interface {v0, v5}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 110
    nop

    .line 111
    :try_start_0
    new-instance v0, Lokhttp3/Request$Builder;

    invoke-direct {v0}, Lokhttp3/Request$Builder;-><init>()V

    .line 112
    iget-object v5, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->$downloadUrl:Ljava/lang/String;

    invoke-virtual {v0, v5}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    move-result-object v0

    .line 113
    const-string v5, "User-Agent"

    const-string v6, "SharadiyarBhraman-Android-App"

    invoke-virtual {v0, v5, v6}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    move-result-object v0

    .line 114
    invoke-virtual {v0}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    move-result-object v0

    .line 111
    move-object v5, v0

    .line 116
    .local v5, "request":Lokhttp3/Request;
    iget-object v0, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v0}, Lcom/example/data/update/UpdateManager;->access$getHttpClient$p(Lcom/example/data/update/UpdateManager;)Lokhttp3/OkHttpClient;

    move-result-object v0

    invoke-virtual {v0, v5}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    move-result-object v0

    invoke-interface {v0}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    move-result-object v0

    move-object v6, v0

    .line 117
    .local v6, "response":Lokhttp3/Response;
    invoke-virtual {v6}, Lokhttp3/Response;->isSuccessful()Z

    move-result v0
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_f
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_e
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_d
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_c

    if-nez v0, :cond_4

    .line 118
    :try_start_1
    iget-object v0, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v0}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    new-instance v7, Lcom/example/data/update/UpdateDownloadState$Error;

    .line 119
    invoke-virtual {v6}, Lokhttp3/Response;->code()I

    move-result v8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "Download failed: Server returned HTTP "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, "."

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 118
    invoke-direct {v7, v8}, Lcom/example/data/update/UpdateDownloadState$Error;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v7}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 121
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/net/UnknownHostException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v0

    .line 204
    .end local v5    # "request":Lokhttp3/Request;
    .end local v6    # "response":Lokhttp3/Response;
    :catch_0
    move-exception v0

    move-object/from16 v22, v2

    move-object v5, v3

    goto/16 :goto_5

    .line 199
    :catch_1
    move-exception v0

    move-object/from16 v22, v2

    move-object v5, v3

    goto/16 :goto_6

    .line 194
    :catch_2
    move-exception v0

    move-object/from16 v22, v2

    move-object v5, v3

    goto/16 :goto_7

    .line 191
    :catch_3
    move-exception v0

    move-object/from16 v22, v2

    move-object v5, v3

    goto/16 :goto_9

    .line 124
    .restart local v5    # "request":Lokhttp3/Request;
    .restart local v6    # "response":Lokhttp3/Response;
    :cond_4
    :try_start_2
    invoke-virtual {v6}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    move-result-object v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_f
    .catch Ljava/net/UnknownHostException; {:try_start_2 .. :try_end_2} :catch_e
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_d
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_c

    move-object v7, v0

    .line 125
    .local v7, "body":Lokhttp3/ResponseBody;
    if-nez v7, :cond_5

    .line 126
    :try_start_3
    iget-object v0, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v0}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    new-instance v8, Lcom/example/data/update/UpdateDownloadState$Error;

    const-string v9, "Download failed: Server sent empty content."

    invoke-direct {v8, v9}, Lcom/example/data/update/UpdateDownloadState$Error;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v8}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 127
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/net/UnknownHostException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    return-object v0

    .line 130
    :cond_5
    :try_start_4
    invoke-virtual {v7}, Lokhttp3/ResponseBody;->contentLength()J

    move-result-wide v8

    move-wide v13, v8

    .line 131
    .local v13, "totalBytes":J
    const-wide/16 v8, 0x0

    .line 132
    .local v8, "bytesCopied":J
    const/16 v0, 0x2000

    new-array v0, v0, [B

    move-object v10, v0

    .line 134
    .local v10, "buffer":[B
    invoke-virtual {v7}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    move-result-object v0

    move-object v11, v0

    check-cast v11, Ljava/io/Closeable;

    iget-object v0, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_f
    .catch Ljava/net/UnknownHostException; {:try_start_4 .. :try_end_4} :catch_e
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_d
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_c

    :try_start_5
    move-object v12, v11

    check-cast v12, Ljava/io/InputStream;

    .local v12, "input\\1":Ljava/io/InputStream;
    const/16 v16, 0x0

    .line 135
    .local v16, "$i$a$-use-UpdateManager$downloadUpdate$2$1\\1\\134\\0":I
    new-instance v15, Ljava/io/FileOutputStream;

    invoke-direct {v15, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    check-cast v15, Ljava/io/Closeable;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_a

    :try_start_6
    move-object/from16 v17, v15

    check-cast v17, Ljava/io/FileOutputStream;

    move-object/from16 v18, v17

    .local v18, "output\\2":Ljava/io/FileOutputStream;
    const/16 v17, 0x0

    .line 136
    .local v17, "$i$a$-use-UpdateManager$downloadUpdate$2$1$1\\2\\135\\1":I
    invoke-virtual {v12, v10}, Ljava/io/InputStream;->read([B)I

    move-result v19

    .line 137
    .local v19, "bytes\\2":I
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v20
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_7

    move/from16 v28, v19

    move-object/from16 v19, v0

    move/from16 v0, v28

    .line 139
    .end local v19    # "bytes\\2":I
    .local v0, "bytes\\2":I
    .local v20, "lastEmittedTime\\2":J
    :goto_0
    move-object/from16 v22, v2

    .end local v2    # "updatesDir":Ljava/io/File;
    .local v22, "updatesDir":Ljava/io/File;
    if-ltz v0, :cond_8

    .line 140
    const/4 v2, 0x0

    move-object/from16 v23, v5

    move-object/from16 v5, v18

    .end local v18    # "output\\2":Ljava/io/FileOutputStream;
    .local v5, "output\\2":Ljava/io/FileOutputStream;
    .local v23, "request":Lokhttp3/Request;
    :try_start_7
    invoke-virtual {v5, v10, v2, v0}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 141
    move-object/from16 v18, v3

    .end local v3    # "tempFile":Ljava/io/File;
    .local v18, "tempFile":Ljava/io/File;
    int-to-long v2, v0

    add-long/2addr v8, v2

    .line 143
    :try_start_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 144
    .local v2, "currentTime\\2":J
    sub-long v24, v2, v20

    const-wide/16 v26, 0x96

    cmp-long v24, v24, v26

    if-ltz v24, :cond_7

    .line 145
    move-wide/from16 v20, v2

    .line 146
    const-wide/16 v24, 0x0

    cmp-long v24, v13, v24

    if-lez v24, :cond_6

    .line 147
    const-wide/16 v24, 0x64

    mul-long v24, v24, v8

    move-wide/from16 v26, v2

    .end local v2    # "currentTime\\2":J
    .local v26, "currentTime\\2":J
    :try_start_9
    div-long v2, v24, v13

    long-to-int v2, v2

    const/16 v3, 0x64

    move/from16 v24, v0

    const/4 v0, 0x0

    .end local v0    # "bytes\\2":I
    .local v24, "bytes\\2":I
    invoke-static {v2, v0, v3}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v0

    invoke-static {v0}, Lkotlin/coroutines/jvm/internal/Boxing;->boxInt(I)Ljava/lang/Integer;

    move-result-object v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    goto :goto_1

    .line 135
    .end local v5    # "output\\2":Ljava/io/FileOutputStream;
    .end local v17    # "$i$a$-use-UpdateManager$downloadUpdate$2$1$1\\2\\135\\1":I
    .end local v20    # "lastEmittedTime\\2":J
    .end local v24    # "bytes\\2":I
    .end local v26    # "currentTime\\2":J
    :catchall_0
    move-exception v0

    move-object v3, v10

    move-object v2, v11

    move-object/from16 v5, v18

    move-wide v9, v8

    move-object v8, v0

    goto/16 :goto_3

    .line 148
    .restart local v0    # "bytes\\2":I
    .restart local v2    # "currentTime\\2":J
    .restart local v5    # "output\\2":Ljava/io/FileOutputStream;
    .restart local v17    # "$i$a$-use-UpdateManager$downloadUpdate$2$1$1\\2\\135\\1":I
    .restart local v20    # "lastEmittedTime\\2":J
    :cond_6
    move/from16 v24, v0

    move-wide/from16 v26, v2

    .end local v0    # "bytes\\2":I
    .end local v2    # "currentTime\\2":J
    .restart local v24    # "bytes\\2":I
    .restart local v26    # "currentTime\\2":J
    const/4 v2, 0x0

    .line 146
    :goto_1
    nop

    .line 150
    .local v2, "percentage\\2":Ljava/lang/Integer;
    :try_start_a
    invoke-static/range {v19 .. v19}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    move-object v3, v10

    .end local v10    # "buffer":[B
    .local v3, "buffer":[B
    :try_start_b
    new-instance v10, Lcom/example/data/update/UpdateDownloadState$Downloading;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 151
    nop

    .line 152
    nop

    .line 153
    nop

    .line 150
    move-object/from16 v28, v15

    move-object v15, v2

    move-object v2, v11

    move-wide/from16 v29, v8

    move-object v8, v12

    move-wide/from16 v11, v29

    move-object/from16 v9, v28

    .end local v2    # "percentage\\2":Ljava/lang/Integer;
    .end local v12    # "input\\1":Ljava/io/InputStream;
    .local v8, "input\\1":Ljava/io/InputStream;
    .local v11, "bytesCopied":J
    .local v15, "percentage\\2":Ljava/lang/Integer;
    :try_start_c
    invoke-direct/range {v10 .. v15}, Lcom/example/data/update/UpdateDownloadState$Downloading;-><init>(JJLjava/lang/Integer;)V

    invoke-interface {v0, v10}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    goto :goto_2

    .line 135
    .end local v5    # "output\\2":Ljava/io/FileOutputStream;
    .end local v11    # "bytesCopied":J
    .end local v15    # "percentage\\2":Ljava/lang/Integer;
    .end local v17    # "$i$a$-use-UpdateManager$downloadUpdate$2$1$1\\2\\135\\1":I
    .end local v20    # "lastEmittedTime\\2":J
    .end local v24    # "bytes\\2":I
    .end local v26    # "currentTime\\2":J
    .local v8, "bytesCopied":J
    .restart local v12    # "input\\1":Ljava/io/InputStream;
    :catchall_1
    move-exception v0

    move-object v2, v11

    move-wide/from16 v28, v8

    move-object v8, v12

    move-wide/from16 v11, v28

    move-object v9, v15

    move-wide v9, v11

    move-object/from16 v5, v18

    move-object v12, v8

    move-object v8, v0

    .end local v12    # "input\\1":Ljava/io/InputStream;
    .local v8, "input\\1":Ljava/io/InputStream;
    .restart local v11    # "bytesCopied":J
    goto/16 :goto_3

    .line 144
    .end local v3    # "buffer":[B
    .end local v11    # "bytesCopied":J
    .restart local v0    # "bytes\\2":I
    .local v2, "currentTime\\2":J
    .restart local v5    # "output\\2":Ljava/io/FileOutputStream;
    .local v8, "bytesCopied":J
    .restart local v10    # "buffer":[B
    .restart local v12    # "input\\1":Ljava/io/InputStream;
    .restart local v17    # "$i$a$-use-UpdateManager$downloadUpdate$2$1$1\\2\\135\\1":I
    .restart local v20    # "lastEmittedTime\\2":J
    :cond_7
    move/from16 v24, v0

    move-wide/from16 v26, v2

    move-object v3, v10

    move-object v2, v11

    move-wide/from16 v28, v8

    move-object v8, v12

    move-wide/from16 v11, v28

    move-object v9, v15

    .line 157
    .end local v0    # "bytes\\2":I
    .end local v2    # "currentTime\\2":J
    .end local v10    # "buffer":[B
    .end local v12    # "input\\1":Ljava/io/InputStream;
    .restart local v3    # "buffer":[B
    .local v8, "input\\1":Ljava/io/InputStream;
    .restart local v11    # "bytesCopied":J
    .restart local v24    # "bytes\\2":I
    .restart local v26    # "currentTime\\2":J
    :goto_2
    invoke-virtual {v8, v3}, Ljava/io/InputStream;->read([B)I

    move-result v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    move-object v10, v3

    move-object v15, v9

    move-object/from16 v3, v18

    move-object/from16 v18, v5

    move-object/from16 v5, v23

    move-wide/from16 v28, v11

    move-object v11, v2

    move-object v12, v8

    move-wide/from16 v8, v28

    move-object/from16 v2, v22

    .end local v24    # "bytes\\2":I
    .end local v26    # "currentTime\\2":J
    .restart local v0    # "bytes\\2":I
    goto/16 :goto_0

    .line 135
    .end local v0    # "bytes\\2":I
    .end local v5    # "output\\2":Ljava/io/FileOutputStream;
    .end local v17    # "$i$a$-use-UpdateManager$downloadUpdate$2$1$1\\2\\135\\1":I
    .end local v20    # "lastEmittedTime\\2":J
    :catchall_2
    move-exception v0

    move-object v15, v9

    move-wide v9, v11

    move-object/from16 v5, v18

    move-object v12, v8

    move-object v8, v0

    goto/16 :goto_3

    .end local v3    # "buffer":[B
    .end local v11    # "bytesCopied":J
    .local v8, "bytesCopied":J
    .restart local v10    # "buffer":[B
    .restart local v12    # "input\\1":Ljava/io/InputStream;
    :catchall_3
    move-exception v0

    move-object v3, v10

    move-object v2, v11

    move-wide/from16 v28, v8

    move-object v8, v12

    move-wide/from16 v11, v28

    move-object v9, v15

    move-wide v9, v11

    move-object/from16 v5, v18

    move-object v12, v8

    move-object v8, v0

    .end local v10    # "buffer":[B
    .end local v12    # "input\\1":Ljava/io/InputStream;
    .restart local v3    # "buffer":[B
    .local v8, "input\\1":Ljava/io/InputStream;
    .restart local v11    # "bytesCopied":J
    goto/16 :goto_3

    .end local v11    # "bytesCopied":J
    .end local v18    # "tempFile":Ljava/io/File;
    .local v3, "tempFile":Ljava/io/File;
    .local v8, "bytesCopied":J
    .restart local v10    # "buffer":[B
    .restart local v12    # "input\\1":Ljava/io/InputStream;
    :catchall_4
    move-exception v0

    move-object/from16 v18, v3

    move-object v3, v10

    move-object v2, v11

    move-wide v9, v8

    move-object/from16 v5, v18

    move-object v8, v0

    .end local v10    # "buffer":[B
    .local v3, "buffer":[B
    .restart local v18    # "tempFile":Ljava/io/File;
    goto/16 :goto_3

    .line 159
    .end local v23    # "request":Lokhttp3/Request;
    .restart local v0    # "bytes\\2":I
    .local v3, "tempFile":Ljava/io/File;
    .local v5, "request":Lokhttp3/Request;
    .restart local v10    # "buffer":[B
    .restart local v17    # "$i$a$-use-UpdateManager$downloadUpdate$2$1$1\\2\\135\\1":I
    .local v18, "output\\2":Ljava/io/FileOutputStream;
    .restart local v20    # "lastEmittedTime\\2":J
    :cond_8
    move/from16 v24, v0

    move-object/from16 v23, v5

    move-object v2, v11

    move-object/from16 v5, v18

    move-object/from16 v18, v3

    move-object v3, v10

    .end local v0    # "bytes\\2":I
    .end local v10    # "buffer":[B
    .local v3, "buffer":[B
    .local v5, "output\\2":Ljava/io/FileOutputStream;
    .local v18, "tempFile":Ljava/io/File;
    .restart local v23    # "request":Lokhttp3/Request;
    .restart local v24    # "bytes\\2":I
    :try_start_d
    invoke-virtual {v5}, Ljava/io/FileOutputStream;->flush()V

    .line 160
    nop

    .end local v5    # "output\\2":Ljava/io/FileOutputStream;
    .end local v17    # "$i$a$-use-UpdateManager$downloadUpdate$2$1$1\\2\\135\\1":I
    .end local v20    # "lastEmittedTime\\2":J
    .end local v24    # "bytes\\2":I
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 135
    const/4 v0, 0x0

    :try_start_e
    invoke-static {v15, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 161
    nop

    .end local v12    # "input\\1":Ljava/io/InputStream;
    .end local v16    # "$i$a$-use-UpdateManager$downloadUpdate$2$1\\1\\134\\0":I
    sget-object v5, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_5

    .line 134
    :try_start_f
    invoke-static {v2, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_f .. :try_end_f} :catch_7
    .catch Ljava/net/UnknownHostException; {:try_start_f .. :try_end_f} :catch_6
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_5
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_4

    .line 164
    move-object/from16 v5, v18

    .end local v18    # "tempFile":Ljava/io/File;
    .local v5, "tempFile":Ljava/io/File;
    :try_start_10
    invoke-virtual {v5, v4}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v0
    :try_end_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_10 .. :try_end_10} :catch_b
    .catch Ljava/net/UnknownHostException; {:try_start_10 .. :try_end_10} :catch_a
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_9
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_8

    .line 169
    iget-object v2, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    .line 164
    if-nez v0, :cond_9

    .line 165
    :try_start_11
    invoke-static {v2}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    new-instance v2, Lcom/example/data/update/UpdateDownloadState$Error;

    const-string v10, "Failed to finalize downloaded update file."

    invoke-direct {v2, v10}, Lcom/example/data/update/UpdateDownloadState$Error;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 166
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0

    .line 169
    :cond_9
    invoke-static {v2}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v0

    new-instance v2, Lcom/example/data/update/UpdateDownloadState$Validating;

    const-string v10, "Verifying APK package integrity..."

    invoke-direct {v2, v10}, Lcom/example/data/update/UpdateDownloadState$Validating;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v2}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 172
    iget-object v0, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v0, v4}, Lcom/example/data/update/UpdateManager;->access$validateApk(Lcom/example/data/update/UpdateManager;Ljava/io/File;)Ljava/lang/String;

    move-result-object v0

    .line 173
    .local v0, "validationError":Ljava/lang/String;
    if-eqz v0, :cond_a

    .line 174
    invoke-virtual {v4}, Ljava/io/File;->delete()Z

    .line 175
    iget-object v2, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v2}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v2

    new-instance v10, Lcom/example/data/update/UpdateDownloadState$Error;

    invoke-direct {v10, v0}, Lcom/example/data/update/UpdateDownloadState$Error;-><init>(Ljava/lang/String;)V

    invoke-interface {v2, v10}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 176
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v2

    .line 181
    :cond_a
    iget-object v2, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v2}, Lcom/example/data/update/UpdateManager;->access$getContext$p(Lcom/example/data/update/UpdateManager;)Landroid/content/Context;

    move-result-object v2

    .line 182
    iget-object v10, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v10}, Lcom/example/data/update/UpdateManager;->access$getContext$p(Lcom/example/data/update/UpdateManager;)Landroid/content/Context;

    move-result-object v10

    invoke-virtual {v10}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v10

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, ".fileprovider"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    .line 183
    nop

    .line 180
    invoke-static {v2, v10, v4}, Landroidx/core/content/FileProvider;->getUriForFile(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;)Landroid/net/Uri;

    move-result-object v2

    .line 186
    .local v2, "apkUri":Landroid/net/Uri;
    iget-object v10, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v10}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v10

    new-instance v11, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;

    .line 187
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 188
    nop

    .line 186
    invoke-direct {v11, v2, v4}, Lcom/example/data/update/UpdateDownloadState$ReadyToInstall;-><init>(Landroid/net/Uri;Ljava/io/File;)V

    invoke-interface {v10, v11}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V
    :try_end_11
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11 .. :try_end_11} :catch_b
    .catch Ljava/net/UnknownHostException; {:try_start_11 .. :try_end_11} :catch_a
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_9
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_8

    .end local v0    # "validationError":Ljava/lang/String;
    .end local v2    # "apkUri":Landroid/net/Uri;
    .end local v3    # "buffer":[B
    .end local v6    # "response":Lokhttp3/Response;
    .end local v7    # "body":Lokhttp3/ResponseBody;
    .end local v8    # "bytesCopied":J
    .end local v13    # "totalBytes":J
    .end local v23    # "request":Lokhttp3/Request;
    goto/16 :goto_8

    .line 204
    .end local v5    # "tempFile":Ljava/io/File;
    .restart local v18    # "tempFile":Ljava/io/File;
    :catch_4
    move-exception v0

    move-object/from16 v5, v18

    .end local v18    # "tempFile":Ljava/io/File;
    .restart local v5    # "tempFile":Ljava/io/File;
    goto/16 :goto_5

    .line 199
    .end local v5    # "tempFile":Ljava/io/File;
    .restart local v18    # "tempFile":Ljava/io/File;
    :catch_5
    move-exception v0

    move-object/from16 v5, v18

    .end local v18    # "tempFile":Ljava/io/File;
    .restart local v5    # "tempFile":Ljava/io/File;
    goto/16 :goto_6

    .line 194
    .end local v5    # "tempFile":Ljava/io/File;
    .restart local v18    # "tempFile":Ljava/io/File;
    :catch_6
    move-exception v0

    move-object/from16 v5, v18

    .end local v18    # "tempFile":Ljava/io/File;
    .restart local v5    # "tempFile":Ljava/io/File;
    goto/16 :goto_7

    .line 191
    .end local v5    # "tempFile":Ljava/io/File;
    .restart local v18    # "tempFile":Ljava/io/File;
    :catch_7
    move-exception v0

    move-object/from16 v5, v18

    .end local v18    # "tempFile":Ljava/io/File;
    .restart local v5    # "tempFile":Ljava/io/File;
    goto/16 :goto_9

    .line 134
    .end local v5    # "tempFile":Ljava/io/File;
    .restart local v3    # "buffer":[B
    .restart local v6    # "response":Lokhttp3/Response;
    .restart local v7    # "body":Lokhttp3/ResponseBody;
    .restart local v8    # "bytesCopied":J
    .restart local v13    # "totalBytes":J
    .restart local v18    # "tempFile":Ljava/io/File;
    .restart local v23    # "request":Lokhttp3/Request;
    :catchall_5
    move-exception v0

    move-object/from16 v5, v18

    move-wide v9, v8

    move-object v8, v0

    .end local v18    # "tempFile":Ljava/io/File;
    .restart local v5    # "tempFile":Ljava/io/File;
    goto :goto_4

    .line 135
    .end local v5    # "tempFile":Ljava/io/File;
    .restart local v12    # "input\\1":Ljava/io/InputStream;
    .restart local v16    # "$i$a$-use-UpdateManager$downloadUpdate$2$1\\1\\134\\0":I
    .restart local v18    # "tempFile":Ljava/io/File;
    :catchall_6
    move-exception v0

    move-object/from16 v5, v18

    move-wide v9, v8

    move-object v8, v0

    .end local v18    # "tempFile":Ljava/io/File;
    .restart local v5    # "tempFile":Ljava/io/File;
    goto :goto_3

    .end local v22    # "updatesDir":Ljava/io/File;
    .end local v23    # "request":Lokhttp3/Request;
    .local v2, "updatesDir":Ljava/io/File;
    .local v3, "tempFile":Ljava/io/File;
    .local v5, "request":Lokhttp3/Request;
    .restart local v10    # "buffer":[B
    :catchall_7
    move-exception v0

    move-object/from16 v22, v2

    move-object/from16 v23, v5

    move-object v2, v11

    move-object v5, v3

    move-object v3, v10

    move-wide v9, v8

    move-object v8, v0

    .end local v2    # "updatesDir":Ljava/io/File;
    .end local v3    # "tempFile":Ljava/io/File;
    .end local v4    # "finalFile":Ljava/io/File;
    .end local v5    # "request":Lokhttp3/Request;
    .end local v6    # "response":Lokhttp3/Response;
    .end local v7    # "body":Lokhttp3/ResponseBody;
    .end local v8    # "bytesCopied":J
    .end local v10    # "buffer":[B
    .end local v12    # "input\\1":Ljava/io/InputStream;
    .end local v13    # "totalBytes":J
    .end local v16    # "$i$a$-use-UpdateManager$downloadUpdate$2$1\\1\\134\\0":I
    .end local p1    # "$result":Ljava/lang/Object;
    :goto_3
    :try_start_12
    throw v8
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_8

    .local v3, "buffer":[B
    .restart local v4    # "finalFile":Ljava/io/File;
    .local v5, "tempFile":Ljava/io/File;
    .restart local v6    # "response":Lokhttp3/Response;
    .restart local v7    # "body":Lokhttp3/ResponseBody;
    .local v9, "bytesCopied":J
    .restart local v12    # "input\\1":Ljava/io/InputStream;
    .restart local v13    # "totalBytes":J
    .restart local v16    # "$i$a$-use-UpdateManager$downloadUpdate$2$1\\1\\134\\0":I
    .restart local v22    # "updatesDir":Ljava/io/File;
    .restart local v23    # "request":Lokhttp3/Request;
    .restart local p1    # "$result":Ljava/lang/Object;
    :catchall_8
    move-exception v0

    :try_start_13
    invoke-static {v15, v8}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v3    # "buffer":[B
    .end local v4    # "finalFile":Ljava/io/File;
    .end local v5    # "tempFile":Ljava/io/File;
    .end local v6    # "response":Lokhttp3/Response;
    .end local v7    # "body":Lokhttp3/ResponseBody;
    .end local v9    # "bytesCopied":J
    .end local v13    # "totalBytes":J
    .end local v22    # "updatesDir":Ljava/io/File;
    .end local v23    # "request":Lokhttp3/Request;
    .end local p1    # "$result":Ljava/lang/Object;
    throw v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 134
    .end local v12    # "input\\1":Ljava/io/InputStream;
    .end local v16    # "$i$a$-use-UpdateManager$downloadUpdate$2$1\\1\\134\\0":I
    .restart local v3    # "buffer":[B
    .restart local v4    # "finalFile":Ljava/io/File;
    .restart local v5    # "tempFile":Ljava/io/File;
    .restart local v6    # "response":Lokhttp3/Response;
    .restart local v7    # "body":Lokhttp3/ResponseBody;
    .restart local v9    # "bytesCopied":J
    .restart local v13    # "totalBytes":J
    .restart local v22    # "updatesDir":Ljava/io/File;
    .restart local v23    # "request":Lokhttp3/Request;
    .restart local p1    # "$result":Ljava/lang/Object;
    :catchall_9
    move-exception v0

    move-object v8, v0

    goto :goto_4

    .end local v9    # "bytesCopied":J
    .end local v22    # "updatesDir":Ljava/io/File;
    .end local v23    # "request":Lokhttp3/Request;
    .restart local v2    # "updatesDir":Ljava/io/File;
    .local v3, "tempFile":Ljava/io/File;
    .local v5, "request":Lokhttp3/Request;
    .restart local v8    # "bytesCopied":J
    .restart local v10    # "buffer":[B
    :catchall_a
    move-exception v0

    move-object/from16 v22, v2

    move-object/from16 v23, v5

    move-object v2, v11

    move-object v5, v3

    move-object v3, v10

    move-wide v9, v8

    move-object v8, v0

    .end local v2    # "updatesDir":Ljava/io/File;
    .end local v3    # "tempFile":Ljava/io/File;
    .end local v4    # "finalFile":Ljava/io/File;
    .end local v5    # "request":Lokhttp3/Request;
    .end local v6    # "response":Lokhttp3/Response;
    .end local v7    # "body":Lokhttp3/ResponseBody;
    .end local v8    # "bytesCopied":J
    .end local v10    # "buffer":[B
    .end local v13    # "totalBytes":J
    .end local p1    # "$result":Ljava/lang/Object;
    :goto_4
    :try_start_14
    throw v8
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_b

    .local v3, "buffer":[B
    .restart local v4    # "finalFile":Ljava/io/File;
    .local v5, "tempFile":Ljava/io/File;
    .restart local v6    # "response":Lokhttp3/Response;
    .restart local v7    # "body":Lokhttp3/ResponseBody;
    .restart local v9    # "bytesCopied":J
    .restart local v13    # "totalBytes":J
    .restart local v22    # "updatesDir":Ljava/io/File;
    .restart local v23    # "request":Lokhttp3/Request;
    .restart local p1    # "$result":Ljava/lang/Object;
    :catchall_b
    move-exception v0

    :try_start_15
    invoke-static {v2, v8}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v4    # "finalFile":Ljava/io/File;
    .end local v5    # "tempFile":Ljava/io/File;
    .end local v22    # "updatesDir":Ljava/io/File;
    .end local p1    # "$result":Ljava/lang/Object;
    throw v0
    :try_end_15
    .catch Ljava/util/concurrent/CancellationException; {:try_start_15 .. :try_end_15} :catch_b
    .catch Ljava/net/UnknownHostException; {:try_start_15 .. :try_end_15} :catch_a
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_15} :catch_9
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_8

    .line 204
    .end local v3    # "buffer":[B
    .end local v6    # "response":Lokhttp3/Response;
    .end local v7    # "body":Lokhttp3/ResponseBody;
    .end local v9    # "bytesCopied":J
    .end local v13    # "totalBytes":J
    .end local v23    # "request":Lokhttp3/Request;
    .restart local v4    # "finalFile":Ljava/io/File;
    .restart local v5    # "tempFile":Ljava/io/File;
    .restart local v22    # "updatesDir":Ljava/io/File;
    .restart local p1    # "$result":Ljava/lang/Object;
    :catch_8
    move-exception v0

    goto :goto_5

    .line 199
    :catch_9
    move-exception v0

    goto :goto_6

    .line 194
    :catch_a
    move-exception v0

    goto :goto_7

    .line 191
    :catch_b
    move-exception v0

    goto/16 :goto_9

    .line 204
    .end local v5    # "tempFile":Ljava/io/File;
    .end local v22    # "updatesDir":Ljava/io/File;
    .restart local v2    # "updatesDir":Ljava/io/File;
    .local v3, "tempFile":Ljava/io/File;
    :catch_c
    move-exception v0

    move-object/from16 v22, v2

    move-object v5, v3

    .line 205
    .end local v2    # "updatesDir":Ljava/io/File;
    .end local v3    # "tempFile":Ljava/io/File;
    .local v0, "e":Ljava/lang/Exception;
    .restart local v5    # "tempFile":Ljava/io/File;
    .restart local v22    # "updatesDir":Ljava/io/File;
    :goto_5
    invoke-virtual {v5}, Ljava/io/File;->delete()Z

    .line 206
    iget-object v2, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v2}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v2

    new-instance v3, Lcom/example/data/update/UpdateDownloadState$Error;

    .line 207
    invoke-virtual {v0}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Unexpected error during update: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 206
    invoke-direct {v3, v6}, Lcom/example/data/update/UpdateDownloadState$Error;-><init>(Ljava/lang/String;)V

    invoke-interface {v2, v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    goto :goto_8

    .line 199
    .end local v0    # "e":Ljava/lang/Exception;
    .end local v5    # "tempFile":Ljava/io/File;
    .end local v22    # "updatesDir":Ljava/io/File;
    .restart local v2    # "updatesDir":Ljava/io/File;
    .restart local v3    # "tempFile":Ljava/io/File;
    :catch_d
    move-exception v0

    move-object/from16 v22, v2

    move-object v5, v3

    .line 200
    .end local v2    # "updatesDir":Ljava/io/File;
    .end local v3    # "tempFile":Ljava/io/File;
    .local v0, "e":Ljava/io/IOException;
    .restart local v5    # "tempFile":Ljava/io/File;
    .restart local v22    # "updatesDir":Ljava/io/File;
    :goto_6
    invoke-virtual {v5}, Ljava/io/File;->delete()Z

    .line 201
    iget-object v2, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v2}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v2

    new-instance v3, Lcom/example/data/update/UpdateDownloadState$Error;

    .line 202
    invoke-virtual {v0}, Ljava/io/IOException;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Update download was interrupted: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 201
    invoke-direct {v3, v6}, Lcom/example/data/update/UpdateDownloadState$Error;-><init>(Ljava/lang/String;)V

    invoke-interface {v2, v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .end local v0    # "e":Ljava/io/IOException;
    goto :goto_8

    .line 194
    .end local v5    # "tempFile":Ljava/io/File;
    .end local v22    # "updatesDir":Ljava/io/File;
    .restart local v2    # "updatesDir":Ljava/io/File;
    .restart local v3    # "tempFile":Ljava/io/File;
    :catch_e
    move-exception v0

    move-object/from16 v22, v2

    move-object v5, v3

    .line 195
    .end local v2    # "updatesDir":Ljava/io/File;
    .end local v3    # "tempFile":Ljava/io/File;
    .local v0, "e":Ljava/net/UnknownHostException;
    .restart local v5    # "tempFile":Ljava/io/File;
    .restart local v22    # "updatesDir":Ljava/io/File;
    :goto_7
    invoke-virtual {v5}, Ljava/io/File;->delete()Z

    .line 196
    iget-object v2, v1, Lcom/example/data/update/UpdateManager$downloadUpdate$2;->this$0:Lcom/example/data/update/UpdateManager;

    invoke-static {v2}, Lcom/example/data/update/UpdateManager;->access$get_downloadState$p(Lcom/example/data/update/UpdateManager;)Lkotlinx/coroutines/flow/MutableStateFlow;

    move-result-object v2

    new-instance v3, Lcom/example/data/update/UpdateDownloadState$Error;

    .line 197
    nop

    .line 196
    const-string v6, "Unable to download update. Please check your internet connection."

    invoke-direct {v3, v6}, Lcom/example/data/update/UpdateDownloadState$Error;-><init>(Ljava/lang/String;)V

    invoke-interface {v2, v3}, Lkotlinx/coroutines/flow/MutableStateFlow;->setValue(Ljava/lang/Object;)V

    .line 210
    .end local v0    # "e":Ljava/net/UnknownHostException;
    :goto_8
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0

    .line 191
    .end local v5    # "tempFile":Ljava/io/File;
    .end local v22    # "updatesDir":Ljava/io/File;
    .restart local v2    # "updatesDir":Ljava/io/File;
    .restart local v3    # "tempFile":Ljava/io/File;
    :catch_f
    move-exception v0

    move-object/from16 v22, v2

    move-object v5, v3

    .line 192
    .end local v2    # "updatesDir":Ljava/io/File;
    .end local v3    # "tempFile":Ljava/io/File;
    .local v0, "e":Ljava/util/concurrent/CancellationException;
    .restart local v5    # "tempFile":Ljava/io/File;
    .restart local v22    # "updatesDir":Ljava/io/File;
    :goto_9
    invoke-virtual {v5}, Ljava/io/File;->delete()Z

    .line 193
    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
