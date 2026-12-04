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
    .registers 11

    .line 37
    const/4 v0, 0x0

    const-string v1, "rf_grid"

    const-string v2, "All"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v3

    const-string v0, "NORTH_KOLKATA"

    const-string v1, "rf_city"

    const-string v2, "North"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v4

    const-string v0, "SOUTH_KOLKATA"

    const-string v1, "rf_temple"

    const-string v2, "South"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v5

    const-string v0, "BONEDI_BARI"

    const-string v1, "rf_layers"

    const-string v2, "Bonedi Bari"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v6

    const-string v0, "Metro"

    const-string v1, "METRO_ROUTES"

    const-string v2, "rf_train"

    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    move-result-object v7

    const-string v0, "Train"

    const-string v1, "TRAIN_ROUTES"

    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    move-result-object v8

    const-string v0, "VISITED"

    const-string v1, "rf_check"

    const-string v2, "Visited"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v9

    const-string v0, "TOILETS"

    const-string v1, "m3_toilet"

    const-string v2, "Toilets"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v10

    filled-new-array/range {v3 .. v10}, [[Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V
    .registers 10

    .line 59
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 56
    const/4 v0, 0x0

    iput v0, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    .line 57
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    .line 60
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 61
    iput-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 62
    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->host:Lcom/example/ui/m3/Shell$Host;

    .line 63
    new-instance p3, Landroid/widget/FrameLayout;

    invoke-direct {p3, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    .line 64
    new-instance p3, Landroid/widget/FrameLayout;

    invoke-direct {p3, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    .line 65
    iget v3, p2, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v4, 0x1

    const v5, -0x435c28f6    # -0.02f

    const-string v1, "Explore"

    const/high16 v2, 0x41c00000    # 24.0f

    move-object v0, p1

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    .line 67
    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    .line 68
    new-instance p1, Lcom/example/ui/m3/ExploreScreen$1;

    invoke-direct {p1, p0}, Lcom/example/ui/m3/ExploreScreen$1;-><init>(Lcom/example/ui/m3/ExploreScreen;)V

    const-string p3, "m3_shuffle"

    invoke-static {v0, p2, p3, p1}, Lcom/example/ui/m3/M3;->fab(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    .line 74
    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/m3/ExploreScreen;)Lcom/example/ui/m3/Shell$Host;
    .registers 1

    .line 35
    iget-object p0, p0, Lcom/example/ui/m3/ExploreScreen;->host:Lcom/example/ui/m3/Shell$Host;

    return-object p0
.end method

.method static synthetic access$102(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .line 35
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$200(Lcom/example/ui/m3/ExploreScreen;)V
    .registers 1

    .line 35
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->paintFilters()V

    return-void
.end method

.method static synthetic access$300(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 3

    .line 35
    invoke-direct {p0, p1, p2}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$400(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;Ljava/util/List;I)V
    .registers 4

    .line 35
    invoke-direct {p0, p1, p2, p3}, Lcom/example/ui/m3/ExploreScreen;->render(Landroid/widget/LinearLayout;Ljava/util/List;I)V

    return-void
.end method

.method static synthetic access$500(Lcom/example/ui/m3/ExploreScreen;)Landroid/app/Activity;
    .registers 1

    .line 35
    iget-object p0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$600(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)V
    .registers 2

    .line 35
    invoke-direct {p0, p1}, Lcom/example/ui/m3/ExploreScreen;->openMaps(Ljava/lang/String;)V

    return-void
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

    .line 550
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-interface/range {p3 .. p3}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_b

    return-void

    .line 551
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

    .line 553
    const/4 v4, -0x1

    const/4 v5, -0x2

    const/high16 v6, 0x40000000    # 2.0f

    const/high16 v7, 0x41400000    # 12.0f

    const/4 v8, 0x0

    const/high16 v9, 0x41000000    # 8.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 551
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 556
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 557
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41c00000    # 24.0f

    invoke-static {v3, v4, v5}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 558
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40800000    # 4.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 559
    invoke-static {v7, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 558
    invoke-virtual {v2, v3, v5, v4, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 560
    const/4 v3, 0x0

    move v4, v3

    :goto_65
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v5

    if-ge v4, v5, :cond_149

    .line 561
    move-object/from16 v5, p3

    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/example/ui/m3/Data$Route;

    .line 562
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v7

    .line 563
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41200000    # 10.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 564
    invoke-static {v11, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 563
    invoke-virtual {v7, v8, v10, v11, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 565
    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v16, 0x41880000    # 17.0f

    const/high16 v17, 0x41400000    # 12.0f

    move/from16 v15, p4

    move-object/from16 v14, p5

    invoke-static/range {v12 .. v17}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 566
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 567
    const/high16 v11, 0x42200000    # 40.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    invoke-direct {v9, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 566
    invoke-virtual {v7, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 568
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 569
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

    .line 571
    iget-object v9, v6, Lcom/example/ui/m3/Data$Route;->subtitle:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_fd

    .line 572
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

    .line 574
    const/4 v11, -0x1

    const/4 v12, -0x2

    const/4 v13, 0x0

    const/high16 v14, 0x40000000    # 2.0f

    const/16 v16, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v10

    .line 572
    invoke-virtual {v8, v9, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 577
    :cond_fd
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v10, -0x2

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-direct {v9, v3, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 579
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x41600000    # 14.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v9, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 580
    invoke-virtual {v7, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 581
    iget-object v8, v6, Lcom/example/ui/m3/Data$Route;->count:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_12d

    .line 582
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

    .line 585
    :cond_12d
    invoke-virtual {v2, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 586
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

    .line 560
    :cond_145
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_65

    .line 588
    :cond_149
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 589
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

    .line 728
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 729
    invoke-static {}, Lcom/example/ui/m3/Data;->all()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 730
    invoke-static {}, Lcom/example/ui/m3/Data;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 731
    return-object v0
.end method

.method private buildFilters()V
    .registers 14

    .line 162
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 163
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->selectedIndex()I

    move-result v0

    .line 164
    const/4 v1, 0x0

    move v2, v1

    :goto_b
    sget-object v3, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    array-length v3, v3

    if-ge v2, v3, :cond_130

    .line 165
    sget-object v3, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v3, v3, v2

    const/4 v4, 0x1

    aget-object v3, v3, v4

    .line 166
    if-ne v2, v0, :cond_1b

    move v9, v4

    goto :goto_1c

    :cond_1b
    move v9, v1

    .line 168
    :goto_1c
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v11

    .line 169
    const/16 v5, 0x11

    invoke-virtual {v11, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 170
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x42300000    # 44.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v11, v5}, Landroid/widget/LinearLayout;->setMinimumHeight(I)V

    .line 171
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41600000    # 14.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v12, 0x41000000    # 8.0f

    invoke-static {v6, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 172
    const/high16 v8, 0x41800000    # 16.0f

    invoke-static {v7, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    .line 171
    invoke-virtual {v11, v5, v6, v7, v10}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 174
    new-instance v5, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v5}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 175
    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    if-eqz v9, :cond_5f

    iget v6, v6, Lcom/example/ui/m3/Tokens;->primary:I

    goto :goto_61

    :cond_5f
    iget v6, v6, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    :goto_61
    invoke-virtual {v5, v6}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 176
    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/m3/M3;->pillPx(Landroid/content/Context;)I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v5, v6}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 177
    if-nez v9, :cond_7f

    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v6, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->outlineVariant:I

    invoke-virtual {v5, v6, v7}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 178
    :cond_7f
    new-instance v6, Landroid/graphics/drawable/RippleDrawable;

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->ripple:I

    .line 179
    invoke-static {v7}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v7

    const/4 v10, 0x0

    invoke-direct {v6, v7, v5, v10}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 178
    invoke-virtual {v11, v6}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 181
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    sget-object v6, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v6, v6, v2

    const/4 v7, 0x2

    aget-object v6, v6, v7

    .line 182
    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    if-eqz v9, :cond_a0

    iget v7, v7, Lcom/example/ui/m3/Tokens;->onPrimary:I

    goto :goto_a2

    :cond_a0
    iget v7, v7, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    .line 181
    :goto_a2
    invoke-static {v5, v6, v8, v7}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v5

    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 183
    invoke-static {v7, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    invoke-direct {v6, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 181
    invoke-virtual {v11, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 184
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    sget-object v6, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v6, v6, v2

    aget-object v6, v6, v1

    .line 185
    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    if-eqz v9, :cond_c9

    iget v7, v7, Lcom/example/ui/m3/Tokens;->onPrimary:I

    goto :goto_cb

    :cond_c9
    iget v7, v7, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    :goto_cb
    move v8, v7

    .line 186
    nop

    .line 184
    const/high16 v7, 0x41400000    # 12.0f

    const v10, 0x3c23d70a    # 0.01f

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v5

    .line 188
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v7, -0x2

    invoke-direct {v6, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 191
    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v10, 0x40e00000    # 7.0f

    invoke-static {v8, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iput v8, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 192
    invoke-virtual {v11, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 194
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v6, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v6, v6, v2

    aget-object v6, v6, v1

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    if-eqz v9, :cond_fd

    const-string v6, ", selected"

    goto :goto_ff

    :cond_fd
    const-string v6, ""

    :goto_ff
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v11, v5}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 195
    invoke-virtual {v11, v4}, Landroid/widget/LinearLayout;->setClickable(Z)V

    .line 196
    new-instance v4, Lcom/example/ui/m3/ExploreScreen$4;

    invoke-direct {v4, p0, v3}, Lcom/example/ui/m3/ExploreScreen$4;-><init>(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)V

    invoke-virtual {v11, v4}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 208
    invoke-static {v11}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 210
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 213
    if-lez v2, :cond_127

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 214
    :cond_127
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v4, v11, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 164
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_b

    .line 216
    :cond_130
    return-void
.end method

.method private empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 14

    .line 687
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 688
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 689
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41c00000    # 24.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x42200000    # 40.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 690
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 689
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 691
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->outline:I

    const-string v3, "rf_search"

    const/high16 v4, 0x42080000    # 34.0f

    invoke-static {v1, v3, v4, v2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 692
    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 691
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 693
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

    .line 695
    const/4 v2, -0x2

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x41400000    # 12.0f

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 693
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 697
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 698
    return-void
.end method

.method private static eq(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 2

    .line 230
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

    .line 718
    :try_start_0
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const-string v1, "input_method"

    .line 719
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 720
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    move-result-object v1

    .line 721
    if-eqz v0, :cond_1e

    if-eqz v1, :cond_1e

    .line 722
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z
    :try_end_1c
    .catchall {:try_start_0 .. :try_end_1c} :catchall_1d

    goto :goto_1e

    .line 724
    :catchall_1d
    move-exception v0

    :cond_1e
    :goto_1e
    nop

    .line 725
    return-void
.end method

.method private info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 16

    .line 431
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 432
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 433
    invoke-static {v4, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    .line 432
    invoke-virtual {v0, v1, v3, v4, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 434
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v1, Lcom/example/ui/m3/Tokens;->secondary:I

    const/high16 v9, 0x41880000    # 17.0f

    const/high16 v10, 0x41400000    # 12.0f

    move-object v7, p2

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object p2

    .line 435
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 436
    const/high16 v3, 0x42200000    # 40.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 435
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 437
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {p2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p2

    .line 438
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

    .line 440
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

    .line 442
    const/4 v2, -0x1

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x40800000    # 4.0f

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p4

    .line 440
    invoke-virtual {p2, p3, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 444
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p4, -0x2

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x0

    invoke-direct {p3, v2, p4, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 446
    iget-object p4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v1, 0x41600000    # 14.0f

    invoke-static {p4, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p4

    iput p4, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 447
    invoke-virtual {v0, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 448
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 449
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 p4, 0x42780000    # 62.0f

    invoke-static {p2, p3, p4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 450
    return-void
.end method

.method private openMaps(Ljava/lang/String;)V
    .registers 7

    .line 736
    const-string v0, "android.intent.action.VIEW"

    :try_start_2
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v2, Landroid/content/Intent;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "geo:0,0?q="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 737
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 736
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_27
    .catchall {:try_start_2 .. :try_end_27} :catchall_28

    .line 746
    goto :goto_5c

    .line 738
    :catchall_28
    move-exception v1

    .line 740
    :try_start_29
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v2, Landroid/content/Intent;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "https://www.google.com/maps/search/?api=1&query="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 742
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 741
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v2, v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 740
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_4e
    .catchall {:try_start_29 .. :try_end_4e} :catchall_4f

    .line 745
    goto :goto_5c

    .line 743
    :catchall_4f
    move-exception p1

    .line 744
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const-string v0, "No maps app available"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 747
    :goto_5c
    return-void
.end method

.method private paintFilters()V
    .registers 1

    .line 219
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->buildFilters()V

    .line 220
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

    .line 668
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 669
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v1, v1, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 670
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x40800000    # 4.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40000000    # 2.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 671
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 670
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 672
    const/4 v1, 0x0

    :goto_35
    if-ge v1, p3, :cond_58

    .line 673
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/m3/Data$Pandal;

    invoke-direct {p0, v2}, Lcom/example/ui/m3/ExploreScreen;->row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 674
    add-int/lit8 v2, p3, -0x1

    if-ge v1, v2, :cond_55

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v4, 0x42800000    # 64.0f

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 672
    :cond_55
    add-int/lit8 v1, v1, 0x1

    goto :goto_35

    .line 676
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

    .line 678
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    if-le v0, p3, :cond_ac

    .line 679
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

    .line 681
    const/4 v1, -0x2

    const/4 v2, -0x2

    const/high16 v3, 0x40800000    # 4.0f

    const/high16 v4, 0x41000000    # 8.0f

    const/4 v5, 0x0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p3

    .line 679
    invoke-virtual {p1, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 684
    :cond_ac
    return-void
.end method

.method private row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;
    .registers 22

    .line 592
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 593
    const/16 v3, 0x10

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 594
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x42700000    # 60.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->setMinimumHeight(I)V

    .line 595
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41400000    # 12.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 596
    invoke-static {v7, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    .line 595
    invoke-virtual {v2, v4, v6, v7, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 597
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v4, v5}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v4

    .line 598
    if-eqz v4, :cond_47

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->visited:I

    :goto_45
    move v9, v5

    goto :goto_55

    :cond_47
    iget-boolean v5, v1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v5, :cond_50

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->tertiary:I

    goto :goto_45

    :cond_50
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->primary:I

    goto :goto_45

    .line 601
    :goto_55
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 602
    const-string v5, "rf_star"

    const-string v12, "rf_check"

    if-eqz v4, :cond_61

    move-object v8, v12

    goto :goto_69

    :cond_61
    iget-boolean v8, v1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v8, :cond_67

    move-object v8, v5

    goto :goto_69

    :cond_67
    const-string v8, "rf_pin"

    .line 601
    :goto_69
    const/high16 v10, 0x41900000    # 18.0f

    const/high16 v11, 0x41500000    # 13.0f

    invoke-static/range {v6 .. v11}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 604
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 605
    const/high16 v9, 0x42300000    # 44.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-direct {v7, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 604
    invoke-virtual {v2, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 608
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 609
    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v14, v1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/16 v17, 0x1

    const/16 v18, 0x0

    const/high16 v15, 0x41900000    # 18.0f

    move/from16 v16, v7

    invoke-static/range {v13 .. v18}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v7

    .line 611
    const/4 v8, 0x1

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 612
    sget-object v8, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 613
    invoke-virtual {v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 614
    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v14

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/16 v17, 0x0

    const/high16 v15, 0x41480000    # 12.5f

    move/from16 v16, v7

    invoke-static/range {v13 .. v18}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v7

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 616
    const/4 v14, -0x1

    const/4 v15, -0x2

    const/16 v16, 0x0

    const/high16 v17, 0x40400000    # 3.0f

    const/16 v19, 0x0

    invoke-static/range {v13 .. v19}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v8

    .line 614
    invoke-virtual {v6, v7, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 618
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v8, 0x0

    const/high16 v9, 0x3f800000    # 1.0f

    const/4 v10, -0x2

    invoke-direct {v7, v8, v10, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 620
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41600000    # 14.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iput v8, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 621
    invoke-virtual {v2, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 624
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 625
    invoke-virtual {v6, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 626
    iget-boolean v3, v1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v3, :cond_118

    .line 627
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->tertiary:I

    invoke-static {v3, v5, v9, v7}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v3

    .line 628
    const-string v5, "Must visit"

    invoke-virtual {v3, v5}, Landroid/widget/ImageView;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 629
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 630
    invoke-static {v7, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    invoke-direct {v5, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 631
    invoke-virtual {v6, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 633
    :cond_118
    iget-object v3, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    const/high16 v5, 0x40c00000    # 6.0f

    if-lez v3, :cond_157

    .line 634
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->secondary:I

    const-string v8, "m3_toilet"

    const/high16 v11, 0x41700000    # 15.0f

    invoke-static {v3, v8, v11, v7}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v3

    .line 635
    const-string v7, "Nearby toilet"

    invoke-virtual {v3, v7}, Landroid/widget/ImageView;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 636
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 637
    invoke-static {v8, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v13, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    invoke-direct {v7, v8, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 638
    invoke-virtual {v6}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v8

    if-lez v8, :cond_154

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iput v8, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 639
    :cond_154
    invoke-virtual {v6, v3, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 641
    :cond_157
    if-eqz v4, :cond_18a

    .line 642
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v4, Lcom/example/ui/m3/Tokens;->visited:I

    invoke-static {v3, v12, v9, v4}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v3

    .line 643
    const-string v4, "Visited"

    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 644
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 645
    invoke-static {v7, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    invoke-direct {v4, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 646
    invoke-virtual {v6}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v7

    if-lez v7, :cond_187

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iput v5, v4, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 647
    :cond_187
    invoke-virtual {v6, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 649
    :cond_18a
    invoke-virtual {v6}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v3

    if-lez v3, :cond_1a2

    .line 650
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v10, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 652
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41000000    # 8.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 653
    invoke-virtual {v2, v6, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 655
    :cond_1a2
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v4, Lcom/example/ui/m3/Tokens;->outline:I

    const-string v5, "rf_arrow_right"

    const/high16 v6, 0x41800000    # 16.0f

    invoke-static {v3, v5, v6, v4}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v3

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 656
    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-direct {v4, v5, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 655
    invoke-virtual {v2, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 657
    new-instance v3, Lcom/example/ui/m3/ExploreScreen$9;

    invoke-direct {v3, v0, v1}, Lcom/example/ui/m3/ExploreScreen$9;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;)V

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 663
    invoke-static {v2}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 664
    return-object v2
.end method

.method private selectedIndex()I
    .registers 5

    .line 223
    const/4 v0, 0x0

    move v1, v0

    :goto_2
    sget-object v2, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    array-length v2, v2

    if-ge v1, v2, :cond_1a

    .line 224
    sget-object v2, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v2, v2, v1

    const/4 v3, 0x1

    aget-object v2, v2, v3

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    invoke-static {v2, v3}, Lcom/example/ui/m3/ExploreScreen;->eq(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_17

    return v1

    .line 223
    :cond_17
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 226
    :cond_1a
    return v0
.end method

.method private setBody(Landroid/view/View;Ljava/lang/String;I)V
    .registers 7

    .line 701
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 702
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 703
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 705
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 706
    iput p3, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    .line 707
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    if-nez p3, :cond_20

    const/4 p3, 0x0

    goto :goto_22

    :cond_20
    const/16 p3, 0x8

    :goto_22
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 708
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result p2

    if-nez p2, :cond_57

    .line 709
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 710
    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v0, 0x41000000    # 8.0f

    invoke-static {p3, v0}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p3

    int-to-float p3, p3

    invoke-virtual {p1, p3}, Landroid/view/View;->setTranslationY(F)V

    .line 711
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {p1, p3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 712
    const/16 p2, 0xdc

    invoke-static {p2}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result p2

    int-to-long p2, p2

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 714
    :cond_57
    return-void
.end method

.method private showRoutes(ZZ)V
    .registers 12

    .line 526
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 527
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 528
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 529
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-virtual {v4, v1, v1, v1, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 530
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v5, -0x2

    invoke-direct {v2, v3, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v4, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 532
    if-nez p2, :cond_39

    .line 533
    invoke-static {}, Lcom/example/ui/m3/Data;->metro()Ljava/util/List;

    move-result-object v6

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->primary:I

    const-string v8, "rf_train"

    const-string v5, "Metro"

    move-object v3, p0

    invoke-direct/range {v3 .. v8}, Lcom/example/ui/m3/ExploreScreen;->addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V

    goto :goto_3a

    .line 532
    :cond_39
    move-object v3, p0

    .line 535
    :goto_3a
    if-nez p1, :cond_4b

    .line 536
    invoke-static {}, Lcom/example/ui/m3/Data;->trains()Ljava/util/List;

    move-result-object v6

    iget-object v2, v3, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->secondary:I

    const-string v8, "rf_train"

    const-string v5, "Local trains"

    invoke-direct/range {v3 .. v8}, Lcom/example/ui/m3/ExploreScreen;->addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V

    .line 538
    :cond_4b
    const/4 v2, 0x1

    if-eqz p1, :cond_5a

    invoke-static {}, Lcom/example/ui/m3/Data;->metro()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_5a

    move v5, v2

    goto :goto_5b

    :cond_5a
    move v5, v1

    .line 539
    :goto_5b
    if-eqz p2, :cond_68

    invoke-static {}, Lcom/example/ui/m3/Data;->trains()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_68

    goto :goto_69

    :cond_68
    move v2, v1

    .line 540
    :goto_69
    const-string v6, "Route information is unavailable right now."

    if-nez p1, :cond_87

    if-nez p2, :cond_87

    invoke-static {}, Lcom/example/ui/m3/Data;->metro()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_87

    invoke-static {}, Lcom/example/ui/m3/Data;->trains()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_87

    .line 541
    invoke-direct {p0, v4, v6}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    goto :goto_8e

    .line 542
    :cond_87
    if-nez v5, :cond_8b

    if-eqz v2, :cond_8e

    .line 543
    :cond_8b
    invoke-direct {p0, v4, v6}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 545
    :cond_8e
    :goto_8e
    if-eqz p1, :cond_93

    const-string p1, "Metro"

    goto :goto_9a

    :cond_93
    if-eqz p2, :cond_98

    const-string p1, "Local trains"

    goto :goto_9a

    :cond_98
    const-string p1, "Metro & trains"

    :goto_9a
    invoke-direct {p0, v0, p1, v1}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 546
    return-void
.end method

.method private trailTitle(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 750
    if-nez p1, :cond_5

    const-string p1, "Kolkata"

    return-object p1

    .line 751
    :cond_5
    const-string v0, "NORTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    const-string p1, "North Kolkata"

    return-object p1

    .line 752
    :cond_10
    const-string v0, "SOUTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    const-string p1, "South Kolkata"

    return-object p1

    .line 753
    :cond_1b
    const-string v0, "BONEDI_BARI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26

    const-string p1, "Bonedi Bari"

    return-object p1

    .line 754
    :cond_26
    const-string v0, "KALYANI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_31

    const-string p1, "Kalyani"

    return-object p1

    .line 755
    :cond_31
    const-string v0, "KOLKATA_THEME_2026"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3c

    const-string p1, "Theme 2026"

    return-object p1

    .line 756
    :cond_3c
    const-string p1, "Durga Puja"

    return-object p1
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 18

    .line 77
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 78
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 79
    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    .line 78
    const/4 v6, 0x6

    invoke-virtual {v1, v2, v6, v4, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 80
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    invoke-direct {v4, v5, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v1, v4}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 83
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 84
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v7, 0x0

    const/4 v8, -0x2

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-direct {v6, v7, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v2, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 86
    new-instance v4, Landroid/widget/FrameLayout;

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v4, v6}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 87
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const v11, 0x4479c000    # 999.0f

    invoke-static {v6, v10, v11}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v6

    invoke-virtual {v4, v6}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 88
    const-string v6, "Search"

    invoke-virtual {v4, v6}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 89
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v10, v10, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const-string v12, "rf_search"

    const/high16 v13, 0x41a00000    # 20.0f

    invoke-static {v6, v12, v13, v10}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v6

    .line 90
    new-instance v10, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 91
    invoke-static {v12, v13}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    iget-object v14, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v14, v13}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v14

    invoke-direct {v10, v12, v14}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 92
    const/16 v12, 0x11

    iput v12, v10, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 93
    invoke-virtual {v4, v6, v10}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 94
    new-instance v6, Lcom/example/ui/m3/ExploreScreen$2;

    invoke-direct {v6, v0}, Lcom/example/ui/m3/ExploreScreen$2;-><init>(Lcom/example/ui/m3/ExploreScreen;)V

    invoke-virtual {v4, v6}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 100
    invoke-static {v4}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 101
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 102
    const/high16 v14, 0x42300000    # 44.0f

    invoke-static {v10, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v15, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v15, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v15

    invoke-direct {v6, v10, v15}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 101
    invoke-virtual {v2, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 104
    new-instance v4, Landroid/widget/FrameLayout;

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v4, v6}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 105
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v10, v11}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v6

    invoke-virtual {v4, v6}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 106
    const-string v6, "Settings"

    invoke-virtual {v4, v6}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 107
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v10, v10, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const-string v11, "rf_settings"

    invoke-static {v6, v11, v13, v10}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v6

    .line 108
    new-instance v10, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 109
    invoke-static {v11, v13}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    iget-object v15, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v15, v13}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    invoke-direct {v10, v11, v13}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 110
    iput v12, v10, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 111
    invoke-virtual {v4, v6, v10}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 112
    new-instance v6, Lcom/example/ui/m3/ExploreScreen$3;

    invoke-direct {v6, v0}, Lcom/example/ui/m3/ExploreScreen$3;-><init>(Lcom/example/ui/m3/ExploreScreen;)V

    invoke-virtual {v4, v6}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 118
    invoke-static {v4}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 119
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 120
    invoke-static {v10, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v11, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    invoke-direct {v6, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 121
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x41000000    # 8.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 122
    invoke-virtual {v2, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 123
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 125
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 126
    const/16 v4, 0x10

    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 127
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "BROWSE BY "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v6, " PANDALS"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v13, v4, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v14, 0x1

    const v15, 0x3e0f5c29    # 0.14f

    const/high16 v12, 0x41300000    # 11.0f

    invoke-static/range {v10 .. v15}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v4

    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v6, v7, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v2, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 131
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v13, v4, Lcom/example/ui/m3/Tokens;->outline:I

    const/4 v14, 0x0

    const v15, 0x3d23d70a    # 0.04f

    const-string v11, "Swipe"

    invoke-static/range {v10 .. v15}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 133
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v15, 0x40000000    # 2.0f

    const/high16 v16, 0x41000000    # 8.0f

    const/4 v11, -0x1

    const/4 v12, -0x2

    const/high16 v13, 0x40000000    # 2.0f

    const/high16 v14, 0x41c00000    # 24.0f

    invoke-static/range {v10 .. v16}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v1, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 136
    new-instance v2, Landroid/widget/HorizontalScrollView;

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v2, v4}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    .line 137
    invoke-virtual {v2, v7}, Landroid/widget/HorizontalScrollView;->setHorizontalScrollBarEnabled(Z)V

    .line 138
    invoke-virtual {v2, v7}, Landroid/widget/HorizontalScrollView;->setClipToPadding(Z)V

    .line 139
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-virtual {v2, v7, v7, v4, v7}, Landroid/widget/HorizontalScrollView;->setPadding(IIII)V

    .line 140
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v4, v7, v7, v7, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 141
    invoke-direct {v0}, Lcom/example/ui/m3/ExploreScreen;->buildFilters()V

    .line 142
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v4}, Landroid/widget/HorizontalScrollView;->addView(Landroid/view/View;)V

    .line 143
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/4 v15, 0x0

    const/high16 v16, 0x41800000    # 16.0f

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v1, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 146
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v4, v5, v7, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 149
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 150
    const/high16 v4, 0x42600000    # 56.0f

    invoke-static {v2, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v1, v2, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 151
    const/16 v2, 0x55

    iput v2, v1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 152
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40800000    # 4.0f

    invoke-static {v2, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 153
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 154
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    invoke-virtual {v2, v3, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 156
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 157
    iget-object v1, v0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    return-object v1
.end method

.method onBack()Z
    .registers 2

    .line 234
    iget v0, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 235
    :cond_6
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 236
    const/4 v0, 0x1

    return v0
.end method

.method showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V
    .registers 28

    .line 318
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    if-nez v1, :cond_7

    return-void

    .line 319
    :cond_7
    invoke-direct {v0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 320
    new-instance v2, Landroid/widget/ScrollView;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v2, v3}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 321
    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 322
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 323
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41c00000    # 24.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v4, v3, v3, v3, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 324
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v7, -0x1

    const/4 v8, -0x2

    invoke-direct {v5, v7, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v4, v5}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 327
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_3f

    .line 328
    const-string v7, "Kolkata"

    goto :goto_43

    :cond_3f
    invoke-virtual {v1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v7

    :goto_43
    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 327
    invoke-static {v5, v7, v9}, Lcom/example/ui/m3/M3;->overline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 329
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v5, v7, v9}, Lcom/example/ui/m3/M3;->headline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v5

    .line 330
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

    .line 333
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 334
    iget-boolean v7, v1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v7, :cond_7f

    .line 335
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v12, "Must visit"

    invoke-static {v7, v11, v12, v10, v9}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 337
    :cond_7f
    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    const-string v11, "m3_toilet"

    const/high16 v12, 0x41000000    # 8.0f

    if-lez v7, :cond_f4

    .line 338
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v7

    .line 339
    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v14, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v14, v14, Lcom/example/ui/m3/Tokens;->secondary:I

    const/high16 v15, 0x41600000    # 14.0f

    invoke-static {v13, v11, v15, v14}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v13

    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 340
    invoke-static {v3, v15}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v15}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-direct {v14, v3, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 339
    invoke-virtual {v7, v13, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 341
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

    .line 343
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v6, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 345
    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v14, 0x40a00000    # 5.0f

    invoke-static {v13, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    iput v13, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 346
    invoke-virtual {v7, v3, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 347
    const-string v3, "Nearby toilet available"

    invoke-virtual {v7, v3}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 348
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 350
    invoke-virtual {v5}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v6

    if-lez v6, :cond_f1

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iput v6, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 351
    :cond_f1
    invoke-virtual {v5, v7, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 353
    :cond_f4
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v3, v6}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_118

    .line 354
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 357
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iput v6, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 358
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v8, "Visited"

    invoke-static {v6, v7, v8, v10, v9}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v5, v6, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 360
    :cond_118
    invoke-virtual {v5}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v3

    if-lez v3, :cond_135

    .line 361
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

    .line 365
    :cond_135
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 366
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->tertiaryContainer:I

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x42000000    # 32.0f

    invoke-static {v5, v6, v7}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 367
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41c00000    # 24.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 368
    invoke-static {v8, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v9, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 367
    invoke-virtual {v3, v5, v7, v8, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 369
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

    .line 371
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->highlight:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_194

    .line 372
    const-string v6, "A must-see stop on your Kolkata pandal route."

    move-object/from16 v19, v6

    goto :goto_198

    .line 373
    :cond_194
    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->highlight:Ljava/lang/String;

    move-object/from16 v19, v6

    :goto_198
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->onTertiaryContainer:I

    .line 371
    const/high16 v20, 0x41900000    # 18.0f

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object/from16 v18, v5

    move/from16 v21, v6

    invoke-static/range {v18 .. v23}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v5

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 375
    const/16 v19, -0x1

    const/16 v20, -0x2

    const/16 v21, 0x0

    const/high16 v22, 0x41200000    # 10.0f

    const/16 v24, 0x0

    move-object/from16 v18, v6

    invoke-static/range {v18 .. v24}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    .line 371
    invoke-virtual {v3, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 377
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v22, 0x41c00000    # 24.0f

    move-object/from16 v18, v5

    invoke-static/range {v18 .. v24}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v4, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 380
    iget-object v3, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_1d6

    move v3, v10

    goto :goto_1d7

    :cond_1d6
    const/4 v3, 0x0

    .line 381
    :goto_1d7
    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_1e1

    move v5, v10

    goto :goto_1e2

    :cond_1e1
    const/4 v5, 0x0

    .line 382
    :goto_1e2
    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->food:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_1ed

    move/from16 v16, v10

    goto :goto_1ef

    :cond_1ed
    const/16 v16, 0x0

    .line 383
    :goto_1ef
    if-nez v3, :cond_1f5

    if-nez v5, :cond_1f5

    if-eqz v16, :cond_277

    .line 384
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

    .line 386
    const/16 v19, -0x1

    const/16 v20, -0x2

    const/16 v21, 0x0

    const/high16 v22, 0x41c00000    # 24.0f

    const/16 v23, 0x0

    const/high16 v24, 0x41000000    # 8.0f

    move-object/from16 v18, v7

    invoke-static/range {v18 .. v24}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    .line 384
    invoke-virtual {v4, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 389
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 390
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41c00000    # 24.0f

    invoke-static {v7, v8, v9}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v7

    invoke-virtual {v6, v7}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 391
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x40800000    # 4.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 392
    invoke-static {v13, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v13, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 391
    invoke-virtual {v6, v7, v8, v12, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 393
    if-eqz v3, :cond_260

    const-string v3, "Nearest metro"

    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    const-string v8, "rf_train"

    invoke-direct {v0, v6, v8, v3, v7}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 394
    :cond_260
    if-eqz v5, :cond_269

    const-string v3, "Toilets"

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-direct {v0, v6, v11, v3, v5}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 395
    :cond_269
    if-eqz v16, :cond_274

    const-string v3, "Food nearby"

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->food:Ljava/lang/String;

    const-string v7, "rf_heart"

    invoke-direct {v0, v6, v7, v3, v5}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 396
    :cond_274
    invoke-virtual {v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 399
    :cond_277
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    new-instance v3, Lcom/example/ui/m3/ExploreScreen$7;

    invoke-direct {v3, v0, v1}, Lcom/example/ui/m3/ExploreScreen$7;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;)V

    const-string v13, "Open in Maps"

    const-string v14, "rf_pin"

    const/4 v15, 0x0

    move-object/from16 v16, v3

    invoke-static/range {v11 .. v16}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v3

    .line 406
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 407
    const/high16 v6, 0x42400000    # 48.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    .line 406
    const/4 v12, -0x1

    const/4 v14, 0x0

    const/high16 v15, 0x41c00000    # 24.0f

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-static/range {v11 .. v17}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v4, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 409
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v3, v5}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    .line 410
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 411
    if-eqz v3, :cond_2b5

    const-string v5, "Mark as not visited"

    goto :goto_2b7

    :cond_2b5
    const-string v5, "Mark as visited"

    :goto_2b7
    move-object v13, v5

    .line 412
    if-eqz v3, :cond_2bd

    const-string v5, "rf_check"

    goto :goto_2bf

    :cond_2bd
    const-string v5, "rf_star"

    :goto_2bf
    move-object v14, v5

    new-instance v5, Lcom/example/ui/m3/ExploreScreen$8;

    move/from16 v7, p2

    invoke-direct {v5, v0, v1, v3, v7}, Lcom/example/ui/m3/ExploreScreen$8;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;ZZ)V

    .line 410
    const/4 v15, 0x1

    move-object/from16 v16, v5

    invoke-static/range {v11 .. v16}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    .line 424
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 425
    invoke-static {v3, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    .line 424
    const/4 v12, -0x1

    const/4 v14, 0x0

    const/high16 v15, 0x41000000    # 8.0f

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-static/range {v11 .. v17}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v4, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 427
    const-string v1, "Pandal details"

    invoke-direct {v0, v2, v1, v10}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 428
    return-void
.end method

.method showList(Ljava/lang/String;)V
    .registers 19

    .line 453
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-direct {v0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 455
    const-string v2, "MUST_VISIT"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    const-string v3, "VISITED"

    const/4 v4, 0x0

    if-eqz v2, :cond_33

    .line 456
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 457
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_1f
    :goto_1f
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_bd

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/example/ui/m3/Data$Pandal;

    iget-boolean v7, v6, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v7, :cond_1f

    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1f

    .line 458
    :cond_33
    const-string v2, "METRO_ROUTES"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v5, 0x1

    if-eqz v2, :cond_40

    .line 459
    invoke-direct {v0, v5, v4}, Lcom/example/ui/m3/ExploreScreen;->showRoutes(ZZ)V

    .line 460
    return-void

    .line 461
    :cond_40
    const-string v2, "TOILETS"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6d

    .line 462
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 463
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_55
    :goto_55
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_bd

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/example/ui/m3/Data$Pandal;

    iget-object v7, v6, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_55

    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_55

    .line 464
    :cond_6d
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9a

    .line 465
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 466
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_80
    :goto_80
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_bd

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/example/ui/m3/Data$Pandal;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v8, v6, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v7, v8}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_80

    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_80

    .line 467
    :cond_9a
    const-string v2, "ROUTES"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a6

    .line 468
    invoke-direct {v0, v4, v4}, Lcom/example/ui/m3/ExploreScreen;->showRoutes(ZZ)V

    .line 469
    return-void

    .line 470
    :cond_a6
    const-string v2, "TRAIN_ROUTES"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_b2

    .line 471
    invoke-direct {v0, v4, v5}, Lcom/example/ui/m3/ExploreScreen;->showRoutes(ZZ)V

    .line 472
    return-void

    .line 473
    :cond_b2
    if-nez v1, :cond_b9

    .line 474
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v2

    goto :goto_bd

    .line 476
    :cond_b9
    invoke-static {v1}, Lcom/example/ui/m3/Data;->forTrail(Ljava/lang/String;)Ljava/util/List;

    move-result-object v2

    .line 479
    :cond_bd
    :goto_bd
    new-instance v5, Landroid/widget/ScrollView;

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v5, v6}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 480
    invoke-virtual {v5, v4}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 481
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 482
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v8, 0x41c00000    # 24.0f

    invoke-static {v7, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    invoke-virtual {v6, v4, v4, v4, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 483
    new-instance v7, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v9, -0x1

    const/4 v10, -0x2

    invoke-direct {v7, v9, v10}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v6, v7}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 486
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v9

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v9, " pandals"

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v14, v7, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/high16 v13, 0x41480000    # 12.5f

    invoke-static/range {v11 .. v16}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v7

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 488
    const/4 v11, -0x2

    const/high16 v12, 0x40000000    # 2.0f

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/high16 v15, 0x41400000    # 12.0f

    invoke-static/range {v9 .. v15}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v9

    .line 486
    invoke-virtual {v6, v7, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 491
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_12e

    .line 492
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_127

    .line 493
    const-string v1, "No visits yet. Open a pandal and tap Mark as visited."

    goto :goto_129

    .line 494
    :cond_127
    const-string v1, "No pandals in this trail yet. Try another filter."

    .line 492
    :goto_129
    invoke-direct {v0, v6, v1}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    goto/16 :goto_213

    .line 496
    :cond_12e
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 497
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_137
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_168

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/example/ui/m3/Data$Pandal;

    .line 498
    iget-object v7, v3, Lcom/example/ui/m3/Data$Pandal;->zone:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_14e

    const-string v7, "Kolkata"

    goto :goto_150

    :cond_14e
    iget-object v7, v3, Lcom/example/ui/m3/Data$Pandal;->zone:Ljava/lang/String;

    .line 499
    :goto_150
    invoke-interface {v1, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_15e

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1, v7, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 500
    :cond_15e
    invoke-interface {v1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/List;

    invoke-interface {v7, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 501
    goto :goto_137

    .line 502
    :cond_168
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_170
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_213

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 503
    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v10

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v12, v3, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v13, 0x1

    const v14, 0x3df5c28f    # 0.12f

    const/high16 v11, 0x41300000    # 11.0f

    invoke-static/range {v9 .. v14}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v3

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 506
    const/4 v10, -0x1

    const/4 v11, -0x2

    const/high16 v12, 0x40000000    # 2.0f

    const/high16 v13, 0x41400000    # 12.0f

    const/4 v14, 0x0

    const/high16 v15, 0x41000000    # 8.0f

    invoke-static/range {v9 .. v15}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    .line 503
    invoke-virtual {v6, v3, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 509
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 510
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v9, v8}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v7

    invoke-virtual {v3, v7}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 511
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x40800000    # 4.0f

    invoke-static {v7, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x40000000    # 2.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 512
    invoke-static {v12, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    .line 511
    invoke-virtual {v3, v7, v10, v9, v11}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 513
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    .line 514
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v7

    const/16 v9, 0x3c

    invoke-static {v7, v9}, Ljava/lang/Math;->min(II)I

    move-result v7

    .line 515
    move v9, v4

    :goto_1eb
    if-ge v9, v7, :cond_20e

    .line 516
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/example/ui/m3/Data$Pandal;

    invoke-direct {v0, v10}, Lcom/example/ui/m3/ExploreScreen;->row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;

    move-result-object v10

    invoke-virtual {v3, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 517
    add-int/lit8 v10, v7, -0x1

    if-ge v9, v10, :cond_20b

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v12, 0x42800000    # 64.0f

    invoke-static {v10, v11, v12}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v10

    invoke-virtual {v3, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 515
    :cond_20b
    add-int/lit8 v9, v9, 0x1

    goto :goto_1eb

    .line 519
    :cond_20e
    invoke-virtual {v6, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 520
    goto/16 :goto_170

    .line 522
    :cond_213
    :goto_213
    const-string v1, "Explore"

    invoke-direct {v0, v5, v1, v4}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 523
    return-void
.end method

.method showRandom()V
    .registers 4

    .line 310
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 311
    invoke-static {}, Lcom/example/ui/m3/Data;->all()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 312
    invoke-static {}, Lcom/example/ui/m3/Data;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 313
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1a

    return-void

    .line 314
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

    .line 315
    return-void
.end method

.method showSearch()V
    .registers 14

    .line 246
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 247
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 248
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 249
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 250
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41c00000    # 24.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v2, v1, v1, v1, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 251
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    const/4 v6, -0x2

    invoke-direct {v3, v5, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 254
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 255
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v7, v4}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 256
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41600000    # 14.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41200000    # 10.0f

    invoke-static {v5, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v3, v4, v1, v5, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 257
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const-string v8, "rf_search"

    const/high16 v9, 0x41900000    # 18.0f

    invoke-static {v4, v8, v9, v5}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v4

    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 258
    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-direct {v5, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 257
    invoke-virtual {v3, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 259
    new-instance v4, Landroid/widget/EditText;

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v4, v5}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 260
    const-string v5, "Search by pandal or zone"

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setHint(Ljava/lang/CharSequence;)V

    .line 261
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->outline:I

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setHintTextColor(I)V

    .line 262
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSurface:I

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setTextColor(I)V

    .line 263
    const/high16 v5, 0x41800000    # 16.0f

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->fontScale()F

    move-result v8

    mul-float/2addr v8, v5

    invoke-virtual {v4, v8}, Landroid/widget/EditText;->setTextSize(F)V

    .line 264
    invoke-virtual {v4, v1}, Landroid/widget/EditText;->setBackgroundColor(I)V

    .line 265
    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setSingleLine(Z)V

    .line 266
    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setInputType(I)V

    .line 267
    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41400000    # 12.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 268
    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 267
    invoke-virtual {v4, v7, v8, v1, v9}, Landroid/widget/EditText;->setPadding(IIII)V

    .line 269
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-direct {v7, v1, v6, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v4, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 271
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 273
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 274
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

    .line 276
    new-instance v2, Lcom/example/ui/m3/ExploreScreen$5;

    invoke-direct {v2, p0, v1}, Lcom/example/ui/m3/ExploreScreen$5;-><init>(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;)V

    .line 294
    invoke-virtual {v4, v2}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 295
    const-string v1, "Search"

    invoke-direct {p0, v0, v1, v5}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 296
    invoke-virtual {v4}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-interface {v2, v0}, Landroid/text/TextWatcher;->afterTextChanged(Landroid/text/Editable;)V

    .line 297
    new-instance v0, Lcom/example/ui/m3/ExploreScreen$6;

    invoke-direct {v0, p0, v4}, Lcom/example/ui/m3/ExploreScreen$6;-><init>(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/EditText;)V

    const-wide/16 v1, 0xa0

    invoke-virtual {v4, v0, v1, v2}, Landroid/widget/EditText;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 307
    return-void
.end method

.method showTrail(Ljava/lang/String;)V
    .registers 2

    .line 240
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    .line 241
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->paintFilters()V

    .line 242
    invoke-virtual {p0, p1}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 243
    return-void
.end method
