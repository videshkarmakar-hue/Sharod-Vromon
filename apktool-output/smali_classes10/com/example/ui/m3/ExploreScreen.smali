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

.method private addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;)V
    .registers 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/LinearLayout;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/example/ui/m3/Data$Route;",
            ">;)V"
        }
    .end annotation

    .line 535
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-interface/range {p3 .. p3}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_b

    return-void

    .line 536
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

    .line 538
    const/4 v4, -0x1

    const/4 v5, -0x2

    const/high16 v6, 0x40000000    # 2.0f

    const/high16 v7, 0x41400000    # 12.0f

    const/4 v8, 0x0

    const/high16 v9, 0x41000000    # 8.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 536
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 541
    iget-object v2, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 542
    const/4 v3, 0x0

    move v4, v3

    :goto_39
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v5

    if-ge v4, v5, :cond_fe

    .line 543
    move-object/from16 v5, p3

    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/example/ui/m3/Data$Route;

    .line 544
    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v7}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v7

    .line 545
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41600000    # 14.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x41400000    # 12.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 546
    invoke-static {v12, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v13, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    .line 545
    invoke-virtual {v7, v8, v10, v12, v11}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 547
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v8}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 548
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v11, v6, Lcom/example/ui/m3/Data$Route;->title:Ljava/lang/String;

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v13, v12, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v14, 0x1

    const/4 v15, 0x0

    const/high16 v12, 0x41700000    # 15.0f

    invoke-static/range {v10 .. v15}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v10

    invoke-virtual {v8, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 550
    iget-object v10, v6, Lcom/example/ui/m3/Data$Route;->subtitle:Ljava/lang/String;

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_ae

    .line 551
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v12, v6, Lcom/example/ui/m3/Data$Route;->subtitle:Ljava/lang/String;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v14, v10, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/high16 v13, 0x41480000    # 12.5f

    invoke-static/range {v11 .. v16}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v10

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 553
    const/4 v12, -0x1

    const/4 v13, -0x2

    const/4 v14, 0x0

    const/high16 v15, 0x40000000    # 2.0f

    const/16 v17, 0x0

    invoke-static/range {v11 .. v17}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v11

    .line 551
    invoke-virtual {v8, v10, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 556
    :cond_ae
    new-instance v10, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v11, 0x3f800000    # 1.0f

    const/4 v12, -0x2

    invoke-direct {v10, v3, v12, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 558
    invoke-virtual {v7, v8, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 559
    iget-object v8, v6, Lcom/example/ui/m3/Data$Route;->count:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_e4

    .line 560
    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v8, v12, v12}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 563
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x41000000    # 8.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v8, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 564
    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v12, v6, Lcom/example/ui/m3/Data$Route;->count:Ljava/lang/String;

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v14, v6, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/high16 v13, 0x41480000    # 12.5f

    invoke-static/range {v11 .. v16}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v6

    invoke-virtual {v7, v6, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 567
    :cond_e4
    invoke-virtual {v2, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 568
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    if-ge v4, v6, :cond_fa

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v6, v7, v9}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v2, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 542
    :cond_fa
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_39

    .line 570
    :cond_fe
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 571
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

    .line 677
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 678
    invoke-static {}, Lcom/example/ui/m3/Data;->all()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 679
    invoke-static {}, Lcom/example/ui/m3/Data;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 680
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

    .line 636
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 637
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 638
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41c00000    # 24.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x42200000    # 40.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 639
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 638
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 640
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->outline:I

    const-string v3, "rf_search"

    const/high16 v4, 0x42080000    # 34.0f

    invoke-static {v1, v3, v4, v2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 641
    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 640
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 642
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

    .line 644
    const/4 v2, -0x2

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x41400000    # 12.0f

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 642
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 646
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 647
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

    .line 667
    :try_start_0
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const-string v1, "input_method"

    .line 668
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 669
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    move-result-object v1

    .line 670
    if-eqz v0, :cond_1e

    if-eqz v1, :cond_1e

    .line 671
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z
    :try_end_1c
    .catchall {:try_start_0 .. :try_end_1c} :catchall_1d

    goto :goto_1e

    .line 673
    :catchall_1d
    move-exception v0

    :cond_1e
    :goto_1e
    nop

    .line 674
    return-void
.end method

.method private info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 14

    .line 425
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {p2}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p2

    .line 426
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v1, 0x41600000    # 14.0f

    invoke-static {v0, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v0

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41400000    # 12.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 427
    invoke-static {v4, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    .line 426
    invoke-virtual {p2, v0, v2, v4, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 428
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 429
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v3, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v6, 0x1

    const v7, 0x3df5c28f    # 0.12f

    const/high16 v4, 0x41300000    # 11.0f

    move-object v3, p3

    invoke-static/range {v2 .. v7}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p3

    invoke-virtual {v0, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 431
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, p3, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/high16 v4, 0x41600000    # 14.0f

    move-object v3, p4

    invoke-static/range {v2 .. v7}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p3

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 433
    const/4 v3, -0x1

    const/4 v4, -0x2

    const/4 v5, 0x0

    const/high16 v6, 0x40800000    # 4.0f

    const/4 v8, 0x0

    invoke-static/range {v2 .. v8}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p4

    .line 431
    invoke-virtual {v0, p3, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 435
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p4, -0x2

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    invoke-direct {p3, v3, p4, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {p2, v0, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 437
    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 438
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {p2, p3, v1}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 439
    return-void
.end method

.method private openMaps(Ljava/lang/String;)V
    .registers 7

    .line 685
    const-string v0, "android.intent.action.VIEW"

    :try_start_2
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v2, Landroid/content/Intent;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "geo:0,0?q="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 686
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 685
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_27
    .catchall {:try_start_2 .. :try_end_27} :catchall_28

    .line 695
    goto :goto_5c

    .line 687
    :catchall_28
    move-exception v1

    .line 689
    :try_start_29
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v2, Landroid/content/Intent;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "https://www.google.com/maps/search/?api=1&query="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 691
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 690
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v2, v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 689
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_4e
    .catchall {:try_start_29 .. :try_end_4e} :catchall_4f

    .line 694
    goto :goto_5c

    .line 692
    :catchall_4f
    move-exception p1

    .line 693
    iget-object p1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const-string v0, "No maps app available"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 696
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

    .line 620
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 621
    const/4 v1, 0x0

    :goto_7
    if-ge v1, p3, :cond_2a

    .line 622
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/example/ui/m3/Data$Pandal;

    invoke-direct {p0, v2}, Lcom/example/ui/m3/ExploreScreen;->row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 623
    add-int/lit8 v2, p3, -0x1

    if-ge v1, v2, :cond_27

    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v4, 0x41600000    # 14.0f

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 621
    :cond_27
    add-int/lit8 v1, v1, 0x1

    goto :goto_7

    .line 625
    :cond_2a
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

    .line 627
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    if-le v0, p3, :cond_7e

    .line 628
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

    .line 630
    const/4 v1, -0x2

    const/4 v2, -0x2

    const/high16 v3, 0x40800000    # 4.0f

    const/high16 v4, 0x41000000    # 8.0f

    const/4 v5, 0x0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p3

    .line 628
    invoke-virtual {p1, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 633
    :cond_7e
    return-void
.end method

.method private row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;
    .registers 12

    .line 579
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 580
    const/16 v1, 0x10

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 581
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x42600000    # 56.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setMinimumHeight(I)V

    .line 582
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41600000    # 14.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 583
    invoke-static {v4, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    .line 582
    invoke-virtual {v0, v1, v3, v4, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 585
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 586
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, p1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v4, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/high16 v4, 0x41900000    # 18.0f

    invoke-static/range {v2 .. v7}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    .line 588
    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 589
    sget-object v3, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 590
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 591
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

    .line 593
    const/4 v4, -0x1

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/high16 v7, 0x40400000    # 3.0f

    const/4 v8, 0x0

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 591
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 595
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    invoke-direct {v2, v5, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 598
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v2, p1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v1, v2}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    .line 599
    if-eqz v1, :cond_a9

    iget-boolean v2, p1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v2, :cond_a9

    .line 600
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ", visited, must visit"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    goto :goto_e6

    .line 601
    :cond_a9
    if-eqz v1, :cond_c4

    .line 602
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ", visited"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    goto :goto_e6

    .line 603
    :cond_c4
    iget-boolean v1, p1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v1, :cond_e1

    .line 604
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ", must visit"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    goto :goto_e6

    .line 606
    :cond_e1
    iget-object v1, p1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 609
    :goto_e6
    new-instance v1, Lcom/example/ui/m3/ExploreScreen$9;

    invoke-direct {v1, p0, p1}, Lcom/example/ui/m3/ExploreScreen$9;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 615
    invoke-static {v0}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 616
    return-object v0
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

    .line 650
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 651
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 652
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->body:Landroid/widget/FrameLayout;

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 654
    iget-object v0, p0, Lcom/example/ui/m3/ExploreScreen;->heading:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 655
    iput p3, p0, Lcom/example/ui/m3/ExploreScreen;->depth:I

    .line 656
    iget-object p2, p0, Lcom/example/ui/m3/ExploreScreen;->fab:Landroid/view/View;

    if-nez p3, :cond_20

    const/4 p3, 0x0

    goto :goto_22

    :cond_20
    const/16 p3, 0x8

    :goto_22
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 657
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result p2

    if-nez p2, :cond_57

    .line 658
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 659
    iget-object p3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v0, 0x41000000    # 8.0f

    invoke-static {p3, v0}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p3

    int-to-float p3, p3

    invoke-virtual {p1, p3}, Landroid/view/View;->setTranslationY(F)V

    .line 660
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {p1, p3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 661
    const/16 p2, 0xdc

    invoke-static {p2}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result p2

    int-to-long p2, p2

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 663
    :cond_57
    return-void
.end method

.method private showRoutes(ZZ)V
    .registers 12

    .line 512
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 513
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 514
    iget-object v2, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 515
    iget-object v3, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41c00000    # 24.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v2, v1, v1, v1, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 516
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v4, -0x1

    const/4 v5, -0x2

    invoke-direct {v3, v4, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 518
    const-string v3, "Metro"

    if-nez p2, :cond_31

    .line 519
    invoke-static {}, Lcom/example/ui/m3/Data;->metro()Ljava/util/List;

    move-result-object v4

    invoke-direct {p0, v2, v3, v4}, Lcom/example/ui/m3/ExploreScreen;->addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;)V

    .line 521
    :cond_31
    const-string v4, "Local trains"

    if-nez p1, :cond_3c

    .line 522
    invoke-static {}, Lcom/example/ui/m3/Data;->trains()Ljava/util/List;

    move-result-object v5

    invoke-direct {p0, v2, v4, v5}, Lcom/example/ui/m3/ExploreScreen;->addRoutes(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/util/List;)V

    .line 524
    :cond_3c
    const/4 v5, 0x1

    if-eqz p1, :cond_4b

    invoke-static {}, Lcom/example/ui/m3/Data;->metro()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_4b

    move v6, v5

    goto :goto_4c

    :cond_4b
    move v6, v1

    .line 525
    :goto_4c
    if-eqz p2, :cond_59

    invoke-static {}, Lcom/example/ui/m3/Data;->trains()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_59

    goto :goto_5a

    :cond_59
    move v5, v1

    .line 526
    :goto_5a
    const-string v7, "Route information is unavailable right now."

    if-nez p1, :cond_78

    if-nez p2, :cond_78

    invoke-static {}, Lcom/example/ui/m3/Data;->metro()Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_78

    invoke-static {}, Lcom/example/ui/m3/Data;->trains()Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_78

    .line 527
    invoke-direct {p0, v2, v7}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    goto :goto_7f

    .line 528
    :cond_78
    if-nez v6, :cond_7c

    if-eqz v5, :cond_7f

    .line 529
    :cond_7c
    invoke-direct {p0, v2, v7}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 531
    :cond_7f
    :goto_7f
    if-eqz p1, :cond_82

    goto :goto_88

    :cond_82
    if-eqz p2, :cond_86

    move-object v3, v4

    goto :goto_88

    :cond_86
    const-string v3, "Metro & trains"

    :goto_88
    invoke-direct {p0, v0, v3, v1}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 532
    return-void
.end method

.method private trailTitle(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 699
    if-nez p1, :cond_5

    const-string p1, "Kolkata"

    return-object p1

    .line 700
    :cond_5
    const-string v0, "NORTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    const-string p1, "North Kolkata"

    return-object p1

    .line 701
    :cond_10
    const-string v0, "SOUTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    const-string p1, "South Kolkata"

    return-object p1

    .line 702
    :cond_1b
    const-string v0, "BONEDI_BARI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26

    const-string p1, "Bonedi Bari"

    return-object p1

    .line 703
    :cond_26
    const-string v0, "KALYANI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_31

    const-string p1, "Kalyani"

    return-object p1

    .line 704
    :cond_31
    const-string v0, "KOLKATA_THEME_2026"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3c

    const-string p1, "Theme 2026"

    return-object p1

    .line 705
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
    .registers 27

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

    const/4 v6, -0x1

    const/4 v7, -0x2

    invoke-direct {v5, v6, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v4, v5}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 327
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_3f

    .line 328
    const-string v6, "Kolkata"

    goto :goto_43

    :cond_3f
    invoke-virtual {v1}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v6

    :goto_43
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 327
    invoke-static {v5, v6, v8}, Lcom/example/ui/m3/M3;->overline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 329
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v5, v6, v8}, Lcom/example/ui/m3/M3;->headline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v5

    .line 330
    iget-object v8, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v9, -0x1

    const/4 v10, -0x2

    const/4 v11, 0x0

    const/high16 v12, 0x41000000    # 8.0f

    invoke-static/range {v8 .. v14}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v4, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 333
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 334
    iget-boolean v6, v1, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-eqz v6, :cond_7f

    .line 335
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v11, "Must visit"

    invoke-static {v6, v10, v11, v9, v8}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 337
    :cond_7f
    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    const/high16 v10, 0x41000000    # 8.0f

    const-string v11, "m3_toilet"

    if-lez v6, :cond_f4

    .line 338
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 339
    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v13, v13, Lcom/example/ui/m3/Tokens;->secondary:I

    const/high16 v14, 0x41600000    # 14.0f

    invoke-static {v12, v11, v14, v13}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v12

    new-instance v13, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v15, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 340
    invoke-static {v15, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v15

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-direct {v13, v15, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 339
    invoke-virtual {v6, v12, v13}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 341
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v12, v12, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-string v18, "Toilets nearby"

    const/high16 v19, 0x41480000    # 12.5f

    move-object/from16 v17, v3

    move/from16 v20, v12

    invoke-static/range {v17 .. v22}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v3

    .line 343
    new-instance v12, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v12, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 345
    iget-object v13, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v14, 0x40a00000    # 5.0f

    invoke-static {v13, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    iput v13, v12, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 346
    invoke-virtual {v6, v3, v12}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 347
    const-string v3, "Nearby toilet available"

    invoke-virtual {v6, v3}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 348
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 350
    invoke-virtual {v5}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v12

    if-lez v12, :cond_f1

    iget-object v12, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    iput v12, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 351
    :cond_f1
    invoke-virtual {v5, v6, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 353
    :cond_f4
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v3, v6}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_118

    .line 354
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 357
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iput v6, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 358
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v10, "Visited"

    invoke-static {v6, v7, v10, v9, v8}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v5, v6, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 360
    :cond_118
    invoke-virtual {v5}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v3

    if-lez v3, :cond_135

    .line 361
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v18, -0x2

    const/16 v19, -0x2

    const/16 v20, 0x0

    const/high16 v21, 0x41400000    # 12.0f

    move-object/from16 v17, v3

    invoke-static/range {v17 .. v23}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v4, v5, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 365
    :cond_135
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 366
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->trail:Ljava/lang/String;

    invoke-direct {v0, v6}, Lcom/example/ui/m3/ExploreScreen;->trailTitle(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/16 v21, 0x1

    const v22, 0x3e0f5c29    # 0.14f

    const/high16 v19, 0x41300000    # 11.0f

    move-object/from16 v17, v5

    move/from16 v20, v6

    invoke-static/range {v17 .. v22}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 368
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->highlight:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_168

    .line 369
    const-string v6, "A must-see stop on your Kolkata pandal route."

    move-object/from16 v18, v6

    goto :goto_16c

    .line 370
    :cond_168
    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->highlight:Ljava/lang/String;

    move-object/from16 v18, v6

    :goto_16c
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->onSurface:I

    .line 368
    const/high16 v19, 0x41900000    # 18.0f

    const/16 v21, 0x0

    const/16 v22, 0x0

    move-object/from16 v17, v5

    move/from16 v20, v6

    invoke-static/range {v17 .. v22}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v5

    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 372
    const/16 v18, -0x1

    const/16 v19, -0x2

    const/16 v20, 0x0

    const/high16 v21, 0x41000000    # 8.0f

    const/16 v23, 0x0

    move-object/from16 v17, v6

    invoke-static/range {v17 .. v23}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    .line 368
    invoke-virtual {v3, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 374
    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v21, 0x41c00000    # 24.0f

    move-object/from16 v17, v5

    invoke-static/range {v17 .. v23}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v4, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 377
    iget-object v3, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_1aa

    move v3, v9

    goto :goto_1ab

    :cond_1aa
    const/4 v3, 0x0

    .line 378
    :goto_1ab
    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_1b5

    move v5, v9

    goto :goto_1b6

    :cond_1b5
    const/4 v5, 0x0

    .line 379
    :goto_1b6
    iget-object v6, v1, Lcom/example/ui/m3/Data$Pandal;->food:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_1c1

    move/from16 v16, v9

    goto :goto_1c3

    :cond_1c1
    const/16 v16, 0x0

    .line 380
    :goto_1c3
    if-nez v3, :cond_1c9

    if-nez v5, :cond_1c9

    if-eqz v16, :cond_21f

    .line 381
    :cond_1c9
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/16 v21, 0x1

    const v22, 0x3e0f5c29    # 0.14f

    const-string v18, "GOOD TO KNOW"

    const/high16 v19, 0x41300000    # 11.0f

    move-object/from16 v17, v6

    move/from16 v20, v7

    invoke-static/range {v17 .. v22}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v6

    iget-object v7, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 383
    const/16 v18, -0x1

    const/16 v19, -0x2

    const/16 v20, 0x0

    const/high16 v21, 0x41c00000    # 24.0f

    const/16 v22, 0x0

    const/high16 v23, 0x41000000    # 8.0f

    move-object/from16 v17, v7

    invoke-static/range {v17 .. v23}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    .line 381
    invoke-virtual {v4, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 386
    iget-object v6, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 387
    if-eqz v3, :cond_208

    const-string v3, "Nearest metro"

    iget-object v7, v1, Lcom/example/ui/m3/Data$Pandal;->metro:Ljava/lang/String;

    const-string v8, "rf_train"

    invoke-direct {v0, v6, v8, v3, v7}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 388
    :cond_208
    if-eqz v5, :cond_211

    const-string v3, "Toilets"

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-direct {v0, v6, v11, v3, v5}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 389
    :cond_211
    if-eqz v16, :cond_21c

    const-string v3, "Food nearby"

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->food:Ljava/lang/String;

    const-string v7, "rf_heart"

    invoke-direct {v0, v6, v7, v3, v5}, Lcom/example/ui/m3/ExploreScreen;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 390
    :cond_21c
    invoke-virtual {v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 393
    :cond_21f
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    new-instance v15, Lcom/example/ui/m3/ExploreScreen$7;

    invoke-direct {v15, v0, v1}, Lcom/example/ui/m3/ExploreScreen$7;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;)V

    const-string v12, "Open in Maps"

    const-string v13, "rf_pin"

    const/4 v14, 0x0

    invoke-static/range {v10 .. v15}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v3

    .line 400
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 401
    const/high16 v6, 0x42400000    # 48.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    .line 400
    const/4 v11, -0x1

    const/4 v13, 0x0

    const/high16 v14, 0x41c00000    # 24.0f

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v4, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 403
    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v3, v5}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    .line 404
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v11, v0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 405
    if-eqz v3, :cond_25a

    const-string v5, "Mark as not visited"

    goto :goto_25c

    :cond_25a
    const-string v5, "Mark as visited"

    :goto_25c
    move-object v12, v5

    .line 406
    if-eqz v3, :cond_262

    const-string v5, "rf_check"

    goto :goto_264

    :cond_262
    const-string v5, "rf_star"

    :goto_264
    move-object v13, v5

    new-instance v15, Lcom/example/ui/m3/ExploreScreen$8;

    move/from16 v5, p2

    invoke-direct {v15, v0, v1, v3, v5}, Lcom/example/ui/m3/ExploreScreen$8;-><init>(Lcom/example/ui/m3/ExploreScreen;Lcom/example/ui/m3/Data$Pandal;ZZ)V

    .line 404
    const/4 v14, 0x1

    invoke-static/range {v10 .. v15}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    .line 418
    iget-object v10, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 419
    invoke-static {v3, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    .line 418
    const/4 v11, -0x1

    const/4 v13, 0x0

    const/high16 v14, 0x41000000    # 8.0f

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v4, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 421
    const-string v1, "Pandal details"

    invoke-direct {v0, v2, v1, v9}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 422
    return-void
.end method

.method showList(Ljava/lang/String;)V
    .registers 16

    .line 442
    invoke-direct {p0}, Lcom/example/ui/m3/ExploreScreen;->hideKeyboard()V

    .line 444
    const-string v0, "MUST_VISIT"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "VISITED"

    const/4 v2, 0x0

    if-eqz v0, :cond_2f

    .line 445
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 446
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1b
    :goto_1b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b9

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/example/ui/m3/Data$Pandal;

    iget-boolean v5, v4, Lcom/example/ui/m3/Data$Pandal;->mustVisit:Z

    if-eqz v5, :cond_1b

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1b

    .line 447
    :cond_2f
    const-string v0, "METRO_ROUTES"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x1

    if-eqz v0, :cond_3c

    .line 448
    invoke-direct {p0, v3, v2}, Lcom/example/ui/m3/ExploreScreen;->showRoutes(ZZ)V

    .line 449
    return-void

    .line 450
    :cond_3c
    const-string v0, "TOILETS"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_69

    .line 451
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 452
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_51
    :goto_51
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b9

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/example/ui/m3/Data$Pandal;

    iget-object v5, v4, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_51

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_51

    .line 453
    :cond_69
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_96

    .line 454
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 455
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_7c
    :goto_7c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b9

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/example/ui/m3/Data$Pandal;

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v6, v4, Lcom/example/ui/m3/Data$Pandal;->id:Ljava/lang/String;

    invoke-static {v5, v6}, Lcom/example/ui/m3/Visits;->is(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_7c

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_7c

    .line 456
    :cond_96
    const-string v0, "ROUTES"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a2

    .line 457
    invoke-direct {p0, v2, v2}, Lcom/example/ui/m3/ExploreScreen;->showRoutes(ZZ)V

    .line 458
    return-void

    .line 459
    :cond_a2
    const-string v0, "TRAIN_ROUTES"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_ae

    .line 460
    invoke-direct {p0, v2, v3}, Lcom/example/ui/m3/ExploreScreen;->showRoutes(ZZ)V

    .line 461
    return-void

    .line 462
    :cond_ae
    if-nez p1, :cond_b5

    .line 463
    invoke-static {}, Lcom/example/ui/m3/ExploreScreen;->allPandals()Ljava/util/List;

    move-result-object v0

    goto :goto_b9

    .line 465
    :cond_b5
    invoke-static {p1}, Lcom/example/ui/m3/Data;->forTrail(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    .line 468
    :cond_b9
    :goto_b9
    new-instance v3, Landroid/widget/ScrollView;

    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-direct {v3, v4}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 469
    invoke-virtual {v3, v2}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 470
    iget-object v4, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v4}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 471
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41c00000    # 24.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v4, v2, v2, v2, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 472
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v6, -0x1

    const/4 v7, -0x2

    invoke-direct {v5, v6, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, v4, v5}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 475
    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, " pandals"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v11, v5, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/high16 v10, 0x41480000    # 12.5f

    invoke-static/range {v8 .. v13}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v5

    iget-object v6, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 477
    const/4 v8, -0x2

    const/high16 v9, 0x40000000    # 2.0f

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/high16 v12, 0x41400000    # 12.0f

    invoke-static/range {v6 .. v12}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    .line 475
    invoke-virtual {v4, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 480
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_129

    .line 481
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_122

    .line 482
    const-string p1, "No visits yet. Open a pandal and tap Mark as visited."

    goto :goto_124

    .line 483
    :cond_122
    const-string p1, "No pandals in this trail yet. Try another filter."

    .line 481
    :goto_124
    invoke-direct {p0, v4, p1}, Lcom/example/ui/m3/ExploreScreen;->empty(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    goto/16 :goto_1e1

    .line 485
    :cond_129
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 486
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_132
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_163

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/example/ui/m3/Data$Pandal;

    .line 487
    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->zone:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_149

    const-string v5, "Kolkata"

    goto :goto_14b

    :cond_149
    iget-object v5, v1, Lcom/example/ui/m3/Data$Pandal;->zone:Ljava/lang/String;

    .line 488
    :goto_14b
    invoke-interface {p1, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_159

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 489
    :cond_159
    invoke-interface {p1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-interface {v5, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 490
    goto :goto_132

    .line 491
    :cond_163
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_16b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1e1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 492
    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v6

    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v1, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v9, 0x1

    const v10, 0x3df5c28f    # 0.12f

    const/high16 v7, 0x41300000    # 11.0f

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v1

    iget-object v5, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    .line 495
    const/4 v6, -0x1

    const/4 v7, -0x2

    const/high16 v8, 0x40000000    # 2.0f

    const/high16 v9, 0x41400000    # 12.0f

    const/4 v10, 0x0

    const/high16 v11, 0x41000000    # 8.0f

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 492
    invoke-virtual {v4, v1, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 498
    iget-object v1, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 499
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    .line 500
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v5

    const/16 v6, 0x3c

    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    move-result v5

    .line 501
    move v6, v2

    :goto_1ba
    if-ge v6, v5, :cond_1dd

    .line 502
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/example/ui/m3/Data$Pandal;

    invoke-direct {p0, v7}, Lcom/example/ui/m3/ExploreScreen;->row(Lcom/example/ui/m3/Data$Pandal;)Landroid/view/View;

    move-result-object v7

    invoke-virtual {v1, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 503
    add-int/lit8 v7, v5, -0x1

    if-ge v6, v7, :cond_1da

    iget-object v7, p0, Lcom/example/ui/m3/ExploreScreen;->activity:Landroid/app/Activity;

    iget-object v8, p0, Lcom/example/ui/m3/ExploreScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v9, 0x41600000    # 14.0f

    invoke-static {v7, v8, v9}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v7

    invoke-virtual {v1, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 501
    :cond_1da
    add-int/lit8 v6, v6, 0x1

    goto :goto_1ba

    .line 505
    :cond_1dd
    invoke-virtual {v4, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 506
    goto :goto_16b

    .line 508
    :cond_1e1
    :goto_1e1
    const-string p1, "Explore"

    invoke-direct {p0, v3, p1, v2}, Lcom/example/ui/m3/ExploreScreen;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 509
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
