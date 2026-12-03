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
    .registers 10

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

    const-string v0, "TOILETS"

    const-string v1, "m3_toilet"

    const-string v2, "Toilets"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v9

    filled-new-array/range {v3 .. v9}, [[Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V
    .registers 10

    .line 58
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 55
    const/4 v0, 0x0

    iput v0, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    .line 56
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    .line 59
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 60
    iput-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 61
    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->host:Lcom/example/ui/m3/Shell$Host;

    .line 62
    new-instance p3, Landroid/widget/FrameLayout;

    invoke-direct {p3, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    .line 63
    new-instance p3, Landroid/widget/FrameLayout;

    invoke-direct {p3, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    .line 64
    iget v3, p2, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v4, 0x1

    const v5, -0x435c28f6    # -0.02f

    const-string v1, "Explore"

    const/high16 v2, 0x41c00000    # 24.0f

    move-object v0, p1

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    .line 66
    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    .line 67
    new-instance p1, Lcom/example/ui/m3/ExploreScreen$1;

    invoke-direct {p1, p0}, Lcom/example/ui/m3/ExploreScreen$1;-><init>(Lcom/example/ui/m3/ExploreScreen;)V

    const-string p3, "m3_shuffle"

    invoke-static {v0, p2, p3, p1}, Lcom/example/ui/m3/M3;->fab(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    .line 73
    return-void
.end method

.method static synthetic access$002(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .line 35
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$100(Lcom/example/ui/m3/ExploreScreen;)V
    .registers 1

    .line 35
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->paintFilters()V

    return-void
.end method

.method static synthetic access$200(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 3

    .line 35
    invoke-direct {p0, p1, p2}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$300(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;Ljava/util/List;I)V
    .registers 4

    .line 35
    invoke-direct {p0, p1, p2, p3}, Lcom/example/ui/m3/ExploreScreen;->render(Landroid/widget/LinearLayout;Ljava/util/List;I)V

    return-void
.end method

.method static synthetic access$400(Lcom/example/ui/m3/ExploreScreen;)Landroid/app/Activity;
    .registers 1

    .line 35
    iget-object p0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$500(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)V
    .registers 2

    .line 35
    invoke-direct {p0, p1}, Lcom/example/ui/m3/ExploreScreen;->openMaps(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$600(Lcom/example/ui/m3/ExploreScreen;)Lcom/example/ui/m3/Shell$Host;
    .registers 1

    .line 35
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

    .line 524
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-interface/range {p3 .. p3}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_b

    return-void

    .line 525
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

    .line 527
    const/4 v4, -0x1

    const/4 v5, -0x2

    const/high16 v6, 0x40000000    # 2.0f

    const/high16 v7, 0x41400000    # 12.0f

    const/4 v8, 0x0

    const/high16 v9, 0x41000000    # 8.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 525
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 530
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 531
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41c00000    # 24.0f

    invoke-static {v3, v4, v5}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 532
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40800000    # 4.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 533
    invoke-static {v7, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 532
    invoke-virtual {v2, v3, v5, v4, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 534
    const/4 v3, 0x0

    move v4, v3

    :goto_65
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v5

    if-ge v4, v5, :cond_149

    .line 535
    move-object/from16 v5, p3

    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/example/ui/m3/Data$Route;

    .line 536
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v7

    .line 537
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41200000    # 10.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 538
    invoke-static {v11, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 537
    invoke-virtual {v7, v8, v10, v11, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 539
    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v16, 0x41880000    # 17.0f

    const/high16 v17, 0x41400000    # 12.0f

    move/from16 v15, p4

    move-object/from16 v14, p5

    invoke-static/range {v12 .. v17}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 540
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 541
    const/high16 v11, 0x42200000    # 40.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    invoke-direct {v9, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 540
    invoke-virtual {v7, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 542
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 543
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

    .line 545
    iget-object v9, v6, Lcom/example/ui/m3/Data$Route;->subtitle:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_fd

    .line 546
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

    .line 548
    const/4 v11, -0x1

    const/4 v12, -0x2

    const/4 v13, 0x0

    const/high16 v14, 0x40000000    # 2.0f

    const/16 v16, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v10

    .line 546
    invoke-virtual {v8, v9, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 551
    :cond_fd
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v10, -0x2

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-direct {v9, v3, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 553
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x41600000    # 14.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v9, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 554
    invoke-virtual {v7, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 555
    iget-object v8, v6, Lcom/example/ui/m3/Data$Route;->count:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_12d

    .line 556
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

    .line 559
    :cond_12d
    invoke-virtual {v2, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 560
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

    .line 534
    :cond_145
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_65

    .line 562
    :cond_149
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 563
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

    .line 671
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 672
    invoke-static {}, Lcom/example/ui/m3/Data;->all()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 673
    invoke-static {}, Lcom/example/ui/m3/Data;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 674
    return-object v0
.end method

.method private buildFilters()V
    .registers 14

    .line 141
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 142
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->selectedIndex()I

    move-result v0

    .line 143
    const/4 v1, 0x0

    move v2, v1

    :goto_b
    sget-object v3, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    array-length v3, v3

    if-ge v2, v3, :cond_130

    .line 144
    sget-object v3, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v3, v3, v2

    const/4 v4, 0x1

    aget-object v3, v3, v4

    .line 145
    if-ne v2, v0, :cond_1b

    move v9, v4

    goto :goto_1c

    :cond_1b
    move v9, v1

    .line 147
    :goto_1c
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v11

    .line 148
    const/16 v5, 0x11

    invoke-virtual {v11, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 149
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x42300000    # 44.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v11, v5}, Landroid/widget/LinearLayout;->setMinimumHeight(I)V

    .line 150
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41600000    # 14.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v12, 0x41000000    # 8.0f

    invoke-static {v6, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 151
    const/high16 v8, 0x41800000    # 16.0f

    invoke-static {v7, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    .line 150
    invoke-virtual {v11, v5, v6, v7, v10}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 153
    new-instance v5, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v5}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 154
    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    if-eqz v9, :cond_5f

    iget v6, v6, Lcom/example/ui/m3/Tokens;->primary:I

    goto :goto_61

    :cond_5f
    iget v6, v6, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    :goto_61
    invoke-virtual {v5, v6}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 155
    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/m3/M3;->pillPx(Landroid/content/Context;)I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v5, v6}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 156
    if-nez v9, :cond_7f

    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v6, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->outlineVariant:I

    invoke-virtual {v5, v6, v7}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 157
    :cond_7f
    new-instance v6, Landroid/graphics/drawable/RippleDrawable;

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->ripple:I

    .line 158
    invoke-static {v7}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v7

    const/4 v10, 0x0

    invoke-direct {v6, v7, v5, v10}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 157
    invoke-virtual {v11, v6}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 160
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    sget-object v6, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v6, v6, v2

    const/4 v7, 0x2

    aget-object v6, v6, v7

    .line 161
    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    if-eqz v9, :cond_a0

    iget v7, v7, Lcom/example/ui/m3/Tokens;->onPrimary:I

    goto :goto_a2

    :cond_a0
    iget v7, v7, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    .line 160
    :goto_a2
    invoke-static {v5, v6, v8, v7}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v5

    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 162
    invoke-static {v7, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    invoke-direct {v6, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 160
    invoke-virtual {v11, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 163
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    sget-object v6, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v6, v6, v2

    aget-object v6, v6, v1

    .line 164
    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    if-eqz v9, :cond_c9

    iget v7, v7, Lcom/example/ui/m3/Tokens;->onPrimary:I

    goto :goto_cb

    :cond_c9
    iget v7, v7, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    :goto_cb
    move v8, v7

    .line 165
    nop

    .line 163
    const/high16 v7, 0x41400000    # 12.0f

    const v10, 0x3c23d70a    # 0.01f

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v5

    .line 167
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v7, -0x2

    invoke-direct {v6, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 170
    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v10, 0x40e00000    # 7.0f

    invoke-static {v8, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iput v8, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 171
    invoke-virtual {v11, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 173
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

    .line 174
    invoke-virtual {v11, v4}, Landroid/widget/LinearLayout;->setClickable(Z)V

    .line 175
    new-instance v4, Lcom/example/ui/m3/ExploreScreen$3;

    invoke-direct {v4, p0, v3}, Lcom/example/ui/m3/ExploreScreen$3;-><init>(Lcom/example/ui/m3/ExploreScreen;Ljava/lang/String;)V

    invoke-virtual {v11, v4}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 187
    invoke-static {v11}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 189
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 192
    if-lez v2, :cond_127

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 193
    :cond_127
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v4, v11, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 143
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_b

    .line 195
    :cond_130
    return-void
.end method

.method private empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 14

    .line 630
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 631
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 632
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41c00000    # 24.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x42200000    # 40.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 633
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 632
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 634
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->outline:I

    const-string v3, "rf_search"

    const/high16 v4, 0x42080000    # 34.0f

    invoke-static {v1, v3, v4, v2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 635
    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 634
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 636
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

    .line 638
    const/4 v2, -0x2

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x41400000    # 12.0f

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 636
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 640
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 641
    return-void
.end method

.method private static eq(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 2

    .line 209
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

    .line 661
    :try_start_0
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const-string v1, "input_method"

    .line 662
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 663
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    move-result-object v1

    .line 664
    if-eqz v0, :cond_1e

    if-eqz v1, :cond_1e

    .line 665
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z
    :try_end_1c
    .catchall {:try_start_0 .. :try_end_1c} :catchall_1d

    goto :goto_1e

    .line 667
    :catchall_1d
    move-exception v0

    :cond_1e
    :goto_1e
    nop

    .line 668
    return-void
.end method

.method private info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 16

    .line 410
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 411
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 412
    invoke-static {v4, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    .line 411
    invoke-virtual {v0, v1, v3, v4, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 413
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v1, Lcom/example/ui/m3/Tokens;->secondary:I

    const/high16 v9, 0x41880000    # 17.0f

    const/high16 v10, 0x41400000    # 12.0f

    move-object v7, p2

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object p2

    .line 414
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 415
    const/high16 v3, 0x42200000    # 40.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 414
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 416
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {p2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p2

    .line 417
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

    .line 419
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

    .line 421
    const/4 v2, -0x1

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x40800000    # 4.0f

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p4

    .line 419
    invoke-virtual {p2, p3, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 423
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p4, -0x2

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x0

    invoke-direct {p3, v2, p4, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 425
    iget-object p4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v1, 0x41600000    # 14.0f

    invoke-static {p4, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p4

    iput p4, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 426
    invoke-virtual {v0, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 427
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 428
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 p4, 0x42780000    # 62.0f

    invoke-static {p2, p3, p4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 429
    return-void
.end method

.method private openMaps(Ljava/lang/String;)V
    .registers 7

    .line 679
    const-string v0, "android.intent.action.VIEW"

    :try_start_2
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v2, Landroid/content/Intent;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "geo:0,0?q="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 680
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 679
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_27
    .catchall {:try_start_2 .. :try_end_27} :catchall_28

    .line 689
    goto :goto_5c

    .line 681
    :catchall_28
    move-exception v1

    .line 683
    :try_start_29
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v2, Landroid/content/Intent;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "https://www.google.com/maps/search/?api=1&query="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 685
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 684
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v2, v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 683
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_4e
    .catchall {:try_start_29 .. :try_end_4e} :catchall_4f

    .line 688
    goto :goto_5c

    .line 686
    :catchall_4f
    move-exception p1

    .line 687
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const-string v0, "No maps app available"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 690
    :goto_5c
    return-void
.end method

.method private paintFilters()V
    .registers 1

    .line 198
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->buildFilters()V

    .line 199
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

    .line 611
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 612
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v1, v1, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 613
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x40800000    # 4.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40000000    # 2.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 614
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 613
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 615
    const/4 v1, 0x0

    :goto_35
    if-ge v1, p3, :cond_58

    .line 616
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/m3/Data$Pandal;

    invoke-direct {p0, v2}, Lcom/example/ui/m3/ExploreScreen;->row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 617
    add-int/lit8 v2, p3, -0x1

    if-ge v1, v2, :cond_55

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v4, 0x42800000    # 64.0f

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 615
    :cond_55
    add-int/lit8 v1, v1, 0x1

    goto :goto_35

    .line 619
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

    .line 621
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    if-le v0, p3, :cond_ac

    .line 622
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

    .line 624
    const/4 v1, -0x2

    const/4 v2, -0x2

    const/high16 v3, 0x40800000    # 4.0f

    const/high16 v4, 0x41000000    # 8.0f

    const/4 v5, 0x0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p3

    .line 622
    invoke-virtual {p1, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 627
    :cond_ac
    return-void
.end method

.method private row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;
    .registers 12

    .line 566
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 567
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41400000    # 12.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 568
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 567
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 569
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    .line 570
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

    .line 571
    :goto_43
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 572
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

    .line 571
    :goto_57
    const/high16 v7, 0x41880000    # 17.0f

    const/high16 v8, 0x41400000    # 12.0f

    invoke-static/range {v3 .. v8}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 574
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 575
    const/high16 v4, 0x42280000    # 42.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 574
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 576
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 577
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, p1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v4, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/high16 v4, 0x41700000    # 15.0f

    invoke-static/range {v2 .. v7}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    .line 579
    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 580
    sget-object v3, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 581
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 582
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

    .line 584
    const/4 v4, -0x1

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/high16 v7, 0x40400000    # 3.0f

    const/4 v8, 0x0

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 582
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 586
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    invoke-direct {v2, v5, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 588
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41600000    # 14.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 589
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 590
    iget-object v1, p1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_107

    .line 591
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->secondary:I

    const-string v3, "m3_toilet"

    const/high16 v4, 0x41700000    # 15.0f

    invoke-static {v1, v3, v4, v2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    .line 592
    const-string v2, "Nearby toilet"

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 593
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 594
    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 595
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41000000    # 8.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 596
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 598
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

    .line 599
    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 598
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 600
    new-instance v1, Lcom/example/ui/m3/ExploreScreen$8;

    invoke-direct {v1, p0, p1}, Lcom/example/ui/m3/ExploreScreen$8;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 606
    invoke-static {v0}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 607
    return-object v0
.end method

.method private selectedIndex()I
    .registers 5

    .line 202
    const/4 v0, 0x0

    move v1, v0

    :goto_2
    sget-object v2, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    array-length v2, v2

    if-ge v1, v2, :cond_1a

    .line 203
    sget-object v2, Lcom/example/ui/m3/ExploreScreen;->FILTERS:[[Ljava/lang/String;

    aget-object v2, v2, v1

    const/4 v3, 0x1

    aget-object v2, v2, v3

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    invoke-static {v2, v3}, Lcom/example/ui/m3/ExploreScreen;->eq(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_17

    return v1

    .line 202
    :cond_17
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 205
    :cond_1a
    return v0
.end method

.method private setBody(Landroid/view/View;Ljava/lang/String;I)V
    .registers 7

    .line 644
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 645
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 646
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 648
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 649
    iput p3, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    .line 650
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    if-nez p3, :cond_20

    const/4 p3, 0x0

    goto :goto_22

    :cond_20
    const/16 p3, 0x8

    :goto_22
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 651
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result p2

    if-nez p2, :cond_57

    .line 652
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 653
    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v0, 0x41000000    # 8.0f

    invoke-static {p3, v0}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p3

    int-to-float p3, p3

    invoke-virtual {p1, p3}, Landroid/view/View;->setTranslationY(F)V

    .line 654
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {p1, p3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 655
    const/16 p2, 0xdc

    invoke-static {p2}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result p2

    int-to-long p2, p2

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 657
    :cond_57
    return-void
.end method

.method private showRoutes(ZZ)V
    .registers 12

    .line 500
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 501
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 502
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 503
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-virtual {v4, v1, v1, v1, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 504
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v5, -0x2

    invoke-direct {v2, v3, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v4, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 506
    if-nez p2, :cond_39

    .line 507
    invoke-static {}, Lcom/example/ui/m3/Data;->metro()Ljava/util/List;

    move-result-object v6

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->primary:I

    const-string v8, "rf_train"

    const-string v5, "Metro"

    move-object v3, p0

    invoke-direct/range {v3 .. v8}, Lcom/example/ui/m3/ExploreScreen;->addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V

    goto :goto_3a

    .line 506
    :cond_39
    move-object v3, p0

    .line 509
    :goto_3a
    if-nez p1, :cond_4b

    .line 510
    invoke-static {}, Lcom/example/ui/m3/Data;->trains()Ljava/util/List;

    move-result-object v6

    iget-object v2, v3, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->secondary:I

    const-string v8, "rf_train"

    const-string v5, "Local trains"

    invoke-direct/range {v3 .. v8}, Lcom/example/ui/m3/ExploreScreen;->addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V

    .line 512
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

    .line 513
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

    .line 514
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

    .line 515
    invoke-direct {p0, v4, v6}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    goto :goto_8e

    .line 516
    :cond_87
    if-nez v5, :cond_8b

    if-eqz v2, :cond_8e

    .line 517
    :cond_8b
    invoke-direct {p0, v4, v6}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 519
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

    .line 520
    return-void
.end method

.method private trailTitle(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 693
    if-nez p1, :cond_5

    const-string p1, "Kolkata"

    return-object p1

    .line 694
    :cond_5
    const-string v0, "NORTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    const-string p1, "North Kolkata"

    return-object p1

    .line 695
    :cond_10
    const-string v0, "SOUTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    const-string p1, "South Kolkata"

    return-object p1

    .line 696
    :cond_1b
    const-string v0, "BONEDI_BARI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26

    const-string p1, "Bonedi Bari"

    return-object p1

    .line 697
    :cond_26
    const-string v0, "KALYANI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_31

    const-string p1, "Kalyani"

    return-object p1

    .line 698
    :cond_31
    const-string v0, "KOLKATA_THEME_2026"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3c

    const-string p1, "Theme 2026"

    return-object p1

    .line 699
    :cond_3c
    const-string p1, "Durga Puja"

    return-object p1
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 18

    .line 76
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 77
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 78
    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    .line 77
    const/4 v6, 0x6

    invoke-virtual {v1, v2, v6, v4, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 79
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    invoke-direct {v4, v5, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v1, v4}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 82
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 83
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v7, 0x0

    const/4 v8, -0x2

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-direct {v6, v7, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v2, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 85
    new-instance v4, Landroid/widget/FrameLayout;

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v4, v6}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 86
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const v11, 0x4479c000    # 999.0f

    invoke-static {v6, v10, v11}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v6

    invoke-virtual {v4, v6}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 87
    const-string v6, "Search"

    invoke-virtual {v4, v6}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 88
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v10, v10, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const-string v11, "rf_search"

    const/high16 v12, 0x41a00000    # 20.0f

    invoke-static {v6, v11, v12, v10}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v6

    .line 89
    new-instance v10, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 90
    invoke-static {v11, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v13, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    invoke-direct {v10, v11, v12}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 91
    const/16 v11, 0x11

    iput v11, v10, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 92
    invoke-virtual {v4, v6, v10}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 93
    new-instance v6, Lcom/example/ui/m3/ExploreScreen$2;

    invoke-direct {v6, v0}, Lcom/example/ui/m3/ExploreScreen$2;-><init>(Lcom/example/ui/m3/ExploreScreen;)V

    invoke-virtual {v4, v6}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 99
    invoke-static {v4}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 100
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 101
    const/high16 v11, 0x42300000    # 44.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    invoke-direct {v6, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 100
    invoke-virtual {v2, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 102
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 104
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 105
    const/16 v4, 0x10

    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 106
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

    .line 110
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v13, v4, Lcom/example/ui/m3/Tokens;->outline:I

    const/4 v14, 0x0

    const v15, 0x3d23d70a    # 0.04f

    const-string v11, "Swipe"

    invoke-static/range {v10 .. v15}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 112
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

    .line 115
    new-instance v2, Landroid/widget/HorizontalScrollView;

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v2, v4}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    .line 116
    invoke-virtual {v2, v7}, Landroid/widget/HorizontalScrollView;->setHorizontalScrollBarEnabled(Z)V

    .line 117
    invoke-virtual {v2, v7}, Landroid/widget/HorizontalScrollView;->setClipToPadding(Z)V

    .line 118
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v2, v7, v7, v3, v7}, Landroid/widget/HorizontalScrollView;->setPadding(IIII)V

    .line 119
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v3, v7, v7, v7, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 120
    invoke-direct {v0}, Lcom/example/ui/m3/ExploreScreen;->buildFilters()V

    .line 121
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->filterStrip:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v3}, Landroid/widget/HorizontalScrollView;->addView(Landroid/view/View;)V

    .line 122
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/4 v15, 0x0

    const/high16 v16, 0x41800000    # 16.0f

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 125
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v5, v7, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 128
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 129
    const/high16 v3, 0x42600000    # 56.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-direct {v1, v2, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 130
    const/16 v2, 0x55

    iput v2, v1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 131
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x40800000    # 4.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 132
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x42e80000    # 116.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 133
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    invoke-virtual {v2, v3, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 135
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 136
    iget-object v1, v0, Lcom/example/ui/m3/ExploreScreen;->root:Landroid/widget/FrameLayout;

    return-object v1
.end method

.method onBack()Z
    .registers 2

    .line 213
    iget v0, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 214
    :cond_6
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 215
    const/4 v0, 0x1

    return v0
.end method

.method showDetail(Lcom/example/ui/m3/Data$Pandal;Z)V
    .registers 28

    .line 297
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    if-nez v1, :cond_7

    return-void

    .line 298
    :cond_7
    invoke-direct {v0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 299
    new-instance v2, Landroid/widget/ScrollView;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v2, v3}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 300
    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 301
    iget-object v4, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 302
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41c00000    # 24.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v4, v3, v3, v3, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 303
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v7, -0x1

    const/4 v8, -0x2

    invoke-direct {v5, v7, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v4, v5}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 306
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_3f

    .line 307
    const-string v7, "Kolkata"

    goto :goto_43

    :cond_3f
    invoke-virtual {v1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v7

    :goto_43
    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 306
    invoke-static {v5, v7, v9}, Lcom/example/ui/m3/M3;->overline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 308
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v5, v7, v9}, Lcom/example/ui/m3/M3;->headline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v5

    .line 309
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

    .line 312
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 313
    iget-boolean v7, v1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v7, :cond_7f

    .line 314
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v12, "Must visit"

    invoke-static {v7, v11, v12, v10, v9}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 316
    :cond_7f
    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    const-string v11, "m3_toilet"

    const/high16 v12, 0x41000000    # 8.0f

    if-lez v7, :cond_f4

    .line 317
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v7

    .line 318
    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v14, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v14, v14, Lcom/example/ui/m3/Tokens;->secondary:I

    const/high16 v15, 0x41600000    # 14.0f

    invoke-static {v13, v11, v15, v14}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v13

    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 319
    invoke-static {v3, v15}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v15}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-direct {v14, v3, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 318
    invoke-virtual {v7, v13, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 320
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

    .line 322
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v6, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 324
    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v14, 0x40a00000    # 5.0f

    invoke-static {v13, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    iput v13, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 325
    invoke-virtual {v7, v3, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 326
    const-string v3, "Nearby toilet available"

    invoke-virtual {v7, v3}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 327
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 329
    invoke-virtual {v5}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v6

    if-lez v6, :cond_f1

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iput v6, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 330
    :cond_f1
    invoke-virtual {v5, v7, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 332
    :cond_f4
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v3, v6}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_118

    .line 333
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 336
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iput v6, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 337
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v8, "Visited"

    invoke-static {v6, v7, v8, v10, v9}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v5, v6, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 339
    :cond_118
    invoke-virtual {v5}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v3

    if-lez v3, :cond_135

    .line 340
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

    .line 344
    :cond_135
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 345
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->tertiaryContainer:I

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x42000000    # 32.0f

    invoke-static {v5, v6, v7}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 346
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41c00000    # 24.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 347
    invoke-static {v8, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v9, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v9, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 346
    invoke-virtual {v3, v5, v7, v8, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 348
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

    .line 350
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->highlight:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_194

    .line 351
    const-string v6, "A must-see stop on your Kolkata pandal route."

    move-object/from16 v19, v6

    goto :goto_198

    .line 352
    :cond_194
    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->highlight:Ljava/lang/String;

    move-object/from16 v19, v6

    :goto_198
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->onTertiaryContainer:I

    .line 350
    const/high16 v20, 0x41900000    # 18.0f

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object/from16 v18, v5

    move/from16 v21, v6

    invoke-static/range {v18 .. v23}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v5

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 354
    const/16 v19, -0x1

    const/16 v20, -0x2

    const/16 v21, 0x0

    const/high16 v22, 0x41200000    # 10.0f

    const/16 v24, 0x0

    move-object/from16 v18, v6

    invoke-static/range {v18 .. v24}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    .line 350
    invoke-virtual {v3, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 356
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v22, 0x41c00000    # 24.0f

    move-object/from16 v18, v5

    invoke-static/range {v18 .. v24}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v4, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 359
    iget-object v3, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_1d6

    move v3, v10

    goto :goto_1d7

    :cond_1d6
    const/4 v3, 0x0

    .line 360
    :goto_1d7
    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_1e1

    move v5, v10

    goto :goto_1e2

    :cond_1e1
    const/4 v5, 0x0

    .line 361
    :goto_1e2
    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->food:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_1ed

    move/from16 v16, v10

    goto :goto_1ef

    :cond_1ed
    const/16 v16, 0x0

    .line 362
    :goto_1ef
    if-nez v3, :cond_1f5

    if-nez v5, :cond_1f5

    if-eqz v16, :cond_277

    .line 363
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

    .line 365
    const/16 v19, -0x1

    const/16 v20, -0x2

    const/16 v21, 0x0

    const/high16 v22, 0x41c00000    # 24.0f

    const/16 v23, 0x0

    const/high16 v24, 0x41000000    # 8.0f

    move-object/from16 v18, v7

    invoke-static/range {v18 .. v24}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    .line 363
    invoke-virtual {v4, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 368
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 369
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41c00000    # 24.0f

    invoke-static {v7, v8, v9}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v7

    invoke-virtual {v6, v7}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 370
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x40800000    # 4.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 371
    invoke-static {v13, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v13, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 370
    invoke-virtual {v6, v7, v8, v12, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 372
    if-eqz v3, :cond_260

    const-string v3, "Nearest metro"

    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    const-string v8, "rf_train"

    invoke-direct {v0, v6, v8, v3, v7}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 373
    :cond_260
    if-eqz v5, :cond_269

    const-string v3, "Toilets"

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-direct {v0, v6, v11, v3, v5}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 374
    :cond_269
    if-eqz v16, :cond_274

    const-string v3, "Food nearby"

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->food:Ljava/lang/String;

    const-string v7, "rf_heart"

    invoke-direct {v0, v6, v7, v3, v5}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 375
    :cond_274
    invoke-virtual {v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 378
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

    .line 385
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 386
    const/high16 v6, 0x42400000    # 48.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    .line 385
    const/4 v12, -0x1

    const/4 v14, 0x0

    const/high16 v15, 0x41c00000    # 24.0f

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-static/range {v11 .. v17}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v4, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 388
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v3, v5}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    .line 389
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 390
    if-eqz v3, :cond_2b5

    const-string v5, "Mark as not visited"

    goto :goto_2b7

    :cond_2b5
    const-string v5, "Mark as visited"

    :goto_2b7
    move-object v13, v5

    .line 391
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

    .line 389
    const/4 v15, 0x1

    move-object/from16 v16, v5

    invoke-static/range {v11 .. v16}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    .line 403
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 404
    invoke-static {v3, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    .line 403
    const/4 v12, -0x1

    const/4 v14, 0x0

    const/high16 v15, 0x41000000    # 8.0f

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-static/range {v11 .. v17}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v4, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 406
    const-string v1, "Pandal details"

    invoke-direct {v0, v2, v1, v10}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 407
    return-void
.end method

.method showList(Ljava/lang/String;)V
    .registers 15

    .line 432
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 434
    const-string v0, "MUST_VISIT"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2d

    .line 435
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 436
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_19
    :goto_19
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/m3/Data$Pandal;

    iget-boolean v3, v2, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v3, :cond_19

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_19

    .line 437
    :cond_2d
    const-string v0, "METRO_ROUTES"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_3a

    .line 438
    invoke-direct {p0, v2, v1}, Lcom/example/ui/m3/ExploreScreen;->showRoutes(ZZ)V

    .line 439
    return-void

    .line 440
    :cond_3a
    const-string v0, "TOILETS"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_67

    .line 441
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 442
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4f
    :goto_4f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/m3/Data$Pandal;

    iget-object v3, v2, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_4f

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4f

    .line 443
    :cond_67
    const-string v0, "ROUTES"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_73

    .line 444
    invoke-direct {p0, v1, v1}, Lcom/example/ui/m3/ExploreScreen;->showRoutes(ZZ)V

    .line 445
    return-void

    .line 446
    :cond_73
    const-string v0, "TRAIN_ROUTES"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7f

    .line 447
    invoke-direct {p0, v1, v2}, Lcom/example/ui/m3/ExploreScreen;->showRoutes(ZZ)V

    .line 448
    return-void

    .line 449
    :cond_7f
    if-nez p1, :cond_86

    .line 450
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object p1

    goto :goto_8a

    .line 452
    :cond_86
    invoke-static {p1}, Lcom/example/ui/m3/Data;->forTrail(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    .line 455
    :cond_8a
    :goto_8a
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v2}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 456
    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 457
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 458
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41c00000    # 24.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v2, v1, v1, v1, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 459
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    const/4 v6, -0x2

    invoke-direct {v3, v5, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 462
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

    .line 464
    const/4 v7, -0x2

    const/high16 v8, 0x40000000    # 2.0f

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/high16 v11, 0x41400000    # 12.0f

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 462
    invoke-virtual {v2, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 467
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_f1

    .line 468
    const-string p1, "No pandals in this trail yet. Try another filter."

    invoke-direct {p0, v2, p1}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    goto/16 :goto_1d4

    .line 470
    :cond_f1
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 471
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_fa
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_12b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/example/ui/m3/Data$Pandal;

    .line 472
    iget-object v6, v5, Lcom/example/ui/m3/Data$Pandal;->zone:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_111

    const-string v6, "Kolkata"

    goto :goto_113

    :cond_111
    iget-object v6, v5, Lcom/example/ui/m3/Data$Pandal;->zone:Ljava/lang/String;

    .line 473
    :goto_113
    invoke-interface {v3, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_121

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 474
    :cond_121
    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    invoke-interface {v6, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 475
    goto :goto_fa

    .line 476
    :cond_12b
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_133
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1d4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 477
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

    .line 480
    const/4 v7, -0x1

    const/4 v8, -0x2

    const/high16 v9, 0x40000000    # 2.0f

    const/high16 v10, 0x41400000    # 12.0f

    const/4 v11, 0x0

    const/high16 v12, 0x41000000    # 8.0f

    invoke-static/range {v6 .. v12}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    .line 477
    invoke-virtual {v2, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 483
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 484
    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v7, v4}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 485
    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x40800000    # 4.0f

    invoke-static {v6, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 486
    invoke-static {v10, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 485
    invoke-virtual {v5, v6, v8, v7, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 487
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    .line 488
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v6

    const/16 v7, 0x3c

    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    move-result v6

    .line 489
    move v7, v1

    :goto_1ac
    if-ge v7, v6, :cond_1cf

    .line 490
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/example/ui/m3/Data$Pandal;

    invoke-direct {p0, v8}, Lcom/example/ui/m3/ExploreScreen;->row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 491
    add-int/lit8 v8, v6, -0x1

    if-ge v7, v8, :cond_1cc

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v9, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v10, 0x42800000    # 64.0f

    invoke-static {v8, v9, v10}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 489
    :cond_1cc
    add-int/lit8 v7, v7, 0x1

    goto :goto_1ac

    .line 493
    :cond_1cf
    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 494
    goto/16 :goto_133

    .line 496
    :cond_1d4
    :goto_1d4
    const-string p1, "Explore"

    invoke-direct {p0, v0, p1, v1}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 497
    return-void
.end method

.method showRandom()V
    .registers 4

    .line 289
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 290
    invoke-static {}, Lcom/example/ui/m3/Data;->all()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 291
    invoke-static {}, Lcom/example/ui/m3/Data;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 292
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1a

    return-void

    .line 293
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

    .line 294
    return-void
.end method

.method showSearch()V
    .registers 14

    .line 225
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 226
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 227
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 228
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 229
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41c00000    # 24.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v2, v1, v1, v1, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 230
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    const/4 v6, -0x2

    invoke-direct {v3, v5, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 233
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 234
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v7, v4}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 235
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41600000    # 14.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41200000    # 10.0f

    invoke-static {v5, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v3, v4, v1, v5, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 236
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const-string v8, "rf_search"

    const/high16 v9, 0x41900000    # 18.0f

    invoke-static {v4, v8, v9, v5}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v4

    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 237
    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-direct {v5, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 236
    invoke-virtual {v3, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 238
    new-instance v4, Landroid/widget/EditText;

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v4, v5}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 239
    const-string v5, "Search by pandal or zone"

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setHint(Ljava/lang/CharSequence;)V

    .line 240
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->outline:I

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setHintTextColor(I)V

    .line 241
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSurface:I

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setTextColor(I)V

    .line 242
    const/high16 v5, 0x41800000    # 16.0f

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->fontScale()F

    move-result v8

    mul-float/2addr v8, v5

    invoke-virtual {v4, v8}, Landroid/widget/EditText;->setTextSize(F)V

    .line 243
    invoke-virtual {v4, v1}, Landroid/widget/EditText;->setBackgroundColor(I)V

    .line 244
    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setSingleLine(Z)V

    .line 245
    invoke-virtual {v4, v5}, Landroid/widget/EditText;->setInputType(I)V

    .line 246
    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41400000    # 12.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 247
    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 246
    invoke-virtual {v4, v7, v8, v1, v9}, Landroid/widget/EditText;->setPadding(IIII)V

    .line 248
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-direct {v7, v1, v6, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v4, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 250
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 252
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 253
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

    .line 255
    new-instance v2, Lcom/example/ui/m3/ExploreScreen$4;

    invoke-direct {v2, p0, v1}, Lcom/example/ui/m3/ExploreScreen$4;-><init>(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/LinearLayout;)V

    .line 273
    invoke-virtual {v4, v2}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 274
    const-string v1, "Search"

    invoke-direct {p0, v0, v1, v5}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 275
    invoke-virtual {v4}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-interface {v2, v0}, Landroid/text/TextWatcher;->afterTextChanged(Landroid/text/Editable;)V

    .line 276
    new-instance v0, Lcom/example/ui/m3/ExploreScreen$5;

    invoke-direct {v0, p0, v4}, Lcom/example/ui/m3/ExploreScreen$5;-><init>(Lcom/example/ui/m3/ExploreScreen;Landroid/widget/EditText;)V

    const-wide/16 v1, 0xa0

    invoke-virtual {v4, v0, v1, v2}, Landroid/widget/EditText;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 286
    return-void
.end method

.method showTrail(Ljava/lang/String;)V
    .registers 2

    .line 219
    iput-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->trail:Ljava/lang/String;

    .line 220
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->paintFilters()V

    .line 221
    invoke-virtual {p0, p1}, Lcom/example/ui/m3/ExploreScreen;->showList(Ljava/lang/String;)V

    .line 222
    return-void
.end method
