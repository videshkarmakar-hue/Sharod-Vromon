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
    .registers 9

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

    const-string v0, "Toilets"

    const-string v1, "TOILETS"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v5

    const-string v0, "Heritage"

    const-string v1, "BONEDI_BARI"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v6

    const-string v0, "Theme"

    const-string v1, "KOLKATA_THEME_2026"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v7

    const-string v0, "Kalyani"

    const-string v1, "KALYANI"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v8

    filled-new-array/range {v2 .. v8}, [[Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V
    .registers 10

    .line 55
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 52
    const/4 v0, 0x0

    iput v0, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    .line 53
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    .line 56
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 57
    iput-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 58
    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->host:Lcom/example/ui/m3/Shell$Host;

    .line 59
    new-instance p3, Landroid/widget/FrameLayout;

    invoke-direct {p3, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    .line 60
    new-instance p3, Landroid/widget/FrameLayout;

    invoke-direct {p3, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    .line 61
    iget v3, p2, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v4, 0x1

    const v5, -0x435c28f6    # -0.02f

    const-string v1, "Explore"

    const/high16 v2, 0x41c00000    # 24.0f

    move-object v0, p1

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    .line 63
    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    .line 64
    new-instance p1, Lcom/example/ui/m3/ExploreScreen$1;

    invoke-direct {p1, p0}, Lcom/example/ui/m3/ExploreScreen$1;-><init>(Lcom/example/ui/m3/ExploreScreen;)V

    const-string p3, "m3_shuffle"

    invoke-static {v0, p2, p3, p1}, Lcom/example/ui/m3/M3;->fab(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    .line 70
    return-void
.end method

.method private GradientDrawableCompat(Landroid/view/View;Z)V
    .registers 7

    .line 157
    move-object v0, p1

    check-cast v0, Landroid/widget/TextView;

    .line 158
    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 160
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    if-eqz p2, :cond_f

    iget v2, v2, Lcom/example/ui/m3/Tokens;->primary:I

    goto :goto_11

    :cond_f
    iget v2, v2, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    :goto_11
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 161
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->pillPx(Landroid/content/Context;)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 162
    if-nez p2, :cond_2f

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->outlineVariant:I

    invoke-virtual {v1, v2, v3}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 163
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

    .line 164
    invoke-virtual {p1, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 165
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

    .line 472
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-interface/range {p3 .. p3}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_b

    return-void

    .line 473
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

    .line 475
    const/4 v4, -0x1

    const/4 v5, -0x2

    const/high16 v6, 0x40000000    # 2.0f

    const/high16 v7, 0x41400000    # 12.0f

    const/4 v8, 0x0

    const/high16 v9, 0x41000000    # 8.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 473
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 478
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 479
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41c00000    # 24.0f

    invoke-static {v3, v4, v5}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 480
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40800000    # 4.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 481
    invoke-static {v7, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 480
    invoke-virtual {v2, v3, v5, v4, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 482
    const/4 v3, 0x0

    move v4, v3

    :goto_65
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v5

    if-ge v4, v5, :cond_149

    .line 483
    move-object/from16 v5, p3

    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/example/ui/m3/Data$Route;

    .line 484
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v7

    .line 485
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41200000    # 10.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 486
    invoke-static {v11, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 485
    invoke-virtual {v7, v8, v10, v11, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 487
    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v16, 0x41880000    # 17.0f

    const/high16 v17, 0x41400000    # 12.0f

    move/from16 v15, p4

    move-object/from16 v14, p5

    invoke-static/range {v12 .. v17}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 488
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 489
    const/high16 v11, 0x42200000    # 40.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    invoke-direct {v9, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 488
    invoke-virtual {v7, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 490
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 491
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

    .line 493
    iget-object v9, v6, Lcom/example/ui/m3/Data$Route;->subtitle:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_fd

    .line 494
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

    .line 496
    const/4 v11, -0x1

    const/4 v12, -0x2

    const/4 v13, 0x0

    const/high16 v14, 0x40000000    # 2.0f

    const/16 v16, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v10

    .line 494
    invoke-virtual {v8, v9, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 499
    :cond_fd
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v10, -0x2

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-direct {v9, v3, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 501
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x41600000    # 14.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v9, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 502
    invoke-virtual {v7, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 503
    iget-object v8, v6, Lcom/example/ui/m3/Data$Route;->count:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_12d

    .line 504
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

    .line 507
    :cond_12d
    invoke-virtual {v2, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 508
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

    .line 482
    :cond_145
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_65

    .line 510
    :cond_149
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 511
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

    .line 619
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 620
    invoke-static {}, Lcom/example/ui/m3/Data;->all()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 621
    invoke-static {}, Lcom/example/ui/m3/Data;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 622
    return-object v0
.end method

.method private empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 14

    .line 578
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 579
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 580
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41c00000    # 24.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x42200000    # 40.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 581
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 580
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 582
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->outline:I

    const-string v3, "rf_search"

    const/high16 v4, 0x42080000    # 34.0f

    invoke-static {v1, v3, v4, v2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 583
    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 582
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 584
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

    .line 586
    const/4 v2, -0x2

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x41400000    # 12.0f

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 584
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 588
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 589
    return-void
.end method

.method private static eq(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 2

    .line 168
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

    .line 609
    :try_start_0
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const-string v1, "input_method"

    .line 610
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 611
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    move-result-object v1

    .line 612
    if-eqz v0, :cond_1e

    if-eqz v1, :cond_1e

    .line 613
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z
    :try_end_1c
    .catchall {:try_start_0 .. :try_end_1c} :catchall_1d

    goto :goto_1e

    .line 615
    :catchall_1d
    move-exception v0

    :cond_1e
    :goto_1e
    nop

    .line 616
    return-void
.end method

.method private info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 16

    .line 369
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 370
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 371
    invoke-static {v4, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    .line 370
    invoke-virtual {v0, v1, v3, v4, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 372
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v1, Lcom/example/ui/m3/Tokens;->secondary:I

    const/high16 v9, 0x41880000    # 17.0f

    const/high16 v10, 0x41400000    # 12.0f

    move-object v7, p2

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object p2

    .line 373
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 374
    const/high16 v3, 0x42200000    # 40.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 373
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 375
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {p2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p2

    .line 376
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

    .line 378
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

    .line 380
    const/4 v2, -0x1

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x40800000    # 4.0f

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p4

    .line 378
    invoke-virtual {p2, p3, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 382
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p4, -0x2

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x0

    invoke-direct {p3, v2, p4, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 384
    iget-object p4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v1, 0x41600000    # 14.0f

    invoke-static {p4, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p4

    iput p4, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 385
    invoke-virtual {v0, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 386
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 387
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 p4, 0x42780000    # 62.0f

    invoke-static {p2, p3, p4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 388
    return-void
.end method

.method private openMaps(Ljava/lang/String;)V
    .registers 7

    .line 627
    const-string v0, "android.intent.action.VIEW"

    :try_start_2
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v2, Landroid/content/Intent;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "geo:0,0?q="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 628
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 627
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_27
    .catchall {:try_start_2 .. :try_end_27} :catchall_28

    .line 637
    goto :goto_5c

    .line 629
    :catchall_28
    move-exception v1

    .line 631
    :try_start_29
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v2, Landroid/content/Intent;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "https://www.google.com/maps/search/?api=1&query="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 633
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 632
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v2, v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 631
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_4e
    .catchall {:try_start_29 .. :try_end_4e} :catchall_4f

    .line 636
    goto :goto_5c

    .line 634
    :catchall_4f
    move-exception p1

    .line 635
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const-string v0, "No maps app available"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 638
    :goto_5c
    return-void
.end method

.method private paintFilters()V
    .registers 6

    .line 139
    const/4 v0, 0x0

    move v1, v0

    :goto_2
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v2}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v2

    if-ge v1, v2, :cond_2f

    .line 140
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 141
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

    .line 142
    instance-of v3, v2, Landroid/widget/TextView;

    if-eqz v3, :cond_2c

    .line 143
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->selectedIndex()I

    move-result v3

    if-ne v1, v3, :cond_28

    goto :goto_29

    :cond_28
    move v4, v0

    .line 144
    :goto_29
    invoke-direct {p0, v2, v4}, Lcom/example/ui/m3/ExploreScreen;->GradientDrawableCompat(Landroid/view/View;Z)V

    .line 139
    :cond_2c
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 147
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

    .line 559
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 560
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v1, v1, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 561
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x40800000    # 4.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40000000    # 2.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 562
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 561
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 563
    const/4 v1, 0x0

    :goto_35
    if-ge v1, p3, :cond_58

    .line 564
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/m3/Data$Pandal;

    invoke-direct {p0, v2}, Lcom/example/ui/m3/ExploreScreen;->row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 565
    add-int/lit8 v2, p3, -0x1

    if-ge v1, v2, :cond_55

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v4, 0x42800000    # 64.0f

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 563
    :cond_55
    add-int/lit8 v1, v1, 0x1

    goto :goto_35

    .line 567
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

    .line 569
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    if-le v0, p3, :cond_ac

    .line 570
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

    .line 572
    const/4 v1, -0x2

    const/4 v2, -0x2

    const/high16 v3, 0x40800000    # 4.0f

    const/high16 v4, 0x41000000    # 8.0f

    const/4 v5, 0x0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p3

    .line 570
    invoke-virtual {p1, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 575
    :cond_ac
    return-void
.end method

.method private row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;
    .registers 12

    .line 514
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 515
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41400000    # 12.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 516
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 515
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 517
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    .line 518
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

    .line 519
    :goto_43
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 520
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

    .line 519
    :goto_57
    const/high16 v7, 0x41880000    # 17.0f

    const/high16 v8, 0x41400000    # 12.0f

    invoke-static/range {v3 .. v8}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 522
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 523
    const/high16 v4, 0x42280000    # 42.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 522
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 524
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 525
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, p1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v4, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/high16 v4, 0x41700000    # 15.0f

    invoke-static/range {v2 .. v7}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    .line 527
    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 528
    sget-object v3, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 529
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 530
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

    .line 532
    const/4 v4, -0x1

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/high16 v7, 0x40400000    # 3.0f

    const/4 v8, 0x0

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 530
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 534
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    invoke-direct {v2, v5, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 536
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41600000    # 14.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 537
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 538
    iget-object v1, p1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_107

    .line 539
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->secondary:I

    const-string v3, "m3_toilet"

    const/high16 v4, 0x41700000    # 15.0f

    invoke-static {v1, v3, v4, v2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    .line 540
    const-string v2, "Nearby toilet"

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 541
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 542
    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 543
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41000000    # 8.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 544
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 546
    :cond_107
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->outline:I

    const-string v3, "rf_arrow_right"

    const/high16 v4, 0x41800000    # 16.0f

    invoke-static {v1, v3, v4, v2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 547
    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 546
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 548
    new-instance v1, Lcom/example/ui/m3/ExploreScreen$8;

    invoke-direct {v1, p0, p1}, Lcom/example/ui/m3/ExploreScreen$8;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 554
    invoke-static {v0}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 555
    return-object v0
.end method

.method private selectedIndex()I
    .registers 5

    .line 150
    const/4 v0, 0x0

    move v1, v0

    :goto_2
    sget-object v2, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    array-length v2, v2

    if-ge v1, v2, :cond_1a

    .line 151
    sget-object v2, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v2, v2, v1

    const/4 v3, 0x1

    aget-object v2, v2, v3

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    invoke-static {v2, v3}, Lcom/example/ui/m3/ExploreScreen;->eq(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_17

    return v1

    .line 150
    :cond_17
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 153
    :cond_1a
    return v0
.end method

.method private setBody(Landroid/view/View;Ljava/lang/String;I)V
    .registers 7

    .line 592
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 593
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 594
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 596
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 597
    iput p3, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    .line 598
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    if-nez p3, :cond_20

    const/4 p3, 0x0

    goto :goto_22

    :cond_20
    const/16 p3, 0x8

    :goto_22
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 599
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result p2

    if-nez p2, :cond_57

    .line 600
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 601
    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v0, 0x41000000    # 8.0f

    invoke-static {p3, v0}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p3

    int-to-float p3, p3

    invoke-virtual {p1, p3}, Landroid/view/View;->setTranslationY(F)V

    .line 602
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {p1, p3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 603
    const/16 p2, 0xdc

    invoke-static {p2}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result p2

    int-to-long p2, p2

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 605
    :cond_57
    return-void
.end method

.method private showRoutes()V
    .registers 10

    .line 456
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 457
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 458
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 459
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-virtual {v4, v1, v1, v1, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 460
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v5, -0x2

    invoke-direct {v2, v3, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v4, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 462
    invoke-static {}, Lcom/example/ui/m3/Data;->metro()Ljava/util/List;

    move-result-object v6

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->primary:I

    const-string v8, "rf_train"

    const-string v5, "Metro"

    move-object v3, p0

    invoke-direct/range {v3 .. v8}, Lcom/example/ui/m3/ExploreScreen;->addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V

    .line 463
    invoke-static {}, Lcom/example/ui/m3/Data;->trains()Ljava/util/List;

    move-result-object v6

    iget-object v2, v3, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->secondary:I

    const-string v8, "rf_train"

    const-string v5, "Local trains"

    invoke-direct/range {v3 .. v8}, Lcom/example/ui/m3/ExploreScreen;->addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V

    .line 464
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

    .line 465
    const-string v2, "Route information is unavailable right now."

    invoke-direct {p0, v4, v2}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 467
    :cond_5e
    const-string v2, "Metro & trains"

    invoke-direct {p0, v0, v2, v1}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 468
    return-void
.end method

.method private trailTitle(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 641
    if-nez p1, :cond_5

    const-string p1, "Kolkata"

    return-object p1

    .line 642
    :cond_5
    const-string v0, "NORTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    const-string p1, "North Kolkata"

    return-object p1

    .line 643
    :cond_10
    const-string v0, "SOUTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    const-string p1, "South Kolkata"

    return-object p1

    .line 644
    :cond_1b
    const-string v0, "BONEDI_BARI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26

    const-string p1, "Bonedi Bari"

    return-object p1

    .line 645
    :cond_26
    const-string v0, "KALYANI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_31

    const-string p1, "Kalyani"

    return-object p1

    .line 646
    :cond_31
    const-string v0, "KOLKATA_THEME_2026"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3c

    const-string p1, "Theme 2026"

    return-object p1

    .line 647
    :cond_3c
    const-string p1, "Durga Puja"

    return-object p1
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 16

    .line 73
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 74
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41c00000    # 24.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 75
    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    .line 74
    const/4 v4, 0x6

    invoke-virtual {v0, v1, v4, v3, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 76
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    invoke-direct {v2, v3, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v0, v2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 79
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 80
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v5, 0x0

    const/4 v6, -0x2

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-direct {v4, v5, v6, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 82
    new-instance v2, Landroid/widget/FrameLayout;

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v2, v4}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 83
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v4, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const v9, 0x4479c000    # 999.0f

    invoke-static {v4, v8, v9}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 84
    const-string v4, "Search"

    invoke-virtual {v2, v4}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 85
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v8, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const-string v9, "rf_search"

    const/high16 v10, 0x41a00000    # 20.0f

    invoke-static {v4, v9, v10, v8}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v4

    .line 86
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v9, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 87
    invoke-static {v9, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v11, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v11, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    invoke-direct {v8, v9, v10}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 88
    const/16 v9, 0x11

    iput v9, v8, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 89
    invoke-virtual {v2, v4, v8}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 90
    new-instance v4, Lcom/example/ui/m3/ExploreScreen$2;

    invoke-direct {v4, p0}, Lcom/example/ui/m3/ExploreScreen$2;-><init>(Lcom/example/ui/m3/ExploreScreen;)V

    invoke-virtual {v2, v4}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 96
    invoke-static {v2}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 97
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 98
    const/high16 v9, 0x42300000    # 44.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-direct {v4, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 97
    invoke-virtual {v1, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 99
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 101
    new-instance v1, Landroid/widget/HorizontalScrollView;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v1, v2}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    .line 102
    invoke-virtual {v1, v5}, Landroid/widget/HorizontalScrollView;->setHorizontalScrollBarEnabled(Z)V

    .line 103
    move v2, v5

    :goto_ae
    sget-object v4, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    array-length v4, v4

    if-ge v2, v4, :cond_ea

    .line 104
    sget-object v4, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v4, v4, v2

    const/4 v8, 0x1

    aget-object v4, v4, v8

    .line 105
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v9, v6, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 108
    if-lez v2, :cond_cb

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x41000000    # 8.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v9, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 109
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

    .line 103
    add-int/lit8 v2, v2, 0x1

    goto :goto_ae

    .line 119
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

    .line 120
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v2}, Landroid/widget/HorizontalScrollView;->addView(Landroid/view/View;)V

    .line 121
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

    .line 124
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v2, v3, v5, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 127
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 128
    const/high16 v2, 0x42600000    # 56.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-direct {v0, v1, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 129
    const/16 v1, 0x55

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 130
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 131
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x42e80000    # 116.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 132
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    invoke-virtual {v1, v2, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 134
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 135
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    return-object v0
.end method

.method onBack()Z
    .registers 2

    .line 172
    iget v0, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 173
    :cond_6
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 174
    const/4 v0, 0x1

    return v0
.end method

.method showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V
    .registers 28

    .line 256
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    if-nez v1, :cond_7

    return-void

    .line 257
    :cond_7
    invoke-direct {v0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 258
    new-instance v2, Landroid/widget/ScrollView;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v2, v3}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 259
    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 260
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 261
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41c00000    # 24.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v4, v3, v3, v3, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 262
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v7, -0x1

    const/4 v8, -0x2

    invoke-direct {v5, v7, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v4, v5}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 265
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_3f

    .line 266
    const-string v7, "Kolkata"

    goto :goto_43

    :cond_3f
    invoke-virtual {v1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v7

    :goto_43
    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 265
    invoke-static {v5, v7, v9}, Lcom/example/ui/m3/M3;->overline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 267
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v5, v7, v9}, Lcom/example/ui/m3/M3;->headline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v5

    .line 268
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

    .line 271
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 272
    iget-boolean v7, v1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v7, :cond_7f

    .line 273
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v12, "Must visit"

    invoke-static {v7, v11, v12, v10, v9}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 275
    :cond_7f
    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    const-string v11, "m3_toilet"

    const/high16 v12, 0x41000000    # 8.0f

    if-lez v7, :cond_f4

    .line 276
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v7

    .line 277
    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v14, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v14, v14, Lcom/example/ui/m3/Tokens;->secondary:I

    const/high16 v15, 0x41600000    # 14.0f

    invoke-static {v13, v11, v15, v14}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v13

    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 278
    invoke-static {v3, v15}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v15}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-direct {v14, v3, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 277
    invoke-virtual {v7, v13, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 279
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-string v19, "Toilets nearby"

    const/high16 v20, 0x41480000    # 12.5f

    move-object/from16 v18, v3

    move/from16 v21, v6

    invoke-static/range {v18 .. v23}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v3

    .line 281
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v6, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 283
    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v14, 0x40a00000    # 5.0f

    invoke-static {v13, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    iput v13, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 284
    invoke-virtual {v7, v3, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 285
    const-string v3, "Nearby toilet available"

    invoke-virtual {v7, v3}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 286
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 288
    invoke-virtual {v5}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v6

    if-lez v6, :cond_f1

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iput v6, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 289
    :cond_f1
    invoke-virtual {v5, v7, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 291
    :cond_f4
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v3, v6}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_118

    .line 292
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 295
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iput v6, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 296
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v8, "Visited"

    invoke-static {v6, v7, v8, v10, v9}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v5, v6, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 298
    :cond_118
    invoke-virtual {v5}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v3

    if-lez v3, :cond_135

    .line 299
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v19, -0x2

    const/16 v20, -0x2

    const/16 v21, 0x0

    const/high16 v22, 0x41400000    # 12.0f

    move-object/from16 v18, v3

    invoke-static/range {v18 .. v24}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v4, v5, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 303
    :cond_135
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 304
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->tertiaryContainer:I

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x42000000    # 32.0f

    invoke-static {v5, v6, v7}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 305
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41c00000    # 24.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 306
    invoke-static {v8, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v9, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 305
    invoke-virtual {v3, v5, v7, v8, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 307
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->trail:Ljava/lang/String;

    invoke-direct {v0, v6}, Lcom/example/ui/m3/ExploreScreen;->trailTitle(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->onTertiaryContainer:I

    const/16 v22, 0x1

    const v23, 0x3e0f5c29    # 0.14f

    const/high16 v20, 0x41300000    # 11.0f

    move-object/from16 v18, v5

    move/from16 v21, v6

    invoke-static/range {v18 .. v23}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 309
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->highlight:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_194

    .line 310
    const-string v6, "A must-see stop on your Kolkata pandal route."

    move-object/from16 v19, v6

    goto :goto_198

    .line 311
    :cond_194
    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->highlight:Ljava/lang/String;

    move-object/from16 v19, v6

    :goto_198
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->onTertiaryContainer:I

    .line 309
    const/high16 v20, 0x41900000    # 18.0f

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object/from16 v18, v5

    move/from16 v21, v6

    invoke-static/range {v18 .. v23}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v5

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 313
    const/16 v19, -0x1

    const/16 v20, -0x2

    const/16 v21, 0x0

    const/high16 v22, 0x41200000    # 10.0f

    const/16 v24, 0x0

    move-object/from16 v18, v6

    invoke-static/range {v18 .. v24}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    .line 309
    invoke-virtual {v3, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 315
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v22, 0x41c00000    # 24.0f

    move-object/from16 v18, v5

    invoke-static/range {v18 .. v24}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v4, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 318
    iget-object v3, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_1d6

    move v3, v10

    goto :goto_1d7

    :cond_1d6
    const/4 v3, 0x0

    .line 319
    :goto_1d7
    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_1e1

    move v5, v10

    goto :goto_1e2

    :cond_1e1
    const/4 v5, 0x0

    .line 320
    :goto_1e2
    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->food:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_1ed

    move/from16 v16, v10

    goto :goto_1ef

    :cond_1ed
    const/16 v16, 0x0

    .line 321
    :goto_1ef
    if-nez v3, :cond_1f5

    if-nez v5, :cond_1f5

    if-eqz v16, :cond_277

    .line 322
    :cond_1f5
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/16 v22, 0x1

    const v23, 0x3e0f5c29    # 0.14f

    const-string v19, "GOOD TO KNOW"

    const/high16 v20, 0x41300000    # 11.0f

    move-object/from16 v18, v6

    move/from16 v21, v7

    invoke-static/range {v18 .. v23}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v6

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 324
    const/16 v19, -0x1

    const/16 v20, -0x2

    const/16 v21, 0x0

    const/high16 v22, 0x41c00000    # 24.0f

    const/16 v23, 0x0

    const/high16 v24, 0x41000000    # 8.0f

    move-object/from16 v18, v7

    invoke-static/range {v18 .. v24}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    .line 322
    invoke-virtual {v4, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 327
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 328
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41c00000    # 24.0f

    invoke-static {v7, v8, v9}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v7

    invoke-virtual {v6, v7}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 329
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x40800000    # 4.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 330
    invoke-static {v13, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v13, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 329
    invoke-virtual {v6, v7, v8, v12, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 331
    if-eqz v3, :cond_260

    const-string v3, "Nearest metro"

    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    const-string v8, "rf_train"

    invoke-direct {v0, v6, v8, v3, v7}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 332
    :cond_260
    if-eqz v5, :cond_269

    const-string v3, "Toilets"

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-direct {v0, v6, v11, v3, v5}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 333
    :cond_269
    if-eqz v16, :cond_274

    const-string v3, "Food nearby"

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->food:Ljava/lang/String;

    const-string v7, "rf_heart"

    invoke-direct {v0, v6, v7, v3, v5}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 334
    :cond_274
    invoke-virtual {v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 337
    :cond_277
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

    .line 344
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 345
    const/high16 v6, 0x42400000    # 48.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    .line 344
    const/4 v12, -0x1

    const/4 v14, 0x0

    const/high16 v15, 0x41c00000    # 24.0f

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-static/range {v11 .. v17}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v4, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 347
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v3, v5}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    .line 348
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 349
    if-eqz v3, :cond_2b5

    const-string v5, "Mark as not visited"

    goto :goto_2b7

    :cond_2b5
    const-string v5, "Mark as visited"

    :goto_2b7
    move-object v13, v5

    .line 350
    if-eqz v3, :cond_2bd

    const-string v5, "rf_check"

    goto :goto_2bf

    :cond_2bd
    const-string v5, "rf_star"

    :goto_2bf
    move-object v14, v5

    new-instance v5, Lcom/example/ui/m3/ExploreScreen$7;

    move/from16 v7, p2

    invoke-direct {v5, v0, v1, v3, v7}, Lcom/example/ui/m3/ExploreScreen$7;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;ZZ)V

    .line 348
    const/4 v15, 0x1

    move-object/from16 v16, v5

    invoke-static/range {v11 .. v16}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    .line 362
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 363
    invoke-static {v3, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    .line 362
    const/4 v12, -0x1

    const/4 v14, 0x0

    const/high16 v15, 0x41000000    # 8.0f

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-static/range {v11 .. v17}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v4, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 365
    const-string v1, "Pandal details"

    invoke-direct {v0, v2, v1, v10}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 366
    return-void
.end method

.method showList(Ljava/lang/String;)V
    .registers 15

    .line 391
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 393
    const-string v0, "MUST_VISIT"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2c

    .line 394
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 395
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_18
    :goto_18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/example/ui/m3/Data$Pandal;

    iget-boolean v2, v1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v2, :cond_18

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_18

    .line 396
    :cond_2c
    const-string v0, "METRO_ROUTES"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_59

    .line 397
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 398
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_41
    :goto_41
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/example/ui/m3/Data$Pandal;

    iget-object v2, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_41

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_41

    .line 399
    :cond_59
    const-string v0, "TOILETS"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_86

    .line 400
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 401
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6e
    :goto_6e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/example/ui/m3/Data$Pandal;

    iget-object v2, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_6e

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6e

    .line 402
    :cond_86
    const-string v0, "ROUTES"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_92

    .line 403
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->showRoutes()V

    .line 404
    return-void

    .line 405
    :cond_92
    if-nez p1, :cond_99

    .line 406
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object p1

    goto :goto_9d

    .line 408
    :cond_99
    invoke-static {p1}, Lcom/example/ui/m3/Data;->forTrail(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    .line 411
    :cond_9d
    :goto_9d
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 412
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 413
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 414
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41c00000    # 24.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v2, v1, v1, v1, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 415
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    const/4 v6, -0x2

    invoke-direct {v3, v5, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 418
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

    .line 420
    const/4 v7, -0x2

    const/high16 v8, 0x40000000    # 2.0f

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/high16 v11, 0x41400000    # 12.0f

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 418
    invoke-virtual {v2, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 423
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_105

    .line 424
    const-string p1, "No pandals in this trail yet. Try another filter."

    invoke-direct {p0, v2, p1}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    goto/16 :goto_1e8

    .line 426
    :cond_105
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 427
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_10e
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_13f

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/example/ui/m3/Data$Pandal;

    .line 428
    iget-object v6, v5, Lcom/example/ui/m3/Data$Pandal;->zone:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_125

    const-string v6, "Kolkata"

    goto :goto_127

    :cond_125
    iget-object v6, v5, Lcom/example/ui/m3/Data$Pandal;->zone:Ljava/lang/String;

    .line 429
    :goto_127
    invoke-interface {v3, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_135

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 430
    :cond_135
    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    invoke-interface {v6, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 431
    goto :goto_10e

    .line 432
    :cond_13f
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_147
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1e8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 433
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

    .line 436
    const/4 v7, -0x1

    const/4 v8, -0x2

    const/high16 v9, 0x40000000    # 2.0f

    const/high16 v10, 0x41400000    # 12.0f

    const/4 v11, 0x0

    const/high16 v12, 0x41000000    # 8.0f

    invoke-static/range {v6 .. v12}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    .line 433
    invoke-virtual {v2, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 439
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 440
    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v7, v4}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 441
    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x40800000    # 4.0f

    invoke-static {v6, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 442
    invoke-static {v10, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 441
    invoke-virtual {v5, v6, v8, v7, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 443
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    .line 444
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v6

    const/16 v7, 0x3c

    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    move-result v6

    .line 445
    move v7, v1

    :goto_1c0
    if-ge v7, v6, :cond_1e3

    .line 446
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/example/ui/m3/Data$Pandal;

    invoke-direct {p0, v8}, Lcom/example/ui/m3/ExploreScreen;->row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 447
    add-int/lit8 v8, v6, -0x1

    if-ge v7, v8, :cond_1e0

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v9, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v10, 0x42800000    # 64.0f

    invoke-static {v8, v9, v10}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 445
    :cond_1e0
    add-int/lit8 v7, v7, 0x1

    goto :goto_1c0

    .line 449
    :cond_1e3
    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 450
    goto/16 :goto_147

    .line 452
    :cond_1e8
    :goto_1e8
    const-string p1, "Explore"

    invoke-direct {p0, v0, p1, v1}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 453
    return-void
.end method

.method showRandom()V
    .registers 4

    .line 248
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 249
    invoke-static {}, Lcom/example/ui/m3/Data;->all()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 250
    invoke-static {}, Lcom/example/ui/m3/Data;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 251
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1a

    return-void

    .line 252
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

    .line 253
    return-void
.end method

.method showSearch()V
    .registers 14

    .line 184
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 185
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 186
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 187
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 188
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41c00000    # 24.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v2, v1, v1, v1, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 189
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    const/4 v6, -0x2

    invoke-direct {v3, v5, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 192
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 193
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v7, v4}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 194
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41600000    # 14.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41200000    # 10.0f

    invoke-static {v5, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v3, v4, v1, v5, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 195
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const-string v8, "rf_search"

    const/high16 v9, 0x41900000    # 18.0f

    invoke-static {v4, v8, v9, v5}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v4

    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 196
    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-direct {v5, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 195
    invoke-virtual {v3, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 197
    new-instance v4, Landroid/widget/EditText;

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v4, v5}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 198
    const-string v5, "Search by pandal or zone"

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setHint(Ljava/lang/CharSequence;)V

    .line 199
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->outline:I

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setHintTextColor(I)V

    .line 200
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSurface:I

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setTextColor(I)V

    .line 201
    const/high16 v5, 0x41800000    # 16.0f

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->fontScale()F

    move-result v8

    mul-float/2addr v8, v5

    invoke-virtual {v4, v8}, Landroid/widget/EditText;->setTextSize(F)V

    .line 202
    invoke-virtual {v4, v1}, Landroid/widget/EditText;->setBackgroundColor(I)V

    .line 203
    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setSingleLine(Z)V

    .line 204
    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setInputType(I)V

    .line 205
    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41400000    # 12.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 206
    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 205
    invoke-virtual {v4, v7, v8, v1, v9}, Landroid/widget/EditText;->setPadding(IIII)V

    .line 207
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-direct {v7, v1, v6, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v4, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 209
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 211
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 212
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

    .line 214
    new-instance v2, Lcom/example/ui/m3/ExploreScreen$4;

    invoke-direct {v2, p0, v1}, Lcom/example/ui/m3/ExploreScreen$4;-><init>(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;)V

    .line 232
    invoke-virtual {v4, v2}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 233
    const-string v1, "Search"

    invoke-direct {p0, v0, v1, v5}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 234
    invoke-virtual {v4}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-interface {v2, v0}, Landroid/text/TextWatcher;->afterTextChanged(Landroid/text/Editable;)V

    .line 235
    new-instance v0, Lcom/example/ui/m3/ExploreScreen$5;

    invoke-direct {v0, p0, v4}, Lcom/example/ui/m3/ExploreScreen$5;-><init>(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/EditText;)V

    const-wide/16 v1, 0xa0

    invoke-virtual {v4, v0, v1, v2}, Landroid/widget/EditText;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 245
    return-void
.end method

.method showTrail(Ljava/lang/String;)V
    .registers 2

    .line 178
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    .line 179
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->paintFilters()V

    .line 180
    invoke-virtual {p0, p1}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 181
    return-void
.end method
