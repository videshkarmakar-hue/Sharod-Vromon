.class public final Lcom/example/ui/motion/MotionKt;
.super Ljava/lang/Object;
.source "Motion.kt"


# static fields
.field private static final Base:Landroidx/compose/animation/core/TweenSpec;

.field private static final Curve:Landroidx/compose/animation/core/CubicBezierEasing;

.field private static final Enter:Landroidx/compose/animation/core/TweenSpec;

.field private static final Emph:Landroidx/compose/animation/core/SpringSpec;

.field private static final Exit:Landroidx/compose/animation/core/TweenSpec;

.field private static final Fast:Landroidx/compose/animation/core/TweenSpec;

.field private static final Press:Landroidx/compose/animation/core/SpringSpec;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Landroidx/compose/animation/core/CubicBezierEasing;

    const v1, 0x3dcccccd    # 0.1f

    const v4, 0x3f666666    # 0.9f

    const v5, 0x3e4ccccd    # 0.2f

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v2, 0x0

    invoke-direct {v0, v1, v4, v5, v3}, Landroidx/compose/animation/core/CubicBezierEasing;-><init>(FFFF)V

    sput-object v0, Lcom/example/ui/motion/MotionKt;->Curve:Landroidx/compose/animation/core/CubicBezierEasing;

    const/16 v1, 0x8c

    invoke-static {v1}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result v1

    invoke-static {v1, v2, v0, v2, v2}, Landroidx/compose/animation/core/AnimationSpecKt;->tween$default(IILandroidx/compose/animation/core/Easing;ILjava/lang/Object;)Landroidx/compose/animation/core/TweenSpec;

    move-result-object v3

    sput-object v3, Lcom/example/ui/motion/MotionKt;->Fast:Landroidx/compose/animation/core/TweenSpec;

    const/16 v3, 0xdc

    invoke-static {v3}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result v3

    invoke-static {v3, v2, v0, v2, v2}, Landroidx/compose/animation/core/AnimationSpecKt;->tween$default(IILandroidx/compose/animation/core/Easing;ILjava/lang/Object;)Landroidx/compose/animation/core/TweenSpec;

    move-result-object v3

    sput-object v3, Lcom/example/ui/motion/MotionKt;->Base:Landroidx/compose/animation/core/TweenSpec;

    const/16 v3, 0xb4

    invoke-static {v3}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result v3

    invoke-static {v3, v2, v0, v2, v2}, Landroidx/compose/animation/core/AnimationSpecKt;->tween$default(IILandroidx/compose/animation/core/Easing;ILjava/lang/Object;)Landroidx/compose/animation/core/TweenSpec;

    move-result-object v3

    sput-object v3, Lcom/example/ui/motion/MotionKt;->Exit:Landroidx/compose/animation/core/TweenSpec;

    const/16 v3, 0x104

    invoke-static {v3}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result v3

    invoke-static {v3, v2, v0, v2, v2}, Landroidx/compose/animation/core/AnimationSpecKt;->tween$default(IILandroidx/compose/animation/core/Easing;ILjava/lang/Object;)Landroidx/compose/animation/core/TweenSpec;

    move-result-object v3

    sput-object v3, Lcom/example/ui/motion/MotionKt;->Enter:Landroidx/compose/animation/core/TweenSpec;

    const v3, 0x3f51eb85    # 0.82f

    const/high16 v4, 0x44610000    # 900.0f

    const/4 v5, 0x0

    invoke-static {v3, v4, v5, v2, v2}, Landroidx/compose/animation/core/AnimationSpecKt;->spring$default(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/SpringSpec;

    move-result-object v3

    sput-object v3, Lcom/example/ui/motion/MotionKt;->Press:Landroidx/compose/animation/core/SpringSpec;

    const v3, 0x3f666666    # 0.9f

    const v4, 0x43d20000    # 420.0f

    invoke-static {v3, v4, v5, v2, v2}, Landroidx/compose/animation/core/AnimationSpecKt;->spring$default(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/SpringSpec;

    move-result-object v3

    sput-object v3, Lcom/example/ui/motion/MotionKt;->Emph:Landroidx/compose/animation/core/SpringSpec;

    return-void
.end method


# virtual methods
.method public static final base()Landroidx/compose/animation/core/TweenSpec;
    .locals 1

    sget-object v0, Lcom/example/ui/motion/MotionKt;->Base:Landroidx/compose/animation/core/TweenSpec;

    return-object v0
.end method

.method public static final curve()Landroidx/compose/animation/core/Easing;
    .locals 1

    sget-object v0, Lcom/example/ui/motion/MotionKt;->Curve:Landroidx/compose/animation/core/CubicBezierEasing;

    return-object v0
.end method

.method public static final emph()Landroidx/compose/animation/core/SpringSpec;
    .locals 1

    sget-object v0, Lcom/example/ui/motion/MotionKt;->Emph:Landroidx/compose/animation/core/SpringSpec;

    return-object v0
.end method

.method public static final enabled()Z
    .locals 2

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result v0

    if-nez v0, :enabled_orig

    const/4 v0, 0x0

    return v0

    :enabled_orig
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_26

    invoke-static {}, Landroid/animation/ValueAnimator;->areAnimatorsEnabled()Z

    move-result v0

    return v0

    :cond_26
    const/4 v0, 0x1

    return v0
.end method

.method public static final enter()Landroidx/compose/animation/core/TweenSpec;
    .locals 1

    sget-object v0, Lcom/example/ui/motion/MotionKt;->Enter:Landroidx/compose/animation/core/TweenSpec;

    return-object v0
.end method

.method public static final exit()Landroidx/compose/animation/core/TweenSpec;
    .locals 1

    sget-object v0, Lcom/example/ui/motion/MotionKt;->Exit:Landroidx/compose/animation/core/TweenSpec;

    return-object v0
.end method

.method public static final fast()Landroidx/compose/animation/core/TweenSpec;
    .locals 1

    sget-object v0, Lcom/example/ui/motion/MotionKt;->Fast:Landroidx/compose/animation/core/TweenSpec;

    return-object v0
.end method

.method public static final press()Landroidx/compose/animation/core/SpringSpec;
    .locals 1

    sget-object v0, Lcom/example/ui/motion/MotionKt;->Press:Landroidx/compose/animation/core/SpringSpec;

    return-object v0
.end method

.method public static final staggerDelay(I)I
    .locals 2

    const/16 v0, 0x8

    invoke-static {p0, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    mul-int/lit8 v0, v0, 0x20

    return v0
.end method
