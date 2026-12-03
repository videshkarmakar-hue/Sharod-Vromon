.class public final Lcom/example/ui/ref/Palette;
.super Ljava/lang/Object;
.source "Palette.java"


# instance fields
.field public final amber:I

.field public final bgBottom:I

.field public final bgTop:I

.field public final blue:I

.field public final card:I

.field public final cardSoft:I

.field public final dark:Z

.field public final divider:I

.field public final faint:I

.field public final muted:I

.field public final navInactive:I

.field public final primary:I

.field public final primarySoft:I

.field public final ripple:I

.field public final rose:I

.field public final teal:I

.field public final text:I

.field public final violet:I


# direct methods
.method private constructor <init>(Z)V
    .registers 2

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    iput-boolean p1, p0, Lcom/example/ui/ref/Palette;->dark:Z

    .line 36
    if-eqz p1, :cond_5d

    .line 38
    const p1, -0xe6e3d2

    iput p1, p0, Lcom/example/ui/ref/Palette;->bgTop:I

    .line 39
    const p1, -0xeeecdf

    iput p1, p0, Lcom/example/ui/ref/Palette;->bgBottom:I

    .line 40
    const p1, -0xdedac6

    iput p1, p0, Lcom/example/ui/ref/Palette;->card:I

    .line 41
    const p1, -0xd7d2bb

    iput p1, p0, Lcom/example/ui/ref/Palette;->cardSoft:I

    .line 42
    const p1, -0x706c01

    iput p1, p0, Lcom/example/ui/ref/Palette;->primary:I

    .line 43
    const p1, -0xd3cea9

    iput p1, p0, Lcom/example/ui/ref/Palette;->primarySoft:I

    .line 44
    const p1, -0x121006

    iput p1, p0, Lcom/example/ui/ref/Palette;->text:I

    .line 45
    const p1, -0x635c40

    iput p1, p0, Lcom/example/ui/ref/Palette;->muted:I

    .line 46
    const p1, -0x8c8567

    iput p1, p0, Lcom/example/ui/ref/Palette;->faint:I

    .line 47
    const p1, -0xd1ccb0

    iput p1, p0, Lcom/example/ui/ref/Palette;->divider:I

    .line 48
    const p1, -0x837b5a

    iput p1, p0, Lcom/example/ui/ref/Palette;->navInactive:I

    .line 49
    const p1, 0x33ffffff

    iput p1, p0, Lcom/example/ui/ref/Palette;->ripple:I

    .line 50
    const p1, -0x704701

    iput p1, p0, Lcom/example/ui/ref/Palette;->blue:I

    .line 51
    const p1, -0x4a5901

    iput p1, p0, Lcom/example/ui/ref/Palette;->violet:I

    .line 52
    const p1, -0x80273a

    iput p1, p0, Lcom/example/ui/ref/Palette;->teal:I

    .line 53
    const p1, -0xc3d82

    iput p1, p0, Lcom/example/ui/ref/Palette;->amber:I

    .line 54
    const p1, -0x9594c

    iput p1, p0, Lcom/example/ui/ref/Palette;->rose:I

    goto :goto_b0

    .line 56
    :cond_5d
    const p1, -0x70701

    iput p1, p0, Lcom/example/ui/ref/Palette;->bgTop:I

    .line 57
    const p1, -0xf0f06

    iput p1, p0, Lcom/example/ui/ref/Palette;->bgBottom:I

    .line 58
    const/4 p1, -0x1

    iput p1, p0, Lcom/example/ui/ref/Palette;->card:I

    .line 59
    const p1, -0x80802

    iput p1, p0, Lcom/example/ui/ref/Palette;->cardSoft:I

    .line 60
    const p1, -0xa4a011

    iput p1, p0, Lcom/example/ui/ref/Palette;->primary:I

    .line 61
    const p1, -0x131302

    iput p1, p0, Lcom/example/ui/ref/Palette;->primarySoft:I

    .line 62
    const p1, -0xdfdbc3

    iput p1, p0, Lcom/example/ui/ref/Palette;->text:I

    .line 63
    const p1, -0x756f5a

    iput p1, p0, Lcom/example/ui/ref/Palette;->muted:I

    .line 64
    const p1, -0x514c3a

    iput p1, p0, Lcom/example/ui/ref/Palette;->faint:I

    .line 65
    const p1, -0x110f09

    iput p1, p0, Lcom/example/ui/ref/Palette;->divider:I

    .line 66
    const p1, -0x56513e

    iput p1, p0, Lcom/example/ui/ref/Palette;->navInactive:I

    .line 67
    const p1, 0x155b5fef

    iput p1, p0, Lcom/example/ui/ref/Palette;->ripple:I

    .line 68
    const p1, -0xa47211

    iput p1, p0, Lcom/example/ui/ref/Palette;->blue:I

    .line 69
    const p1, -0x74830a

    iput p1, p0, Lcom/example/ui/ref/Palette;->violet:I

    .line 70
    const p1, -0xba485d

    iput p1, p0, Lcom/example/ui/ref/Palette;->teal:I

    .line 71
    const p1, -0x175db5

    iput p1, p0, Lcom/example/ui/ref/Palette;->amber:I

    .line 72
    const p1, -0x117564

    iput p1, p0, Lcom/example/ui/ref/Palette;->rose:I

    .line 74
    :goto_b0
    return-void
.end method

.method private static mix(IIF)I
    .registers 8

    .line 89
    shr-int/lit8 v0, p0, 0x10

    and-int/lit16 v0, v0, 0xff

    .line 90
    shr-int/lit8 v1, p0, 0x8

    and-int/lit16 v1, v1, 0xff

    .line 91
    and-int/lit16 p0, p0, 0xff

    .line 92
    shr-int/lit8 v2, p1, 0x10

    and-int/lit16 v2, v2, 0xff

    .line 93
    shr-int/lit8 v3, p1, 0x8

    and-int/lit16 v3, v3, 0xff

    .line 94
    and-int/lit16 p1, p1, 0xff

    .line 95
    int-to-float v4, v0

    sub-int/2addr v2, v0

    int-to-float v0, v2

    mul-float/2addr v0, p2

    add-float/2addr v4, v0

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v0

    .line 96
    int-to-float v2, v1

    sub-int/2addr v3, v1

    int-to-float v1, v3

    mul-float/2addr v1, p2

    add-float/2addr v2, v1

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v1

    .line 97
    int-to-float v2, p0

    sub-int/2addr p1, p0

    int-to-float p0, p1

    mul-float/2addr p0, p2

    add-float/2addr v2, p0

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result p0

    .line 98
    const/high16 p1, -0x1000000

    shl-int/lit8 p2, v0, 0x10

    or-int/2addr p1, p2

    shl-int/lit8 p2, v1, 0x8

    or-int/2addr p1, p2

    or-int/2addr p0, p1

    return p0
.end method

.method public static of(Landroid/content/Context;)Lcom/example/ui/ref/Palette;
    .registers 2

    .line 77
    new-instance p0, Lcom/example/ui/ref/Palette;

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->darkMode()Z

    move-result v0

    invoke-direct {p0, v0}, Lcom/example/ui/ref/Palette;-><init>(Z)V

    return-object p0
.end method


# virtual methods
.method public tint(IF)I
    .registers 4

    .line 82
    iget-boolean v0, p0, Lcom/example/ui/ref/Palette;->dark:Z

    if-eqz v0, :cond_f

    const v0, 0x3fe66666    # 1.8f

    mul-float/2addr p2, v0

    const v0, 0x3ed70a3d    # 0.42f

    invoke-static {v0, p2}, Ljava/lang/Math;->min(FF)F

    move-result p2

    .line 83
    :cond_f
    iget v0, p0, Lcom/example/ui/ref/Palette;->cardSoft:I

    .line 84
    invoke-static {v0, p1, p2}, Lcom/example/ui/ref/Palette;->mix(IIF)I

    move-result p1

    .line 85
    return p1
.end method
