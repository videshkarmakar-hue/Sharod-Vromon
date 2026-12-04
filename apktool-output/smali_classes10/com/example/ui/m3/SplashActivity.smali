.class public final Lcom/example/ui/m3/SplashActivity;
.super Landroid/app/Activity;
.source "SplashActivity.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/example/ui/m3/SplashActivity$CenterBlock;,
        Lcom/example/ui/m3/SplashActivity$Footer;,
        Lcom/example/ui/m3/SplashActivity$ParticleField;
    }
.end annotation


# static fields
.field private static final BG:I = -0xf4f3f0

.field private static final GOLD:I = -0x4779d5

.field private static final HAIRLINE:I = -0xd5d0c6

.field private static final INK:I = -0xc0b08

.field private static final MUTED:I = -0x655f52

.field private static final OVERSHOOT:Landroid/view/animation/Interpolator;

.field private static final RIPPLE:I = 0x33ffffff

.field private static final SMOOTH:Landroid/view/animation/Interpolator;

.field private static final SURFACE:I = -0xe8e5df


# instance fields
.field private final ambient:[Landroid/animation/ObjectAnimator;

.field private ambientCount:I

.field private particles:Lcom/example/ui/m3/SplashActivity$ParticleField;


# direct methods
.method static constructor <clinit>()V
    .registers 2

    .line 50
    new-instance v0, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    sput-object v0, Lcom/example/ui/m3/SplashActivity;->SMOOTH:Landroid/view/animation/Interpolator;

    .line 51
    new-instance v0, Landroid/view/animation/OvershootInterpolator;

    const v1, 0x400ccccd    # 2.2f

    invoke-direct {v0, v1}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    sput-object v0, Lcom/example/ui/m3/SplashActivity;->OVERSHOOT:Landroid/view/animation/Interpolator;

    return-void
.end method

.method public constructor <init>()V
    .registers 2

    .line 40
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 53
    const/16 v0, 0xa

    new-array v0, v0, [Landroid/animation/ObjectAnimator;

    iput-object v0, p0, Lcom/example/ui/m3/SplashActivity;->ambient:[Landroid/animation/ObjectAnimator;

    .line 54
    const/4 v0, 0x0

    iput v0, p0, Lcom/example/ui/m3/SplashActivity;->ambientCount:I

    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/m3/SplashActivity;Lcom/example/ui/m3/SplashActivity$CenterBlock;Lcom/example/ui/m3/SplashActivity$Footer;)V
    .registers 3

    .line 40
    invoke-direct {p0, p1, p2}, Lcom/example/ui/m3/SplashActivity;->startCrazyAnimation(Lcom/example/ui/m3/SplashActivity$CenterBlock;Lcom/example/ui/m3/SplashActivity$Footer;)V

    return-void
.end method

.method static synthetic access$200(Lcom/example/ui/m3/SplashActivity;)V
    .registers 1

    .line 40
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->openGuide()V

    return-void
.end method

.method private ambient(Landroid/animation/ObjectAnimator;)V
    .registers 5

    .line 211
    iget v0, p0, Lcom/example/ui/m3/SplashActivity;->ambientCount:I

    iget-object v1, p0, Lcom/example/ui/m3/SplashActivity;->ambient:[Landroid/animation/ObjectAnimator;

    array-length v1, v1

    if-ge v0, v1, :cond_11

    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity;->ambient:[Landroid/animation/ObjectAnimator;

    iget v1, p0, Lcom/example/ui/m3/SplashActivity;->ambientCount:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lcom/example/ui/m3/SplashActivity;->ambientCount:I

    aput-object p1, v0, v1

    .line 212
    :cond_11
    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->start()V

    .line 213
    return-void
.end method

.method private applyWindow()V
    .registers 6

    .line 394
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 395
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    const v2, -0xf4f3f0

    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 396
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1e

    const/4 v4, 0x0

    if-lt v1, v3, :cond_2b

    .line 398
    :try_start_16
    invoke-virtual {v0, v4}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 399
    invoke-virtual {v0, v4}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 400
    invoke-virtual {v0}, Landroid/view/Window;->getInsetsController()Landroid/view/WindowInsetsController;

    move-result-object v0

    .line 401
    if-eqz v0, :cond_2a

    .line 402
    nop

    .line 404
    const/16 v1, 0x18

    invoke-interface {v0, v4, v1}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V
    :try_end_28
    .catchall {:try_start_16 .. :try_end_28} :catchall_29

    goto :goto_2a

    .line 406
    :catchall_29
    move-exception v0

    .line 407
    :cond_2a
    :goto_2a
    goto :goto_3a

    .line 410
    :cond_2b
    :try_start_2b
    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 411
    invoke-virtual {v0, v2}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 412
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/view/View;->setSystemUiVisibility(I)V
    :try_end_38
    .catchall {:try_start_2b .. :try_end_38} :catchall_39

    .line 414
    goto :goto_3a

    .line 413
    :catchall_39
    move-exception v0

    .line 416
    :goto_3a
    return-void
.end method

.method private bottom()Landroid/widget/FrameLayout$LayoutParams;
    .registers 4

    .line 382
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 384
    const/16 v1, 0x50

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 385
    return-object v0
.end method

.method private cancelAmbient()V
    .registers 4

    .line 216
    const/4 v0, 0x0

    move v1, v0

    :goto_2
    iget v2, p0, Lcom/example/ui/m3/SplashActivity;->ambientCount:I

    if-ge v1, v2, :cond_16

    .line 217
    iget-object v2, p0, Lcom/example/ui/m3/SplashActivity;->ambient:[Landroid/animation/ObjectAnimator;

    aget-object v2, v2, v1

    if-eqz v2, :cond_13

    iget-object v2, p0, Lcom/example/ui/m3/SplashActivity;->ambient:[Landroid/animation/ObjectAnimator;

    aget-object v2, v2, v1

    invoke-virtual {v2}, Landroid/animation/ObjectAnimator;->cancel()V

    .line 216
    :cond_13
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 219
    :cond_16
    iput v0, p0, Lcom/example/ui/m3/SplashActivity;->ambientCount:I

    .line 220
    return-void
.end method

.method private centerBlock()Lcom/example/ui/m3/SplashActivity$CenterBlock;
    .registers 11

    .line 225
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 226
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 227
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 229
    new-instance v2, Landroid/widget/FrameLayout;

    invoke-direct {v2, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 230
    const/high16 v3, 0x43180000    # 152.0f

    invoke-direct {p0, v3}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v3

    .line 231
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v4, v3, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v4}, Landroid/widget/FrameLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 233
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->ring()Landroid/view/View;

    move-result-object v3

    .line 234
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->ring()Landroid/view/View;

    move-result-object v4

    .line 235
    const/high16 v5, 0x42f80000    # 124.0f

    invoke-direct {p0, v5}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v6

    invoke-direct {p0, v6}, Lcom/example/ui/m3/SplashActivity;->centerParams(I)Landroid/widget/FrameLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v2, v3, v6}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 236
    invoke-direct {p0, v5}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v5

    invoke-direct {p0, v5}, Lcom/example/ui/m3/SplashActivity;->centerParams(I)Landroid/widget/FrameLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 238
    new-instance v5, Landroid/widget/ImageView;

    invoke-direct {v5, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 239
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const-string v7, "drawable"

    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getPackageName()Ljava/lang/String;

    move-result-object v8

    const-string v9, "app_logo"

    invoke-virtual {v6, v9, v7, v8}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v6

    .line 240
    if-eqz v6, :cond_59

    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 241
    :cond_59
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v6

    iget v6, v6, Landroid/content/pm/ApplicationInfo;->labelRes:I

    invoke-virtual {p0, v6}, Lcom/example/ui/m3/SplashActivity;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 242
    const/high16 v6, 0x42d00000    # 104.0f

    invoke-direct {p0, v6}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v6

    invoke-direct {p0, v6}, Lcom/example/ui/m3/SplashActivity;->centerParams(I)Landroid/widget/FrameLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v2, v5, v6}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 244
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 246
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v2

    .line 247
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v6

    .line 246
    invoke-virtual {v2, v6}, Landroid/content/pm/ApplicationInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const/high16 v6, 0x41f00000    # 30.0f

    const v7, -0xc0b08

    invoke-direct {p0, v2, v6, v7, v1}, Lcom/example/ui/m3/SplashActivity;->text(Ljava/lang/String;FII)Landroid/widget/TextView;

    move-result-object v1

    .line 248
    const v2, 0x3c23d70a    # 0.01f

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 249
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v6, -0x2

    invoke-direct {v2, v6, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 252
    const/high16 v7, 0x41a00000    # 20.0f

    invoke-direct {p0, v7}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v7

    iput v7, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 253
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 255
    const v2, -0x655f52

    const/4 v7, 0x0

    const-string v8, "DURGA PUJA GUIDE"

    const/high16 v9, 0x41300000    # 11.0f

    invoke-direct {p0, v8, v9, v2, v7}, Lcom/example/ui/m3/SplashActivity;->text(Ljava/lang/String;FII)Landroid/widget/TextView;

    move-result-object v2

    .line 256
    const v7, 0x3e8f5c29    # 0.28f

    invoke-virtual {v2, v7}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 257
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v7, v6, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 260
    const/high16 v6, 0x41000000    # 8.0f

    invoke-direct {p0, v6}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v6

    iput v6, v7, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 261
    invoke-virtual {v0, v2, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 263
    new-instance v6, Landroid/view/View;

    invoke-direct {v6, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 264
    const v7, -0x4779d5

    invoke-virtual {v6, v7}, Landroid/view/View;->setBackgroundColor(I)V

    .line 265
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v8, 0x41d00000    # 26.0f

    invoke-direct {p0, v8}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v8

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-direct {p0, v9}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v9

    invoke-direct {v7, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 266
    const/high16 v8, 0x41b00000    # 22.0f

    invoke-direct {p0, v8}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v8

    iput v8, v7, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 267
    invoke-virtual {v0, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 269
    new-instance v7, Lcom/example/ui/m3/SplashActivity$CenterBlock;

    const/4 v8, 0x0

    invoke-direct {v7, v8}, Lcom/example/ui/m3/SplashActivity$CenterBlock;-><init>(Lcom/example/ui/m3/SplashActivity$1;)V

    .line 270
    iput-object v0, v7, Lcom/example/ui/m3/SplashActivity$CenterBlock;->view:Landroid/view/View;

    .line 271
    iput-object v5, v7, Lcom/example/ui/m3/SplashActivity$CenterBlock;->logo:Landroid/widget/ImageView;

    .line 272
    iput-object v1, v7, Lcom/example/ui/m3/SplashActivity$CenterBlock;->name:Landroid/widget/TextView;

    .line 273
    iput-object v2, v7, Lcom/example/ui/m3/SplashActivity$CenterBlock;->tagline:Landroid/widget/TextView;

    .line 274
    iput-object v6, v7, Lcom/example/ui/m3/SplashActivity$CenterBlock;->rule:Landroid/view/View;

    .line 275
    iput-object v3, v7, Lcom/example/ui/m3/SplashActivity$CenterBlock;->ringA:Landroid/view/View;

    .line 276
    iput-object v4, v7, Lcom/example/ui/m3/SplashActivity$CenterBlock;->ringB:Landroid/view/View;

    .line 277
    return-object v7
.end method

.method private centerParams(I)Landroid/widget/FrameLayout$LayoutParams;
    .registers 3

    .line 293
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v0, p1, p1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 294
    const/16 p1, 0x11

    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 295
    return-object v0
.end method

.method private centered()Landroid/widget/FrameLayout$LayoutParams;
    .registers 3

    .line 375
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 377
    const/16 v1, 0x11

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 378
    return-object v0
.end method

.method private dp(F)I
    .registers 4

    .line 389
    nop

    .line 390
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    .line 389
    const/4 v1, 0x1

    invoke-static {v1, p1, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    return p1
.end method

.method private floatAnimator(Landroid/view/View;FJJ)Landroid/animation/ObjectAnimator;
    .registers 12

    .line 193
    sget-object v0, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    neg-float p2, p2

    const/4 v1, 0x2

    new-array v2, v1, [F

    const/4 v3, 0x0

    const/4 v4, 0x0

    aput v3, v2, v4

    const/4 v3, 0x1

    aput p2, v2, v3

    invoke-static {p1, v0, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object p1

    .line 195
    invoke-virtual {p1, p3, p4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 196
    invoke-virtual {p1, p5, p6}, Landroid/animation/ObjectAnimator;->setStartDelay(J)V

    .line 197
    const/4 p2, -0x1

    invoke-virtual {p1, p2}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    .line 198
    invoke-virtual {p1, v1}, Landroid/animation/ObjectAnimator;->setRepeatMode(I)V

    .line 199
    sget-object p2, Lcom/example/ui/m3/SplashActivity;->SMOOTH:Landroid/view/animation/Interpolator;

    invoke-virtual {p1, p2}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 200
    return-object p1
.end method

.method private footer()Lcom/example/ui/m3/SplashActivity$Footer;
    .registers 13

    .line 299
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 300
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 301
    const/high16 v2, 0x42000000    # 32.0f

    invoke-direct {p0, v2}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v3

    invoke-direct {p0, v2}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v2

    const/high16 v4, 0x41f00000    # 30.0f

    invoke-direct {p0, v4}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v4

    const/4 v5, 0x0

    invoke-virtual {v0, v3, v5, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 303
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 304
    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 305
    const/16 v3, 0x11

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 306
    const/high16 v4, 0x42600000    # 56.0f

    invoke-direct {p0, v4}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v6

    invoke-virtual {v2, v6}, Landroid/widget/LinearLayout;->setMinimumHeight(I)V

    .line 307
    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setClickable(Z)V

    .line 308
    const-string v6, "Get Started"

    invoke-virtual {v2, v6}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 309
    new-instance v7, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v7}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 310
    const v8, -0xe8e5df

    invoke-virtual {v7, v8}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 311
    const/high16 v8, 0x41e00000    # 28.0f

    invoke-direct {p0, v8}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v8

    int-to-float v8, v8

    invoke-virtual {v7, v8}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 312
    const/high16 v8, 0x3f800000    # 1.0f

    invoke-direct {p0, v8}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v8

    const v9, -0xd5d0c6

    invoke-virtual {v7, v8, v9}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 313
    new-instance v8, Landroid/graphics/drawable/RippleDrawable;

    const v9, 0x33ffffff

    invoke-static {v9}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v9

    const/4 v10, 0x0

    invoke-direct {v8, v9, v7, v10}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v2, v8}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 315
    const/high16 v7, 0x41800000    # 16.0f

    const v8, -0xc0b08

    invoke-direct {p0, v6, v7, v8, v1}, Lcom/example/ui/m3/SplashActivity;->text(Ljava/lang/String;FII)Landroid/widget/TextView;

    move-result-object v1

    .line 316
    const v6, 0x3c23d70a    # 0.01f

    invoke-virtual {v1, v6}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 317
    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 319
    new-instance v1, Landroid/widget/ImageView;

    invoke-direct {v1, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 320
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const-string v7, "drawable"

    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getPackageName()Ljava/lang/String;

    move-result-object v9

    const-string v11, "rf_arrow_right"

    invoke-virtual {v6, v11, v7, v9}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v6

    .line 321
    if-eqz v6, :cond_9b

    .line 322
    invoke-virtual {v1, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 323
    invoke-virtual {v1, v8}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 325
    :cond_9b
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v7, 0x41900000    # 18.0f

    invoke-direct {p0, v7}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v8

    invoke-direct {p0, v7}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v9

    invoke-direct {v6, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 326
    const/high16 v8, 0x41200000    # 10.0f

    invoke-direct {p0, v8}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v8

    iput v8, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 327
    invoke-virtual {v2, v1, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 329
    new-instance v1, Lcom/example/ui/m3/SplashActivity$3;

    invoke-direct {v1, p0}, Lcom/example/ui/m3/SplashActivity$3;-><init>(Lcom/example/ui/m3/SplashActivity;)V

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 336
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 337
    invoke-direct {p0, v4}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v4

    const/4 v6, -0x1

    invoke-direct {v1, v6, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 336
    invoke-virtual {v0, v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 339
    const/high16 v1, 0x41400000    # 12.0f

    const v4, -0x837d71

    const-string v8, "Crafted by Videsh Karmakar"

    invoke-direct {p0, v8, v1, v4, v5}, Lcom/example/ui/m3/SplashActivity;->text(Ljava/lang/String;FII)Landroid/widget/TextView;

    move-result-object v1

    .line 341
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 342
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x2

    invoke-direct {v3, v6, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 344
    invoke-direct {p0, v7}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 345
    invoke-virtual {v0, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 347
    new-instance v3, Lcom/example/ui/m3/SplashActivity$Footer;

    invoke-direct {v3, v10}, Lcom/example/ui/m3/SplashActivity$Footer;-><init>(Lcom/example/ui/m3/SplashActivity$1;)V

    .line 348
    iput-object v0, v3, Lcom/example/ui/m3/SplashActivity$Footer;->view:Landroid/view/View;

    .line 349
    iput-object v2, v3, Lcom/example/ui/m3/SplashActivity$Footer;->button:Landroid/widget/LinearLayout;

    .line 350
    iput-object v1, v3, Lcom/example/ui/m3/SplashActivity$Footer;->credit:Landroid/widget/TextView;

    .line 351
    return-object v3
.end method

.method private openGuide()V
    .registers 3

    .line 356
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 357
    const-string v1, "com.example.ui.m3.MaterialActivity"

    invoke-virtual {v0, p0, v1}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 358
    invoke-virtual {p0, v0}, Lcom/example/ui/m3/SplashActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_d
    .catchall {:try_start_0 .. :try_end_d} :catchall_e

    .line 360
    goto :goto_f

    .line 359
    :catchall_e
    move-exception v0

    .line 361
    :goto_f
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->finish()V

    .line 362
    return-void
.end method

.method private pulseRing(Landroid/view/View;J)V
    .registers 9

    .line 170
    sget-object v0, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    const/4 v1, 0x2

    new-array v2, v1, [F

    fill-array-data v2, :array_5a

    invoke-static {p1, v0, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v0

    .line 171
    sget-object v2, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    new-array v3, v1, [F

    fill-array-data v3, :array_62

    invoke-static {p1, v2, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v2

    .line 172
    sget-object v3, Landroid/view/View;->ALPHA:Landroid/util/Property;

    new-array v1, v1, [F

    fill-array-data v1, :array_6a

    invoke-static {p1, v3, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object p1

    .line 173
    nop

    .line 174
    const-wide/16 v3, 0x76c

    invoke-virtual {v0, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 175
    invoke-virtual {v2, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 176
    invoke-virtual {p1, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 177
    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    .line 178
    invoke-virtual {v2, v1}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    .line 179
    invoke-virtual {p1, v1}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    .line 180
    sget-object v1, Lcom/example/ui/m3/SplashActivity;->SMOOTH:Landroid/view/animation/Interpolator;

    invoke-virtual {v0, v1}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 181
    sget-object v1, Lcom/example/ui/m3/SplashActivity;->SMOOTH:Landroid/view/animation/Interpolator;

    invoke-virtual {v2, v1}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 182
    sget-object v1, Lcom/example/ui/m3/SplashActivity;->SMOOTH:Landroid/view/animation/Interpolator;

    invoke-virtual {p1, v1}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 183
    invoke-virtual {v0, p2, p3}, Landroid/animation/ObjectAnimator;->setStartDelay(J)V

    .line 184
    invoke-virtual {v2, p2, p3}, Landroid/animation/ObjectAnimator;->setStartDelay(J)V

    .line 185
    invoke-virtual {p1, p2, p3}, Landroid/animation/ObjectAnimator;->setStartDelay(J)V

    .line 186
    invoke-direct {p0, v0}, Lcom/example/ui/m3/SplashActivity;->ambient(Landroid/animation/ObjectAnimator;)V

    .line 187
    invoke-direct {p0, v2}, Lcom/example/ui/m3/SplashActivity;->ambient(Landroid/animation/ObjectAnimator;)V

    .line 188
    invoke-direct {p0, p1}, Lcom/example/ui/m3/SplashActivity;->ambient(Landroid/animation/ObjectAnimator;)V

    .line 189
    return-void

    :array_5a
    .array-data 4
        0x3f59999a    # 0.85f
        0x3faccccd    # 1.35f
    .end array-data

    :array_62
    .array-data 4
        0x3f59999a    # 0.85f
        0x3faccccd    # 1.35f
    .end array-data

    :array_6a
    .array-data 4
        0x3f266666    # 0.65f
        0x0
    .end array-data
.end method

.method private reveal(Landroid/view/View;JJ)V
    .registers 8

    .line 204
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 205
    const/high16 v1, 0x41900000    # 18.0f

    invoke-direct {p0, v1}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 206
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 207
    invoke-virtual {p1, p4, p5}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    sget-object p2, Lcom/example/ui/m3/SplashActivity;->OVERSHOOT:Landroid/view/animation/Interpolator;

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 208
    return-void
.end method

.method private ring()Landroid/view/View;
    .registers 5

    .line 281
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 282
    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 283
    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 284
    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 285
    const/high16 v2, 0x40000000    # 2.0f

    invoke-direct {p0, v2}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v2

    const v3, -0x664779d5

    invoke-virtual {v1, v2, v3}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 286
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 287
    const/high16 v1, 0x42780000    # 62.0f

    invoke-direct {p0, v1}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v0, v2}, Landroid/view/View;->setPivotX(F)V

    .line 288
    invoke-direct {p0, v1}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setPivotY(F)V

    .line 289
    return-object v0
.end method

.method private startCrazyAnimation(Lcom/example/ui/m3/SplashActivity$CenterBlock;Lcom/example/ui/m3/SplashActivity$Footer;)V
    .registers 19

    .line 105
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget-object v3, v1, Lcom/example/ui/m3/SplashActivity$CenterBlock;->logo:Landroid/widget/ImageView;

    .line 106
    iget-object v7, v1, Lcom/example/ui/m3/SplashActivity$CenterBlock;->name:Landroid/widget/TextView;

    .line 107
    iget-object v8, v1, Lcom/example/ui/m3/SplashActivity$CenterBlock;->tagline:Landroid/widget/TextView;

    .line 108
    iget-object v9, v1, Lcom/example/ui/m3/SplashActivity$CenterBlock;->rule:Landroid/view/View;

    .line 109
    iget-object v4, v1, Lcom/example/ui/m3/SplashActivity$CenterBlock;->ringA:Landroid/view/View;

    .line 110
    iget-object v1, v1, Lcom/example/ui/m3/SplashActivity$CenterBlock;->ringB:Landroid/view/View;

    .line 111
    iget-object v10, v2, Lcom/example/ui/m3/SplashActivity$Footer;->button:Landroid/widget/LinearLayout;

    .line 112
    iget-object v11, v2, Lcom/example/ui/m3/SplashActivity$Footer;->credit:Landroid/widget/TextView;

    .line 115
    const/4 v12, 0x0

    invoke-virtual {v3, v12}, Landroid/widget/ImageView;->setAlpha(F)V

    .line 116
    const v2, 0x3f0ccccd    # 0.55f

    invoke-virtual {v3, v2}, Landroid/widget/ImageView;->setScaleX(F)V

    .line 117
    invoke-virtual {v3, v2}, Landroid/widget/ImageView;->setScaleY(F)V

    .line 118
    const/high16 v2, -0x3ec00000    # -12.0f

    invoke-virtual {v3, v2}, Landroid/widget/ImageView;->setRotation(F)V

    .line 119
    invoke-virtual {v3}, Landroid/widget/ImageView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-virtual {v2, v13}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2, v13}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2, v13}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2, v12}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    .line 120
    const-wide/16 v5, 0x78

    invoke-virtual {v2, v5, v6}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const-wide/16 v14, 0x2f8

    invoke-virtual {v2, v14, v15}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    sget-object v5, Lcom/example/ui/m3/SplashActivity;->OVERSHOOT:Landroid/view/animation/Interpolator;

    invoke-virtual {v2, v5}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 123
    invoke-virtual {v4, v12}, Landroid/view/View;->setAlpha(F)V

    .line 124
    invoke-virtual {v1, v12}, Landroid/view/View;->setAlpha(F)V

    .line 125
    const-wide/16 v5, 0x0

    invoke-direct {v0, v4, v5, v6}, Lcom/example/ui/m3/SplashActivity;->pulseRing(Landroid/view/View;J)V

    .line 126
    const-wide/16 v4, 0x2d0

    invoke-direct {v0, v1, v4, v5}, Lcom/example/ui/m3/SplashActivity;->pulseRing(Landroid/view/View;J)V

    .line 129
    const/high16 v1, 0x41400000    # 12.0f

    invoke-direct {v0, v1}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v1

    int-to-float v2, v1

    move-object v1, v3

    const-wide/16 v3, 0xa28

    const-wide/16 v5, 0x384

    invoke-direct/range {v0 .. v6}, Lcom/example/ui/m3/SplashActivity;->floatAnimator(Landroid/view/View;FJJ)Landroid/animation/ObjectAnimator;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/example/ui/m3/SplashActivity;->ambient(Landroid/animation/ObjectAnimator;)V

    .line 132
    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x208

    move-object v1, v7

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/m3/SplashActivity;->reveal(Landroid/view/View;JJ)V

    .line 133
    const-wide/16 v2, 0x96

    move-object v1, v8

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/m3/SplashActivity;->reveal(Landroid/view/View;JJ)V

    .line 136
    invoke-virtual {v9, v12}, Landroid/view/View;->setScaleX(F)V

    .line 137
    invoke-virtual {v9, v12}, Landroid/view/View;->setAlpha(F)V

    .line 138
    invoke-virtual {v9}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1, v13}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1, v13}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const-wide/16 v2, 0x208

    invoke-virtual {v1, v2, v3}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1, v2, v3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    sget-object v2, Lcom/example/ui/m3/SplashActivity;->OVERSHOOT:Landroid/view/animation/Interpolator;

    .line 139
    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 142
    invoke-virtual {v10, v12}, Landroid/widget/LinearLayout;->setAlpha(F)V

    .line 143
    const/high16 v1, 0x41e00000    # 28.0f

    invoke-direct {v0, v1}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->setTranslationY(F)V

    .line 144
    invoke-virtual {v10}, Landroid/widget/LinearLayout;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1, v13}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1, v12}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1, v14, v15}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const-wide/16 v2, 0x26c

    invoke-virtual {v1, v2, v3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    sget-object v2, Lcom/example/ui/m3/SplashActivity;->OVERSHOOT:Landroid/view/animation/Interpolator;

    .line 145
    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 146
    invoke-virtual {v10}, Landroid/widget/LinearLayout;->getWidth()I

    move-result v1

    int-to-float v1, v1

    const/high16 v2, 0x40000000    # 2.0f

    div-float/2addr v1, v2

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->setPivotX(F)V

    .line 147
    invoke-virtual {v10}, Landroid/widget/LinearLayout;->getHeight()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, v2

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->setPivotY(F)V

    .line 148
    sget-object v1, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    const/4 v2, 0x2

    new-array v3, v2, [F

    fill-array-data v3, :array_13c

    invoke-static {v10, v1, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v1

    .line 149
    sget-object v3, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    new-array v4, v2, [F

    fill-array-data v4, :array_144

    invoke-static {v10, v3, v4}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v3

    .line 150
    const-wide/16 v4, 0x640

    invoke-virtual {v1, v4, v5}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 151
    invoke-virtual {v3, v4, v5}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 152
    const/4 v4, -0x1

    invoke-virtual {v1, v4}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    .line 153
    invoke-virtual {v3, v4}, Landroid/animation/ObjectAnimator;->setRepeatCount(I)V

    .line 154
    invoke-virtual {v1, v2}, Landroid/animation/ObjectAnimator;->setRepeatMode(I)V

    .line 155
    invoke-virtual {v3, v2}, Landroid/animation/ObjectAnimator;->setRepeatMode(I)V

    .line 156
    sget-object v2, Lcom/example/ui/m3/SplashActivity;->SMOOTH:Landroid/view/animation/Interpolator;

    invoke-virtual {v1, v2}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 157
    sget-object v2, Lcom/example/ui/m3/SplashActivity;->SMOOTH:Landroid/view/animation/Interpolator;

    invoke-virtual {v3, v2}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 158
    const-wide/16 v4, 0x5dc

    invoke-virtual {v1, v4, v5}, Landroid/animation/ObjectAnimator;->setStartDelay(J)V

    .line 159
    invoke-virtual {v3, v4, v5}, Landroid/animation/ObjectAnimator;->setStartDelay(J)V

    .line 160
    invoke-direct {v0, v1}, Lcom/example/ui/m3/SplashActivity;->ambient(Landroid/animation/ObjectAnimator;)V

    .line 161
    invoke-direct {v0, v3}, Lcom/example/ui/m3/SplashActivity;->ambient(Landroid/animation/ObjectAnimator;)V

    .line 163
    const-wide/16 v2, 0x3d4

    const-wide/16 v4, 0x208

    move-object v1, v11

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/m3/SplashActivity;->reveal(Landroid/view/View;JJ)V

    .line 166
    iget-object v1, v0, Lcom/example/ui/m3/SplashActivity;->particles:Lcom/example/ui/m3/SplashActivity$ParticleField;

    invoke-virtual {v1}, Lcom/example/ui/m3/SplashActivity$ParticleField;->start()V

    .line 167
    return-void

    nop

    :array_13c
    .array-data 4
        0x3f800000    # 1.0f
        0x3f83d70a    # 1.03f
    .end array-data

    :array_144
    .array-data 4
        0x3f800000    # 1.0f
        0x3f83d70a    # 1.03f
    .end array-data
.end method

.method private text(Ljava/lang/String;FII)Landroid/widget/TextView;
    .registers 6

    .line 365
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 366
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 367
    const/4 p1, 0x2

    invoke-virtual {v0, p1, p2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 368
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 369
    const-string p1, "sans-serif"

    invoke-static {p1, p4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 370
    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 371
    return-object v0
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .registers 8

    .line 59
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 60
    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lcom/example/ui/m3/SplashActivity;->requestWindowFeature(I)Z

    .line 61
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->applyWindow()V

    .line 63
    new-instance p1, Landroid/widget/FrameLayout;

    invoke-direct {p1, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 64
    const v0, -0xf4f3f0

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setBackgroundColor(I)V

    .line 65
    new-instance v0, Lcom/example/ui/m3/SplashActivity$1;

    invoke-direct {v0, p0}, Lcom/example/ui/m3/SplashActivity$1;-><init>(Lcom/example/ui/m3/SplashActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 74
    new-instance v0, Lcom/example/ui/m3/SplashActivity$ParticleField;

    invoke-direct {v0, p0}, Lcom/example/ui/m3/SplashActivity$ParticleField;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/m3/SplashActivity;->particles:Lcom/example/ui/m3/SplashActivity$ParticleField;

    .line 75
    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity;->particles:Lcom/example/ui/m3/SplashActivity$ParticleField;

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p1, v0, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 78
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 79
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->centerBlock()Lcom/example/ui/m3/SplashActivity$CenterBlock;

    move-result-object v1

    .line 80
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->footer()Lcom/example/ui/m3/SplashActivity$Footer;

    move-result-object v3

    .line 81
    iget-object v4, v1, Lcom/example/ui/m3/SplashActivity$CenterBlock;->view:Landroid/view/View;

    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->centered()Landroid/widget/FrameLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v0, v4, v5}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 82
    iget-object v4, v3, Lcom/example/ui/m3/SplashActivity$Footer;->view:Landroid/view/View;

    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->bottom()Landroid/widget/FrameLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v0, v4, v5}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 83
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v4, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p1, v0, v4}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 85
    invoke-virtual {p0, p1}, Lcom/example/ui/m3/SplashActivity;->setContentView(Landroid/view/View;)V

    .line 87
    new-instance v0, Lcom/example/ui/m3/SplashActivity$2;

    invoke-direct {v0, p0, v1, v3}, Lcom/example/ui/m3/SplashActivity$2;-><init>(Lcom/example/ui/m3/SplashActivity;Lcom/example/ui/m3/SplashActivity$CenterBlock;Lcom/example/ui/m3/SplashActivity$Footer;)V

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->post(Ljava/lang/Runnable;)Z

    .line 93
    return-void
.end method

.method protected onDestroy()V
    .registers 2

    .line 97
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->cancelAmbient()V

    .line 98
    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity;->particles:Lcom/example/ui/m3/SplashActivity$ParticleField;

    if-eqz v0, :cond_c

    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity;->particles:Lcom/example/ui/m3/SplashActivity$ParticleField;

    invoke-virtual {v0}, Lcom/example/ui/m3/SplashActivity$ParticleField;->stop()V

    .line 99
    :cond_c
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 100
    return-void
.end method
