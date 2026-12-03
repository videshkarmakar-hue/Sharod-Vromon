.class final Lcom/example/ui/ref/Ref;
.super Ljava/lang/Object;
.source "Ref.java"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V
    .registers 5

    .line 84
    iget v0, p1, Lcom/example/ui/ref/Palette;->card:I

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v0, v1, p2}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 85
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    iget-boolean p1, p1, Lcom/example/ui/ref/Palette;->dark:Z

    if-eqz p1, :cond_18

    const/high16 p1, 0x3fc00000    # 1.5f

    goto :goto_1a

    :cond_18
    const/high16 p1, 0x40200000    # 2.5f

    :goto_1a
    invoke-static {v0, p1}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {p0, p1}, Landroid/view/View;->setElevation(F)V

    .line 86
    invoke-static {p0, p2}, Lcom/example/ui/ref/Ref;->outline(Landroid/view/View;F)V

    .line 87
    return-void
.end method

.method static column(Landroid/content/Context;)Landroid/widget/LinearLayout;
    .registers 2

    .line 158
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 159
    const/4 p0, 0x1

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 160
    return-object v0
.end method

.method static dp(Landroid/content/Context;F)I
    .registers 2

    .line 27
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p0, p1

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method static enter(Landroid/view/View;I)V
    .registers 6

    .line 189
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result v0

    const/high16 v1, 0x3f800000    # 1.0f

    if-eqz v0, :cond_c

    .line 190
    invoke-virtual {p0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 191
    return-void

    .line 193
    :cond_c
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/View;->setAlpha(F)V

    .line 194
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const/high16 v3, 0x41000000    # 8.0f

    invoke-static {v2, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {p0, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 195
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    invoke-virtual {p0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    invoke-virtual {p0, v0}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    int-to-long v0, p1

    .line 196
    invoke-virtual {p0, v0, v1}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 197
    const/16 p1, 0xd2

    invoke-static {p1}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result p1

    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 198
    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 199
    return-void
.end method

.method static frame(IIFFFF)Landroid/widget/FrameLayout$LayoutParams;
    .registers 7

    .line 182
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v0, p0, p1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 183
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p0

    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    move-result p1

    invoke-static {p4}, Ljava/lang/Math;->round(F)I

    move-result p2

    invoke-static {p5}, Ljava/lang/Math;->round(F)I

    move-result p3

    invoke-virtual {v0, p0, p1, p2, p3}, Landroid/widget/FrameLayout$LayoutParams;->setMargins(IIII)V

    .line 184
    return-object v0
.end method

.method static icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;
    .registers 6

    .line 134
    new-instance p2, Landroid/widget/ImageView;

    invoke-direct {p2, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 135
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "drawable"

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p1, v1, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    .line 136
    if-eqz p0, :cond_18

    .line 137
    invoke-virtual {p2, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 139
    :cond_18
    invoke-virtual {p2, p3}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 140
    sget-object p0, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p2, p0}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 141
    return-object p2
.end method

.method static iconId(Landroid/content/Context;Ljava/lang/String;)I
    .registers 4

    .line 154
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "drawable"

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p1, v1, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method static iconTile(Landroid/content/Context;Lcom/example/ui/ref/Palette;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;
    .registers 8

    .line 145
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 146
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 147
    const v1, 0x3e0f5c29    # 0.14f

    invoke-virtual {p1, p3, v1}, Lcom/example/ui/ref/Palette;->tint(IF)I

    move-result p1

    invoke-static {p1, p0, p5}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 148
    invoke-static {p0, p2, p4, p3}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object p1

    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    .line 149
    invoke-static {p0, p4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p3

    invoke-static {p0, p4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p0

    invoke-direct {p2, p3, p0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 148
    invoke-virtual {v0, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 150
    return-object v0
.end method

.method static label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;
    .registers 4

    .line 60
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, p2, p3}, Lcom/example/ui/ref/Ref;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object p0

    .line 61
    const p1, 0x3de147ae    # 0.11f

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 62
    return-object p0
.end method

.method static lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;
    .registers 8

    .line 172
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, p1, p2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 173
    invoke-static {p0, p3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p1

    invoke-static {p0, p4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p2

    invoke-static {p0, p5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p3

    invoke-static {p0, p6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p0

    invoke-virtual {v0, p1, p2, p3, p0}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    .line 174
    return-object v0
.end method

.method static match(Landroid/content/Context;I)Landroid/widget/LinearLayout$LayoutParams;
    .registers 3

    .line 178
    new-instance p0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v0, -0x1

    invoke-direct {p0, v0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    return-object p0
.end method

.method static medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;
    .registers 5

    .line 50
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 51
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 52
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->fontScale()F

    move-result p0

    mul-float/2addr p2, p0

    const/4 p0, 0x2

    invoke-virtual {v0, p0, p2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 53
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 54
    const-string p0, "sans-serif-medium"

    const/4 p1, 0x0

    invoke-static {p0, p1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 55
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 56
    return-object v0
.end method

.method static outline(Landroid/view/View;F)V
    .registers 4

    .line 90
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 91
    new-instance v1, Lcom/example/ui/ref/Ref$1;

    invoke-direct {v1, v0, p1}, Lcom/example/ui/ref/Ref$1;-><init>(Landroid/content/Context;F)V

    invoke-virtual {p0, v1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 97
    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 98
    return-void
.end method

.method static press(Landroid/view/View;)V
    .registers 2

    .line 110
    new-instance v0, Lcom/example/ui/ref/Ref$2;

    invoke-direct {v0}, Lcom/example/ui/ref/Ref$2;-><init>()V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 131
    return-void
.end method

.method static pressable(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V
    .registers 5

    .line 101
    iget-boolean v0, p1, Lcom/example/ui/ref/Palette;->dark:Z

    if-eqz v0, :cond_7

    iget v0, p1, Lcom/example/ui/ref/Palette;->cardSoft:I

    goto :goto_9

    :cond_7
    iget v0, p1, Lcom/example/ui/ref/Palette;->card:I

    :goto_9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v0, v1, p2}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p2

    .line 102
    new-instance v0, Landroid/graphics/drawable/RippleDrawable;

    iget p1, p1, Lcom/example/ui/ref/Palette;->ripple:I

    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    const/4 v1, 0x0

    invoke-direct {v0, p1, p2, v1}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 103
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 104
    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroid/view/View;->setClickable(Z)V

    .line 105
    invoke-static {p0}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 106
    return-void
.end method

.method static radius(Landroid/content/Context;F)F
    .registers 2

    .line 32
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->cornerScale()F

    move-result p0

    mul-float/2addr p1, p0

    return p1
.end method

.method static radiusPx(Landroid/content/Context;F)I
    .registers 2

    .line 36
    invoke-static {p0, p1}, Lcom/example/ui/ref/Ref;->radius(Landroid/content/Context;F)F

    move-result p1

    invoke-static {p0, p1}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p0

    return p0
.end method

.method static round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;
    .registers 4

    .line 66
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 67
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 68
    invoke-static {p1, p2}, Lcom/example/ui/ref/Ref;->radiusPx(Landroid/content/Context;F)I

    move-result p0

    int-to-float p0, p0

    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 69
    return-object v0
.end method

.method static roundStroke(IILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;
    .registers 4

    .line 73
    invoke-static {p0, p2, p3}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p0

    .line 74
    const/high16 p3, 0x3f800000    # 1.0f

    invoke-static {p2, p3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p2

    invoke-virtual {p0, p2, p1}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 75
    return-object p0
.end method

.method static row(Landroid/content/Context;)Landroid/widget/LinearLayout;
    .registers 2

    .line 164
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 165
    const/4 p0, 0x0

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 166
    const/16 p0, 0x10

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 167
    return-object v0
.end method

.method static sectionHeader(Landroid/widget/LinearLayout;Landroid/content/Context;Lcom/example/ui/ref/Palette;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V
    .registers 16

    .line 209
    invoke-static {p1}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 210
    iget v1, p2, Lcom/example/ui/ref/Palette;->text:I

    const/4 v2, 0x1

    const/high16 v3, 0x41700000    # 15.0f

    invoke-static {p1, p3, v3, v1, v2}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object p3

    .line 211
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    invoke-direct {v1, v4, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, p3, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 212
    if-eqz p4, :cond_70

    .line 213
    invoke-static {p1}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p3

    .line 214
    const/high16 v1, 0x41300000    # 11.0f

    iget v2, p2, Lcom/example/ui/ref/Palette;->muted:I

    invoke-static {p1, p4, v1, v2}, Lcom/example/ui/ref/Ref;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object p4

    .line 215
    invoke-virtual {p3, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 216
    const/high16 p4, 0x41400000    # 12.0f

    iget p2, p2, Lcom/example/ui/ref/Palette;->muted:I

    const-string v1, "rf_arrow_right"

    invoke-static {p1, v1, p4, p2}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object p2

    .line 217
    new-instance p4, Landroid/widget/LinearLayout$LayoutParams;

    .line 218
    const/high16 v1, 0x41500000    # 13.0f

    invoke-static {p1, v1}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-static {p1, v1}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-direct {p4, v2, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 219
    const/high16 v1, 0x40800000    # 4.0f

    invoke-static {p1, v1}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, p4, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 220
    invoke-virtual {p3, p2, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 221
    const/high16 p2, 0x40c00000    # 6.0f

    invoke-static {p1, p2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p2

    const/high16 p4, 0x40a00000    # 5.0f

    invoke-static {p1, p4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-static {p1, v1}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-static {p1, p4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p4

    invoke-virtual {p3, p2, v2, v1, p4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 222
    if-eqz p5, :cond_6d

    .line 223
    invoke-virtual {p3, p5}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 224
    invoke-static {p3}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 226
    :cond_6d
    invoke-virtual {v0, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 228
    :cond_70
    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v4, -0x1

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v3, p1

    invoke-static/range {v3 .. v9}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 230
    return-void
.end method

.method static stagger(Landroid/widget/LinearLayout;II)V
    .registers 6

    .line 202
    const/4 v0, 0x0

    :goto_1
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_14

    .line 203
    invoke-virtual {p0, v0}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    mul-int v2, v0, p2

    add-int/2addr v2, p1

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->enter(Landroid/view/View;I)V

    .line 202
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 205
    :cond_14
    return-void
.end method

.method static text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;
    .registers 6

    .line 40
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 41
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->fontScale()F

    move-result p0

    mul-float/2addr p2, p0

    const/4 p0, 0x2

    invoke-virtual {v0, p0, p2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 43
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 44
    const-string p0, "sans-serif"

    invoke-static {p0, p4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 45
    const/4 p0, 0x0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 46
    return-object v0
.end method

.method static vertical(II)Landroid/graphics/drawable/GradientDrawable;
    .registers 4

    .line 79
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    sget-object v1, Landroid/graphics/drawable/GradientDrawable$Orientation;->TOP_BOTTOM:Landroid/graphics/drawable/GradientDrawable$Orientation;

    filled-new-array {p0, p1}, [I

    move-result-object p0

    invoke-direct {v0, v1, p0}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    return-object v0
.end method
