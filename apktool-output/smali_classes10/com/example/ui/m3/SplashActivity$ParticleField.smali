.class final Lcom/example/ui/m3/SplashActivity$ParticleField;
.super Landroid/view/View;
.source "SplashActivity.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/example/ui/m3/SplashActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "ParticleField"
.end annotation


# static fields
.field private static final COLORS:[I


# instance fields
.field private animator:Landroid/animation/ValueAnimator;

.field private clock:F

.field private final color:[I

.field private final count:I

.field private lastNanos:J

.field private final paint:Landroid/graphics/Paint;

.field private final phase:[F

.field private final random:Ljava/util/Random;

.field private final size:[F

.field private final speed:[F

.field private started:Z

.field private final x:[F

.field private final y:[F


# direct methods
.method static constructor <clinit>()V
    .registers 5

    .line 437
    const v0, -0x837d71

    const v1, -0x174ab6

    const v2, -0x4779d5

    const v3, -0xc0b08

    const v4, -0x2b5db6

    filled-new-array {v2, v3, v4, v0, v1}, [I

    move-result-object v0

    sput-object v0, Lcom/example/ui/m3/SplashActivity$ParticleField;->COLORS:[I

    return-void
.end method

.method constructor <init>(Landroid/content/Context;)V
    .registers 8

    .line 456
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 441
    const/16 v0, 0x16

    iput v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->count:I

    .line 442
    new-array v1, v0, [F

    iput-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->x:[F

    .line 443
    new-array v1, v0, [F

    iput-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->y:[F

    .line 444
    new-array v1, v0, [F

    iput-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->speed:[F

    .line 445
    new-array v1, v0, [F

    iput-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->size:[F

    .line 446
    new-array v1, v0, [F

    iput-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->phase:[F

    .line 447
    new-array v1, v0, [I

    iput-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->color:[I

    .line 448
    new-instance v1, Landroid/graphics/Paint;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->paint:Landroid/graphics/Paint;

    .line 449
    new-instance v1, Ljava/util/Random;

    const-wide/16 v2, 0x7ea

    invoke-direct {v1, v2, v3}, Ljava/util/Random;-><init>(J)V

    iput-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->random:Ljava/util/Random;

    .line 451
    const-wide/16 v1, 0x0

    iput-wide v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->lastNanos:J

    .line 452
    const/4 v1, 0x0

    iput v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->clock:F

    .line 453
    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->started:Z

    .line 457
    iget-object v2, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->paint:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 458
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 459
    nop

    :goto_4c
    if-ge v1, v0, :cond_a9

    .line 460
    iget-object v2, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->x:[F

    iget-object v3, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->random:Ljava/util/Random;

    invoke-virtual {v3}, Ljava/util/Random;->nextFloat()F

    move-result v3

    aput v3, v2, v1

    .line 461
    iget-object v2, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->y:[F

    iget-object v3, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->random:Ljava/util/Random;

    invoke-virtual {v3}, Ljava/util/Random;->nextFloat()F

    move-result v3

    aput v3, v2, v1

    .line 462
    iget-object v2, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->speed:[F

    iget-object v3, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->random:Ljava/util/Random;

    invoke-virtual {v3}, Ljava/util/Random;->nextFloat()F

    move-result v3

    const v4, 0x3d3851ec    # 0.045f

    mul-float/2addr v3, v4

    const v4, 0x3c75c28f    # 0.015f

    add-float/2addr v3, v4

    aput v3, v2, v1

    .line 463
    iget-object v2, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->size:[F

    iget-object v3, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->random:Ljava/util/Random;

    invoke-virtual {v3}, Ljava/util/Random;->nextFloat()F

    move-result v3

    const v4, 0x40266666    # 2.6f

    mul-float/2addr v3, v4

    const v4, 0x3fb33333    # 1.4f

    add-float/2addr v3, v4

    mul-float/2addr v3, p1

    aput v3, v2, v1

    .line 464
    iget-object v2, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->phase:[F

    iget-object v3, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->random:Ljava/util/Random;

    invoke-virtual {v3}, Ljava/util/Random;->nextFloat()F

    move-result v3

    const v4, 0x40c90e56    # 6.283f

    mul-float/2addr v3, v4

    aput v3, v2, v1

    .line 465
    iget-object v2, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->color:[I

    sget-object v3, Lcom/example/ui/m3/SplashActivity$ParticleField;->COLORS:[I

    iget-object v4, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->random:Ljava/util/Random;

    sget-object v5, Lcom/example/ui/m3/SplashActivity$ParticleField;->COLORS:[I

    array-length v5, v5

    invoke-virtual {v4, v5}, Ljava/util/Random;->nextInt(I)I

    move-result v4

    aget v3, v3, v4

    aput v3, v2, v1

    .line 459
    add-int/lit8 v1, v1, 0x1

    goto :goto_4c

    .line 467
    :cond_a9
    return-void
.end method

.method static synthetic access$400(Lcom/example/ui/m3/SplashActivity$ParticleField;)V
    .registers 1

    .line 435
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity$ParticleField;->step()V

    return-void
.end method

.method private step()V
    .registers 7

    .line 508
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    .line 509
    iget-wide v2, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->lastNanos:J

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    if-nez v2, :cond_10

    const v2, 0x3c83126f    # 0.016f

    goto :goto_20

    .line 510
    :cond_10
    iget-wide v2, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->lastNanos:J

    sub-long v2, v0, v2

    long-to-float v2, v2

    const v3, 0x4e6e6b28    # 1.0E9f

    div-float/2addr v2, v3

    const v3, 0x3d4ccccd    # 0.05f

    invoke-static {v3, v2}, Ljava/lang/Math;->min(FF)F

    move-result v2

    .line 511
    :goto_20
    iput-wide v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->lastNanos:J

    .line 512
    iget v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->clock:F

    add-float/2addr v0, v2

    iput v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->clock:F

    .line 513
    const/4 v0, 0x0

    :goto_28
    const/16 v1, 0x16

    if-ge v0, v1, :cond_8d

    .line 514
    iget-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->y:[F

    aget v3, v1, v0

    iget-object v4, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->speed:[F

    aget v4, v4, v0

    mul-float/2addr v4, v2

    sub-float/2addr v3, v4

    aput v3, v1, v0

    .line 515
    iget-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->x:[F

    aget v3, v1, v0

    iget v4, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->clock:F

    iget-object v5, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->phase:[F

    aget v5, v5, v0

    add-float/2addr v4, v5

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    move-result-wide v4

    double-to-float v4, v4

    const v5, 0x3a1d4952    # 6.0E-4f

    mul-float/2addr v4, v5

    add-float/2addr v3, v4

    aput v3, v1, v0

    .line 516
    iget-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->y:[F

    aget v1, v1, v0

    const v3, -0x42b33333    # -0.05f

    cmpg-float v1, v1, v3

    if-gez v1, :cond_6c

    .line 517
    iget-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->y:[F

    const v3, 0x3f866666    # 1.05f

    aput v3, v1, v0

    .line 518
    iget-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->x:[F

    iget-object v3, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->random:Ljava/util/Random;

    invoke-virtual {v3}, Ljava/util/Random;->nextFloat()F

    move-result v3

    aput v3, v1, v0

    .line 520
    :cond_6c
    iget-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->x:[F

    aget v1, v1, v0

    const v3, -0x42333333    # -0.1f

    cmpg-float v1, v1, v3

    const v4, 0x3f8ccccd    # 1.1f

    if-gez v1, :cond_7e

    iget-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->x:[F

    aput v4, v1, v0

    .line 521
    :cond_7e
    iget-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->x:[F

    aget v1, v1, v0

    cmpl-float v1, v1, v4

    if-lez v1, :cond_8a

    iget-object v1, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->x:[F

    aput v3, v1, v0

    .line 513
    :cond_8a
    add-int/lit8 v0, v0, 0x1

    goto :goto_28

    .line 523
    :cond_8d
    return-void
.end method


# virtual methods
.method protected onAttachedToWindow()V
    .registers 1

    .line 497
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 498
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity$ParticleField;->start()V

    .line 499
    return-void
.end method

.method protected onDetachedFromWindow()V
    .registers 1

    .line 503
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity$ParticleField;->stop()V

    .line 504
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 505
    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .registers 9

    .line 527
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 528
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity$ParticleField;->getWidth()I

    move-result v0

    .line 529
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity$ParticleField;->getHeight()I

    move-result v1

    .line 530
    if-eqz v0, :cond_60

    if-nez v1, :cond_10

    goto :goto_60

    .line 531
    :cond_10
    const/4 v2, 0x0

    :goto_11
    const/16 v3, 0x16

    if-ge v2, v3, :cond_5f

    .line 533
    iget v3, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->clock:F

    const v4, 0x3fb33333    # 1.4f

    mul-float/2addr v3, v4

    iget-object v4, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->phase:[F

    aget v4, v4, v2

    const/high16 v5, 0x40400000    # 3.0f

    mul-float/2addr v4, v5

    add-float/2addr v3, v4

    float-to-double v3, v3

    .line 534
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v3

    double-to-float v3, v3

    const/high16 v4, 0x3f000000    # 0.5f

    mul-float/2addr v3, v4

    add-float/2addr v3, v4

    const v4, 0x3f0ccccd    # 0.55f

    mul-float/2addr v3, v4

    const v4, 0x3eb33333    # 0.35f

    add-float/2addr v3, v4

    .line 535
    iget-object v4, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->paint:Landroid/graphics/Paint;

    iget-object v5, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->color:[I

    aget v5, v5, v2

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 536
    iget-object v4, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->paint:Landroid/graphics/Paint;

    const/high16 v5, 0x437f0000    # 255.0f

    mul-float/2addr v3, v5

    float-to-int v3, v3

    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 537
    iget-object v3, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->x:[F

    aget v3, v3, v2

    int-to-float v4, v0

    mul-float/2addr v3, v4

    iget-object v4, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->y:[F

    aget v4, v4, v2

    int-to-float v5, v1

    mul-float/2addr v4, v5

    iget-object v5, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->size:[F

    aget v5, v5, v2

    iget-object v6, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v3, v4, v5, v6}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 531
    add-int/lit8 v2, v2, 0x1

    goto :goto_11

    .line 539
    :cond_5f
    return-void

    .line 530
    :cond_60
    :goto_60
    return-void
.end method

.method start()V
    .registers 4

    .line 470
    iget-boolean v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->started:Z

    if-eqz v0, :cond_5

    return-void

    .line 471
    :cond_5
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->started:Z

    .line 472
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->lastNanos:J

    .line 473
    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_40

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    iput-object v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->animator:Landroid/animation/ValueAnimator;

    .line 474
    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->animator:Landroid/animation/ValueAnimator;

    const-wide/16 v1, 0x10

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 475
    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->animator:Landroid/animation/ValueAnimator;

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 476
    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->animator:Landroid/animation/ValueAnimator;

    new-instance v1, Landroid/view/animation/LinearInterpolator;

    invoke-direct {v1}, Landroid/view/animation/LinearInterpolator;-><init>()V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 477
    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->animator:Landroid/animation/ValueAnimator;

    new-instance v1, Lcom/example/ui/m3/SplashActivity$ParticleField$1;

    invoke-direct {v1, p0}, Lcom/example/ui/m3/SplashActivity$ParticleField$1;-><init>(Lcom/example/ui/m3/SplashActivity$ParticleField;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 484
    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->animator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 485
    return-void

    nop

    :array_40
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method stop()V
    .registers 2

    .line 488
    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->animator:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_c

    .line 489
    iget-object v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->animator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 490
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->animator:Landroid/animation/ValueAnimator;

    .line 492
    :cond_c
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/example/ui/m3/SplashActivity$ParticleField;->started:Z

    .line 493
    return-void
.end method
