.class final Lcom/example/ui/ref/RefCredits;
.super Ljava/lang/Object;
.source "RefCredits.java"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V
    .registers 13

    .line 233
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 234
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string v1, " \u2014 "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 235
    const/high16 p2, 0x41400000    # 12.0f

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->fontScale()F

    move-result p3

    mul-float/2addr p3, p2

    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 236
    iget p2, p4, Lcom/example/ui/ref/Palette;->text:I

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 237
    const-string p2, "sans-serif"

    const/4 p3, 0x0

    invoke-static {p2, p3}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 238
    const/high16 p2, 0x40000000    # 2.0f

    invoke-static {p0, p2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p2

    int-to-float p2, p2

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {v0, p2, p3}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 239
    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v2, -0x1

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x40e00000    # 7.0f

    move-object v1, p0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p0

    invoke-virtual {p1, v0, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 241
    return-void
.end method

.method private static center(Landroid/app/Activity;Ljava/lang/String;FIZ)Landroid/widget/TextView;
    .registers 5

    .line 255
    invoke-static {p0, p1, p2, p3, p4}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object p0

    .line 256
    const/16 p1, 0x11

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setGravity(I)V

    .line 257
    return-object p0
.end method

.method private static info(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V
    .registers 13

    .line 244
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 245
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string v1, ": "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 246
    const/high16 p2, 0x41400000    # 12.0f

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->fontScale()F

    move-result p3

    mul-float/2addr p3, p2

    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 247
    iget p2, p4, Lcom/example/ui/ref/Palette;->muted:I

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 248
    const-string p2, "sans-serif"

    const/4 p3, 0x0

    invoke-static {p2, p3}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 249
    const/high16 p2, 0x40000000    # 2.0f

    invoke-static {p0, p2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p2

    int-to-float p2, p2

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {v0, p2, p3}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 250
    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v2, -0x1

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x40c00000    # 6.0f

    move-object v1, p0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p0

    invoke-virtual {p1, v0, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 252
    return-void
.end method

.method private static paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 12

    .line 225
    invoke-static {p0}, Lcom/example/ui/ref/Palette;->of(Landroid/content/Context;)Lcom/example/ui/ref/Palette;

    move-result-object v0

    .line 226
    iget v0, v0, Lcom/example/ui/ref/Palette;->text:I

    const/4 v1, 0x0

    const/high16 v2, 0x41480000    # 12.5f

    invoke-static {p0, p2, v2, v0, v1}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object p2

    .line 227
    const/high16 v0, 0x40400000    # 3.0f

    invoke-static {p0, v0}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {p2, v0, v1}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 228
    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v3, -0x1

    const/4 v4, -0x2

    const/4 v5, 0x0

    const/high16 v6, 0x41000000    # 8.0f

    move-object v2, p0

    invoke-static/range {v2 .. v8}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p0

    invoke-virtual {p1, p2, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 230
    return-void
.end method

.method private static section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V
    .registers 11

    .line 218
    const/high16 v0, 0x41180000    # 9.5f

    iget p3, p3, Lcom/example/ui/ref/Palette;->primary:I

    invoke-static {p0, p2, v0, p3}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object p2

    .line 219
    const p3, 0x3e051eb8    # 0.13f

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 220
    const/4 v5, 0x0

    const/high16 v6, 0x40c00000    # 6.0f

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/high16 v4, 0x41a00000    # 20.0f

    move-object v0, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p0

    invoke-virtual {p1, p2, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 222
    return-void
.end method

.method static show(Landroid/app/Activity;)V
    .registers 20

    .line 26
    move-object/from16 v0, p0

    const-string v7, "Videsh Karmakar"

    :try_start_4
    new-instance v8, Landroid/app/Dialog;

    invoke-direct {v8, v0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 27
    const/4 v9, 0x1

    invoke-virtual {v8, v9}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 28
    invoke-static {v0}, Lcom/example/ui/ref/Palette;->of(Landroid/content/Context;)Lcom/example/ui/ref/Palette;

    move-result-object v10

    .line 30
    new-instance v11, Landroid/widget/FrameLayout;

    invoke-direct {v11, v0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 31
    const/high16 v1, 0x66000000

    invoke-virtual {v11, v1}, Landroid/widget/FrameLayout;->setBackgroundColor(I)V

    .line 32
    const/high16 v12, 0x41600000    # 14.0f

    invoke-static {v0, v12}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    const/high16 v2, 0x41b00000    # 22.0f

    invoke-static {v0, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    .line 33
    invoke-static {v0, v12}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-static {v0, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    .line 32
    invoke-virtual {v11, v1, v3, v4, v2}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 35
    invoke-static {v0}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v13

    .line 36
    iget v1, v10, Lcom/example/ui/ref/Palette;->card:I

    const/high16 v2, 0x41d00000    # 26.0f

    invoke-static {v1, v0, v2}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v13, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 37
    const/high16 v1, 0x41400000    # 12.0f

    invoke-static {v0, v1}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v13, v1}, Landroid/widget/LinearLayout;->setElevation(F)V

    .line 38
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v14, -0x1

    invoke-direct {v1, v14, v14}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v11, v13, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 41
    new-instance v1, Landroid/widget/ScrollView;

    invoke-direct {v1, v0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 42
    const/4 v15, 0x0

    invoke-virtual {v1, v15}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 43
    invoke-virtual {v1, v15}, Landroid/widget/ScrollView;->setClipToPadding(Z)V

    .line 44
    invoke-static {v0}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 45
    const/high16 v3, 0x41900000    # 18.0f

    invoke-static {v0, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-static {v0, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    .line 46
    invoke-static {v0, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-static {v0, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v12

    .line 45
    invoke-virtual {v2, v4, v5, v6, v12}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 47
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x2

    invoke-direct {v4, v14, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v2, v4}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 49
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-direct {v4, v14, v15, v12}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v13, v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 52
    const-string v1, "Developer Credits"

    iget v4, v10, Lcom/example/ui/ref/Palette;->primary:I

    const/high16 v5, 0x41800000    # 16.0f

    invoke-static {v0, v1, v5, v4}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v1

    .line 53
    const/16 v4, 0x11

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setGravity(I)V

    .line 54
    const v6, 0x3df5c28f    # 0.12f

    invoke-virtual {v1, v6}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 55
    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 57
    new-instance v1, Landroid/widget/FrameLayout;

    invoke-direct {v1, v0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 58
    new-instance v6, Landroid/widget/ImageView;

    invoke-direct {v6, v0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 59
    const-string v4, "developer_profile"

    invoke-static {v0, v4}, Lcom/example/ui/ref/Ref;->iconId(Landroid/content/Context;Ljava/lang/String;)I

    move-result v4

    .line 60
    if-eqz v4, :cond_b9

    invoke-virtual {v6, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 61
    :cond_b9
    sget-object v4, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v6, v4}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 62
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v4, v14, v14}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v6, v4}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 64
    iget v4, v10, Lcom/example/ui/ref/Palette;->cardSoft:I

    invoke-static {v4, v0, v3}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 65
    invoke-static {v1, v3}, Lcom/example/ui/ref/Ref;->outline(Landroid/view/View;F)V

    .line 66
    nop

    .line 67
    const/high16 v3, 0x43280000    # 168.0f

    invoke-static {v0, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    .line 66
    move-object v4, v1

    const/4 v1, -0x1

    move-object v6, v2

    move v2, v3

    const/4 v3, 0x0

    move-object/from16 v16, v4

    const/high16 v4, 0x41600000    # 14.0f

    move/from16 v17, v5

    const/4 v5, 0x0

    move-object/from16 v18, v6

    const/4 v6, 0x0

    move-object/from16 v14, v16

    move-object/from16 v12, v18

    invoke-static/range {v0 .. v6}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v12, v14, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 69
    const-string v1, "Designed, Engineered & Developed By"

    iget v2, v10, Lcom/example/ui/ref/Palette;->muted:I

    const/high16 v14, 0x41300000    # 11.0f

    invoke-static {v0, v1, v14, v2, v15}, Lcom/example/ui/ref/RefCredits;->center(Landroid/app/Activity;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 70
    move-object v2, v1

    const/4 v1, -0x1

    move-object v3, v2

    const/4 v2, -0x2

    move-object v4, v3

    const/4 v3, 0x0

    move-object v5, v4

    const/high16 v4, 0x41800000    # 16.0f

    move-object v6, v5

    const/4 v5, 0x0

    move-object/from16 v16, v6

    const/4 v6, 0x0

    move-object/from16 v14, v16

    invoke-static/range {v0 .. v6}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 69
    invoke-virtual {v12, v14, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 72
    iget v1, v10, Lcom/example/ui/ref/Palette;->text:I

    const/high16 v2, 0x41c00000    # 24.0f

    invoke-static {v0, v7, v2, v1, v9}, Lcom/example/ui/ref/RefCredits;->center(Landroid/app/Activity;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v14

    .line 73
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/high16 v4, 0x40800000    # 4.0f

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 72
    invoke-virtual {v12, v14, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 75
    const-string v1, "Independent Software Developer \u00b7 Founder \u00b7 UI/UX Designer"

    iget v2, v10, Lcom/example/ui/ref/Palette;->primary:I

    const/high16 v3, 0x41300000    # 11.0f

    invoke-static {v0, v1, v3, v2, v15}, Lcom/example/ui/ref/RefCredits;->center(Landroid/app/Activity;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v14

    .line 78
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/high16 v4, 0x40800000    # 4.0f

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 75
    invoke-virtual {v12, v14, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 81
    const-string v1, "This application is an independent development project, proudly conceptualized, designed, engineered, and maintained by Videsh Karmakar \u2014 driven by a passion for technology, software innovation, creative engineering, and delivering meaningful digital experiences."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 86
    const-string v1, "Behind every feature, every interface element, and every interaction lies a commitment to quality, functionality, simplicity, and thoughtful design. The objective is not simply to create another application, but to build a practical and reliable digital product that delivers genuine value to its users."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 92
    const-string v1, "About the Developer"

    invoke-static {v0, v12, v1, v10}, Lcom/example/ui/ref/RefCredits;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 93
    const-string v1, "Videsh Karmakar is an independent developer passionate about transforming creative ideas into functional software experiences. With an interest in modern application development, intuitive UI/UX design, software architecture, and performance optimization, the focus is on building applications that combine visual elegance with technical efficiency."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 99
    const-string v1, "The development philosophy revolves around three fundamental principles:"

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 101
    const-string v1, "Simplicity"

    const-string v2, "Creating clean, intuitive, and easy-to-understand user experiences."

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 103
    const-string v1, "Performance"

    const-string v2, "Prioritizing efficient resource utilization, responsiveness, and smooth operation across different hardware configurations."

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 106
    const-string v1, "Innovation"

    const-string v2, "Continuously exploring new technologies, creative approaches, and practical solutions to improve everyday digital experiences."

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 110
    const-string v1, "Development Philosophy"

    invoke-static {v0, v12, v1, v10}, Lcom/example/ui/ref/RefCredits;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 111
    const-string v1, "Every aspect of this application is approached with careful consideration of usability, accessibility, stability, and overall performance."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 114
    const-string v1, "Special attention is given to interface consistency, thoughtful navigation, optimized resource consumption, and compatibility with a wide range of Android devices, including entry-level and low-end hardware."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 118
    const-string v1, "The goal is to maintain a balance between modern aesthetics and practical engineering without compromising the application\'s core functionality."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 122
    const-string v1, "Design & Engineering"

    invoke-static {v0, v12, v1, v10}, Lcom/example/ui/ref/RefCredits;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 123
    const-string v1, "Concept & Product Vision"

    const-string v2, "The initial concept, product direction, feature planning, and overall development vision."

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 125
    const-string v1, "UI/UX Design"

    const-string v2, "Interface structure, visual consistency, typography, component styling, navigation, and user interaction design."

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 128
    const-string v1, "Software Development"

    const-string v2, "Application architecture, feature implementation, functionality, integration, and development workflows."

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 131
    const-string v1, "Performance Optimization"

    const-string v2, "Resource efficiency, application responsiveness, stability improvements, and device compatibility."

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 134
    const-string v1, "Maintenance & Improvements"

    const-string v2, "Continuous development, feature enhancements, bug fixes, refinements, and future updates."

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 137
    const-string v1, "A Message from the Developer"

    invoke-static {v0, v12, v1, v10}, Lcom/example/ui/ref/RefCredits;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 138
    const-string v1, "Every great application begins with a simple idea. Turning that idea into a complete, functional, and meaningful product requires creativity, determination, patience, experimentation, and countless hours of development."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 142
    const-string v1, "This project represents more than lines of code or a collection of features. It represents a continuous journey of learning, independent creation, problem-solving, and technological exploration."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 146
    const-string v1, "My vision is to continuously improve this application, introduce meaningful features, refine the overall experience, and make the software more useful, reliable, and accessible with every update."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 150
    const-string v1, "I strongly believe that great software should not only look good but should also work efficiently, feel intuitive, and provide a genuinely valuable experience."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 153
    const-string v1, "Thank you for choosing this application and becoming a part of its journey. Every download, suggestion, review, and piece of feedback contributes motivation toward making this project even better."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 157
    const-string v1, "Your trust and support are sincerely appreciated."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 159
    const-string v1, "Final Acknowledgement"

    invoke-static {v0, v12, v1, v10}, Lcom/example/ui/ref/RefCredits;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 160
    const-string v1, "Independently envisioned. Thoughtfully designed. Carefully engineered. Passionately developed."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 162
    const-string v1, "Thank you for being here."

    invoke-static {v0, v12, v1}, Lcom/example/ui/ref/RefCredits;->paragraph(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 164
    const-string v1, "Developer Information"

    invoke-static {v0, v12, v1, v10}, Lcom/example/ui/ref/RefCredits;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 165
    const-string v1, "Developer Name"

    invoke-static {v0, v12, v1, v7, v10}, Lcom/example/ui/ref/RefCredits;->info(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 166
    const-string v1, "Professional Identity"

    const-string v2, "Independent Software Developer"

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->info(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 167
    const-string v1, "Roles"

    const-string v2, "Founder \u00b7 Developer \u00b7 UI/UX Designer"

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->info(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 168
    const-string v1, "Responsibilities"

    const-string v2, "Concept \u00b7 Product Design \u00b7 Engineering \u00b7 Development \u00b7 Maintenance"

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->info(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 170
    const-string v1, "Developer Profile"

    const-string v2, "https://cdn.phototourl.com/member/2026-11-17-5a49e987-e682-44a4-be07-82fb958b4929.png"

    invoke-static {v0, v12, v1, v2, v10}, Lcom/example/ui/ref/RefCredits;->info(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Lcom/example/ui/ref/Palette;)V

    .line 173
    const-string v1, "\u00a9 2026 Videsh Karmakar. All Rights Reserved."

    iget v2, v10, Lcom/example/ui/ref/Palette;->text:I

    const/high16 v3, 0x41300000    # 11.0f

    invoke-static {v0, v1, v3, v2, v9}, Lcom/example/ui/ref/RefCredits;->center(Landroid/app/Activity;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v7

    .line 175
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/high16 v4, 0x41900000    # 18.0f

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 173
    invoke-virtual {v12, v7, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 177
    const-string v1, "Built with passion. Driven by innovation. Improved with dedication."

    iget v2, v10, Lcom/example/ui/ref/Palette;->muted:I

    const/high16 v3, 0x41300000    # 11.0f

    invoke-static {v0, v1, v3, v2, v15}, Lcom/example/ui/ref/RefCredits;->center(Landroid/app/Activity;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v7

    .line 180
    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/high16 v4, 0x40800000    # 4.0f

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 177
    invoke-virtual {v12, v7, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 183
    const-string v1, "Done"

    const/high16 v2, 0x41600000    # 14.0f

    const/4 v3, -0x1

    invoke-static {v0, v1, v2, v3, v9}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v7

    .line 184
    const/16 v1, 0x11

    invoke-virtual {v7, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 185
    iget v1, v10, Lcom/example/ui/ref/Palette;->primary:I

    const/high16 v2, 0x41800000    # 16.0f

    invoke-static {v1, v0, v2}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v7, v1}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 186
    const/high16 v2, 0x41600000    # 14.0f

    invoke-static {v0, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-static {v0, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-virtual {v7, v15, v1, v15, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 187
    new-instance v1, Lcom/example/ui/ref/RefCredits$1;

    invoke-direct {v1, v8}, Lcom/example/ui/ref/RefCredits$1;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v7, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 193
    invoke-static {v7}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 194
    const/4 v5, 0x0

    const/high16 v6, 0x40800000    # 4.0f

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/high16 v4, 0x41a00000    # 20.0f

    invoke-static/range {v0 .. v6}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v12, v7, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 197
    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v3, -0x1

    invoke-direct {v0, v3, v3}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v11, v0}, Landroid/app/Dialog;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 199
    invoke-virtual {v8}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 200
    if-eqz v0, :cond_293

    .line 201
    const v1, 0x106000d

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 202
    const/4 v3, -0x1

    invoke-virtual {v0, v3, v3}, Landroid/view/Window;->setLayout(II)V

    .line 203
    const v1, 0x3ee66666    # 0.45f

    invoke-virtual {v0, v1}, Landroid/view/Window;->setDimAmount(F)V

    .line 205
    :cond_293
    invoke-virtual {v8}, Landroid/app/Dialog;->show()V

    .line 207
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result v0

    if-nez v0, :cond_2cb

    .line 208
    const v0, 0x3f7ae148    # 0.98f

    invoke-virtual {v13, v0}, Landroid/widget/LinearLayout;->setScaleX(F)V

    .line 209
    invoke-virtual {v13, v0}, Landroid/widget/LinearLayout;->setScaleY(F)V

    .line 210
    const/4 v0, 0x0

    invoke-virtual {v13, v0}, Landroid/widget/LinearLayout;->setAlpha(F)V

    .line 211
    invoke-virtual {v13}, Landroid/widget/LinearLayout;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    .line 212
    const/16 v1, 0xe6

    invoke-static {v1}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result v1

    int-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V
    :try_end_2c9
    .catchall {:try_start_4 .. :try_end_2c9} :catchall_2ca

    goto :goto_2cb

    .line 214
    :catchall_2ca
    move-exception v0

    :cond_2cb
    :goto_2cb
    nop

    .line 215
    return-void
.end method
