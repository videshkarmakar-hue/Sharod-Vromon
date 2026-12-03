.class final Lcom/example/ui/m3/ExploreScreen;
.super Ljava/lang/Object;
.source "ExploreScreen.java"


# static fields
.field private static final FILTERS:[[Ljava/lang/String;


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final body:Landroid/widget/FrameLayout;

.field private depth:I

.field private final fab:Landroid/view/View;

.field private final filterStrip:Landroid/widget/LinearLayout;

.field private final heading:Landroid/widget/TextView;

.field private final host:Lcom/example/ui/m3/Shell$Host;

.field private final root:Landroid/widget/FrameLayout;

.field private final t:Lcom/example/ui/m3/Tokens;

.field private trail:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .registers 8

    .line 34
    const-string v0, "All"

    const/4 v1, 0x0

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v2

    const-string v0, "Must visit"

    const-string v1, "MUST_VISIT"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v3

    const-string v0, "Metro"

    const-string v1, "METRO_ROUTES"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v4

    const-string v0, "Heritage"

    const-string v1, "BONEDI_BARI"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v5

    const-string v0, "Theme"

    const-string v1, "KOLKATA_THEME_2026"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v6

    const-string v0, "Kalyani"

    const-string v1, "KALYANI"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v7

    filled-new-array/range {v2 .. v7}, [[Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V
    .registers 10

    .line 54
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 51
    const/4 v0, 0x0

    iput v0, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    .line 52
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    .line 55
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 56
    iput-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 57
    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->host:Lcom/example/ui/m3/Shell$Host;

    .line 58
    new-instance p3, Landroid/widget/FrameLayout;

    invoke-direct {p3, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    .line 59
    new-instance p3, Landroid/widget/FrameLayout;

    invoke-direct {p3, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    .line 60
    iget v3, p2, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v4, 0x1

    const v5, -0x435c28f6    # -0.02f

    const-string v1, "Explore"

    const/high16 v2, 0x41c00000    # 24.0f

    move-object v0, p1

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    .line 62
    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    .line 63
    new-instance p1, Lcom/example/ui/m3/ExploreScreen$1;

    invoke-direct {p1, p0}, Lcom/example/ui/m3/ExploreScreen$1;-><init>(Lcom/example/ui/m3/ExploreScreen;)V

    const-string p3, "m3_shuffle"

    invoke-static {v0, p2, p3, p1}, Lcom/example/ui/m3/M3;->fab(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    .line 69
    return-void
.end method

.method private GradientDrawableCompat(Landroid/view/View;Z)V
    .registers 7

    .line 156
    move-object v0, p1

    check-cast v0, Landroid/widget/TextView;

    .line 157
    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 159
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    if-eqz p2, :cond_f

    iget v2, v2, Lcom/example/ui/m3/Tokens;->primary:I

    goto :goto_11

    :cond_f
    iget v2, v2, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    :goto_11
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 160
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->pillPx(Landroid/content/Context;)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 161
    if-nez p2, :cond_2f

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->outlineVariant:I

    invoke-virtual {v1, v2, v3}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 162
    :cond_2f
    if-eqz p2, :cond_36

    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget p2, p2, Lcom/example/ui/m3/Tokens;->onPrimary:I

    goto :goto_3a

    :cond_36
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget p2, p2, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    :goto_3a
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 163
    invoke-virtual {p1, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 164
    return-void
.end method

.method static synthetic access$002(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .line 32
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$100(Lcom/example/ui/m3/ExploreScreen;)V
    .registers 1

    .line 32
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->paintFilters()V

    return-void
.end method

.method static synthetic access$200(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 3

    .line 32
    invoke-direct {p0, p1, p2}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$300(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;Ljava/util/List;I)V
    .registers 4

    .line 32
    invoke-direct {p0, p1, p2, p3}, Lcom/example/ui/m3/ExploreScreen;->render(Landroid/widget/LinearLayout;Ljava/util/List;I)V

    return-void
.end method

.method static synthetic access$400(Lcom/example/ui/m3/ExploreScreen;)Landroid/app/Activity;
    .registers 1

    .line 32
    iget-object p0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$500(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)V
    .registers 2

    .line 32
    invoke-direct {p0, p1}, Lcom/example/ui/m3/ExploreScreen;->openMaps(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$600(Lcom/example/ui/m3/ExploreScreen;)Lcom/example/ui/m3/Shell$Host;
    .registers 1

    .line 32
    iget-object p0, p0, Lcom/example/ui/m3/ExploreScreen;->host:Lcom/example/ui/m3/Shell$Host;

    return-object p0
.end method

.method private addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V
    .registers 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/LinearLayout;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/example/ui/m3/Data$Route;",
            ">;I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 452
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-interface/range {p3 .. p3}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_b

    return-void

    .line 453
    :cond_b
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v4

    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v2, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v7, 0x1

    const v8, 0x3df5c28f    # 0.12f

    const/high16 v5, 0x41300000    # 11.0f

    invoke-static/range {v3 .. v8}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 455
    const/4 v4, -0x1

    const/4 v5, -0x2

    const/high16 v6, 0x40000000    # 2.0f

    const/high16 v7, 0x41400000    # 12.0f

    const/4 v8, 0x0

    const/high16 v9, 0x41000000    # 8.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 453
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 458
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 459
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41c00000    # 24.0f

    invoke-static {v3, v4, v5}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 460
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40800000    # 4.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 461
    invoke-static {v7, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 460
    invoke-virtual {v2, v3, v5, v4, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 462
    const/4 v3, 0x0

    move v4, v3

    :goto_65
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v5

    if-ge v4, v5, :cond_149

    .line 463
    move-object/from16 v5, p3

    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/example/ui/m3/Data$Route;

    .line 464
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v7

    .line 465
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41200000    # 10.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 466
    invoke-static {v11, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 465
    invoke-virtual {v7, v8, v10, v11, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 467
    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v16, 0x41880000    # 17.0f

    const/high16 v17, 0x41400000    # 12.0f

    move/from16 v15, p4

    move-object/from16 v14, p5

    invoke-static/range {v12 .. v17}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 468
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 469
    const/high16 v11, 0x42200000    # 40.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    invoke-direct {v9, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 468
    invoke-virtual {v7, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 470
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 471
    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v10, v6, Lcom/example/ui/m3/Data$Route;->title:Ljava/lang/String;

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v12, v11, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v13, 0x1

    const/4 v14, 0x0

    const/high16 v11, 0x41700000    # 15.0f

    invoke-static/range {v9 .. v14}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v9

    invoke-virtual {v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 473
    iget-object v9, v6, Lcom/example/ui/m3/Data$Route;->subtitle:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_fd

    .line 474
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v11, v6, Lcom/example/ui/m3/Data$Route;->subtitle:Ljava/lang/String;

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v13, v9, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/high16 v12, 0x41480000    # 12.5f

    invoke-static/range {v10 .. v15}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v9

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 476
    const/4 v11, -0x1

    const/4 v12, -0x2

    const/4 v13, 0x0

    const/high16 v14, 0x40000000    # 2.0f

    const/16 v16, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v10

    .line 474
    invoke-virtual {v8, v9, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 479
    :cond_fd
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v10, -0x2

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-direct {v9, v3, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 481
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x41600000    # 14.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v9, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 482
    invoke-virtual {v7, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 483
    iget-object v8, v6, Lcom/example/ui/m3/Data$Route;->count:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_12d

    .line 484
    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v10, v6, Lcom/example/ui/m3/Data$Route;->count:Ljava/lang/String;

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v12, v6, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/high16 v11, 0x41480000    # 12.5f

    invoke-static/range {v9 .. v14}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v6

    invoke-virtual {v7, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 487
    :cond_12d
    invoke-virtual {v2, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 488
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    if-ge v4, v6, :cond_145

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v8, 0x42800000    # 64.0f

    invoke-static {v6, v7, v8}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v2, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 462
    :cond_145
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_65

    .line 490
    :cond_149
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 491
    return-void
.end method

.method private static allPandals()Ljava/util/List;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/example/ui/m3/Data$Pandal;",
            ">;"
        }
    .end annotation

    .line 591
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 592
    invoke-static {}, Lcom/example/ui/m3/Data;->all()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 593
    invoke-static {}, Lcom/example/ui/m3/Data;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 594
    return-object v0
.end method

.method private empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 14

    .line 550
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 551
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 552
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41c00000    # 24.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x42200000    # 40.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 553
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 552
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 554
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->outline:I

    const-string v3, "rf_search"

    const/high16 v4, 0x42080000    # 34.0f

    invoke-static {v1, v3, v4, v2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 555
    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 554
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 556
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v1, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/high16 v7, 0x41600000    # 14.0f

    move-object v6, p2

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p2

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 558
    const/4 v2, -0x2

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x41400000    # 12.0f

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 556
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 560
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 561
    return-void
.end method

.method private static eq(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 2

    .line 167
    if-nez p0, :cond_8

    if-nez p1, :cond_6

    const/4 p0, 0x1

    goto :goto_c

    :cond_6
    const/4 p0, 0x0

    goto :goto_c

    :cond_8
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    :goto_c
    return p0
.end method

.method private hideKeyboard()V
    .registers 4

    .line 581
    :try_start_0
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const-string v1, "input_method"

    .line 582
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 583
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    move-result-object v1

    .line 584
    if-eqz v0, :cond_1e

    if-eqz v1, :cond_1e

    .line 585
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z
    :try_end_1c
    .catchall {:try_start_0 .. :try_end_1c} :catchall_1d

    goto :goto_1e

    .line 587
    :catchall_1d
    move-exception v0

    :cond_1e
    :goto_1e
    nop

    .line 588
    return-void
.end method

.method private info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 16

    .line 352
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 353
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 354
    invoke-static {v4, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    .line 353
    invoke-virtual {v0, v1, v3, v4, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 355
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v1, Lcom/example/ui/m3/Tokens;->secondary:I

    const/high16 v9, 0x41880000    # 17.0f

    const/high16 v10, 0x41400000    # 12.0f

    move-object v7, p2

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object p2

    .line 356
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 357
    const/high16 v3, 0x42200000    # 40.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 356
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 358
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {p2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p2

    .line 359
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v2, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v5, 0x1

    const v6, 0x3df5c28f    # 0.12f

    const/high16 v3, 0x41300000    # 11.0f

    move-object v2, p3

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p3

    invoke-virtual {p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 361
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, p3, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/high16 v3, 0x41600000    # 14.0f

    move-object v2, p4

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p3

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 363
    const/4 v2, -0x1

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x40800000    # 4.0f

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p4

    .line 361
    invoke-virtual {p2, p3, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 365
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p4, -0x2

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x0

    invoke-direct {p3, v2, p4, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 367
    iget-object p4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v1, 0x41600000    # 14.0f

    invoke-static {p4, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p4

    iput p4, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 368
    invoke-virtual {v0, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 369
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 370
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 p4, 0x42780000    # 62.0f

    invoke-static {p2, p3, p4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 371
    return-void
.end method

.method private openMaps(Ljava/lang/String;)V
    .registers 7

    .line 599
    const-string v0, "android.intent.action.VIEW"

    :try_start_2
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v2, Landroid/content/Intent;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "geo:0,0?q="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 600
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 599
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_27
    .catchall {:try_start_2 .. :try_end_27} :catchall_28

    .line 609
    goto :goto_5c

    .line 601
    :catchall_28
    move-exception v1

    .line 603
    :try_start_29
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v2, Landroid/content/Intent;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "https://www.google.com/maps/search/?api=1&query="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 605
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 604
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v2, v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 603
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_4e
    .catchall {:try_start_29 .. :try_end_4e} :catchall_4f

    .line 608
    goto :goto_5c

    .line 606
    :catchall_4f
    move-exception p1

    .line 607
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const-string v0, "No maps app available"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 610
    :goto_5c
    return-void
.end method

.method private paintFilters()V
    .registers 6

    .line 138
    const/4 v0, 0x0

    move v1, v0

    :goto_2
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v2}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v2

    if-ge v1, v2, :cond_2f

    .line 139
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 140
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->selectedIndex()I

    move-result v3

    const/4 v4, 0x1

    if-ne v1, v3, :cond_19

    move v3, v4

    goto :goto_1a

    :cond_19
    move v3, v0

    :goto_1a
    invoke-virtual {v2, v3}, Landroid/view/View;->setSelected(Z)V

    .line 141
    instance-of v3, v2, Landroid/widget/TextView;

    if-eqz v3, :cond_2c

    .line 142
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->selectedIndex()I

    move-result v3

    if-ne v1, v3, :cond_28

    goto :goto_29

    :cond_28
    move v4, v0

    .line 143
    :goto_29
    invoke-direct {p0, v2, v4}, Lcom/example/ui/m3/ExploreScreen;->GradientDrawableCompat(Landroid/view/View;Z)V

    .line 138
    :cond_2c
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 146
    :cond_2f
    return-void
.end method

.method private render(Landroid/widget/LinearLayout;Ljava/util/List;I)V
    .registers 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/LinearLayout;",
            "Ljava/util/List<",
            "Lcom/example/ui/m3/Data$Pandal;",
            ">;I)V"
        }
    .end annotation

    .line 531
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 532
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v1, v1, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 533
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x40800000    # 4.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40000000    # 2.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 534
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 533
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 535
    const/4 v1, 0x0

    :goto_35
    if-ge v1, p3, :cond_58

    .line 536
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/m3/Data$Pandal;

    invoke-direct {p0, v2}, Lcom/example/ui/m3/ExploreScreen;->row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 537
    add-int/lit8 v2, p3, -0x1

    if-ge v1, v2, :cond_55

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v4, 0x42800000    # 64.0f

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 535
    :cond_55
    add-int/lit8 v1, v1, 0x1

    goto :goto_35

    .line 539
    :cond_58
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v3, -0x1

    const/4 v4, -0x2

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v2 .. v8}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 541
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    if-le v0, p3, :cond_ac

    .line 542
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Showing "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p3

    const-string v0, " of "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p3

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, p2, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/high16 v3, 0x41480000    # 12.5f

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p2

    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 544
    const/4 v1, -0x2

    const/4 v2, -0x2

    const/high16 v3, 0x40800000    # 4.0f

    const/high16 v4, 0x41000000    # 8.0f

    const/4 v5, 0x0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p3

    .line 542
    invoke-virtual {p1, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 547
    :cond_ac
    return-void
.end method

.method private row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;
    .registers 12

    .line 494
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 495
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41400000    # 12.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 496
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 495
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 497
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    .line 498
    if-eqz v1, :cond_35

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->visited:I

    :goto_33
    move v6, v2

    goto :goto_43

    :cond_35
    iget-boolean v2, p1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v2, :cond_3e

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->tertiary:I

    goto :goto_33

    :cond_3e
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->primary:I

    goto :goto_33

    .line 499
    :goto_43
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 500
    if-eqz v1, :cond_4d

    const-string v1, "rf_check"

    :goto_4b
    move-object v5, v1

    goto :goto_57

    :cond_4d
    iget-boolean v1, p1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v1, :cond_54

    const-string v1, "rf_star"

    goto :goto_4b

    :cond_54
    const-string v1, "rf_pin"

    goto :goto_4b

    .line 499
    :goto_57
    const/high16 v7, 0x41880000    # 17.0f

    const/high16 v8, 0x41400000    # 12.0f

    invoke-static/range {v3 .. v8}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 502
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 503
    const/high16 v4, 0x42280000    # 42.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 502
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 504
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 505
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, p1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v4, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/high16 v4, 0x41700000    # 15.0f

    invoke-static/range {v2 .. v7}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    .line 507
    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 508
    sget-object v3, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 509
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 510
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {p1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v5

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/high16 v6, 0x41480000    # 12.5f

    invoke-static/range {v4 .. v9}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 512
    const/4 v4, -0x1

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/high16 v7, 0x40400000    # 3.0f

    const/4 v8, 0x0

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 510
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 514
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    invoke-direct {v2, v5, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 516
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41600000    # 14.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 517
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 518
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->outline:I

    const-string v3, "rf_arrow_right"

    const/high16 v4, 0x41800000    # 16.0f

    invoke-static {v1, v3, v4, v2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 519
    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 518
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 520
    new-instance v1, Lcom/example/ui/m3/ExploreScreen$8;

    invoke-direct {v1, p0, p1}, Lcom/example/ui/m3/ExploreScreen$8;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 526
    invoke-static {v0}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 527
    return-object v0
.end method

.method private selectedIndex()I
    .registers 5

    .line 149
    const/4 v0, 0x0

    move v1, v0

    :goto_2
    sget-object v2, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    array-length v2, v2

    if-ge v1, v2, :cond_1a

    .line 150
    sget-object v2, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v2, v2, v1

    const/4 v3, 0x1

    aget-object v2, v2, v3

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    invoke-static {v2, v3}, Lcom/example/ui/m3/ExploreScreen;->eq(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_17

    return v1

    .line 149
    :cond_17
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 152
    :cond_1a
    return v0
.end method

.method private setBody(Landroid/view/View;Ljava/lang/String;I)V
    .registers 7

    .line 564
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 565
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 566
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 568
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 569
    iput p3, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    .line 570
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    if-nez p3, :cond_20

    const/4 p3, 0x0

    goto :goto_22

    :cond_20
    const/16 p3, 0x8

    :goto_22
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 571
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result p2

    if-nez p2, :cond_57

    .line 572
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 573
    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v0, 0x41000000    # 8.0f

    invoke-static {p3, v0}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p3

    int-to-float p3, p3

    invoke-virtual {p1, p3}, Landroid/view/View;->setTranslationY(F)V

    .line 574
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {p1, p3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 575
    const/16 p2, 0xdc

    invoke-static {p2}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result p2

    int-to-long p2, p2

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 577
    :cond_57
    return-void
.end method

.method private showRoutes()V
    .registers 10

    .line 436
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 437
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 438
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 439
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-virtual {v4, v1, v1, v1, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 440
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v5, -0x2

    invoke-direct {v2, v3, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v4, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 442
    invoke-static {}, Lcom/example/ui/m3/Data;->metro()Ljava/util/List;

    move-result-object v6

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->primary:I

    const-string v8, "rf_train"

    const-string v5, "Metro"

    move-object v3, p0

    invoke-direct/range {v3 .. v8}, Lcom/example/ui/m3/ExploreScreen;->addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V

    .line 443
    invoke-static {}, Lcom/example/ui/m3/Data;->trains()Ljava/util/List;

    move-result-object v6

    iget-object v2, v3, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->secondary:I

    const-string v8, "rf_train"

    const-string v5, "Local trains"

    invoke-direct/range {v3 .. v8}, Lcom/example/ui/m3/ExploreScreen;->addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V

    .line 444
    invoke-static {}, Lcom/example/ui/m3/Data;->metro()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_5e

    invoke-static {}, Lcom/example/ui/m3/Data;->trains()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_5e

    .line 445
    const-string v2, "Route information is unavailable right now."

    invoke-direct {p0, v4, v2}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 447
    :cond_5e
    const-string v2, "Metro & trains"

    invoke-direct {p0, v0, v2, v1}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 448
    return-void
.end method

.method private trailTitle(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 613
    if-nez p1, :cond_5

    const-string p1, "Kolkata"

    return-object p1

    .line 614
    :cond_5
    const-string v0, "NORTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    const-string p1, "North Kolkata"

    return-object p1

    .line 615
    :cond_10
    const-string v0, "SOUTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    const-string p1, "South Kolkata"

    return-object p1

    .line 616
    :cond_1b
    const-string v0, "BONEDI_BARI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26

    const-string p1, "Bonedi Bari"

    return-object p1

    .line 617
    :cond_26
    const-string v0, "KALYANI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_31

    const-string p1, "Kalyani"

    return-object p1

    .line 618
    :cond_31
    const-string v0, "KOLKATA_THEME_2026"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3c

    const-string p1, "Theme 2026"

    return-object p1

    .line 619
    :cond_3c
    const-string p1, "Durga Puja"

    return-object p1
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 16

    .line 72
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 73
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41c00000    # 24.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 74
    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    .line 73
    const/4 v4, 0x6

    invoke-virtual {v0, v1, v4, v3, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 75
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    invoke-direct {v2, v3, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v0, v2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 78
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 79
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v5, 0x0

    const/4 v6, -0x2

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-direct {v4, v5, v6, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 81
    new-instance v2, Landroid/widget/FrameLayout;

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v2, v4}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 82
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v4, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const v9, 0x4479c000    # 999.0f

    invoke-static {v4, v8, v9}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 83
    const-string v4, "Search"

    invoke-virtual {v2, v4}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 84
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v8, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const-string v9, "rf_search"

    const/high16 v10, 0x41a00000    # 20.0f

    invoke-static {v4, v9, v10, v8}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v4

    .line 85
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v9, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 86
    invoke-static {v9, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v11, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v11, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    invoke-direct {v8, v9, v10}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 87
    const/16 v9, 0x11

    iput v9, v8, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 88
    invoke-virtual {v2, v4, v8}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 89
    new-instance v4, Lcom/example/ui/m3/ExploreScreen$2;

    invoke-direct {v4, p0}, Lcom/example/ui/m3/ExploreScreen$2;-><init>(Lcom/example/ui/m3/ExploreScreen;)V

    invoke-virtual {v2, v4}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 95
    invoke-static {v2}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 96
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 97
    const/high16 v9, 0x42300000    # 44.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-direct {v4, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 96
    invoke-virtual {v1, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 98
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 100
    new-instance v1, Landroid/widget/HorizontalScrollView;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v1, v2}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    .line 101
    invoke-virtual {v1, v5}, Landroid/widget/HorizontalScrollView;->setHorizontalScrollBarEnabled(Z)V

    .line 102
    move v2, v5

    :goto_ae
    sget-object v4, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    array-length v4, v4

    if-ge v2, v4, :cond_ea

    .line 103
    sget-object v4, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v4, v4, v2

    const/4 v8, 0x1

    aget-object v4, v4, v8

    .line 104
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v9, v6, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 107
    if-lez v2, :cond_cb

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x41000000    # 8.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v9, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 108
    :cond_cb
    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    iget-object v11, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v12, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    sget-object v13, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v13, v13, v2

    aget-object v13, v13, v5

    if-nez v2, :cond_da

    goto :goto_db

    :cond_da
    move v8, v5

    :goto_db
    new-instance v14, Lcom/example/ui/m3/ExploreScreen$3;

    invoke-direct {v14, p0, v4}, Lcom/example/ui/m3/ExploreScreen$3;-><init>(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)V

    invoke-static {v11, v12, v13, v8, v14}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    invoke-virtual {v10, v4, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 102
    add-int/lit8 v2, v2, 0x1

    goto :goto_ae

    .line 118
    :cond_ea
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x40800000    # 4.0f

    invoke-static {v4, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    invoke-virtual {v2, v5, v4, v5, v8}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 119
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v2}, Landroid/widget/HorizontalScrollView;->addView(Landroid/view/View;)V

    .line 120
    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v9, -0x1

    const/4 v10, -0x2

    const/4 v11, 0x0

    const/high16 v12, 0x41400000    # 12.0f

    invoke-static/range {v8 .. v14}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 123
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v2, v3, v5, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 126
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 127
    const/high16 v2, 0x42600000    # 56.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-direct {v0, v1, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 128
    const/16 v1, 0x55

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 129
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 130
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x42e80000    # 116.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 131
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    invoke-virtual {v1, v2, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 133
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 134
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    return-object v0
.end method

.method onBack()Z
    .registers 2

    .line 171
    iget v0, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 172
    :cond_6
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 173
    const/4 v0, 0x1

    return v0
.end method

.method showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V
    .registers 22

    .line 255
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    if-nez v1, :cond_7

    return-void

    .line 256
    :cond_7
    invoke-direct {v0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 257
    new-instance v2, Landroid/widget/ScrollView;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v2, v3}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 258
    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 259
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 260
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41c00000    # 24.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v4, v3, v3, v3, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 261
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v7, -0x1

    const/4 v8, -0x2

    invoke-direct {v5, v7, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v4, v5}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 264
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_3f

    .line 265
    const-string v7, "Kolkata"

    goto :goto_43

    :cond_3f
    invoke-virtual {v1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v7

    :goto_43
    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 264
    invoke-static {v5, v7, v9}, Lcom/example/ui/m3/M3;->overline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 266
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v5, v7, v9}, Lcom/example/ui/m3/M3;->headline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v5

    .line 267
    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/4 v10, -0x1

    const/4 v11, -0x2

    const/4 v12, 0x0

    const/high16 v13, 0x41000000    # 8.0f

    invoke-static/range {v9 .. v15}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    invoke-virtual {v4, v5, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 270
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 271
    iget-boolean v7, v1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v7, :cond_7f

    .line 272
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v12, "Must visit"

    invoke-static {v7, v11, v12, v10, v9}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 274
    :cond_7f
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v11, v1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v7, v11}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v7

    const/high16 v11, 0x41000000    # 8.0f

    if-eqz v7, :cond_a5

    .line 275
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v7, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 278
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iput v8, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 279
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v13, "Visited"

    invoke-static {v8, v12, v13, v10, v9}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v8

    invoke-virtual {v5, v8, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 281
    :cond_a5
    invoke-virtual {v5}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v7

    if-lez v7, :cond_bd

    .line 282
    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/4 v13, -0x2

    const/4 v14, -0x2

    const/4 v15, 0x0

    const/high16 v16, 0x41400000    # 12.0f

    invoke-static/range {v12 .. v18}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    invoke-virtual {v4, v5, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 286
    :cond_bd
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 287
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->tertiaryContainer:I

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x42000000    # 32.0f

    invoke-static {v7, v8, v9}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 288
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 289
    invoke-static {v9, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    .line 288
    invoke-virtual {v5, v7, v8, v9, v12}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 290
    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->trail:Ljava/lang/String;

    invoke-direct {v0, v7}, Lcom/example/ui/m3/ExploreScreen;->trailTitle(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->onTertiaryContainer:I

    const/16 v17, 0x1

    const v18, 0x3e0f5c29    # 0.14f

    const/high16 v15, 0x41300000    # 11.0f

    move/from16 v16, v7

    invoke-static/range {v13 .. v18}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 292
    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->highlight:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_117

    .line 293
    const-string v7, "A must-see stop on your Kolkata pandal route."

    move-object v13, v7

    goto :goto_11a

    .line 294
    :cond_117
    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->highlight:Ljava/lang/String;

    move-object v13, v7

    :goto_11a
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v15, v7, Lcom/example/ui/m3/Tokens;->onTertiaryContainer:I

    .line 292
    const/high16 v14, 0x41900000    # 18.0f

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-static/range {v12 .. v17}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v7

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 296
    const/4 v13, -0x1

    const/4 v14, -0x2

    const/4 v15, 0x0

    const/high16 v16, 0x41200000    # 10.0f

    const/16 v18, 0x0

    invoke-static/range {v12 .. v18}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v8

    .line 292
    invoke-virtual {v5, v7, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 298
    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v16, 0x41c00000    # 24.0f

    invoke-static/range {v12 .. v18}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    invoke-virtual {v4, v5, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 301
    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_14d

    move v5, v10

    goto :goto_14e

    :cond_14d
    move v5, v3

    .line 302
    :goto_14e
    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_158

    move v7, v10

    goto :goto_159

    :cond_158
    move v7, v3

    .line 303
    :goto_159
    iget-object v8, v1, Lcom/example/ui/m3/Data$Pandal;->food:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_162

    move v3, v10

    .line 304
    :cond_162
    if-nez v5, :cond_168

    if-nez v7, :cond_168

    if-eqz v3, :cond_1e1

    .line 305
    :cond_168
    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v15, v8, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/16 v16, 0x1

    const v17, 0x3e0f5c29    # 0.14f

    const-string v13, "GOOD TO KNOW"

    const/high16 v14, 0x41300000    # 11.0f

    invoke-static/range {v12 .. v17}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v8

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 307
    const/4 v13, -0x1

    const/4 v14, -0x2

    const/4 v15, 0x0

    const/high16 v16, 0x41c00000    # 24.0f

    const/16 v17, 0x0

    const/high16 v18, 0x41000000    # 8.0f

    invoke-static/range {v12 .. v18}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v9

    .line 305
    invoke-virtual {v4, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 310
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 311
    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v9, v9, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v9, v12, v6}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v6

    invoke-virtual {v8, v6}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 312
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v12, 0x40800000    # 4.0f

    invoke-static {v9, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 313
    invoke-static {v13, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v13, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    .line 312
    invoke-virtual {v8, v6, v9, v11, v12}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 314
    if-eqz v5, :cond_1c8

    const-string v5, "Nearest metro"

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    const-string v9, "rf_train"

    invoke-direct {v0, v8, v9, v5, v6}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 315
    :cond_1c8
    if-eqz v7, :cond_1d3

    const-string v5, "Toilets"

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    const-string v7, "rf_pin"

    invoke-direct {v0, v8, v7, v5, v6}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 316
    :cond_1d3
    if-eqz v3, :cond_1de

    const-string v3, "Food nearby"

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->food:Ljava/lang/String;

    const-string v6, "rf_heart"

    invoke-direct {v0, v8, v6, v3, v5}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 317
    :cond_1de
    invoke-virtual {v4, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 320
    :cond_1e1
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    new-instance v3, Lcom/example/ui/m3/ExploreScreen$6;

    invoke-direct {v3, v0, v1}, Lcom/example/ui/m3/ExploreScreen$6;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;)V

    const-string v13, "Open in Maps"

    const-string v14, "rf_pin"

    const/4 v15, 0x0

    move-object/from16 v16, v3

    invoke-static/range {v11 .. v16}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v3

    .line 327
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 328
    const/high16 v6, 0x42400000    # 48.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    .line 327
    const/4 v12, -0x1

    const/4 v14, 0x0

    const/high16 v15, 0x41c00000    # 24.0f

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-static/range {v11 .. v17}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v4, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 330
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v3, v5}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    .line 331
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 332
    if-eqz v3, :cond_21f

    const-string v5, "Mark as not visited"

    goto :goto_221

    :cond_21f
    const-string v5, "Mark as visited"

    :goto_221
    move-object v13, v5

    .line 333
    if-eqz v3, :cond_227

    const-string v5, "rf_check"

    goto :goto_229

    :cond_227
    const-string v5, "rf_star"

    :goto_229
    move-object v14, v5

    new-instance v5, Lcom/example/ui/m3/ExploreScreen$7;

    move/from16 v7, p2

    invoke-direct {v5, v0, v1, v3, v7}, Lcom/example/ui/m3/ExploreScreen$7;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;ZZ)V

    .line 331
    const/4 v15, 0x1

    move-object/from16 v16, v5

    invoke-static/range {v11 .. v16}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    .line 345
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 346
    invoke-static {v3, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    .line 345
    const/4 v12, -0x1

    const/4 v14, 0x0

    const/high16 v15, 0x41000000    # 8.0f

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-static/range {v11 .. v17}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v4, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 348
    const-string v1, "Pandal details"

    invoke-direct {v0, v2, v1, v10}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 349
    return-void
.end method

.method showList(Ljava/lang/String;)V
    .registers 15

    .line 374
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 376
    const-string v0, "MUST_VISIT"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2c

    .line 377
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 378
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_18
    :goto_18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_70

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/example/ui/m3/Data$Pandal;

    iget-boolean v2, v1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v2, :cond_18

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_18

    .line 379
    :cond_2c
    const-string v0, "METRO_ROUTES"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_59

    .line 380
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 381
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_41
    :goto_41
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_70

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/example/ui/m3/Data$Pandal;

    iget-object v2, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_41

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_41

    .line 382
    :cond_59
    const-string v0, "ROUTES"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_65

    .line 383
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->showRoutes()V

    .line 384
    return-void

    .line 385
    :cond_65
    if-nez p1, :cond_6c

    .line 386
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object p1

    goto :goto_70

    .line 388
    :cond_6c
    invoke-static {p1}, Lcom/example/ui/m3/Data;->forTrail(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    .line 391
    :cond_70
    :goto_70
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 392
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 393
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 394
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41c00000    # 24.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v2, v1, v1, v1, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 395
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    const/4 v6, -0x2

    invoke-direct {v3, v5, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 398
    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v5, " pandals"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v10, v3, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/high16 v9, 0x41480000    # 12.5f

    invoke-static/range {v7 .. v12}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 400
    const/4 v7, -0x2

    const/high16 v8, 0x40000000    # 2.0f

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/high16 v11, 0x41400000    # 12.0f

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 398
    invoke-virtual {v2, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 403
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_d8

    .line 404
    const-string p1, "No pandals in this trail yet. Try another filter."

    invoke-direct {p0, v2, p1}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    goto/16 :goto_1bb

    .line 406
    :cond_d8
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 407
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_e1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_112

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/example/ui/m3/Data$Pandal;

    .line 408
    iget-object v6, v5, Lcom/example/ui/m3/Data$Pandal;->zone:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_f8

    const-string v6, "Kolkata"

    goto :goto_fa

    :cond_f8
    iget-object v6, v5, Lcom/example/ui/m3/Data$Pandal;->zone:Ljava/lang/String;

    .line 409
    :goto_fa
    invoke-interface {v3, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_108

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 410
    :cond_108
    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    invoke-interface {v6, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 411
    goto :goto_e1

    .line 412
    :cond_112
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_11a
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1bb

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 413
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v7, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v9, 0x1

    const v10, 0x3df5c28f    # 0.12f

    const/high16 v7, 0x41300000    # 11.0f

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v5

    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 416
    const/4 v7, -0x1

    const/4 v8, -0x2

    const/high16 v9, 0x40000000    # 2.0f

    const/high16 v10, 0x41400000    # 12.0f

    const/4 v11, 0x0

    const/high16 v12, 0x41000000    # 8.0f

    invoke-static/range {v6 .. v12}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    .line 413
    invoke-virtual {v2, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 419
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 420
    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v7, v4}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 421
    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x40800000    # 4.0f

    invoke-static {v6, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 422
    invoke-static {v10, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 421
    invoke-virtual {v5, v6, v8, v7, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 423
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    .line 424
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v6

    const/16 v7, 0x3c

    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    move-result v6

    .line 425
    move v7, v1

    :goto_193
    if-ge v7, v6, :cond_1b6

    .line 426
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/example/ui/m3/Data$Pandal;

    invoke-direct {p0, v8}, Lcom/example/ui/m3/ExploreScreen;->row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 427
    add-int/lit8 v8, v6, -0x1

    if-ge v7, v8, :cond_1b3

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v9, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v10, 0x42800000    # 64.0f

    invoke-static {v8, v9, v10}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 425
    :cond_1b3
    add-int/lit8 v7, v7, 0x1

    goto :goto_193

    .line 429
    :cond_1b6
    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 430
    goto/16 :goto_11a

    .line 432
    :cond_1bb
    :goto_1bb
    const-string p1, "Explore"

    invoke-direct {p0, v0, p1, v1}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 433
    return-void
.end method

.method showRandom()V
    .registers 4

    .line 247
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 248
    invoke-static {}, Lcom/example/ui/m3/Data;->all()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 249
    invoke-static {}, Lcom/example/ui/m3/Data;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 250
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1a

    return-void

    .line 251
    :cond_1a
    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/example/ui/m3/Data$Pandal;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/example/ui/m3/ExploreScreen;->showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V

    .line 252
    return-void
.end method

.method showSearch()V
    .registers 14

    .line 183
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 184
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 185
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 186
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 187
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41c00000    # 24.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v2, v1, v1, v1, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 188
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    const/4 v6, -0x2

    invoke-direct {v3, v5, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 191
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 192
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v7, v4}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 193
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41600000    # 14.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41200000    # 10.0f

    invoke-static {v5, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v3, v4, v1, v5, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 194
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const-string v8, "rf_search"

    const/high16 v9, 0x41900000    # 18.0f

    invoke-static {v4, v8, v9, v5}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v4

    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 195
    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-direct {v5, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 194
    invoke-virtual {v3, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 196
    new-instance v4, Landroid/widget/EditText;

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v4, v5}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 197
    const-string v5, "Search by pandal or zone"

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setHint(Ljava/lang/CharSequence;)V

    .line 198
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->outline:I

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setHintTextColor(I)V

    .line 199
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSurface:I

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setTextColor(I)V

    .line 200
    const/high16 v5, 0x41800000    # 16.0f

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->fontScale()F

    move-result v8

    mul-float/2addr v8, v5

    invoke-virtual {v4, v8}, Landroid/widget/EditText;->setTextSize(F)V

    .line 201
    invoke-virtual {v4, v1}, Landroid/widget/EditText;->setBackgroundColor(I)V

    .line 202
    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setSingleLine(Z)V

    .line 203
    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setInputType(I)V

    .line 204
    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41400000    # 12.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 205
    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 204
    invoke-virtual {v4, v7, v8, v1, v9}, Landroid/widget/EditText;->setPadding(IIII)V

    .line 206
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-direct {v7, v1, v6, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v4, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 208
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 210
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 211
    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v7, -0x1

    const/4 v8, -0x2

    const/4 v9, 0x0

    const/high16 v10, 0x41800000    # 16.0f

    invoke-static/range {v6 .. v12}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 213
    new-instance v2, Lcom/example/ui/m3/ExploreScreen$4;

    invoke-direct {v2, p0, v1}, Lcom/example/ui/m3/ExploreScreen$4;-><init>(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;)V

    .line 231
    invoke-virtual {v4, v2}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 232
    const-string v1, "Search"

    invoke-direct {p0, v0, v1, v5}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 233
    invoke-virtual {v4}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-interface {v2, v0}, Landroid/text/TextWatcher;->afterTextChanged(Landroid/text/Editable;)V

    .line 234
    new-instance v0, Lcom/example/ui/m3/ExploreScreen$5;

    invoke-direct {v0, p0, v4}, Lcom/example/ui/m3/ExploreScreen$5;-><init>(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/EditText;)V

    const-wide/16 v1, 0xa0

    invoke-virtual {v4, v0, v1, v2}, Landroid/widget/EditText;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 244
    return-void
.end method

.method showTrail(Ljava/lang/String;)V
    .registers 2

    .line 177
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    .line 178
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->paintFilters()V

    .line 179
    invoke-virtual {p0, p1}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 180
    return-void
.end method
