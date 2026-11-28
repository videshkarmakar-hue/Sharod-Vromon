.class public final Lcom/example/utils/IntentUtils;
.super Ljava/lang/Object;
.source "IntentUtils.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIntentUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntentUtils.kt\ncom/example/utils/IntentUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,170:1\n1788#2,4:171\n1491#2:175\n1516#2,3:176\n1519#2,3:186\n1869#2,2:190\n382#3,7:179\n216#4:189\n217#4:192\n*S KotlinDebug\n*F\n+ 1 IntentUtils.kt\ncom/example/utils/IntentUtils\n*L\n108#1:171,4\n112#1:175\n112#1:176,3\n112#1:186,3\n122#1:190,2\n112#1:179,7\n120#1:189\n120#1:192\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0008\u0006\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010\u000c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tJ\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0010\u001a\u00020\tJ\u001e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tJ*\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00162\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0019J \u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\t2\u0008\u0008\u0002\u0010\u001c\u001a\u00020\tJ \u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\t2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\t\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/example/utils/IntentUtils;",
        "",
        "<init>",
        "()V",
        "openGoogleMaps",
        "",
        "context",
        "Landroid/content/Context;",
        "query",
        "",
        "openNearbyToilets",
        "locationQuery",
        "openNearbyRestaurants",
        "openUrl",
        "url",
        "sendFeedback",
        "extraNotes",
        "sharePandal",
        "pandalName",
        "zone",
        "shareItinerary",
        "itineraryPandals",
        "",
        "Lcom/example/data/PandalItem;",
        "visitedIds",
        "",
        "copyToClipboard",
        "text",
        "label",
        "shareText",
        "title",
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

.field public static final INSTANCE:Lcom/example/utils/IntentUtils;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/example/utils/IntentUtils;

    invoke-direct {v0}, Lcom/example/utils/IntentUtils;-><init>()V

    sput-object v0, Lcom/example/utils/IntentUtils;->INSTANCE:Lcom/example/utils/IntentUtils;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic copyToClipboard$default(Lcom/example/utils/IntentUtils;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 144
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const-string p3, "Sharodiya Vromon"

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/example/utils/IntentUtils;->copyToClipboard(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic sendFeedback$default(Lcom/example/utils/IntentUtils;Landroid/content/Context;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 60
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const-string p2, ""

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/example/utils/IntentUtils;->sendFeedback(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic shareText$default(Lcom/example/utils/IntentUtils;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 155
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const-string p3, "Share"

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/example/utils/IntentUtils;->shareText(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final copyToClipboard(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "text"    # Ljava/lang/String;
    .param p3, "label"    # Ljava/lang/String;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "text"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "label"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    nop

    .line 146
    const/4 v0, 0x0

    :try_start_0
    const-string v1, "clipboard"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type android.content.ClipboardManager"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/content/ClipboardManager;

    .line 147
    .local v1, "clipboard":Landroid/content/ClipboardManager;
    move-object v2, p3

    check-cast v2, Ljava/lang/CharSequence;

    move-object v3, p2

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v2, v3}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object v2

    .line 148
    .local v2, "clip":Landroid/content/ClipData;
    invoke-virtual {v1, v2}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 149
    const-string v3, "Copied to clipboard!"

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {p1, v3, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v3

    invoke-virtual {v3}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .end local v1    # "clipboard":Landroid/content/ClipboardManager;
    .end local v2    # "clip":Landroid/content/ClipData;
    goto :goto_0

    .line 150
    :catch_0
    move-exception v1

    .line 151
    .local v1, "e":Ljava/lang/Exception;
    const-string v2, "Copy failed"

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {p1, v2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 153
    .end local v1    # "e":Ljava/lang/Exception;
    :goto_0
    return-void
.end method

.method public final openGoogleMaps(Landroid/content/Context;Ljava/lang/String;)V
    .locals 7
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "query"    # Ljava/lang/String;

    const-string v0, "https://www.google.com/maps/search/?api=1&query="

    const-string v1, "android.intent.action.VIEW"

    const-string v2, "context"

    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "query"

    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    nop

    .line 15
    :try_start_0
    invoke-static {p2}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 16
    .local v2, "encodedQuery":Ljava/lang/String;
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "geo:0,0?q="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    .line 17
    .local v3, "gmmIntentUri":Landroid/net/Uri;
    new-instance v4, Landroid/content/Intent;

    invoke-direct {v4, v1, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 18
    .local v4, "mapIntent":Landroid/content/Intent;
    const-string v5, "com.google.android.apps.maps"

    invoke-virtual {v4, v5}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    move-result-object v5

    if-eqz v5, :cond_0

    .line 20
    invoke-virtual {p1, v4}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    goto :goto_0

    .line 22
    :cond_0
    new-instance v5, Landroid/content/Intent;

    .line 23
    nop

    .line 24
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v6

    .line 22
    invoke-direct {v5, v1, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 26
    .local v5, "webMapIntent":Landroid/content/Intent;
    invoke-virtual {p1, v5}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .end local v2    # "encodedQuery":Ljava/lang/String;
    .end local v3    # "gmmIntentUri":Landroid/net/Uri;
    .end local v4    # "mapIntent":Landroid/content/Intent;
    .end local v5    # "webMapIntent":Landroid/content/Intent;
    goto :goto_0

    .line 28
    :catch_0
    move-exception v2

    .line 29
    .local v2, "e":Ljava/lang/Exception;
    nop

    .line 30
    :try_start_1
    new-instance v3, Landroid/content/Intent;

    .line 31
    nop

    .line 32
    invoke-static {p2}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    .line 30
    invoke-direct {v3, v1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 34
    .local v3, "webMapIntent":Landroid/content/Intent;
    invoke-virtual {p1, v3}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .end local v3    # "webMapIntent":Landroid/content/Intent;
    goto :goto_0

    .line 35
    :catch_1
    move-exception v0

    .line 36
    .local v0, "ex":Ljava/lang/Exception;
    invoke-virtual {v0}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Could not open map: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v3, 0x0

    invoke-static {p1, v1, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 39
    .end local v0    # "ex":Ljava/lang/Exception;
    .end local v2    # "e":Ljava/lang/Exception;
    :goto_0
    return-void
.end method

.method public final openNearbyRestaurants(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "locationQuery"    # Ljava/lang/String;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locationQuery"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    move-object v0, p2

    check-cast v0, Ljava/lang/CharSequence;

    const-string v1, "restaurant"

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    move-object v0, p2

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "restaurants and street food near "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 48
    .local v0, "query":Ljava/lang/String;
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/example/utils/IntentUtils;->openGoogleMaps(Landroid/content/Context;Ljava/lang/String;)V

    .line 49
    return-void
.end method

.method public final openNearbyToilets(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "locationQuery"    # Ljava/lang/String;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locationQuery"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    move-object v0, p2

    check-cast v0, Ljava/lang/CharSequence;

    const-string v1, "toilet"

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    move-object v0, p2

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "public toilet near "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 43
    .local v0, "query":Ljava/lang/String;
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/example/utils/IntentUtils;->openGoogleMaps(Landroid/content/Context;Ljava/lang/String;)V

    .line 44
    return-void
.end method

.method public final openUrl(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "url"    # Ljava/lang/String;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "url"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    nop

    .line 53
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 54
    .local v0, "intent":Landroid/content/Intent;
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .end local v0    # "intent":Landroid/content/Intent;
    goto :goto_0

    .line 55
    :catch_0
    move-exception v0

    .line 56
    .local v0, "e":Ljava/lang/Exception;
    invoke-virtual {v0}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Could not open link: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v2, 0x0

    invoke-static {p1, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 58
    .end local v0    # "e":Ljava/lang/Exception;
    :goto_0
    return-void
.end method

.method public final sendFeedback(Landroid/content/Context;Ljava/lang/String;)V
    .locals 7
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "extraNotes"    # Ljava/lang/String;

    const-string v0, "https://videshkarmakar.carrd.co/"

    const-string v1, "context"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "extraNotes"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    nop

    .line 62
    :try_start_0
    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.intent.action.SENDTO"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    move-object v2, v1

    .local v2, "$this$sendFeedback_u24lambda_u240\\1":Landroid/content/Intent;
    const/4 v3, 0x0

    .line 63
    .local v3, "$i$a$-apply-IntentUtils$sendFeedback$intent$1\\1\\62\\0":I
    const-string v4, "mailto:"

    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 64
    const-string v4, "android.intent.extra.SUBJECT"

    const-string v5, "User Feedback: Sharodiya Vromon App"

    invoke-virtual {v2, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 65
    const-string v4, "android.intent.extra.TEXT"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Hi Videsh,\n\nI would like to share feedback/suggestions for the Sharodiya Vromon app:\n\n"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, "\n\nApp version: V5.1.1.0\nDevice: Android"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 66
    nop

    .line 62
    .end local v2    # "$this$sendFeedback_u24lambda_u240\\1":Landroid/content/Intent;
    .end local v3    # "$i$a$-apply-IntentUtils$sendFeedback$intent$1\\1\\62\\0":I
    nop

    .line 67
    .local v1, "intent":Landroid/content/Intent;
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 68
    invoke-virtual {p1, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    goto :goto_0

    .line 70
    :cond_0
    invoke-virtual {p0, p1, v0}, Lcom/example/utils/IntentUtils;->openUrl(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .end local v1    # "intent":Landroid/content/Intent;
    goto :goto_0

    .line 72
    :catch_0
    move-exception v1

    .line 73
    .local v1, "e":Ljava/lang/Exception;
    invoke-virtual {p0, p1, v0}, Lcom/example/utils/IntentUtils;->openUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 75
    .end local v1    # "e":Ljava/lang/Exception;
    :goto_0
    return-void
.end method

.method public final shareItinerary(Landroid/content/Context;Ljava/util/List;Ljava/util/Set;)V
    .locals 25
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "itineraryPandals"    # Ljava/util/List;
    .param p3, "visitedIds"    # Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/example/data/PandalItem;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    const-string v0, "context"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "itineraryPandals"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "visitedIds"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    nop

    .line 102
    const/4 v4, 0x0

    :try_start_0
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 103
    const-string v0, "Your itinerary is empty! Add pandals first."

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v1, v0, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 104
    return-void

    .line 107
    :cond_0
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v0

    .line 108
    .local v0, "total":I
    move-object v5, v2

    check-cast v5, Ljava/lang/Iterable;

    .local v5, "$this$count\\1":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 171
    .local v6, "$i$f$count\\1\\108":I
    instance-of v7, v5, Ljava/util/Collection;

    if-eqz v7, :cond_1

    move-object v7, v5

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_1

    move v7, v4

    goto :goto_1

    .line 172
    :cond_1
    const/4 v7, 0x0

    .line 173
    .local v7, "count\\1":I
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_2
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_3

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .local v9, "element\\1":Ljava/lang/Object;
    move-object v10, v9

    check-cast v10, Lcom/example/data/PandalItem;

    .local v10, "it\\2":Lcom/example/data/PandalItem;
    const/4 v11, 0x0

    .line 108
    .local v11, "$i$a$-count-IntentUtils$shareItinerary$visitedCount$1\\2\\173\\0":I
    invoke-virtual {v10}, Lcom/example/data/PandalItem;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-interface {v3, v12}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v12

    .line 173
    .end local v10    # "it\\2":Lcom/example/data/PandalItem;
    .end local v11    # "$i$a$-count-IntentUtils$shareItinerary$visitedCount$1\\2\\173\\0":I
    if-eqz v12, :cond_2

    add-int/lit8 v7, v7, 0x1

    if-gez v7, :cond_2

    invoke-static {}, Lkotlin/collections/CollectionsKt;->throwCountOverflow()V

    .end local v9    # "element\\1":Ljava/lang/Object;
    goto :goto_0

    .line 174
    :cond_3
    nop

    .line 108
    .end local v5    # "$this$count\\1":Ljava/lang/Iterable;
    .end local v6    # "$i$f$count\\1\\108":I
    .end local v7    # "count\\1":I
    :goto_1
    nop

    .line 109
    .local v7, "visitedCount":I
    sub-int v5, v0, v7

    .line 112
    .local v5, "remainingCount":I
    move-object v6, v2

    check-cast v6, Ljava/lang/Iterable;

    .local v6, "$this$groupBy\\3":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 175
    .local v8, "$i$f$groupBy\\3\\112":I
    new-instance v9, Ljava/util/LinkedHashMap;

    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast v9, Ljava/util/Map;

    .local v9, "destination\\4":Ljava/util/Map;
    move-object v10, v6

    .local v10, "$this$groupByTo\\4":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 176
    .local v11, "$i$f$groupByTo\\4\\175":I
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_2
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_5

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    .line 177
    .local v13, "element\\4":Ljava/lang/Object;
    move-object v14, v13

    check-cast v14, Lcom/example/data/PandalItem;

    .local v14, "it\\7":Lcom/example/data/PandalItem;
    const/4 v15, 0x0

    .line 112
    .local v15, "$i$a$-groupBy-IntentUtils$shareItinerary$groupedByZone$1\\7\\177\\0":I
    invoke-virtual {v14}, Lcom/example/data/PandalItem;->getZone()Ljava/lang/String;

    move-result-object v16

    .line 177
    .end local v14    # "it\\7":Lcom/example/data/PandalItem;
    .end local v15    # "$i$a$-groupBy-IntentUtils$shareItinerary$groupedByZone$1\\7\\177\\0":I
    move-object/from16 v14, v16

    .line 178
    .local v14, "key\\4":Ljava/lang/Object;
    move-object v15, v9

    .local v15, "$this$getOrPut\\5":Ljava/util/Map;
    const/16 v16, 0x0

    .line 179
    .local v16, "$i$f$getOrPut\\5\\178":I
    invoke-interface {v15, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    .line 180
    .local v17, "value\\5":Ljava/lang/Object;
    if-nez v17, :cond_4

    .line 181
    const/16 v18, 0x0

    .line 178
    .local v18, "$i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1\\6\\181\\4":I
    new-instance v19, Ljava/util/ArrayList;

    invoke-direct/range {v19 .. v19}, Ljava/util/ArrayList;-><init>()V

    check-cast v19, Ljava/util/List;

    .line 181
    .end local v18    # "$i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1\\6\\181\\4":I
    move-object/from16 v18, v19

    .line 182
    .local v18, "answer\\5":Ljava/lang/Object;
    move-object/from16 v4, v18

    .end local v18    # "answer\\5":Ljava/lang/Object;
    .local v4, "answer\\5":Ljava/lang/Object;
    invoke-interface {v15, v14, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    move-object/from16 v18, v4

    .end local v4    # "answer\\5":Ljava/lang/Object;
    goto :goto_3

    .line 185
    :cond_4
    move-object/from16 v18, v17

    .line 180
    :goto_3
    nop

    .line 178
    .end local v15    # "$this$getOrPut\\5":Ljava/util/Map;
    .end local v16    # "$i$f$getOrPut\\5\\178":I
    .end local v17    # "value\\5":Ljava/lang/Object;
    check-cast v18, Ljava/util/List;

    move-object/from16 v4, v18

    .line 186
    .local v4, "list\\4":Ljava/util/List;
    invoke-interface {v4, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 v4, 0x0

    .end local v4    # "list\\4":Ljava/util/List;
    .end local v14    # "key\\4":Ljava/lang/Object;
    goto :goto_2

    .line 188
    .end local v13    # "element\\4":Ljava/lang/Object;
    :cond_5
    nop

    .line 175
    .end local v9    # "destination\\4":Ljava/util/Map;
    .end local v10    # "$this$groupByTo\\4":Ljava/lang/Iterable;
    .end local v11    # "$i$f$groupByTo\\4\\175":I
    nop

    .line 112
    .end local v6    # "$this$groupBy\\3":Ljava/lang/Iterable;
    .end local v8    # "$i$f$groupBy\\3\\112":I
    nop

    .line 114
    .local v9, "groupedByZone":Ljava/util/Map;
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .local v4, "sb":Ljava/lang/StringBuilder;
    const-string v6, "Durga Puja Hopping Itinerary\n"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    const-string v6, "\u09b6\u09be\u09b0\u09a6 \u09ad\u09cd\u09b0\u09ae\u09a3\n\n"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Overview: "

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v8, " Planned | "

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v8, " Visited | "

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v8, " Remaining\n\n"

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    const-string v6, "Pandal Route Plan:\n"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    move-object v6, v9

    .local v6, "$this$forEach\\8":Ljava/util/Map;
    const/4 v8, 0x0

    .line 189
    .local v8, "$i$f$forEach\\8\\120":I
    invoke-interface {v6}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_4
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_8

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Map$Entry;

    .local v11, "element\\8":Ljava/util/Map$Entry;
    const/4 v12, 0x0

    .local v12, "$i$a$-forEach-IntentUtils$shareItinerary$1\\9\\189\\0":I
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    .local v13, "zone\\9":Ljava/lang/String;
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/util/List;

    .line 121
    .local v14, "pandals\\9":Ljava/util/List;
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    move/from16 v16, v0

    .end local v0    # "total":I
    .local v16, "total":I
    const-string v0, ":\n"

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    move-object v0, v14

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$forEach\\10":Ljava/lang/Iterable;
    const/4 v15, 0x0

    .line 190
    .local v15, "$i$f$forEach\\10\\122":I
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_5
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v18
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object/from16 v20, v0

    .end local v0    # "$this$forEach\\10":Ljava/lang/Iterable;
    .local v20, "$this$forEach\\10":Ljava/lang/Iterable;
    const-string v0, "\n"

    if-eqz v18, :cond_7

    :try_start_1
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    .local v18, "element\\10":Ljava/lang/Object;
    move-object/from16 v21, v18

    check-cast v21, Lcom/example/data/PandalItem;

    .local v21, "p\\11":Lcom/example/data/PandalItem;
    const/16 v22, 0x0

    .line 123
    .local v22, "$i$a$-forEach-IntentUtils$shareItinerary$1$1\\11\\190\\9":I
    invoke-virtual/range {v21 .. v21}, Lcom/example/data/PandalItem;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const-string v2, "[Visited]"

    goto :goto_6

    :cond_6
    const-string v2, "[Planned]"

    .line 124
    .local v2, "statusText\\11":Ljava/lang/String;
    :goto_6
    invoke-virtual/range {v21 .. v21}, Lcom/example/data/PandalItem;->getName()Ljava/lang/String;

    move-result-object v3

    move/from16 v23, v5

    .end local v5    # "remainingCount":I
    .local v23, "remainingCount":I
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v24, v6

    .end local v6    # "$this$forEach\\8":Ljava/util/Map;
    .local v24, "$this$forEach\\8":Ljava/util/Map;
    const-string v6, "   \u2022 "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v5, " "

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    nop

    .line 190
    .end local v2    # "statusText\\11":Ljava/lang/String;
    .end local v21    # "p\\11":Lcom/example/data/PandalItem;
    .end local v22    # "$i$a$-forEach-IntentUtils$shareItinerary$1$1\\11\\190\\9":I
    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v0, v20

    move/from16 v5, v23

    move-object/from16 v6, v24

    .end local v18    # "element\\10":Ljava/lang/Object;
    goto :goto_5

    .line 191
    .end local v23    # "remainingCount":I
    .end local v24    # "$this$forEach\\8":Ljava/util/Map;
    .restart local v5    # "remainingCount":I
    .restart local v6    # "$this$forEach\\8":Ljava/util/Map;
    :cond_7
    move/from16 v23, v5

    move-object/from16 v24, v6

    .line 126
    .end local v5    # "remainingCount":I
    .end local v6    # "$this$forEach\\8":Ljava/util/Map;
    .end local v15    # "$i$f$forEach\\10\\122":I
    .end local v20    # "$this$forEach\\10":Ljava/lang/Iterable;
    .restart local v23    # "remainingCount":I
    .restart local v24    # "$this$forEach\\8":Ljava/util/Map;
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    nop

    .line 189
    .end local v12    # "$i$a$-forEach-IntentUtils$shareItinerary$1\\9\\189\\0":I
    .end local v13    # "zone\\9":Ljava/lang/String;
    .end local v14    # "pandals\\9":Ljava/util/List;
    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move/from16 v0, v16

    move/from16 v5, v23

    move-object/from16 v6, v24

    .end local v11    # "element\\8":Ljava/util/Map$Entry;
    goto/16 :goto_4

    .line 192
    .end local v16    # "total":I
    .end local v23    # "remainingCount":I
    .end local v24    # "$this$forEach\\8":Ljava/util/Map;
    .local v0, "total":I
    .restart local v5    # "remainingCount":I
    .restart local v6    # "$this$forEach\\8":Ljava/util/Map;
    :cond_8
    move/from16 v16, v0

    move/from16 v23, v5

    move-object/from16 v24, v6

    .line 129
    .end local v0    # "total":I
    .end local v5    # "remainingCount":I
    .end local v6    # "$this$forEach\\8":Ljava/util/Map;
    .end local v8    # "$i$f$forEach\\8\\120":I
    .restart local v16    # "total":I
    .restart local v23    # "remainingCount":I
    const-string v0, "Google Maps: https://www.google.com/maps/search/?api=1&query=Kolkata+Durga+Puja\n\n"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    const-string v0, "Made by VIDESH KARMAKAR"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    move-object v2, v0

    .local v2, "$this$shareItinerary_u24lambda_u246\\12":Landroid/content/Intent;
    const/4 v3, 0x0

    .line 133
    .local v3, "$i$a$-apply-IntentUtils$shareItinerary$sendIntent$1\\12\\132\\0":I
    const-string v5, "android.intent.action.SEND"

    invoke-virtual {v2, v5}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 134
    const-string v5, "android.intent.extra.TEXT"

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v5, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 135
    const-string v5, "text/plain"

    invoke-virtual {v2, v5}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 136
    nop

    .line 132
    .end local v2    # "$this$shareItinerary_u24lambda_u246\\12":Landroid/content/Intent;
    .end local v3    # "$i$a$-apply-IntentUtils$shareItinerary$sendIntent$1\\12\\132\\0":I
    nop

    .line 137
    .local v0, "sendIntent":Landroid/content/Intent;
    const-string v2, "Share Hopping Itinerary"

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v0, v2}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object v2

    .line 138
    .local v2, "shareIntent":Landroid/content/Intent;
    invoke-virtual {v1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .end local v0    # "sendIntent":Landroid/content/Intent;
    .end local v2    # "shareIntent":Landroid/content/Intent;
    .end local v4    # "sb":Ljava/lang/StringBuilder;
    .end local v7    # "visitedCount":I
    .end local v9    # "groupedByZone":Ljava/util/Map;
    .end local v16    # "total":I
    .end local v23    # "remainingCount":I
    goto :goto_7

    .line 139
    :catch_0
    move-exception v0

    .line 140
    .local v0, "e":Ljava/lang/Exception;
    const-string v2, "Could not share itinerary"

    check-cast v2, Ljava/lang/CharSequence;

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v2

    invoke-virtual {v2}, Landroid/widget/Toast;->show()V

    .line 142
    .end local v0    # "e":Ljava/lang/Exception;
    :goto_7
    return-void
.end method

.method public final sharePandal(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "pandalName"    # Ljava/lang/String;
    .param p3, "zone"    # Ljava/lang/String;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pandalName"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "zone"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    nop

    .line 81
    nop

    .line 82
    nop

    .line 84
    :try_start_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", Kolkata"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "\n                Durga Puja Hopping Invitation\n                Pandal: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "\n                Zone: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "\n                \n                Directions: https://www.google.com/maps/search/?api=1&query="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "\n                \n                Planned via \u09b6\u09be\u09b0\u09a6 \u09ad\u09cd\u09b0\u09ae\u09a3\n            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 87
    invoke-static {v0}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 79
    nop

    .line 88
    .local v0, "shareText":Ljava/lang/String;
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    move-object v2, v1

    .local v2, "$this$sharePandal_u24lambda_u241\\1":Landroid/content/Intent;
    const/4 v3, 0x0

    .line 89
    .local v3, "$i$a$-apply-IntentUtils$sharePandal$sendIntent$1\\1\\88\\0":I
    const-string v4, "android.intent.action.SEND"

    invoke-virtual {v2, v4}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 90
    const-string v4, "android.intent.extra.TEXT"

    invoke-virtual {v2, v4, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 91
    const-string v4, "text/plain"

    invoke-virtual {v2, v4}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 92
    nop

    .line 88
    .end local v2    # "$this$sharePandal_u24lambda_u241\\1":Landroid/content/Intent;
    .end local v3    # "$i$a$-apply-IntentUtils$sharePandal$sendIntent$1\\1\\88\\0":I
    nop

    .line 93
    .local v1, "sendIntent":Landroid/content/Intent;
    const-string v2, "Share Puja Pandal"

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v1, v2}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object v2

    .line 94
    .local v2, "shareIntent":Landroid/content/Intent;
    invoke-virtual {p1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .end local v0    # "shareText":Ljava/lang/String;
    .end local v1    # "sendIntent":Landroid/content/Intent;
    .end local v2    # "shareIntent":Landroid/content/Intent;
    goto :goto_0

    .line 95
    :catch_0
    move-exception v0

    .line 96
    .local v0, "e":Ljava/lang/Exception;
    const-string v1, "Sharing failed"

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v2, 0x0

    invoke-static {p1, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 98
    .end local v0    # "e":Ljava/lang/Exception;
    :goto_0
    return-void
.end method

.method public final shareText(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "text"    # Ljava/lang/String;
    .param p3, "title"    # Ljava/lang/String;

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "text"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "title"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    nop

    .line 157
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    move-object v1, v0

    .local v1, "$this$shareText_u24lambda_u247\\1":Landroid/content/Intent;
    const/4 v2, 0x0

    .line 158
    .local v2, "$i$a$-apply-IntentUtils$shareText$sendIntent$1\\1\\157\\0":I
    const-string v3, "android.intent.action.SEND"

    invoke-virtual {v1, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 159
    const-string v3, "android.intent.extra.TEXT"

    invoke-virtual {v1, v3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 160
    const-string v3, "text/plain"

    invoke-virtual {v1, v3}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 161
    nop

    .line 157
    .end local v1    # "$this$shareText_u24lambda_u247\\1":Landroid/content/Intent;
    .end local v2    # "$i$a$-apply-IntentUtils$shareText$sendIntent$1\\1\\157\\0":I
    nop

    .line 162
    .local v0, "sendIntent":Landroid/content/Intent;
    move-object v1, p3

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v0, v1}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    move-result-object v1

    .line 163
    .local v1, "shareIntent":Landroid/content/Intent;
    invoke-virtual {p1, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .end local v0    # "sendIntent":Landroid/content/Intent;
    .end local v1    # "shareIntent":Landroid/content/Intent;
    goto :goto_0

    .line 164
    :catch_0
    move-exception v0

    .line 165
    .local v0, "e":Ljava/lang/Exception;
    const-string v1, "Sharing failed"

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v2, 0x0

    invoke-static {p1, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 167
    .end local v0    # "e":Ljava/lang/Exception;
    :goto_0
    return-void
.end method
