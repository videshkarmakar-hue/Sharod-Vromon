.class final Lcom/example/ui/ref/RefHome;
.super Ljava/lang/Object;
.source "RefHome.java"


# instance fields
.field private final context:Landroid/content/Context;

.field private final host:Lcom/example/ui/ref/RefShell$Host;

.field private final p:Lcom/example/ui/ref/Palette;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/example/ui/ref/Palette;Lcom/example/ui/ref/RefShell$Host;)V
    .registers 4

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    iput-object p1, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 27
    iput-object p2, p0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    .line 28
    iput-object p3, p0, Lcom/example/ui/ref/RefHome;->host:Lcom/example/ui/ref/RefShell$Host;

    .line 29
    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/ref/RefHome;)Lcom/example/ui/ref/RefShell$Host;
    .registers 1

    .line 19
    iget-object p0, p0, Lcom/example/ui/ref/RefHome;->host:Lcom/example/ui/ref/RefShell$Host;

    return-object p0
.end method

.method private addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V
    .registers 15

    .line 197
    iget-object v0, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v0}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 198
    iget-object v1, p0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    const/high16 v2, 0x41800000    # 16.0f

    invoke-static {v0, v1, v2}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 199
    iget-object v1, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v2, 0x41400000    # 12.0f

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v4, 0x41300000    # 11.0f

    invoke-static {v3, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 200
    invoke-static {v5, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v5, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 199
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 202
    iget-object v1, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 203
    iget-object v2, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v3, 0x41600000    # 14.0f

    invoke-static {v2, p2, v3, p5}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object p2

    new-instance p5, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v2, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 204
    invoke-static {v2, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v4, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-direct {p5, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 203
    invoke-virtual {v1, p2, p5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 205
    iget-object p2, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    iget-object p5, p0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget p5, p5, Lcom/example/ui/ref/Palette;->muted:I

    const/high16 v2, 0x41000000    # 8.0f

    invoke-static {p2, p3, v2, p5}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object p2

    .line 206
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p5, -0x2

    invoke-direct {p3, p5, p5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 208
    iget-object p5, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v2, 0x40a00000    # 5.0f

    invoke-static {p5, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p5

    iput p5, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 209
    invoke-virtual {v1, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 210
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 212
    iget-object p2, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    iget-object p3, p0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget p3, p3, Lcom/example/ui/ref/Palette;->text:I

    const/4 p5, 0x1

    const/high16 v1, 0x41880000    # 17.0f

    invoke-static {p2, p4, v1, p3, p5}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object p2

    .line 213
    iget-object v1, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v2, -0x2

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x40e00000    # 7.0f

    invoke-static/range {v1 .. v7}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p3

    invoke-virtual {v0, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 216
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object p3, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 217
    const/high16 p4, 0x42980000    # 76.0f

    invoke-static {p3, p4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p3

    const/high16 p4, 0x3f800000    # 1.0f

    const/4 p5, 0x0

    invoke-direct {p2, p5, p3, p4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 218
    if-eqz p6, :cond_a9

    iget-object p3, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 p4, 0x41100000    # 9.0f

    invoke-static {p3, p4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p3

    iput p3, p2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 219
    :cond_a9
    invoke-virtual {p1, v0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 220
    return-void
.end method

.method private dayStrip()Landroid/view/View;
    .registers 21

    .line 223
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 224
    const-string v2, "NAVAMI"

    const-string v3, "DASHAMI"

    const-string v4, "SAPTAMI"

    const-string v5, "ASHTAMI"

    filled-new-array {v4, v5, v2, v3}, [Ljava/lang/String;

    move-result-object v2

    .line 225
    const-string v3, "19"

    const-string v4, "20"

    const-string v5, "17"

    const-string v6, "18"

    filled-new-array {v5, v6, v3, v4}, [Ljava/lang/String;

    move-result-object v3

    .line 227
    const/4 v4, 0x0

    move v5, v4

    :goto_22
    const/4 v6, 0x4

    if-ge v5, v6, :cond_d2

    .line 228
    const/4 v6, 0x1

    if-ne v5, v6, :cond_2a

    move v7, v6

    goto :goto_2b

    :cond_2a
    move v7, v4

    .line 229
    :goto_2b
    iget-object v8, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v8}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 230
    const/16 v9, 0x11

    invoke-virtual {v8, v9}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 231
    const/high16 v9, 0x41800000    # 16.0f

    if-eqz v7, :cond_4b

    .line 232
    iget-object v10, v0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget v10, v10, Lcom/example/ui/ref/Palette;->primary:I

    iget-object v11, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v10, v11, v9}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v10

    invoke-virtual {v8, v10}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 233
    invoke-static {v8, v9}, Lcom/example/ui/ref/Ref;->outline(Landroid/view/View;F)V

    goto :goto_50

    .line 235
    :cond_4b
    iget-object v10, v0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    invoke-static {v8, v10, v9}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 237
    :goto_50
    iget-object v9, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v10, 0x41400000    # 12.0f

    invoke-static {v9, v10}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v11, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v11, v10}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    invoke-virtual {v8, v4, v9, v4, v10}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 239
    iget-object v9, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    aget-object v10, v2, v5

    .line 240
    if-eqz v7, :cond_6b

    const v11, -0x33000001    # -1.3421772E8f

    goto :goto_6f

    :cond_6b
    iget-object v11, v0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget v11, v11, Lcom/example/ui/ref/Palette;->muted:I

    .line 239
    :goto_6f
    const/high16 v12, 0x41000000    # 8.0f

    invoke-static {v9, v10, v12, v11}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v9

    .line 241
    const v10, 0x3d75c28f    # 0.06f

    invoke-virtual {v9, v10}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 242
    invoke-virtual {v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 243
    iget-object v9, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    aget-object v10, v3, v5

    .line 244
    if-eqz v7, :cond_86

    const/4 v7, -0x1

    goto :goto_8a

    :cond_86
    iget-object v7, v0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget v7, v7, Lcom/example/ui/ref/Palette;->text:I

    .line 243
    :goto_8a
    const/high16 v11, 0x41900000    # 18.0f

    invoke-static {v9, v10, v11, v7, v6}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v7

    .line 245
    iget-object v13, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v14, -0x2

    const/4 v15, -0x2

    const/16 v16, 0x0

    const/high16 v17, 0x40c00000    # 6.0f

    invoke-static/range {v13 .. v19}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v9

    invoke-virtual {v8, v7, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 248
    nop

    .line 249
    invoke-virtual {v8, v6}, Landroid/widget/LinearLayout;->setClickable(Z)V

    .line 250
    new-instance v6, Lcom/example/ui/ref/RefHome$5;

    invoke-direct {v6, v0}, Lcom/example/ui/ref/RefHome$5;-><init>(Lcom/example/ui/ref/RefHome;)V

    invoke-virtual {v8, v6}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 256
    invoke-static {v8}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 258
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v7, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 259
    const/high16 v9, 0x42940000    # 74.0f

    invoke-static {v7, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-direct {v6, v4, v7, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 260
    if-lez v5, :cond_cb

    iget-object v7, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v7, v12}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    iput v7, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 261
    :cond_cb
    invoke-virtual {v1, v8, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 227
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_22

    .line 263
    :cond_d2
    return-object v1
.end method

.method private header()Landroid/view/View;
    .registers 16

    .line 78
    iget-object v0, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v0}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 79
    iget-object v1, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 80
    iget-object v2, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    iget-object v3, p0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->muted:I

    const-string v4, "Hello, Explorer"

    const/high16 v5, 0x41400000    # 12.0f

    const/4 v6, 0x0

    invoke-static {v2, v4, v5, v3, v6}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 81
    iget-object v2, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    iget-object v3, p0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->text:I

    const-string v4, "Find A Pandal"

    const/high16 v5, 0x41d00000    # 26.0f

    const/4 v7, 0x1

    invoke-static {v2, v4, v5, v3, v7}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v2

    .line 82
    const v3, -0x435c28f6    # -0.02f

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 83
    iget-object v8, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v9, -0x2

    const/4 v10, -0x2

    const/4 v11, 0x0

    const/high16 v12, 0x40a00000    # 5.0f

    invoke-static/range {v8 .. v14}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 85
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v2, v6, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 88
    new-instance v1, Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-direct {v1, v2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 89
    iget-object v2, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    iget-object v3, p0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->text:I

    const-string v4, "rf_search"

    const/high16 v5, 0x41b00000    # 22.0f

    invoke-static {v2, v4, v5, v3}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v2

    .line 90
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v4, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 91
    invoke-static {v4, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v6, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-direct {v3, v4, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 92
    const/16 v4, 0x11

    iput v4, v3, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 93
    invoke-virtual {v1, v2, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 94
    invoke-virtual {v1, v7}, Landroid/widget/FrameLayout;->setClickable(Z)V

    .line 95
    new-instance v2, Lcom/example/ui/ref/RefHome$3;

    invoke-direct {v2, p0}, Lcom/example/ui/ref/RefHome$3;-><init>(Lcom/example/ui/ref/RefHome;)V

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 101
    invoke-static {v1}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 102
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 103
    const/high16 v4, 0x42300000    # 44.0f

    invoke-static {v3, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v5, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 102
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 104
    return-object v0
.end method

.method private hero()Landroid/view/View;
    .registers 22

    .line 108
    move-object/from16 v0, p0

    invoke-static {}, Lcom/example/ui/ref/RefData;->featured()Lcom/example/ui/ref/RefData$Pandal;

    move-result-object v1

    .line 110
    new-instance v2, Landroid/widget/FrameLayout;

    iget-object v3, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-direct {v2, v3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 111
    iget-object v3, v0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->primary:I

    iget-object v4, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v5, 0x41a00000    # 20.0f

    invoke-static {v3, v4, v5}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 112
    invoke-static {v2, v5}, Lcom/example/ui/ref/Ref;->outline(Landroid/view/View;F)V

    .line 113
    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/widget/FrameLayout;->setClickable(Z)V

    .line 114
    if-eqz v1, :cond_30

    .line 115
    new-instance v4, Lcom/example/ui/ref/RefHome$4;

    invoke-direct {v4, v0, v1}, Lcom/example/ui/ref/RefHome$4;-><init>(Lcom/example/ui/ref/RefHome;Lcom/example/ui/ref/RefData$Pandal;)V

    invoke-virtual {v2, v4}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 121
    invoke-static {v2}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 124
    :cond_30
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->showImages()Z

    move-result v4

    const/high16 v5, 0x41800000    # 16.0f

    const/16 v6, 0x13

    const/16 v7, 0x11

    const/4 v8, -0x1

    if-eqz v4, :cond_a0

    .line 125
    new-instance v4, Landroid/widget/FrameLayout;

    iget-object v9, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-direct {v4, v9}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 126
    iget-object v9, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v10, 0x41880000    # 17.0f

    invoke-static {v8, v9, v10}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v9

    invoke-virtual {v4, v9}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 127
    new-instance v9, Landroid/widget/ImageView;

    iget-object v10, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-direct {v9, v10}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 128
    iget-object v10, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const-string v11, "ic_launcher_artwork"

    invoke-static {v10, v11}, Lcom/example/ui/ref/Ref;->iconId(Landroid/content/Context;Ljava/lang/String;)I

    move-result v10

    .line 129
    if-eqz v10, :cond_63

    invoke-virtual {v9, v10}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 130
    :cond_63
    sget-object v10, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v9, v10}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 131
    new-instance v10, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v11, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 132
    const/high16 v12, 0x42ac0000    # 86.0f

    invoke-static {v11, v12}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v11

    iget-object v13, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v13, v12}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v12

    invoke-direct {v10, v11, v12}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 133
    iput v7, v10, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 134
    invoke-virtual {v4, v9, v10}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 135
    new-instance v9, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v10, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 136
    const/high16 v11, 0x42d00000    # 104.0f

    invoke-static {v10, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v12, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v12, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v11

    invoke-direct {v9, v10, v11}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 137
    iput v6, v9, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 138
    iget-object v10, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v10, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v9, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 139
    invoke-virtual {v2, v4, v9}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 142
    :cond_a0
    iget-object v4, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v4}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 143
    const/16 v9, 0x10

    invoke-virtual {v4, v9}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 145
    iget-object v9, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const-string v10, "Featured Pandal"

    const/high16 v11, 0x41080000    # 8.5f

    const v12, -0x33000001    # -1.3421772E8f

    invoke-static {v9, v10, v11, v12}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v9

    .line 146
    invoke-virtual {v4, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 148
    if-nez v1, :cond_c0

    const-string v9, "Sharod Vromon"

    goto :goto_c2

    :cond_c0
    iget-object v9, v1, Lcom/example/ui/ref/RefData$Pandal;->name:Ljava/lang/String;

    .line 149
    :goto_c2
    iget-object v10, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v11, 0x41980000    # 19.0f

    invoke-static {v10, v9, v11, v8, v3}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v9

    .line 150
    const/4 v10, 0x2

    invoke-virtual {v9, v10}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 151
    sget-object v10, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v9, v10}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 152
    iget-object v13, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v14, -0x1

    const/4 v15, -0x2

    const/16 v16, 0x0

    const/high16 v17, 0x40c00000    # 6.0f

    invoke-static/range {v13 .. v19}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v10

    invoke-virtual {v4, v9, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 155
    iget-object v9, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v9}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v9

    .line 156
    iget-object v10, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const-string v11, "rf_pin"

    const/high16 v13, 0x41300000    # 11.0f

    invoke-static {v10, v11, v13, v12}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v10

    new-instance v11, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v12, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 157
    const/high16 v13, 0x41400000    # 12.0f

    invoke-static {v12, v13}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v12

    iget-object v14, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v14, v13}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v13

    invoke-direct {v11, v12, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 156
    invoke-virtual {v9, v10, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 158
    iget-object v10, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 159
    if-nez v1, :cond_113

    const-string v1, "Kolkata"

    goto :goto_117

    :cond_113
    invoke-virtual {v1}, Lcom/example/ui/ref/RefData$Pandal;->meta()Ljava/lang/String;

    move-result-object v1

    .line 158
    :goto_117
    const/high16 v11, 0x41200000    # 10.0f

    const v12, -0x26000001

    const/4 v13, 0x0

    invoke-static {v10, v1, v11, v12, v13}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 160
    new-instance v10, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v12, -0x2

    invoke-direct {v10, v12, v12}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 162
    iget-object v13, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v14, 0x40a00000    # 5.0f

    invoke-static {v13, v14}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v13

    iput v13, v10, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 163
    invoke-virtual {v9, v1, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 164
    iget-object v14, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/4 v15, -0x2

    const/16 v16, -0x2

    const/16 v17, 0x0

    const/high16 v18, 0x40a00000    # 5.0f

    invoke-static/range {v14 .. v20}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v4, v9, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 167
    iget-object v1, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    iget-object v9, v0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget v9, v9, Lcom/example/ui/ref/Palette;->primary:I

    const-string v10, "View Details"

    invoke-static {v1, v10, v11, v9, v3}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 168
    invoke-virtual {v1, v7}, Landroid/widget/TextView;->setGravity(I)V

    .line 169
    iget-object v3, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v7, 0x42c60000    # 99.0f

    invoke-static {v8, v3, v7}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 170
    iget-object v3, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v7, 0x41500000    # 13.0f

    invoke-static {v3, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v9, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v10, 0x40c00000    # 6.0f

    invoke-static {v9, v10}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v11, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 171
    invoke-static {v11, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v11, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v11, v10}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    .line 170
    invoke-virtual {v1, v3, v9, v7, v10}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 172
    iget-object v13, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/16 v18, 0x0

    const/4 v14, -0x2

    const/16 v16, 0x0

    const/high16 v17, 0x41300000    # 11.0f

    invoke-static/range {v13 .. v19}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v4, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 175
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v1, v8, v12}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 177
    iput v6, v1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 178
    iget-object v3, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->showImages()Z

    move-result v6

    if-eqz v6, :cond_1a3

    const/high16 v6, 0x43040000    # 132.0f

    goto :goto_1a5

    :cond_1a3
    const/high16 v6, 0x41900000    # 18.0f

    :goto_1a5
    invoke-static {v3, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v1, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 179
    iget-object v3, v0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v3, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 180
    invoke-virtual {v2, v4, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 181
    return-object v2
.end method

.method private stats()Landroid/view/View;
    .registers 9

    .line 185
    iget-object v0, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v0}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 186
    const/high16 v0, 0x40400000    # 3.0f

    invoke-virtual {v2, v0}, Landroid/widget/LinearLayout;->setWeightSum(F)V

    .line 188
    invoke-static {}, Lcom/example/ui/ref/RefData;->all()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-static {}, Lcom/example/ui/ref/RefData;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/2addr v0, v1

    .line 189
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    iget-object v0, p0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget v6, v0, Lcom/example/ui/ref/Palette;->primary:I

    const/4 v7, 0x0

    const-string v3, "rf_pin"

    const-string v4, "Pandals"

    move-object v1, p0

    invoke-direct/range {v1 .. v7}, Lcom/example/ui/ref/RefHome;->addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 190
    invoke-static {}, Lcom/example/ui/ref/RefData;->zones()I

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    iget-object v0, v1, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget v6, v0, Lcom/example/ui/ref/Palette;->blue:I

    const/4 v7, 0x1

    const-string v3, "rf_layers"

    const-string v4, "Zones"

    invoke-direct/range {v1 .. v7}, Lcom/example/ui/ref/RefHome;->addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 191
    invoke-static {}, Lcom/example/ui/ref/RefData;->mustVisit()I

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    iget-object v0, v1, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    iget v6, v0, Lcom/example/ui/ref/Palette;->amber:I

    const-string v3, "rf_star"

    const-string v4, "Must Visit"

    invoke-direct/range {v1 .. v7}, Lcom/example/ui/ref/RefHome;->addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 192
    return-object v2
.end method

.method private weight()Landroid/widget/LinearLayout$LayoutParams;
    .registers 5

    .line 267
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x2

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    return-object v0
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 13

    .line 32
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 33
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 34
    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setClipToPadding(Z)V

    .line 36
    iget-object v1, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 37
    iget-object v2, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v3, 0x41a00000    # 20.0f

    invoke-static {v2, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/high16 v5, 0x41200000    # 10.0f

    invoke-static {v4, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 38
    invoke-static {v6, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v6, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v6, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    .line 37
    invoke-virtual {v1, v2, v4, v3, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 39
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, -0x2

    invoke-direct {v2, v3, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 42
    invoke-direct {p0}, Lcom/example/ui/ref/RefHome;->header()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v4, -0x1

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v3 .. v9}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 44
    invoke-direct {p0}, Lcom/example/ui/ref/RefHome;->hero()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    iget-object v4, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    .line 45
    const/high16 v5, 0x432e0000    # 174.0f

    invoke-static {v4, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    .line 44
    const/4 v4, -0x1

    const/high16 v7, 0x41800000    # 16.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 47
    iget-object v2, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v2}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 48
    iget-object v4, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    iget-object v5, p0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    new-instance v8, Lcom/example/ui/ref/RefHome$1;

    invoke-direct {v8, p0}, Lcom/example/ui/ref/RefHome$1;-><init>(Lcom/example/ui/ref/RefHome;)V

    const-string v6, "Today\'s Guide"

    const-string v7, "Details"

    invoke-static/range {v3 .. v8}, Lcom/example/ui/ref/Ref;->sectionHeader(Landroid/widget/LinearLayout;Landroid/content/Context;Lcom/example/ui/ref/Palette;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 55
    invoke-direct {p0}, Lcom/example/ui/ref/RefHome;->stats()Landroid/view/View;

    move-result-object v2

    iget-object v4, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/4 v10, 0x0

    const/4 v5, -0x1

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/high16 v8, 0x41300000    # 11.0f

    invoke-static/range {v4 .. v10}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v3, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 57
    iget-object v5, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/4 v11, 0x0

    const/4 v6, -0x1

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41c80000    # 25.0f

    invoke-static/range {v5 .. v11}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v1, v3, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 60
    iget-object v2, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    invoke-static {v2}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 61
    iget-object v4, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    iget-object v5, p0, Lcom/example/ui/ref/RefHome;->p:Lcom/example/ui/ref/Palette;

    new-instance v8, Lcom/example/ui/ref/RefHome$2;

    invoke-direct {v8, p0}, Lcom/example/ui/ref/RefHome$2;-><init>(Lcom/example/ui/ref/RefHome;)V

    const-string v6, "Puja Days"

    const-string v7, "Details"

    invoke-static/range {v3 .. v8}, Lcom/example/ui/ref/Ref;->sectionHeader(Landroid/widget/LinearLayout;Landroid/content/Context;Lcom/example/ui/ref/Palette;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 68
    invoke-direct {p0}, Lcom/example/ui/ref/RefHome;->dayStrip()Landroid/view/View;

    move-result-object v2

    iget-object v4, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/4 v9, 0x0

    const/4 v5, -0x1

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/high16 v8, 0x41300000    # 11.0f

    invoke-static/range {v4 .. v10}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v3, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 70
    iget-object v5, p0, Lcom/example/ui/ref/RefHome;->context:Landroid/content/Context;

    const/4 v6, -0x1

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41c80000    # 25.0f

    invoke-static/range {v5 .. v11}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v1, v3, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 73
    const/16 v2, 0x1e

    const/16 v3, 0x28

    invoke-static {v1, v2, v3}, Lcom/example/ui/ref/Ref;->stagger(Landroid/widget/LinearLayout;II)V

    .line 74
    return-object v0
.end method
