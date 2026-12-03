.class public final Lcom/example/ui/m3/Tokens;
.super Ljava/lang/Object;
.source "Tokens.java"


# static fields
.field public static final BODY_LARGE:F = 16.0f

.field public static final BODY_MEDIUM:F = 14.0f

.field public static final BODY_SMALL:F = 12.5f

.field public static final DISPLAY:F = 38.0f

.field public static final HEADLINE:F = 30.0f

.field public static final LABEL_LARGE:F = 14.0f

.field public static final LABEL_MEDIUM:F = 12.0f

.field public static final LABEL_SMALL:F = 11.0f

.field public static final SHAPE_LG:F = 32.0f

.field public static final SHAPE_MD:F = 24.0f

.field public static final SHAPE_PILL:F = 999.0f

.field public static final SHAPE_SM:F = 16.0f

.field public static final SHAPE_XL:F = 40.0f

.field public static final SHAPE_XS:F = 12.0f

.field public static final SPACE_LG:F = 16.0f

.field public static final SPACE_MD:F = 12.0f

.field public static final SPACE_SM:F = 8.0f

.field public static final SPACE_XL:F = 24.0f

.field public static final SPACE_XS:F = 4.0f

.field public static final SPACE_XXL:F = 32.0f

.field public static final TITLE_LARGE:F = 24.0f

.field public static final TITLE_MEDIUM:F = 18.0f

.field public static final TITLE_SMALL:F = 15.0f


# instance fields
.field public final background:I

.field public final card:I

.field public final cardSoft:I

.field public final dark:Z

.field public final divider:I

.field public final error:I

.field public final errorContainer:I

.field public final faint:I

.field public final inverseOnSurface:I

.field public final inversePrimary:I

.field public final inverseSurface:I

.field public final muted:I

.field public final navInactive:I

.field public final onBackground:I

.field public final onError:I

.field public final onErrorContainer:I

.field public final onPrimary:I

.field public final onPrimaryContainer:I

.field public final onSecondary:I

.field public final onSecondaryContainer:I

.field public final onSuccess:I

.field public final onSurface:I

.field public final onSurfaceVariant:I

.field public final onTertiary:I

.field public final onTertiaryContainer:I

.field public final onVisited:I

.field public final outline:I

.field public final outlineVariant:I

.field public final primary:I

.field public final primaryContainer:I

.field public final primarySoft:I

.field public final ripple:I

.field public final scrim:I

.field public final secondary:I

.field public final secondaryContainer:I

.field public final shadow:I

.field public final success:I

.field public final successContainer:I

.field public final surface:I

.field public final surfaceBright:I

.field public final surfaceContainer:I

.field public final surfaceContainerHigh:I

.field public final surfaceContainerHighest:I

.field public final surfaceContainerLow:I

.field public final surfaceContainerLowest:I

.field public final surfaceDim:I

.field public final tertiary:I

.field public final tertiaryContainer:I

.field public final text:I

.field public final visited:I

.field public final visitedContainer:I


# direct methods
.method private constructor <init>(Z)V
    .registers 9

    .line 37
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 38
    iput-boolean p1, p0, Lcom/example/ui/m3/Tokens;->dark:Z

    .line 39
    const v0, -0x4b4701

    const v1, -0x96fffb

    const v2, -0xc2dbb8

    const v3, -0xe8cad1

    if-eqz p1, :cond_bd

    .line 40
    iput v0, p0, Lcom/example/ui/m3/Tokens;->primary:I

    .line 41
    const v0, -0xdcd9a1

    iput v0, p0, Lcom/example/ui/m3/Tokens;->onPrimary:I

    .line 42
    const v0, -0xcbc8a1

    iput v0, p0, Lcom/example/ui/m3/Tokens;->primaryContainer:I

    .line 43
    const v0, -0x1f1d01

    iput v0, p0, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    .line 44
    const v0, -0x653844

    iput v0, p0, Lcom/example/ui/m3/Tokens;->secondary:I

    .line 45
    iput v3, p0, Lcom/example/ui/m3/Tokens;->onSecondary:I

    .line 46
    const v4, -0xd1b3bb

    iput v4, p0, Lcom/example/ui/m3/Tokens;->secondaryContainer:I

    .line 47
    const v5, -0x29121c

    iput v5, p0, Lcom/example/ui/m3/Tokens;->onSecondaryContainer:I

    .line 48
    const v5, -0x2f4f21

    iput v5, p0, Lcom/example/ui/m3/Tokens;->tertiary:I

    .line 49
    iput v2, p0, Lcom/example/ui/m3/Tokens;->onTertiary:I

    .line 50
    const v2, -0xaec5a5

    iput v2, p0, Lcom/example/ui/m3/Tokens;->tertiaryContainer:I

    .line 51
    const v2, -0xf2308

    iput v2, p0, Lcom/example/ui/m3/Tokens;->onTertiaryContainer:I

    .line 52
    const/16 v2, -0x4b55

    iput v2, p0, Lcom/example/ui/m3/Tokens;->error:I

    .line 53
    iput v1, p0, Lcom/example/ui/m3/Tokens;->onError:I

    .line 54
    const v1, -0x6cfff6

    iput v1, p0, Lcom/example/ui/m3/Tokens;->errorContainer:I

    .line 55
    const/16 v1, -0x252a

    iput v1, p0, Lcom/example/ui/m3/Tokens;->onErrorContainer:I

    .line 56
    const v1, -0xeeece5

    iput v1, p0, Lcom/example/ui/m3/Tokens;->background:I

    .line 57
    const v2, -0x1b1911

    iput v2, p0, Lcom/example/ui/m3/Tokens;->onBackground:I

    .line 58
    const v5, -0xebe9e1

    iput v5, p0, Lcom/example/ui/m3/Tokens;->surface:I

    .line 59
    iput v1, p0, Lcom/example/ui/m3/Tokens;->surfaceDim:I

    .line 60
    const v1, -0xe2dfd5

    iput v1, p0, Lcom/example/ui/m3/Tokens;->surfaceBright:I

    .line 61
    const v1, -0xf1efe9

    iput v1, p0, Lcom/example/ui/m3/Tokens;->surfaceContainerLowest:I

    .line 62
    const v1, -0xe6e3da

    iput v1, p0, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    .line 63
    const v1, -0xe1ded4

    iput v1, p0, Lcom/example/ui/m3/Tokens;->surfaceContainer:I

    .line 64
    const v1, -0xd6d3c8

    iput v1, p0, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    .line 65
    const v5, -0xcbc8bd

    iput v5, p0, Lcom/example/ui/m3/Tokens;->surfaceContainerHighest:I

    .line 66
    iput v2, p0, Lcom/example/ui/m3/Tokens;->onSurface:I

    .line 67
    const v5, -0x4b4535

    iput v5, p0, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    .line 68
    const v5, -0x827c68

    iput v5, p0, Lcom/example/ui/m3/Tokens;->outline:I

    .line 69
    const v5, -0xc5c0b0

    iput v5, p0, Lcom/example/ui/m3/Tokens;->outlineVariant:I

    .line 70
    iput v2, p0, Lcom/example/ui/m3/Tokens;->inverseSurface:I

    .line 71
    iput v1, p0, Lcom/example/ui/m3/Tokens;->inverseOnSurface:I

    .line 72
    const v1, -0xb1ac38

    iput v1, p0, Lcom/example/ui/m3/Tokens;->inversePrimary:I

    .line 73
    const/high16 v1, -0x67000000

    iput v1, p0, Lcom/example/ui/m3/Tokens;->scrim:I

    .line 74
    const/high16 v1, -0x80000000

    iput v1, p0, Lcom/example/ui/m3/Tokens;->shadow:I

    .line 75
    iput v0, p0, Lcom/example/ui/m3/Tokens;->success:I

    .line 76
    iput v3, p0, Lcom/example/ui/m3/Tokens;->onSuccess:I

    .line 77
    iput v4, p0, Lcom/example/ui/m3/Tokens;->successContainer:I

    .line 78
    const v0, -0x57364c

    iput v0, p0, Lcom/example/ui/m3/Tokens;->visited:I

    .line 79
    const v0, -0xe5c9d8

    iput v0, p0, Lcom/example/ui/m3/Tokens;->onVisited:I

    .line 80
    const v0, -0xd6bdcb

    iput v0, p0, Lcom/example/ui/m3/Tokens;->visitedContainer:I

    goto/16 :goto_15a

    .line 82
    :cond_bd
    const v4, -0xb4ab39

    iput v4, p0, Lcom/example/ui/m3/Tokens;->primary:I

    .line 83
    const/4 v4, -0x1

    iput v4, p0, Lcom/example/ui/m3/Tokens;->onPrimary:I

    .line 84
    const v5, -0x181601

    iput v5, p0, Lcom/example/ui/m3/Tokens;->primaryContainer:I

    .line 85
    const v5, -0xe4e1ac

    iput v5, p0, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    .line 86
    const v5, -0xc3919d

    iput v5, p0, Lcom/example/ui/m3/Tokens;->secondary:I

    .line 87
    iput v4, p0, Lcom/example/ui/m3/Tokens;->onSecondary:I

    .line 88
    const v6, -0x23121a

    iput v6, p0, Lcom/example/ui/m3/Tokens;->secondaryContainer:I

    .line 89
    iput v3, p0, Lcom/example/ui/m3/Tokens;->onSecondaryContainer:I

    .line 90
    const v3, -0x75a564

    iput v3, p0, Lcom/example/ui/m3/Tokens;->tertiary:I

    .line 91
    iput v4, p0, Lcom/example/ui/m3/Tokens;->onTertiary:I

    .line 92
    const v3, -0xc1a0a

    iput v3, p0, Lcom/example/ui/m3/Tokens;->tertiaryContainer:I

    .line 93
    iput v2, p0, Lcom/example/ui/m3/Tokens;->onTertiaryContainer:I

    .line 94
    const v2, -0x4cd9e2

    iput v2, p0, Lcom/example/ui/m3/Tokens;->error:I

    .line 95
    iput v4, p0, Lcom/example/ui/m3/Tokens;->onError:I

    .line 96
    const v2, -0x3171a

    iput v2, p0, Lcom/example/ui/m3/Tokens;->errorContainer:I

    .line 97
    iput v1, p0, Lcom/example/ui/m3/Tokens;->onErrorContainer:I

    .line 98
    const v1, -0x60501

    iput v1, p0, Lcom/example/ui/m3/Tokens;->background:I

    .line 99
    const v1, -0xe4e0d2

    iput v1, p0, Lcom/example/ui/m3/Tokens;->onBackground:I

    .line 100
    iput v4, p0, Lcom/example/ui/m3/Tokens;->surface:I

    .line 101
    const v2, -0x221f16

    iput v2, p0, Lcom/example/ui/m3/Tokens;->surfaceDim:I

    .line 102
    iput v4, p0, Lcom/example/ui/m3/Tokens;->surfaceBright:I

    .line 103
    iput v4, p0, Lcom/example/ui/m3/Tokens;->surfaceContainerLowest:I

    .line 104
    const v2, -0xa0804

    iput v2, p0, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    .line 105
    const v2, -0xf0d07

    iput v2, p0, Lcom/example/ui/m3/Tokens;->surfaceContainer:I

    .line 106
    const v2, -0x15120b

    iput v2, p0, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    .line 107
    const v2, -0x1c1910

    iput v2, p0, Lcom/example/ui/m3/Tokens;->surfaceContainerHighest:I

    .line 108
    iput v1, p0, Lcom/example/ui/m3/Tokens;->onSurface:I

    .line 109
    const v1, -0xaca490

    iput v1, p0, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    .line 110
    const v1, -0x3b3728

    iput v1, p0, Lcom/example/ui/m3/Tokens;->outline:I

    .line 111
    const v1, -0x1b1810

    iput v1, p0, Lcom/example/ui/m3/Tokens;->outlineVariant:I

    .line 112
    const v1, -0xd4cfc0

    iput v1, p0, Lcom/example/ui/m3/Tokens;->inverseSurface:I

    .line 113
    const v1, -0xd0b06

    iput v1, p0, Lcom/example/ui/m3/Tokens;->inverseOnSurface:I

    .line 114
    iput v0, p0, Lcom/example/ui/m3/Tokens;->inversePrimary:I

    .line 115
    const/high16 v0, 0x66000000

    iput v0, p0, Lcom/example/ui/m3/Tokens;->scrim:I

    .line 116
    const v0, 0x1f1b1f2e

    iput v0, p0, Lcom/example/ui/m3/Tokens;->shadow:I

    .line 117
    iput v5, p0, Lcom/example/ui/m3/Tokens;->success:I

    .line 118
    iput v4, p0, Lcom/example/ui/m3/Tokens;->onSuccess:I

    .line 119
    iput v6, p0, Lcom/example/ui/m3/Tokens;->successContainer:I

    .line 120
    const v0, -0xc091ae

    iput v0, p0, Lcom/example/ui/m3/Tokens;->visited:I

    .line 121
    iput v4, p0, Lcom/example/ui/m3/Tokens;->onVisited:I

    .line 122
    const v0, -0x23121f

    iput v0, p0, Lcom/example/ui/m3/Tokens;->visitedContainer:I

    .line 125
    :goto_15a
    iget v0, p0, Lcom/example/ui/m3/Tokens;->surface:I

    iput v0, p0, Lcom/example/ui/m3/Tokens;->card:I

    .line 126
    iget v0, p0, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iput v0, p0, Lcom/example/ui/m3/Tokens;->cardSoft:I

    .line 127
    iget v0, p0, Lcom/example/ui/m3/Tokens;->primaryContainer:I

    iput v0, p0, Lcom/example/ui/m3/Tokens;->primarySoft:I

    .line 128
    iget v0, p0, Lcom/example/ui/m3/Tokens;->onSurface:I

    iput v0, p0, Lcom/example/ui/m3/Tokens;->text:I

    .line 129
    iget v0, p0, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    iput v0, p0, Lcom/example/ui/m3/Tokens;->muted:I

    .line 130
    iget v0, p0, Lcom/example/ui/m3/Tokens;->outline:I

    iput v0, p0, Lcom/example/ui/m3/Tokens;->faint:I

    .line 131
    iget v0, p0, Lcom/example/ui/m3/Tokens;->outlineVariant:I

    iput v0, p0, Lcom/example/ui/m3/Tokens;->divider:I

    .line 132
    iget v0, p0, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    iput v0, p0, Lcom/example/ui/m3/Tokens;->navInactive:I

    .line 133
    if-eqz p1, :cond_180

    const p1, 0x33ffffff

    goto :goto_183

    :cond_180
    const p1, 0x221b1f2e

    :goto_183
    iput p1, p0, Lcom/example/ui/m3/Tokens;->ripple:I

    .line 134
    return-void
.end method

.method public static of(Landroid/content/Context;)Lcom/example/ui/m3/Tokens;
    .registers 2

    .line 137
    new-instance p0, Lcom/example/ui/m3/Tokens;

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->darkMode()Z

    move-result v0

    invoke-direct {p0, v0}, Lcom/example/ui/m3/Tokens;-><init>(Z)V

    return-object p0
.end method


# virtual methods
.method public blend(IIF)I
    .registers 9

    .line 171
    iget-boolean v0, p0, Lcom/example/ui/m3/Tokens;->dark:Z

    if-eqz v0, :cond_f

    const v0, 0x3fcccccd    # 1.6f

    mul-float/2addr p3, v0

    const v0, 0x3ee66666    # 0.45f

    invoke-static {v0, p3}, Ljava/lang/Math;->min(FF)F

    move-result p3

    .line 172
    :cond_f
    shr-int/lit8 v0, p1, 0x10

    and-int/lit16 v0, v0, 0xff

    .line 173
    shr-int/lit8 v1, p1, 0x8

    and-int/lit16 v1, v1, 0xff

    .line 174
    and-int/lit16 p1, p1, 0xff

    .line 175
    shr-int/lit8 v2, p2, 0x10

    and-int/lit16 v2, v2, 0xff

    .line 176
    shr-int/lit8 v3, p2, 0x8

    and-int/lit16 v3, v3, 0xff

    .line 177
    and-int/lit16 p2, p2, 0xff

    .line 178
    int-to-float v4, v0

    sub-int/2addr v2, v0

    int-to-float v0, v2

    mul-float/2addr v0, p3

    add-float/2addr v4, v0

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v0

    .line 179
    int-to-float v2, v1

    sub-int/2addr v3, v1

    int-to-float v1, v3

    mul-float/2addr v1, p3

    add-float/2addr v2, v1

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v1

    .line 180
    int-to-float v2, p1

    sub-int/2addr p2, p1

    int-to-float p1, p2

    mul-float/2addr p1, p3

    add-float/2addr v2, p1

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result p1

    .line 181
    const/high16 p2, -0x1000000

    shl-int/lit8 p3, v0, 0x10

    or-int/2addr p2, p3

    shl-int/lit8 p3, v1, 0x8

    or-int/2addr p2, p3

    or-int/2addr p1, p2

    return p1
.end method

.method public tint(IF)I
    .registers 4

    .line 186
    iget v0, p0, Lcom/example/ui/m3/Tokens;->surfaceContainer:I

    invoke-virtual {p0, v0, p1, p2}, Lcom/example/ui/m3/Tokens;->blend(IIF)I

    move-result p1

    return p1
.end method
