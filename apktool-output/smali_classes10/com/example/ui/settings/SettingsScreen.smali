.class public final Lcom/example/ui/settings/SettingsScreen;
.super Ljava/lang/Object;
.source "SettingsScreen.java"


# static fields
.field private static final D_BG_BOTTOM:I = -0xebe4cd

.field private static final D_BG_TOP:I = -0xd5dcc0

.field private static final D_CARD:I = -0xe3ddc8

.field private static final D_CARD_2:I = -0xdcd5be

.field private static final D_DIVIDER:I = -0xd4ccb0

.field private static final D_MUTED:I = -0x726953

.field private static final D_TEXT:I = -0x161209

.field private static final L_BG_BOTTOM:I = -0x90805

.field private static final L_BG_TOP:I = -0x12180a

.field private static final L_CARD:I = -0x1

.field private static final L_CARD_2:I = -0x80704

.field private static final L_DIVIDER:I = -0x12100b

.field private static final L_MUTED:I = -0x756f60

.field private static final L_TEXT:I = -0xe1dbcd


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 52
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/content/Context;)V
    .registers 1

    .line 32
    invoke-static {p0}, Lcom/example/ui/settings/SettingsScreen;->clearCache(Landroid/content/Context;)V

    return-void
.end method

.method static synthetic access$100(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V
    .registers 3

    .line 32
    invoke-static {p0, p1, p2}, Lcom/example/ui/settings/SettingsScreen;->showInfo(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$200(Landroid/content/Context;I)I
    .registers 2

    .line 32
    invoke-static {p0, p1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p0

    return p0
.end method

.method private static clearCache(Landroid/content/Context;)V
    .registers 6

    .line 457
    :try_start_0
    new-instance v0, Ljava/io/File;

    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v1

    const-string v2, "updates"

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/example/ui/settings/SettingsScreen;->deleteDir(Ljava/io/File;)V

    .line 458
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object p0

    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object p0

    .line 459
    if-eqz p0, :cond_37

    .line 460
    array-length v0, p0

    const/4 v1, 0x0

    :goto_1a
    if-ge v1, v0, :cond_37

    aget-object v2, p0, v1

    .line 461
    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    move-result v3

    if-eqz v3, :cond_33

    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v3

    const-string v4, ".apk"

    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_33

    invoke-virtual {v2}, Ljava/io/File;->delete()Z
    :try_end_33
    .catchall {:try_start_0 .. :try_end_33} :catchall_36

    .line 460
    :cond_33
    add-int/lit8 v1, v1, 0x1

    goto :goto_1a

    .line 464
    :catchall_36
    move-exception p0

    :cond_37
    nop

    .line 465
    return-void
.end method

.method private static crazyRow(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/content/Context;)V
    .registers 11

    .line 353
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result p3

    if-eqz p3, :cond_7

    return-void

    .line 354
    :cond_7
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->animScale()F

    move-result p3

    .line 355
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->crazyAnim()Z

    move-result v0

    const/high16 v1, 0x3f800000    # 1.0f

    if-nez v0, :cond_17

    invoke-static {p3, v1}, Ljava/lang/Math;->min(FF)F

    move-result p3

    .line 356
    :cond_17
    const/high16 v0, 0x43d20000    # 420.0f

    div-float/2addr v0, p3

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result p3

    int-to-long v2, p3

    const-wide/16 v4, 0x50

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    .line 358
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p3

    int-to-float p3, p3

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p3, v0

    invoke-virtual {p1, p3}, Landroid/view/View;->setPivotX(F)V

    .line 359
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p3

    int-to-float p3, p3

    div-float/2addr p3, v0

    invoke-virtual {p1, p3}, Landroid/view/View;->setPivotY(F)V

    .line 360
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->crazyAnim()Z

    move-result p3

    const/4 v0, 0x0

    if-eqz p3, :cond_47

    const/high16 p3, 0x43b40000    # 360.0f

    goto :goto_48

    :cond_47
    move p3, v0

    :goto_48
    invoke-virtual {p1, p3}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v2, v3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    new-instance p3, Landroid/view/animation/DecelerateInterpolator;

    const v6, 0x3fcccccd    # 1.6f

    invoke-direct {p3, v6}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 361
    invoke-virtual {p1, p3}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 363
    if-eqz p2, :cond_8a

    .line 364
    invoke-virtual {p2, v0}, Landroid/view/View;->setScaleX(F)V

    .line 365
    invoke-virtual {p2, v0}, Landroid/view/View;->setScaleY(F)V

    .line 366
    invoke-virtual {p2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v4, v5}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 367
    invoke-virtual {p1, v2, v3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    new-instance p2, Landroid/view/animation/OvershootInterpolator;

    const p3, 0x400ccccd    # 2.2f

    invoke-direct {p2, p3}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 370
    :cond_8a
    new-instance p1, Lcom/example/ui/settings/SettingsScreen$14;

    invoke-direct {p1}, Lcom/example/ui/settings/SettingsScreen$14;-><init>()V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 382
    return-void
.end method

.method private static deleteDir(Ljava/io/File;)V
    .registers 6

    .line 468
    if-eqz p0, :cond_29

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_9

    goto :goto_29

    .line 469
    :cond_9
    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    .line 470
    if-eqz v0, :cond_25

    .line 471
    array-length v1, v0

    const/4 v2, 0x0

    :goto_11
    if-ge v2, v1, :cond_25

    aget-object v3, v0, v2

    .line 472
    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    move-result v4

    if-eqz v4, :cond_1f

    invoke-static {v3}, Lcom/example/ui/settings/SettingsScreen;->deleteDir(Ljava/io/File;)V

    goto :goto_22

    .line 473
    :cond_1f
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 471
    :goto_22
    add-int/lit8 v2, v2, 0x1

    goto :goto_11

    .line 476
    :cond_25
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    .line 477
    return-void

    .line 468
    :cond_29
    :goto_29
    return-void
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    .line 490
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    int-to-float p1, p1

    mul-float/2addr p0, p1

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method private static expandParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;
    .registers 4

    .line 422
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 424
    const/16 v1, 0xc

    invoke-static {p0, v1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 425
    return-object v0
.end method

.method private static expandable(Landroid/content/Context;ZLjava/lang/String;Landroid/widget/LinearLayout;Z)Landroid/view/View;
    .registers 13

    .line 268
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 269
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 270
    if-eqz p1, :cond_f

    const v2, -0xdcd5be

    goto :goto_12

    :cond_f
    const v2, -0x80704

    :goto_12
    const/16 v3, 0x16

    invoke-static {v0, v2, v3, p0}, Lcom/example/ui/settings/SettingsScreen;->rounded(Landroid/view/View;IILandroid/content/Context;)V

    .line 272
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 273
    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 274
    const/16 v4, 0x10

    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 275
    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v5

    const/16 v6, 0xd

    invoke-static {p0, v6}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-static {p0, v6}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-virtual {v2, v5, v7, v4, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 277
    if-eqz p1, :cond_40

    const p1, -0x161209

    goto :goto_43

    :cond_40
    const p1, -0xe1dbcd

    :goto_43
    const/16 v4, 0xe

    invoke-static {p0, p2, v4, p1, v1}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object p1

    .line 278
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v5, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {p2, v3, v5, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 279
    invoke-virtual {v2, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 281
    new-instance p1, Landroid/widget/ImageView;

    invoke-direct {p1, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 282
    if-eqz p4, :cond_5f

    const p2, 0x1080003

    goto :goto_62

    :cond_5f
    const p2, 0x1080002

    :goto_62
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 283
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-direct {p2, v5, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 285
    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p2

    invoke-virtual {v0, v2, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 286
    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p2

    invoke-virtual {v0, p3, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 287
    if-eqz p4, :cond_87

    move p2, v3

    goto :goto_89

    :cond_87
    const/16 p2, 0x8

    :goto_89
    invoke-virtual {p3, p2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 289
    new-array p2, v1, [Z

    aput-boolean p4, p2, v3

    .line 290
    new-instance p4, Lcom/example/ui/settings/SettingsScreen$13;

    invoke-direct {p4, p2, p3, p0, p1}, Lcom/example/ui/settings/SettingsScreen$13;-><init>([ZLandroid/widget/LinearLayout;Landroid/content/Context;Landroid/widget/ImageView;)V

    invoke-virtual {v2, p4}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 317
    return-object v0
.end method

.method private static header(Landroid/content/Context;Z)Landroid/view/View;
    .registers 11

    .line 217
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 218
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 219
    const/16 v2, 0x10

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 220
    if-eqz p1, :cond_14

    const v3, -0xdcd5be

    goto :goto_17

    :cond_14
    const v3, -0x80704

    :goto_17
    const/16 v4, 0x12

    invoke-static {v0, v3, v4, p0}, Lcom/example/ui/settings/SettingsScreen;->rounded(Landroid/view/View;IILandroid/content/Context;)V

    .line 221
    const/16 v3, 0xc

    invoke-static {p0, v3}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    const/16 v5, 0xa

    invoke-static {p0, v5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-static {p0, v3}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {p0, v5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-virtual {v0, v4, v6, v3, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 224
    new-instance v3, Landroid/widget/ImageView;

    invoke-direct {v3, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 225
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const-string v6, "drawable"

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v7

    const-string v8, "app_logo"

    invoke-virtual {v4, v8, v6, v7}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v4

    .line 226
    if-eqz v4, :cond_4d

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 227
    :cond_4d
    sget-object v4, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 228
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v6, 0x2a

    invoke-static {p0, v6}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-static {p0, v6}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-direct {v4, v7, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 229
    invoke-virtual {v0, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 231
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 232
    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 233
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v7, -0x2

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-direct {v6, v1, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 234
    invoke-static {p0, v5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v1

    iput v1, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 235
    if-eqz p1, :cond_81

    const v1, -0x161209

    goto :goto_84

    :cond_81
    const v1, -0xe1dbcd

    :goto_84
    const-string v7, "Sharod Vromon"

    const/16 v8, 0xf

    invoke-static {p0, v7, v8, v1, v4}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v1

    .line 236
    if-eqz p1, :cond_92

    const p1, -0x726953

    goto :goto_95

    :cond_92
    const p1, -0x756f60

    :goto_95
    const-string v7, "\u00a9 Crafted by VIDESH KARMAKAR"

    const/16 v8, 0xb

    invoke-static {p0, v7, v8, p1, v4}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object p1

    .line 237
    invoke-virtual {v3, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 238
    invoke-virtual {v3, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 239
    invoke-virtual {v0, v3, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 241
    new-instance p1, Landroid/widget/ImageView;

    invoke-direct {p1, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 242
    const v1, 0x1080002

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 243
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-direct {v1, v3, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 245
    new-instance p1, Landroid/widget/ImageView;

    invoke-direct {p1, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 246
    const v1, 0x108004f

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 247
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v2, 0x16

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-direct {v1, v3, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 248
    invoke-static {p0, v5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, v1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 249
    invoke-virtual {v0, p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 251
    return-object v0
.end method

.method private static labelParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;
    .registers 4

    .line 413
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 415
    const/16 v1, 0x8

    invoke-static {p0, v1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v2

    iput v2, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 416
    const/16 v2, 0xe

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v2

    iput v2, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 417
    invoke-static {p0, v1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, v0, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 418
    return-object v0
.end method

.method private static ripple(I)Landroid/graphics/drawable/RippleDrawable;
    .registers 3

    .line 441
    new-instance v0, Landroid/graphics/drawable/RippleDrawable;

    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p0

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, v1}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    return-object v0
.end method

.method private static rounded(Landroid/view/View;IILandroid/content/Context;)V
    .registers 5

    .line 434
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 435
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 436
    invoke-static {p3, p2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 437
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 438
    return-void
.end method

.method private static row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 13

    .line 322
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 323
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 324
    const/16 v2, 0x10

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 325
    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    const/16 v4, 0xc

    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-virtual {v0, v3, v5, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 326
    if-eqz p1, :cond_29

    const v2, 0x33ffffff

    goto :goto_2b

    :cond_29
    const/high16 v2, 0x14000000

    :goto_2b
    invoke-static {v2}, Lcom/example/ui/settings/SettingsScreen;->ripple(I)Landroid/graphics/drawable/RippleDrawable;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 328
    new-instance v2, Landroid/widget/ImageView;

    invoke-direct {v2, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 329
    invoke-virtual {v2, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 330
    invoke-virtual {v2, p5}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 331
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/16 p5, 0x14

    invoke-static {p0, p5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {p0, p5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p5

    invoke-direct {p2, v3, p5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 333
    if-eqz p1, :cond_55

    const p2, -0x161209

    goto :goto_58

    :cond_55
    const p2, -0xe1dbcd

    :goto_58
    const/16 p5, 0xe

    const/4 v3, 0x1

    invoke-static {p0, p3, p5, p2, v3}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object p2

    .line 334
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x2

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {p3, v1, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 335
    invoke-static {p0, p5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p5

    iput p5, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 336
    invoke-virtual {v0, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 338
    const p2, 0x1020015

    if-eqz p4, :cond_90

    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p3

    if-lez p3, :cond_90

    .line 339
    if-eqz p1, :cond_81

    const p1, -0x726953

    goto :goto_84

    :cond_81
    const p1, -0x756f60

    :goto_84
    const/16 p3, 0xd

    invoke-static {p0, p4, p3, p1, v3}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object p1

    .line 340
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setId(I)V

    .line 341
    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 344
    :cond_90
    if-eqz p6, :cond_95

    .line 345
    invoke-virtual {v0, p6}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 347
    :cond_95
    invoke-virtual {v0, p2}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object p1

    invoke-static {v0, v2, p1, p0}, Lcom/example/ui/settings/SettingsScreen;->crazyRow(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/content/Context;)V

    .line 348
    return-object v0
.end method

.method private static rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;
    .registers 3

    .line 397
    new-instance p0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p1, -0x1

    const/4 v0, -0x2

    invoke-direct {p0, p1, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 399
    return-object p0
.end method

.method private static sectionLabel(Landroid/content/Context;ZLjava/lang/String;Z)Landroid/view/View;
    .registers 5

    .line 262
    if-eqz p1, :cond_6

    const p1, -0x726953

    goto :goto_9

    :cond_6
    const p1, -0x756f60

    :goto_9
    const/4 p3, 0x1

    const/16 v0, 0xc

    invoke-static {p0, p2, v0, p1, p3}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object p0

    .line 263
    return-object p0
.end method

.method public static show(Landroid/content/Context;)V
    .registers 18

    .line 55
    move-object/from16 v0, p0

    instance-of v1, v0, Landroid/app/Activity;

    if-nez v1, :cond_7

    return-void

    .line 56
    :cond_7
    move-object v2, v0

    check-cast v2, Landroid/app/Activity;

    .line 58
    :try_start_a
    invoke-virtual {v2}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-ne v0, v1, :cond_1e

    move v3, v10

    goto :goto_1f

    :cond_1e
    move v3, v9

    .line 61
    :goto_1f
    new-instance v0, Landroid/app/Dialog;

    invoke-direct {v0, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 62
    invoke-virtual {v0, v10}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 64
    new-instance v1, Landroid/widget/FrameLayout;

    invoke-direct {v1, v2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 65
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    sget-object v5, Landroid/graphics/drawable/GradientDrawable$Orientation;->TOP_BOTTOM:Landroid/graphics/drawable/GradientDrawable$Orientation;

    .line 67
    if-eqz v3, :cond_36

    const v6, -0xd5dcc0

    goto :goto_39

    :cond_36
    const v6, -0x12180a

    :goto_39
    if-eqz v3, :cond_3f

    const v7, -0xebe4cd

    goto :goto_42

    :cond_3f
    const v7, -0x90805

    :goto_42
    filled-new-array {v6, v7}, [I

    move-result-object v6

    invoke-direct {v4, v5, v6}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    .line 68
    invoke-virtual {v1, v4}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 69
    const/16 v12, 0x10

    invoke-static {v2, v12}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    const/16 v5, 0x16

    invoke-static {v2, v5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-static {v2, v12}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-static {v2, v12}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v8

    invoke-virtual {v1, v4, v6, v7, v8}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 71
    new-instance v4, Landroid/widget/ScrollView;

    invoke-direct {v4, v2}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 72
    invoke-virtual {v4, v9}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 73
    invoke-virtual {v4, v9}, Landroid/widget/ScrollView;->setClipToPadding(Z)V

    .line 74
    new-instance v13, Landroid/widget/LinearLayout;

    invoke-direct {v13, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 75
    invoke-virtual {v13, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 76
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v7, -0x2

    const/4 v14, -0x1

    invoke-direct {v6, v14, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v4, v13, v6}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 78
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v6, v14, v14}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v4, v6}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 82
    new-instance v15, Landroid/widget/LinearLayout;

    invoke-direct {v15, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 83
    invoke-virtual {v15, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 84
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v4}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 85
    if-eqz v3, :cond_9b

    const v6, -0xe3ddc8

    goto :goto_9c

    :cond_9b
    move v6, v14

    :goto_9c
    invoke-virtual {v4, v6}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 86
    const/16 v6, 0x1e

    invoke-static {v2, v6}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v4, v6}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 87
    invoke-virtual {v15, v4}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 88
    const/16 v4, 0xe

    invoke-static {v2, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-static {v2, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-static {v2, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v8

    invoke-static {v2, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-virtual {v15, v6, v7, v8, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 91
    invoke-static {v2, v3}, Lcom/example/ui/settings/SettingsScreen;->header(Landroid/content/Context;Z)Landroid/view/View;

    move-result-object v4

    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v15, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 94
    const-string v4, "DEVELOPER CREDITS"

    invoke-static {v2, v3, v4, v9}, Lcom/example/ui/settings/SettingsScreen;->sectionLabel(Landroid/content/Context;ZLjava/lang/String;Z)Landroid/view/View;

    move-result-object v4

    invoke-static {v2}, Lcom/example/ui/settings/SettingsScreen;->labelParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v15, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 95
    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 96
    invoke-virtual {v4, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 97
    if-eqz v3, :cond_e7

    const v6, -0xdcd5be

    goto :goto_ea

    :cond_e7
    const v6, -0x80704

    :goto_ea
    invoke-static {v4, v6, v5, v2}, Lcom/example/ui/settings/SettingsScreen;->rounded(Landroid/view/View;IILandroid/content/Context;)V

    .line 98
    const-string v5, "Developer Credits"

    const-string v6, "View"

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$1;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$1;-><init>(Landroid/app/Activity;)V

    move-object v7, v4

    const v4, 0x108003e

    move-object/from16 v16, v7

    const v7, -0xf3fa6

    move-object/from16 v11, v16

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 102
    invoke-static {v2, v9}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 98
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 103
    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v15, v11, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 106
    new-instance v11, Landroid/widget/LinearLayout;

    invoke-direct {v11, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 107
    invoke-virtual {v11, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 108
    const/16 v4, 0x8

    invoke-virtual {v11, v4}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 110
    const-string v4, "APPLICATION"

    invoke-static {v2, v3, v4}, Lcom/example/ui/settings/SettingsScreen;->subLabel(Landroid/content/Context;ZLjava/lang/String;)Landroid/view/View;

    move-result-object v4

    invoke-static {v2}, Lcom/example/ui/settings/SettingsScreen;->subLabelParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 111
    const-string v5, "Application Info"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$2;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$2;-><init>(Landroid/app/Activity;)V

    const v4, 0x1080034

    const v7, -0x168f90

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 120
    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 111
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 121
    const-string v5, "Check for Updates"

    const-string v6, "NEW"

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$3;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$3;-><init>(Landroid/app/Activity;)V

    const v4, 0x1080081

    const v7, -0x804d0b

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 130
    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 121
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 131
    const-string v5, "Storage & Cache"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$4;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$4;-><init>(Landroid/app/Activity;)V

    const v4, 0x108004e

    const v7, -0x743658

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 137
    invoke-static {v2, v9}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 131
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 139
    const-string v4, "PERSONALIZATION"

    invoke-static {v2, v3, v4}, Lcom/example/ui/settings/SettingsScreen;->subLabel(Landroid/content/Context;ZLjava/lang/String;)Landroid/view/View;

    move-result-object v4

    invoke-static {v2}, Lcom/example/ui/settings/SettingsScreen;->subLabelParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 140
    const-string v5, "Customize App"

    const-string v6, "18"

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$5;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$5;-><init>(Landroid/app/Activity;)V

    const v4, 0x1080042

    const v7, -0x486310

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 143
    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 140
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 144
    const-string v5, "Theme & Colors"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$6;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$6;-><init>(Landroid/app/Activity;)V

    const v4, 0x108003f

    const v7, -0xf594c

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 147
    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 144
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 148
    const-string v5, "Typography & Fonts"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$7;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$7;-><init>(Landroid/app/Activity;)V

    const v4, 0x108003e

    const v7, -0x164da4

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 151
    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 148
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 152
    const-string v5, "Motion & Animation"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$8;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$8;-><init>(Landroid/app/Activity;)V

    const v4, 0x1080024

    const v7, -0x804d0b

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 155
    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 152
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 156
    const-string v5, "Layout & Cards"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$9;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$9;-><init>(Landroid/app/Activity;)V

    const v4, 0x1080057

    const v7, -0x802c50

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 159
    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 156
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 160
    const-string v5, "Content Display"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$10;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$10;-><init>(Landroid/app/Activity;)V

    const v4, 0x1080053

    const v7, -0xa3695

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 163
    invoke-static {v2, v9}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 160
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 165
    const-string v4, "INFORMATION"

    invoke-static {v2, v3, v4}, Lcom/example/ui/settings/SettingsScreen;->subLabel(Landroid/content/Context;ZLjava/lang/String;)Landroid/view/View;

    move-result-object v4

    invoke-static {v2}, Lcom/example/ui/settings/SettingsScreen;->subLabelParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 166
    const-string v5, "About App"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$11;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$11;-><init>(Landroid/app/Activity;)V

    const v4, 0x1080041

    const v7, -0x802c50

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 171
    invoke-static {v2, v9}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 166
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 172
    const-string v4, "Work"

    invoke-static {v2, v3, v4, v11, v10}, Lcom/example/ui/settings/SettingsScreen;->expandable(Landroid/content/Context;ZLjava/lang/String;Landroid/widget/LinearLayout;Z)Landroid/view/View;

    move-result-object v4

    invoke-static {v2}, Lcom/example/ui/settings/SettingsScreen;->expandParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v15, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 176
    const-string v4, "Done"

    if-eqz v3, :cond_260

    const v11, -0xebe4cd

    goto :goto_261

    :cond_260
    move v11, v14

    :goto_261
    const/16 v5, 0xf

    invoke-static {v2, v4, v5, v11, v10}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v4

    .line 177
    const/16 v5, 0x11

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setGravity(I)V

    .line 178
    new-instance v5, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v5}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 179
    if-eqz v3, :cond_277

    const v3, -0x81695a

    goto :goto_27a

    :cond_277
    const v3, -0xe3d2c2

    :goto_27a
    invoke-virtual {v5, v3}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 180
    const/16 v3, 0x12

    invoke-static {v2, v3}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v5, v3}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 181
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 182
    const/16 v3, 0xd

    invoke-static {v2, v3}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-static {v2, v3}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-virtual {v4, v9, v5, v9, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 183
    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 184
    invoke-static {v2, v12}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v5

    iput v5, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 185
    invoke-virtual {v15, v4, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 186
    nop

    .line 187
    new-instance v3, Lcom/example/ui/settings/SettingsScreen$12;

    invoke-direct {v3, v0}, Lcom/example/ui/settings/SettingsScreen$12;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 191
    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v13, v15, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 193
    new-instance v3, Landroid/view/ViewGroup$LayoutParams;

    invoke-direct {v3, v14, v14}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v3}, Landroid/app/Dialog;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 195
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    .line 196
    if-eqz v1, :cond_2d1

    .line 197
    const v3, 0x106000d

    invoke-virtual {v1, v3}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 198
    invoke-virtual {v1, v14, v14}, Landroid/view/Window;->setLayout(II)V

    .line 199
    const v3, 0x3f0ccccd    # 0.55f

    invoke-virtual {v1, v3}, Landroid/view/Window;->setDimAmount(F)V

    .line 201
    :cond_2d1
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 204
    const/4 v0, 0x0

    invoke-virtual {v15, v0}, Landroid/widget/LinearLayout;->setAlpha(F)V

    .line 205
    const/16 v1, 0x1c

    invoke-static {v2, v1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v15, v1}, Landroid/widget/LinearLayout;->setTranslationY(F)V

    .line 206
    const v1, 0x3f70a3d7    # 0.94f

    invoke-virtual {v15, v1}, Landroid/widget/LinearLayout;->setScaleX(F)V

    .line 207
    invoke-virtual {v15, v1}, Landroid/widget/LinearLayout;->setScaleY(F)V

    .line 208
    invoke-virtual {v15}, Landroid/widget/LinearLayout;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v1, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    .line 209
    const-wide/16 v3, 0x1a4

    invoke-virtual {v0, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    new-instance v1, Landroid/view/animation/OvershootInterpolator;

    const v3, 0x3f8ccccd    # 1.1f

    invoke-direct {v1, v3}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 210
    invoke-static {v13, v2}, Lcom/example/ui/settings/SettingsScreen;->stagger(Landroid/widget/LinearLayout;Landroid/content/Context;)V
    :try_end_319
    .catchall {:try_start_a .. :try_end_319} :catchall_31a

    .line 213
    goto :goto_31b

    .line 211
    :catchall_31a
    move-exception v0

    .line 214
    :goto_31b
    return-void
.end method

.method private static showInfo(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V
    .registers 4

    .line 481
    :try_start_0
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 482
    invoke-virtual {v0, p1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 483
    invoke-virtual {p0, p2}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    const-string p1, "OK"

    .line 484
    const/4 p2, 0x0

    invoke-virtual {p0, p1, p2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 485
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;
    :try_end_17
    .catchall {:try_start_0 .. :try_end_17} :catchall_18

    goto :goto_19

    .line 486
    :catchall_18
    move-exception p0

    :goto_19
    nop

    .line 487
    return-void
.end method

.method private static stagger(Landroid/widget/LinearLayout;Landroid/content/Context;)V
    .registers 9

    .line 385
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    .line 386
    :cond_7
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    .line 387
    const/4 v1, 0x0

    :goto_c
    if-ge v1, v0, :cond_4e

    .line 388
    invoke-virtual {p0, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 389
    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/view/View;->setAlpha(F)V

    .line 390
    const/16 v4, 0x18

    invoke-static {p1, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {v2, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 391
    invoke-virtual {v2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-virtual {v2, v4}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const-wide/16 v3, 0x32

    int-to-long v5, v1

    mul-long/2addr v5, v3

    invoke-virtual {v2, v5, v6}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    .line 392
    const-wide/16 v3, 0x168

    invoke-virtual {v2, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    new-instance v3, Landroid/view/animation/DecelerateInterpolator;

    const v4, 0x3fa66666    # 1.3f

    invoke-direct {v3, v4}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 387
    add-int/lit8 v1, v1, 0x1

    goto :goto_c

    .line 394
    :cond_4e
    return-void
.end method

.method private static subLabel(Landroid/content/Context;ZLjava/lang/String;)Landroid/view/View;
    .registers 5

    .line 256
    if-eqz p1, :cond_6

    const p1, -0x726953

    goto :goto_9

    :cond_6
    const p1, -0x756f60

    :goto_9
    const/4 v0, 0x1

    const/16 v1, 0xa

    invoke-static {p0, p2, v1, p1, v0}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object p0

    .line 257
    const p1, 0x3e23d70a    # 0.16f

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 258
    return-object p0
.end method

.method private static subLabelParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;
    .registers 4

    .line 404
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 406
    const/16 v1, 0x12

    invoke-static {p0, v1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v1

    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 407
    const/16 v1, 0xa

    invoke-static {p0, v1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v1

    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 408
    const/4 v1, 0x4

    invoke-static {p0, v1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, v0, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 409
    return-object v0
.end method

.method private static text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;
    .registers 6

    .line 445
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 446
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 447
    int-to-float p0, p2

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 448
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 449
    const-string p0, "sans-serif"

    invoke-static {p0, p4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 450
    return-object v0
.end method

.method private static wrapMatch()Landroid/widget/LinearLayout$LayoutParams;
    .registers 3

    .line 429
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    return-object v0
.end method
