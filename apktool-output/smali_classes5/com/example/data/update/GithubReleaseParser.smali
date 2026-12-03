.class public final Lcom/example/data/update/GithubReleaseParser;
.super Ljava/lang/Object;
.source "GithubReleaseParser.java"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    return-void
.end method

.method private static failure(Ljava/lang/String;)Ljava/lang/Object;
    .registers 2

    .line 26
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static parse(Lorg/json/JSONObject;)Ljava/lang/Object;
    .registers 15

    .line 31
    const-string v1, ""

    :try_start_2
    const-string v0, "tag_name"

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 32
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2
    :try_end_10
    .catchall {:try_start_2 .. :try_end_10} :catchall_15e

    const-string v3, "name"

    if-nez v2, :cond_1e

    .line 33
    :try_start_14
    invoke-virtual {p0, v3, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    move-object v2, v0

    goto :goto_1f

    .line 32
    :cond_1e
    move-object v2, v0

    .line 35
    :goto_1f
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_2c

    .line 36
    const-string p0, "Unable to check for updates: Missing release tag."

    invoke-static {p0}, Lcom/example/data/update/GithubReleaseParser;->failure(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 39
    :cond_2c
    const-string v0, "body"

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 41
    nop

    .line 42
    const-string v0, "versionCode\\s*[:=]\\s*(\\d+)"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    .line 43
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v5
    :try_end_41
    .catchall {:try_start_14 .. :try_end_41} :catchall_15e

    const-wide/16 v6, -0x1

    if-eqz v5, :cond_52

    .line 45
    const/4 v5, 0x1

    :try_start_46
    invoke-virtual {v0, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v8
    :try_end_4e
    .catch Ljava/lang/NumberFormatException; {:try_start_46 .. :try_end_4e} :catch_4f
    .catchall {:try_start_46 .. :try_end_4e} :catchall_15e

    .line 48
    goto :goto_53

    .line 46
    :catch_4f
    move-exception v0

    .line 47
    move-wide v8, v6

    goto :goto_53

    .line 43
    :cond_52
    move-wide v8, v6

    .line 50
    :goto_53
    const-wide/16 v10, 0x0

    cmp-long v0, v8, v10

    if-gtz v0, :cond_6c

    .line 51
    :try_start_59
    const-string v0, "[^0-9]"

    invoke-virtual {v2, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 52
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v5
    :try_end_63
    .catchall {:try_start_59 .. :try_end_63} :catchall_15e

    if-lez v5, :cond_6c

    .line 54
    :try_start_65
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v6
    :try_end_69
    .catch Ljava/lang/NumberFormatException; {:try_start_65 .. :try_end_69} :catch_6a
    .catchall {:try_start_65 .. :try_end_69} :catchall_15e

    .line 57
    goto :goto_6d

    .line 55
    :catch_6a
    move-exception v0

    .line 56
    goto :goto_6d

    .line 60
    :cond_6c
    move-wide v6, v8

    :goto_6d
    cmp-long v0, v6, v10

    if-gtz v0, :cond_78

    .line 61
    :try_start_71
    const-string p0, "Unable to check for updates: Release is missing a valid versionCode."

    invoke-static {p0}, Lcom/example/data/update/GithubReleaseParser;->failure(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 64
    :cond_78
    nop

    .line 65
    nop

    .line 66
    const-string v0, "assets"

    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    .line 67
    const/4 v5, 0x0

    if-eqz v0, :cond_e9

    .line 68
    move-object v9, v1

    move v8, v5

    :goto_85
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v10

    if-ge v8, v10, :cond_ea

    .line 69
    invoke-virtual {v0, v8}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v10

    .line 70
    if-nez v10, :cond_92

    goto :goto_e6

    .line 71
    :cond_92
    invoke-virtual {v10, v3, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 72
    const-string v12, "browser_download_url"

    invoke-virtual {v10, v12, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 73
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v12

    if-eqz v12, :cond_e6

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v12

    if-nez v12, :cond_a9

    goto :goto_e6

    .line 74
    :cond_a9
    invoke-virtual {v11}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v11

    .line 75
    const-string v12, ".apk"

    invoke-virtual {v11, v12}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v12

    if-nez v12, :cond_b6

    goto :goto_e6

    .line 76
    :cond_b6
    invoke-virtual {v10}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v12

    const-string v13, "https://"

    invoke-virtual {v12, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v12

    if-nez v12, :cond_c3

    goto :goto_e6

    .line 77
    :cond_c3
    const-string v12, "unsigned"

    invoke-virtual {v11, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v12

    if-nez v12, :cond_e6

    const-string v12, "unaligned"

    invoke-virtual {v11, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v12

    if-eqz v12, :cond_d4

    goto :goto_e6

    .line 78
    :cond_d4
    const-string v12, "signed"

    invoke-virtual {v11, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_df

    .line 79
    nop

    .line 80
    move-object v1, v10

    goto :goto_ea

    .line 82
    :cond_df
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v11

    if-nez v11, :cond_e6

    .line 83
    move-object v9, v10

    .line 68
    :cond_e6
    :goto_e6
    add-int/lit8 v8, v8, 0x1

    goto :goto_85

    .line 67
    :cond_e9
    move-object v9, v1

    .line 87
    :cond_ea
    :goto_ea
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_f1

    goto :goto_f2

    :cond_f1
    move-object v1, v9

    .line 88
    :goto_f2
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_116

    .line 89
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "A new update ("

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ") is available, but this release does not include a direct APK download. Please try again later."

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/example/data/update/GithubReleaseParser;->failure(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 93
    :cond_116
    move v0, v5

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 94
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    .line 95
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_14a

    .line 96
    const-string v4, "\\r?\\n"

    invoke-virtual {v3, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    .line 97
    move v4, v0

    :goto_12d
    array-length v8, v3

    if-ge v4, v8, :cond_14a

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v8

    const/16 v9, 0xa

    if-ge v8, v9, :cond_14a

    .line 98
    aget-object v8, v3, v4

    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    .line 99
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_147

    .line 100
    invoke-interface {v5, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    :cond_147
    add-int/lit8 v4, v4, 0x1

    goto :goto_12d

    .line 105
    :cond_14a
    const-string v3, "mandatory"

    invoke-virtual {p0, v3, v0}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    .line 106
    new-instance v0, Lcom/example/data/update/UpdateManifest;

    move-object v4, v1

    move-object v1, v2

    move-wide v2, v6

    move v6, p0

    invoke-direct/range {v0 .. v6}, Lcom/example/data/update/UpdateManifest;-><init>(Ljava/lang/String;JLjava/lang/String;Ljava/util/List;Z)V

    .line 107
    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_15d
    .catchall {:try_start_71 .. :try_end_15d} :catchall_15e

    return-object p0

    .line 108
    :catchall_15e
    move-exception v0

    move-object p0, v0

    .line 109
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unable to check for updates: Invalid GitHub release metadata."

    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 110
    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p0

    .line 109
    invoke-static {p0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
