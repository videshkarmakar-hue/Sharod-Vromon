.class public final Lcom/example/data/update/GithubReleaseParser;
.super Ljava/lang/Object;
.source "GithubReleaseParser.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static failure(Ljava/lang/String;)Ljava/lang/Object;
    .locals 2
    .param p0, "message"    # Ljava/lang/String;

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v0}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static parse(Lorg/json/JSONObject;)Ljava/lang/Object;
    .locals 16
    .param p0, "json"    # Lorg/json/JSONObject;

    move-object/from16 v0, p0

    const-string v7, ""

    :try_start_0
    # versionName = tag_name (fallback: release name)
    const-string v8, "tag_name"

    invoke-virtual {v0, v8, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_have_name

    const-string v8, "name"

    invoke-virtual {v0, v8, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    :cond_have_name
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_have_version_name

    const-string v8, "Unable to check for updates: Missing release tag."

    invoke-static {v8}, Lcom/example/data/update/GithubReleaseParser;->failure(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :cond_have_version_name
    const-string v8, "body"

    invoke-virtual {v0, v8, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    # versionCode from release body ("versionCode: 5111")
    const-wide/16 v3, -0x1

    const-string v8, "versionCode\\s*[:=]\\s*(\\d+)"

    invoke-static {v8}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v8

    invoke-virtual {v8, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v8

    invoke-virtual {v8}, Ljava/util/regex/Matcher;->find()Z

    move-result v9

    if-eqz v9, :cond_body_no_code

    const/4 v9, 0x1

    invoke-virtual {v8, v9}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_body_no_code

    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v3

    :cond_body_no_code
    const-wide/16 v14, 0x0

    cmp-long v9, v3, v14

    if-gtz v9, :cond_version_ready

    # fallback: digits of the release tag ("v5.1.1.1" -> 5111)
    const-string v8, "[^0-9]"

    invoke-virtual {v1, v8, v7}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_version_ready

    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v3

    :cond_version_ready
    const-wide/16 v14, 0x0

    cmp-long v9, v3, v14

    if-lez v9, :cond_bad_version

    # pick the best installable .apk asset (prefer a signed build)
    move-object v5, v7

    move-object v4, v7

    const-string v8, "assets"

    invoke-virtual {v0, v8}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v11

    if-eqz v11, :cond_assets_done

    invoke-virtual {v11}, Lorg/json/JSONArray;->length()I

    move-result v10

    const/4 v9, 0x0

    :goto_asset_loop
    if-ge v9, v10, :cond_assets_done

    invoke-virtual {v11, v9}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v12

    if-eqz v12, :cond_asset_next

    const-string v8, "name"

    invoke-virtual {v12, v8, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const-string v8, "browser_download_url"

    invoke-virtual {v12, v8, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_asset_next

    const-string v8, ".apk"

    const/4 v15, 0x1

    invoke-static {v13, v8, v15}, Lkotlin/text/StringsKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v8

    if-eqz v8, :cond_asset_next

    const-string v8, "https://"

    const/4 v15, 0x1

    invoke-static {v14, v8, v15}, Lkotlin/text/StringsKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v8

    if-eqz v8, :cond_asset_next

    const-string v8, "signed"

    const/4 v15, 0x1

    invoke-static {v13, v8, v15}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-eqz v8, :cond_asset_not_signed

    move-object v5, v14

    goto :cond_assets_done

    :cond_asset_not_signed
    const-string v8, "unsigned"

    const/4 v15, 0x1

    invoke-static {v13, v8, v15}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_asset_next

    const-string v8, "unaligned"

    const/4 v15, 0x1

    invoke-static {v13, v8, v15}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_asset_next

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_asset_next

    move-object v4, v14

    :cond_asset_next
    add-int/lit8 v9, v9, 0x1

    goto :goto_asset_loop

    :cond_assets_done
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_asset_checked

    move-object v5, v4

    :cond_asset_checked
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_have_apk_url

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "A new update ("

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    const-string v8, ") is available, but this release does not include a direct APK download. Please try again later."

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lcom/example/data/update/GithubReleaseParser;->failure(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :cond_have_apk_url
    # release notes: first 10 non-empty lines of the release body
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    check-cast v6, Ljava/util/List;

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_notes_done

    const-string v9, "\\r?\\n"

    invoke-virtual {v8, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v14

    array-length v10, v14

    const/4 v9, 0x0

    const/4 v15, 0x0

    :goto_note_loop
    if-ge v9, v10, :cond_notes_done

    aget-object v8, v14, v9

    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v12

    if-lez v12, :cond_note_next

    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v15, v15, 0x1

    const/16 v12, 0xa

    if-lt v15, v12, :cond_note_next

    goto :cond_notes_done

    :cond_note_next
    add-int/lit8 v9, v9, 0x1

    goto :goto_note_loop

    :cond_notes_done
    const-string v8, "mandatory"

    invoke-virtual {v0, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v13

    new-instance v7, Lcom/example/data/update/UpdateManifest;

    move-object v8, v1

    move-wide v9, v3

    move-object v11, v5

    move-object v12, v6

    invoke-direct/range {v7 .. v13}, Lcom/example/data/update/UpdateManifest;-><init>(Ljava/lang/String;JLjava/lang/String;Ljava/util/List;Z)V

    invoke-static {v7}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    goto :return_result

    :cond_bad_version
    const-string v8, "Unable to check for updates: Release is missing a valid versionCode."

    invoke-static {v8}, Lcom/example/data/update/GithubReleaseParser;->failure(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    :return_result
    return-object v1

    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_all

    :catch_all
    move-exception v9

    new-instance v8, Ljava/lang/IllegalArgumentException;

    const-string v10, "Unable to check for updates: Invalid GitHub release metadata."

    move-object v11, v9

    check-cast v11, Ljava/lang/Throwable;

    invoke-direct {v8, v10, v11}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    check-cast v8, Ljava/lang/Throwable;

    invoke-static {v8}, Lkotlin/ResultKt;->createFailure(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v8

    invoke-static {v8}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1
.end method
