.class final Lcom/example/ui/m3/M3;
.super Ljava/lang/Object;
.source "M3.java"


# static fields
.field static final FILLED:I = 0x0

.field static final OUTLINED:I = 0x2

.field static final TEXT:I = 0x3

.field static final TONAL:I = 0x1


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static body(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;
    .registers 9

    .line 267
    iget v3, p2, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/high16 v2, 0x41600000    # 14.0f

    move-object v0, p0

    move-object v1, p1

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p0

    return-object p0
.end method

.method static button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 19

    .line 282
    move-object/from16 v6, p3

    move/from16 v2, p4

    move-object/from16 v7, p5

    invoke-static {p0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 283
    const/16 v3, 0x11

    invoke-virtual {v8, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 284
    const/high16 v3, 0x42400000    # 48.0f

    invoke-static {p0, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v8, v3}, Landroid/widget/LinearLayout;->setMinimumHeight(I)V

    .line 285
    const/high16 v3, 0x41a00000    # 20.0f

    invoke-static {p0, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    const/high16 v5, 0x41000000    # 8.0f

    invoke-static {p0, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-static {p0, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-static {p0, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v8, v4, v9, v3, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 287
    iget v3, p1, Lcom/example/ui/m3/Tokens;->primary:I

    .line 288
    iget v4, p1, Lcom/example/ui/m3/Tokens;->onPrimary:I

    .line 289
    const/4 v5, 0x3

    const/4 v9, 0x2

    const/4 v10, 0x1

    if-ne v2, v10, :cond_3d

    .line 290
    iget v3, p1, Lcom/example/ui/m3/Tokens;->secondaryContainer:I

    .line 291
    iget v4, p1, Lcom/example/ui/m3/Tokens;->onSecondaryContainer:I

    goto :goto_4a

    .line 292
    :cond_3d
    if-ne v2, v9, :cond_44

    .line 293
    iget v3, p1, Lcom/example/ui/m3/Tokens;->surface:I

    .line 294
    iget v4, p1, Lcom/example/ui/m3/Tokens;->primary:I

    goto :goto_4a

    .line 295
    :cond_44
    if-ne v2, v5, :cond_4a

    .line 296
    nop

    .line 297
    iget v4, p1, Lcom/example/ui/m3/Tokens;->primary:I

    const/4 v3, 0x0

    .line 300
    :cond_4a
    :goto_4a
    new-instance v11, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v11}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 301
    invoke-virtual {v11, v3}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 302
    invoke-static {p0}, Lcom/example/ui/m3/M3;->pillPx(Landroid/content/Context;)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v11, v3}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 303
    if-ne v2, v9, :cond_67

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {p0, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget v12, p1, Lcom/example/ui/m3/Tokens;->outline:I

    invoke-virtual {v11, v3, v12}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 304
    :cond_67
    if-eq v2, v5, :cond_70

    if-ne v2, v9, :cond_6c

    goto :goto_70

    .line 307
    :cond_6c
    invoke-virtual {v8, v11}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_7f

    .line 305
    :cond_70
    :goto_70
    new-instance v2, Landroid/graphics/drawable/RippleDrawable;

    iget v1, p1, Lcom/example/ui/m3/Tokens;->ripple:I

    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    const/4 v3, 0x0

    invoke-direct {v2, v1, v11, v3}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v8, v2}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 309
    :goto_7f
    invoke-virtual {v8, v10}, Landroid/widget/LinearLayout;->setClickable(Z)V

    .line 311
    if-eqz v6, :cond_a0

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_a0

    .line 312
    const/high16 v1, 0x41900000    # 18.0f

    invoke-static {p0, v6, v1, v4}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v2

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    .line 313
    invoke-static {p0, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-static {p0, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-direct {v3, v5, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 312
    invoke-virtual {v8, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 315
    :cond_a0
    move v3, v4

    const/4 v4, 0x1

    const v5, 0x3c23d70a    # 0.01f

    const/high16 v2, 0x41600000    # 14.0f

    move-object v0, p0

    move-object v1, p2

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v1

    .line 316
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v2, v3, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 318
    if-eqz v6, :cond_c3

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_c3

    const/high16 v3, 0x41100000    # 9.0f

    invoke-static {p0, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v0

    iput v0, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 319
    :cond_c3
    invoke-virtual {v8, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 320
    if-eqz v7, :cond_cb

    invoke-virtual {v8, v7}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 321
    :cond_cb
    invoke-static {v8}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 322
    return-object v8
.end method

.method static card(Landroid/view/View;Lcom/example/ui/m3/Tokens;F)V
    .registers 5

    .line 84
    iget v0, p1, Lcom/example/ui/m3/Tokens;->card:I

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v0, v1, p2}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 85
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    iget-boolean p1, p1, Lcom/example/ui/m3/Tokens;->dark:Z

    if-eqz p1, :cond_18

    const/high16 p1, 0x3fc00000    # 1.5f

    goto :goto_1a

    :cond_18
    const/high16 p1, 0x40200000    # 2.5f

    :goto_1a
    invoke-static {v0, p1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {p0, p1}, Landroid/view/View;->setElevation(F)V

    .line 86
    invoke-static {p0, p2}, Lcom/example/ui/m3/M3;->outline(Landroid/view/View;F)V

    .line 87
    return-void
.end method

.method static chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 12

    .line 352
    nop

    .line 353
    if-eqz p3, :cond_6

    iget v0, p1, Lcom/example/ui/m3/Tokens;->onPrimary:I

    goto :goto_8

    :cond_6
    iget v0, p1, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    :goto_8
    move v4, v0

    .line 354
    nop

    .line 352
    const/high16 v3, 0x41400000    # 12.0f

    const v6, 0x3c23d70a    # 0.01f

    move-object v1, p0

    move-object v2, p2

    move v5, p3

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p0

    .line 355
    const/16 p2, 0x11

    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setGravity(I)V

    .line 356
    const/high16 p2, 0x42180000    # 38.0f

    invoke-static {v1, p2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p2

    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setMinimumHeight(I)V

    .line 357
    const/high16 p2, 0x41800000    # 16.0f

    invoke-static {v1, p2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p3

    const/high16 v0, 0x40c00000    # 6.0f

    invoke-static {v1, v0}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-static {v1, p2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p2

    invoke-static {v1, v0}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v0

    invoke-virtual {p0, p3, v2, p2, v0}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 358
    new-instance p2, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {p2}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 359
    if-eqz v5, :cond_45

    iget p3, p1, Lcom/example/ui/m3/Tokens;->primary:I

    goto :goto_47

    :cond_45
    iget p3, p1, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    :goto_47
    invoke-virtual {p2, p3}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 360
    invoke-static {v1}, Lcom/example/ui/m3/M3;->pillPx(Landroid/content/Context;)I

    move-result p3

    int-to-float p3, p3

    invoke-virtual {p2, p3}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 361
    if-nez v5, :cond_5f

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-static {v1, p3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p3

    iget v0, p1, Lcom/example/ui/m3/Tokens;->outlineVariant:I

    invoke-virtual {p2, p3, v0}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 362
    :cond_5f
    new-instance p3, Landroid/graphics/drawable/RippleDrawable;

    iget p1, p1, Lcom/example/ui/m3/Tokens;->ripple:I

    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    const/4 v0, 0x0

    invoke-direct {p3, p1, p2, v0}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0, p3}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 363
    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setClickable(Z)V

    .line 364
    if-eqz p4, :cond_77

    invoke-virtual {p0, p4}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 365
    :cond_77
    invoke-static {p0}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 366
    return-object p0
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

.method static display(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;
    .registers 9

    .line 254
    iget v3, p2, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v4, 0x1

    const v5, -0x435c28f6    # -0.02f

    const/high16 v2, 0x42180000    # 38.0f

    move-object v0, p0

    move-object v1, p1

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p0

    return-object p0
.end method

.method static divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;
    .registers 11

    .line 379
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 380
    iget p1, p1, Lcom/example/ui/m3/Tokens;->outlineVariant:I

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 381
    nop

    .line 382
    const/high16 p1, 0x3f800000    # 1.0f

    invoke-static {p0, p1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    .line 381
    const/4 v2, -0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move v4, p2

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 383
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

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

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

.method static fab(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 8

    .line 327
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 328
    iget v1, p1, Lcom/example/ui/m3/Tokens;->primaryContainer:I

    const/high16 v2, 0x42200000    # 40.0f

    invoke-static {v1, p0, v2}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    .line 329
    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 330
    iget-boolean v1, p1, Lcom/example/ui/m3/Tokens;->dark:Z

    if-eqz v1, :cond_17

    const/high16 v1, 0x40400000    # 3.0f

    goto :goto_19

    :cond_17
    const/high16 v1, 0x40c00000    # 6.0f

    :goto_19
    invoke-static {p0, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setElevation(F)V

    .line 331
    new-instance v1, Lcom/example/ui/m3/M3$3;

    invoke-direct {v1}, Lcom/example/ui/m3/M3$3;-><init>()V

    .line 337
    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 338
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipToOutline(Z)V

    .line 339
    iget p1, p1, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    const/high16 v1, 0x41c00000    # 24.0f

    invoke-static {p0, p2, v1, p1}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object p1

    .line 340
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    invoke-static {p0, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-static {p0, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p0

    invoke-direct {v2, v3, p0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 341
    const/16 p0, 0x11

    iput p0, v2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 342
    invoke-virtual {v0, p1, v2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 343
    invoke-virtual {v0, p2}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 344
    if-eqz p3, :cond_51

    invoke-virtual {v0, p3}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 345
    :cond_51
    invoke-static {v0}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 346
    return-object v0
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

.method static headline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;
    .registers 9

    .line 258
    iget v3, p2, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v4, 0x1

    const v5, -0x438a3d71    # -0.015f

    const/high16 v2, 0x41f00000    # 30.0f

    move-object v0, p0

    move-object v1, p1

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p0

    return-object p0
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

.method static iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;
    .registers 8

    .line 145
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 146
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 147
    const v1, 0x3e0f5c29    # 0.14f

    invoke-virtual {p1, p3, v1}, Lcom/example/ui/m3/Tokens;->tint(IF)I

    move-result p1

    invoke-static {p1, p0, p5}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 148
    invoke-static {p0, p2, p4, p3}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object p1

    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    .line 149
    invoke-static {p0, p4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p3

    invoke-static {p0, p4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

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

    invoke-static {p0, p1, p2, p3}, Lcom/example/ui/m3/M3;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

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
    invoke-static {p0, p3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p1

    invoke-static {p0, p4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p2

    invoke-static {p0, p5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p3

    invoke-static {p0, p6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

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
    new-instance v1, Lcom/example/ui/m3/M3$1;

    invoke-direct {v1, v0, p1}, Lcom/example/ui/m3/M3$1;-><init>(Landroid/content/Context;F)V

    invoke-virtual {p0, v1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 97
    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 98
    return-void
.end method

.method static overline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;
    .registers 9

    .line 271
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v1

    iget v3, p2, Lcom/example/ui/m3/Tokens;->primary:I

    const/4 v4, 0x1

    const v5, 0x3e0f5c29    # 0.14f

    const/high16 v2, 0x41300000    # 11.0f

    move-object v0, p0

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p0

    return-object p0
.end method

.method static pillPx(Landroid/content/Context;)I
    .registers 3

    .line 276
    const v0, 0x3e99999a    # 0.3f

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->cornerScale()F

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    move-result v0

    const/high16 v1, 0x41e00000    # 28.0f

    mul-float/2addr v0, v1

    invoke-static {p0, v0}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p0

    return p0
.end method

.method static press(Landroid/view/View;)V
    .registers 2

    .line 110
    new-instance v0, Lcom/example/ui/m3/M3$2;

    invoke-direct {v0}, Lcom/example/ui/m3/M3$2;-><init>()V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 131
    return-void
.end method

.method static pressable(Landroid/view/View;Lcom/example/ui/m3/Tokens;F)V
    .registers 5

    .line 101
    iget-boolean v0, p1, Lcom/example/ui/m3/Tokens;->dark:Z

    if-eqz v0, :cond_7

    iget v0, p1, Lcom/example/ui/m3/Tokens;->cardSoft:I

    goto :goto_9

    :cond_7
    iget v0, p1, Lcom/example/ui/m3/Tokens;->card:I

    :goto_9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v0, v1, p2}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p2

    .line 102
    new-instance v0, Landroid/graphics/drawable/RippleDrawable;

    iget p1, p1, Lcom/example/ui/m3/Tokens;->ripple:I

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
    invoke-static {p0}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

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
    invoke-static {p0, p1}, Lcom/example/ui/m3/M3;->radius(Landroid/content/Context;F)F

    move-result p1

    invoke-static {p0, p1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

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
    invoke-static {p1, p2}, Lcom/example/ui/m3/M3;->radiusPx(Landroid/content/Context;F)I

    move-result p0

    int-to-float p0, p0

    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 69
    return-object v0
.end method

.method static roundStroke(IILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;
    .registers 4

    .line 73
    invoke-static {p0, p2, p3}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p0

    .line 74
    const/high16 p3, 0x3f800000    # 1.0f

    invoke-static {p2, p3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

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

.method static sectionHeader(Landroid/widget/LinearLayout;Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V
    .registers 16

    .line 209
    invoke-static {p1}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 210
    iget v1, p2, Lcom/example/ui/m3/Tokens;->text:I

    const/4 v2, 0x1

    const/high16 v3, 0x41700000    # 15.0f

    invoke-static {p1, p3, v3, v1, v2}, Lcom/example/ui/m3/M3;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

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
    invoke-static {p1}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p3

    .line 214
    const/high16 v1, 0x41300000    # 11.0f

    iget v2, p2, Lcom/example/ui/m3/Tokens;->muted:I

    invoke-static {p1, p4, v1, v2}, Lcom/example/ui/m3/M3;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object p4

    .line 215
    invoke-virtual {p3, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 216
    const/high16 p4, 0x41400000    # 12.0f

    iget p2, p2, Lcom/example/ui/m3/Tokens;->muted:I

    const-string v1, "rf_arrow_right"

    invoke-static {p1, v1, p4, p2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object p2

    .line 217
    new-instance p4, Landroid/widget/LinearLayout$LayoutParams;

    .line 218
    const/high16 v1, 0x41500000    # 13.0f

    invoke-static {p1, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-static {p1, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-direct {p4, v2, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 219
    const/high16 v1, 0x40800000    # 4.0f

    invoke-static {p1, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, p4, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 220
    invoke-virtual {p3, p2, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 221
    const/high16 p2, 0x40c00000    # 6.0f

    invoke-static {p1, p2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p2

    const/high16 p4, 0x40a00000    # 5.0f

    invoke-static {p1, p4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-static {p1, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-static {p1, p4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p4

    invoke-virtual {p3, p2, v2, v1, p4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 222
    if-eqz p5, :cond_6d

    .line 223
    invoke-virtual {p3, p5}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 224
    invoke-static {p3}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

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

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 230
    return-void
.end method

.method static sectionTitle(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 12

    .line 395
    invoke-static {p0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 396
    iget v4, p1, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v5, 0x1

    const v6, -0x43dc28f6    # -0.01f

    const/high16 v3, 0x41900000    # 18.0f

    move-object v1, p0

    move-object v2, p2

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p0

    .line 397
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    invoke-direct {p2, v4, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, p0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 399
    if-eqz p3, :cond_51

    .line 400
    iget v4, p1, Lcom/example/ui/m3/Tokens;->primary:I

    const/4 v5, 0x1

    const v6, 0x3c23d70a    # 0.01f

    const/high16 v3, 0x41400000    # 12.0f

    move-object v2, p3

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p0

    .line 401
    const/high16 p1, 0x41000000    # 8.0f

    invoke-static {v1, p1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p1

    const/high16 p2, 0x40c00000    # 6.0f

    invoke-static {v1, p2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p3

    const/high16 v2, 0x40000000    # 2.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-static {v1, p2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p2

    invoke-virtual {p0, p1, p3, v2, p2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 402
    if-eqz p4, :cond_4e

    .line 403
    invoke-virtual {p0, p4}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 404
    invoke-static {p0}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 406
    :cond_4e
    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 408
    :cond_51
    return-object v0
.end method

.method static sliderRow(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IIILandroid/widget/SeekBar$OnSeekBarChangeListener;)Landroid/view/View;
    .registers 17

    .line 452
    invoke-static {p0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 453
    const/high16 v2, 0x41800000    # 16.0f

    invoke-static {p0, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    const/high16 v4, 0x41200000    # 10.0f

    invoke-static {p0, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-static {p0, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-static {p0, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-virtual {v8, v3, v5, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 454
    iget v4, p1, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v5, 0x1

    const/4 v6, 0x0

    const/high16 v3, 0x41700000    # 15.0f

    move-object v1, p0

    move-object v2, p2

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v8, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 455
    new-instance v9, Landroid/widget/SeekBar;

    invoke-direct {v9, p0}, Landroid/widget/SeekBar;-><init>(Landroid/content/Context;)V

    .line 456
    sub-int v2, p5, p4

    invoke-virtual {v9, v2}, Landroid/widget/SeekBar;->setMax(I)V

    .line 457
    sub-int v2, p3, p4

    invoke-virtual {v9, v2}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 459
    :try_start_39
    iget v2, p1, Lcom/example/ui/m3/Tokens;->primary:I

    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    invoke-virtual {v9, v2}, Landroid/widget/SeekBar;->setProgressTintList(Landroid/content/res/ColorStateList;)V

    .line 460
    iget v2, p1, Lcom/example/ui/m3/Tokens;->primary:I

    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    invoke-virtual {v9, v2}, Landroid/widget/SeekBar;->setThumbTintList(Landroid/content/res/ColorStateList;)V

    .line 461
    iget v0, p1, Lcom/example/ui/m3/Tokens;->surfaceContainerHighest:I

    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    invoke-virtual {v9, v0}, Landroid/widget/SeekBar;->setProgressBackgroundTintList(Landroid/content/res/ColorStateList;)V
    :try_end_54
    .catchall {:try_start_39 .. :try_end_54} :catchall_55

    goto :goto_56

    .line 462
    :catchall_55
    move-exception v0

    :goto_56
    nop

    .line 463
    move-object/from16 v2, p6

    invoke-virtual {v9, v2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 464
    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v2, -0x1

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x41000000    # 8.0f

    move-object v1, p0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 466
    return-object v8
.end method

.method static spacer(Landroid/content/Context;F)Landroid/view/View;
    .registers 4

    .line 387
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 388
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 389
    invoke-static {p0, p1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p0

    const/4 p1, -0x1

    invoke-direct {v1, p1, p0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 388
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 390
    return-object v0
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

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->enter(Landroid/view/View;I)V

    .line 202
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 205
    :cond_14
    return-void
.end method

.method static surface(Landroid/content/Context;Lcom/example/ui/m3/Tokens;FIF)Landroid/view/View;
    .registers 5

    .line 370
    new-instance p1, Landroid/view/View;

    invoke-direct {p1, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 371
    invoke-static {p3, p0, p2}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p3

    .line 372
    invoke-virtual {p1, p3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 373
    const/4 p3, 0x0

    cmpl-float p3, p4, p3

    if-lez p3, :cond_19

    invoke-static {p0, p4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p0

    int-to-float p0, p0

    invoke-virtual {p1, p0}, Landroid/view/View;->setElevation(F)V

    .line 374
    :cond_19
    invoke-static {p1, p2}, Lcom/example/ui/m3/M3;->outline(Landroid/view/View;F)V

    .line 375
    return-object p1
.end method

.method static switchRow(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 19

    .line 415
    move-object/from16 v7, p7

    invoke-static {p0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 416
    const/high16 v1, 0x41800000    # 16.0f

    invoke-static {p0, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    const/high16 v3, 0x41400000    # 12.0f

    invoke-static {p0, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-static {p0, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-static {p0, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v8, v2, v4, v1, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 417
    const/high16 v4, 0x41900000    # 18.0f

    const/high16 v5, 0x41400000    # 12.0f

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 418
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v3, 0x42200000    # 40.0f

    invoke-static {p0, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-static {p0, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-direct {v1, v4, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 419
    invoke-static {p0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v9

    .line 420
    iget v3, p1, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/high16 v2, 0x41700000    # 15.0f

    move-object v1, p4

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v9, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 421
    if-eqz p5, :cond_6f

    invoke-virtual/range {p5 .. p5}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_6f

    .line 422
    iget v3, p1, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/high16 v2, 0x41480000    # 12.5f

    move-object v0, p0

    move-object/from16 v1, p5

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v10

    .line 423
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/high16 v4, 0x40000000    # 2.0f

    const/4 v6, 0x0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 422
    invoke-virtual {v9, v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 426
    :cond_6f
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    const/4 v4, -0x2

    invoke-direct {v1, v3, v4, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 428
    const/high16 v2, 0x41600000    # 14.0f

    invoke-static {p0, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 429
    invoke-virtual {v8, v9, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 431
    new-instance v1, Landroid/widget/Switch;

    invoke-direct {v1, p0}, Landroid/widget/Switch;-><init>(Landroid/content/Context;)V

    .line 432
    move/from16 v0, p6

    invoke-virtual {v1, v0}, Landroid/widget/Switch;->setChecked(Z)V

    .line 433
    invoke-virtual {v1, v3}, Landroid/widget/Switch;->setClickable(Z)V

    .line 434
    invoke-virtual {v1, v3}, Landroid/widget/Switch;->setFocusable(Z)V

    .line 436
    const v0, 0x10100a0

    :try_start_96
    filled-new-array {v0}, [I

    move-result-object v0

    new-array v2, v3, [I

    filled-new-array {v0, v2}, [[I

    move-result-object v0

    .line 437
    new-instance v2, Landroid/content/res/ColorStateList;

    iget v3, p1, Lcom/example/ui/m3/Tokens;->primary:I

    iget v5, p1, Lcom/example/ui/m3/Tokens;->outline:I

    filled-new-array {v3, v5}, [I

    move-result-object v3

    invoke-direct {v2, v0, v3}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    invoke-virtual {v1, v2}, Landroid/widget/Switch;->setThumbTintList(Landroid/content/res/ColorStateList;)V

    .line 438
    new-instance v2, Landroid/content/res/ColorStateList;

    iget v3, p1, Lcom/example/ui/m3/Tokens;->surface:I

    iget v5, p1, Lcom/example/ui/m3/Tokens;->primary:I

    .line 439
    const v6, 0x3eb33333    # 0.35f

    invoke-virtual {p1, v3, v5, v6}, Lcom/example/ui/m3/Tokens;->blend(IIF)I

    move-result v3

    iget v5, p1, Lcom/example/ui/m3/Tokens;->surfaceContainerHighest:I

    filled-new-array {v3, v5}, [I

    move-result-object v3

    invoke-direct {v2, v0, v3}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 438
    invoke-virtual {v1, v2}, Landroid/widget/Switch;->setTrackTintList(Landroid/content/res/ColorStateList;)V
    :try_end_c9
    .catchall {:try_start_96 .. :try_end_c9} :catchall_ca

    goto :goto_cb

    .line 440
    :catchall_ca
    move-exception v0

    :goto_cb
    nop

    .line 441
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, v4, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 443
    if-eqz v7, :cond_dc

    .line 444
    invoke-virtual {v8, v7}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 445
    invoke-static {v8}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 447
    :cond_dc
    return-object v8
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

.method static title(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;Z)Landroid/widget/TextView;
    .registers 11

    .line 262
    if-eqz p3, :cond_5

    const/high16 v0, 0x41c00000    # 24.0f

    goto :goto_7

    :cond_5
    const/high16 v0, 0x41900000    # 18.0f

    :goto_7
    move v3, v0

    iget v4, p2, Lcom/example/ui/m3/Tokens;->onSurface:I

    .line 263
    nop

    .line 262
    const v6, -0x43dc28f6    # -0.01f

    move-object v1, p0

    move-object v2, p1

    move v5, p3

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p0

    return-object p0
.end method

.method static type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;
    .registers 7

    .line 243
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 244
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 245
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->fontScale()F

    move-result p0

    mul-float/2addr p2, p0

    const/4 p0, 0x2

    invoke-virtual {v0, p0, p2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 246
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 247
    const-string p0, "sans-serif"

    invoke-static {p0, p4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 248
    invoke-virtual {v0, p5}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 249
    const/4 p0, 0x0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 250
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
