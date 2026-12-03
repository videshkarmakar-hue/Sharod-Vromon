.class final Lcom/example/ui/m3/TripsScreen;
.super Ljava/lang/Object;
.source "TripsScreen.java"


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final host:Lcom/example/ui/m3/Shell$Host;

.field private final t:Lcom/example/ui/m3/Tokens;


# direct methods
.method constructor <init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V
    .registers 4

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    iput-object p1, p0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 24
    iput-object p2, p0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 25
    iput-object p3, p0, Lcom/example/ui/m3/TripsScreen;->host:Lcom/example/ui/m3/Shell$Host;

    .line 26
    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/m3/TripsScreen;)Lcom/example/ui/m3/Shell$Host;
    .registers 1

    .line 16
    iget-object p0, p0, Lcom/example/ui/m3/TripsScreen;->host:Lcom/example/ui/m3/Shell$Host;

    return-object p0
.end method

.method static synthetic access$100(Lcom/example/ui/m3/TripsScreen;)Landroid/app/Activity;
    .registers 1

    .line 16
    iget-object p0, p0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method private content()Landroid/view/View;
    .registers 26

    .line 46
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/Visits;->all(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    .line 47
    iget-object v2, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 49
    iget-object v3, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v4, Lcom/example/ui/m3/Tokens;->primary:I

    const/4 v7, 0x1

    const v8, 0x3e0f5c29    # 0.14f

    const-string v4, "YOUR JOURNEY"

    const/high16 v5, 0x41300000    # 11.0f

    invoke-static/range {v3 .. v8}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 51
    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v3, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v8, 0x1

    const v9, -0x43333333    # -0.025f

    const-string v5, "Every pandal\nyou\'ve seen."

    const/high16 v6, 0x42180000    # 38.0f

    invoke-static/range {v4 .. v9}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v3

    .line 53
    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v5, -0x40000000    # -2.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    int-to-float v4, v4

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-virtual {v3, v4, v5}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 54
    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v7, -0x1

    const/4 v8, -0x2

    const/4 v9, 0x0

    const/high16 v10, 0x41000000    # 8.0f

    invoke-static/range {v6 .. v12}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 57
    iget-object v3, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 58
    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v4, Lcom/example/ui/m3/Tokens;->secondaryContainer:I

    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x42000000    # 32.0f

    invoke-static {v4, v6, v7}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 59
    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41c00000    # 24.0f

    invoke-static {v4, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v9, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 60
    invoke-static {v9, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v10, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    .line 59
    invoke-virtual {v3, v4, v8, v9, v10}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 61
    iget-object v11, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v12

    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v14, v4, Lcom/example/ui/m3/Tokens;->onSecondaryContainer:I

    const/4 v15, 0x1

    const v16, -0x430a3d71    # -0.03f

    const/high16 v13, 0x42300000    # 44.0f

    invoke-static/range {v11 .. v16}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v4

    .line 63
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 64
    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    const/4 v9, 0x1

    if-ne v4, v9, :cond_ac

    const-string v4, "pandal visited"

    goto :goto_ae

    :cond_ac
    const-string v4, "pandals visited"

    :goto_ae
    move-object v9, v4

    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v11, v4, Lcom/example/ui/m3/Tokens;->onSecondaryContainer:I

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/high16 v10, 0x41700000    # 15.0f

    invoke-static/range {v8 .. v13}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v4

    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 67
    const/4 v9, -0x2

    const/4 v10, -0x2

    const/4 v11, 0x0

    const/high16 v12, 0x40000000    # 2.0f

    const/4 v14, 0x0

    invoke-static/range {v8 .. v14}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v8

    .line 64
    invoke-virtual {v3, v4, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 69
    iget-object v9, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/4 v15, 0x0

    const/4 v10, -0x1

    const/4 v11, -0x2

    const/4 v12, 0x0

    const/high16 v13, 0x41c00000    # 24.0f

    invoke-static/range {v9 .. v15}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 72
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v3

    const/high16 v4, 0x42400000    # 48.0f

    const/high16 v8, 0x41800000    # 16.0f

    if-eqz v3, :cond_194

    .line 73
    iget-object v1, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 74
    const/16 v3, 0x11

    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 75
    iget-object v3, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v6, 0x42080000    # 34.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v9, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 76
    invoke-static {v9, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v9, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v9, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 75
    invoke-virtual {v1, v3, v5, v8, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 77
    iget-object v3, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v5, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->outline:I

    const-string v6, "rf_pin"

    invoke-static {v3, v6, v7, v5}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v3

    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 78
    invoke-static {v6, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    invoke-direct {v5, v6, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 77
    invoke-virtual {v1, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 79
    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v11, v3, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v12, 0x1

    const/4 v13, 0x0

    const-string v9, "No visits yet"

    const/high16 v10, 0x41900000    # 18.0f

    invoke-static/range {v8 .. v13}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v3

    iget-object v5, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 81
    const/4 v6, -0x2

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41400000    # 12.0f

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 79
    invoke-virtual {v1, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 83
    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v9, v3, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v10, 0x0

    const-string v7, "Open any pandal and tap \"Mark as visited\" to build your trail."

    const/high16 v8, 0x41600000    # 14.0f

    invoke-static/range {v6 .. v11}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v3

    iget-object v5, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 87
    const/4 v6, -0x2

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x40c00000    # 6.0f

    const/4 v10, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 83
    invoke-virtual {v1, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 89
    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    new-instance v11, Lcom/example/ui/m3/TripsScreen$1;

    invoke-direct {v11, v0}, Lcom/example/ui/m3/TripsScreen$1;-><init>(Lcom/example/ui/m3/TripsScreen;)V

    const-string v8, "Browse pandals"

    const-string v9, "rf_compass"

    const/4 v10, 0x0

    invoke-static/range {v6 .. v11}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v3

    iget-object v5, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 96
    invoke-static {v6, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    .line 95
    const/4 v6, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41c00000    # 24.0f

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    .line 89
    invoke-virtual {v1, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 97
    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 98
    return-object v2

    .line 101
    :cond_194
    iget-object v3, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v9, "Visited pandals"

    const/4 v10, 0x0

    invoke-static {v3, v7, v9, v10, v10}, Lcom/example/ui/m3/M3;->sectionTitle(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v3

    iget-object v9, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 102
    const/4 v10, -0x1

    const/4 v11, -0x2

    const/4 v12, 0x0

    const/high16 v13, 0x41c00000    # 24.0f

    const/4 v14, 0x0

    const/high16 v15, 0x41000000    # 8.0f

    invoke-static/range {v9 .. v15}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    .line 101
    invoke-virtual {v2, v3, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 105
    iget-object v3, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 106
    iget-object v7, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v9, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v9, v6}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v7

    invoke-virtual {v3, v7}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 107
    iget-object v7, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x40800000    # 4.0f

    invoke-static {v7, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x40000000    # 2.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v12, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 108
    invoke-static {v12, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v12, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v12, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    .line 107
    invoke-virtual {v3, v7, v10, v9, v11}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 109
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v7

    const/16 v9, 0x50

    invoke-static {v7, v9}, Ljava/lang/Math;->min(II)I

    move-result v7

    .line 110
    const/4 v9, 0x0

    move v10, v9

    :goto_1ee
    const/4 v11, -0x2

    if-ge v10, v7, :cond_32b

    .line 111
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/example/ui/m3/Data$Pandal;

    .line 112
    iget-object v13, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v13}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v13

    .line 113
    iget-object v14, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v15, 0x41200000    # 10.0f

    invoke-static {v14, v15}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v14

    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41400000    # 12.0f

    invoke-static {v6, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 114
    invoke-static {v8, v15}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v15, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v15, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 113
    invoke-virtual {v13, v14, v6, v8, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 115
    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v8, Lcom/example/ui/m3/Tokens;->visited:I

    const/high16 v22, 0x41880000    # 17.0f

    const/high16 v23, 0x41400000    # 12.0f

    const-string v20, "rf_check"

    move-object/from16 v18, v4

    move-object/from16 v19, v6

    move/from16 v21, v8

    invoke-static/range {v18 .. v23}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 116
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 117
    const/high16 v14, 0x42280000    # 42.0f

    invoke-static {v8, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v15, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v15, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v14

    invoke-direct {v6, v8, v14}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 116
    invoke-virtual {v13, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 118
    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v4}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 119
    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v8, v12, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    iget-object v14, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v14, v14, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/16 v22, 0x1

    const/16 v23, 0x0

    const/high16 v20, 0x41700000    # 15.0f

    move-object/from16 v18, v6

    move-object/from16 v19, v8

    move/from16 v21, v14

    invoke-static/range {v18 .. v23}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v6

    invoke-virtual {v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 121
    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v12}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v19

    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v8, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/16 v22, 0x0

    const/high16 v20, 0x41480000    # 12.5f

    move-object/from16 v18, v6

    move/from16 v21, v8

    invoke-static/range {v18 .. v23}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v6

    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 123
    const/16 v19, -0x1

    const/16 v20, -0x2

    const/16 v21, 0x0

    const/high16 v22, 0x40000000    # 2.0f

    const/16 v24, 0x0

    move-object/from16 v18, v8

    invoke-static/range {v18 .. v24}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v8

    .line 121
    invoke-virtual {v4, v6, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 125
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v6, v9, v11, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 127
    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x41600000    # 14.0f

    invoke-static {v8, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iput v8, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 128
    invoke-virtual {v13, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 129
    iget-object v4, v12, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_2e1

    .line 130
    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->secondary:I

    const-string v8, "m3_toilet"

    const/high16 v11, 0x41700000    # 15.0f

    invoke-static {v4, v8, v11, v6}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v4

    .line 131
    const-string v6, "Nearby toilet"

    invoke-virtual {v4, v6}, Landroid/widget/ImageView;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 132
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 133
    invoke-static {v8, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v14, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v14, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    invoke-direct {v6, v8, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 134
    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v11, 0x41000000    # 8.0f

    invoke-static {v8, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iput v8, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 135
    invoke-virtual {v13, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 137
    :cond_2e1
    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->outline:I

    const-string v8, "rf_arrow_right"

    const/high16 v14, 0x41800000    # 16.0f

    invoke-static {v4, v8, v14, v6}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v4

    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 138
    invoke-static {v8, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v11, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v11, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    invoke-direct {v6, v8, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 137
    invoke-virtual {v13, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 139
    new-instance v4, Lcom/example/ui/m3/TripsScreen$2;

    invoke-direct {v4, v0, v12}, Lcom/example/ui/m3/TripsScreen$2;-><init>(Lcom/example/ui/m3/TripsScreen;Lcom/example/ui/m3/Data$Pandal;)V

    invoke-virtual {v13, v4}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 145
    invoke-static {v13}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 146
    invoke-virtual {v3, v13}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 147
    add-int/lit8 v4, v7, -0x1

    if-ge v10, v4, :cond_322

    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v8, 0x42800000    # 64.0f

    invoke-static {v4, v6, v8}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 110
    :cond_322
    add-int/lit8 v10, v10, 0x1

    move v8, v14

    const/high16 v4, 0x42400000    # 48.0f

    const/high16 v6, 0x41c00000    # 24.0f

    goto/16 :goto_1ee

    .line 149
    :cond_32b
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 151
    iget-object v1, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/TripsScreen;->t:Lcom/example/ui/m3/Tokens;

    new-instance v4, Lcom/example/ui/m3/TripsScreen$3;

    invoke-direct {v4, v0}, Lcom/example/ui/m3/TripsScreen$3;-><init>(Lcom/example/ui/m3/TripsScreen;)V

    const-string v19, "Clear visited"

    const-string v20, "rf_close"

    const/16 v21, 0x3

    move-object/from16 v17, v1

    move-object/from16 v18, v3

    move-object/from16 v22, v4

    invoke-static/range {v17 .. v22}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    .line 169
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 170
    const/high16 v5, 0x42400000    # 48.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v3, v11, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 171
    iget-object v4, v0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41c00000    # 24.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 172
    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 173
    return-object v2
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 7

    .line 29
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 30
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 31
    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setClipToPadding(Z)V

    .line 32
    iget-object v1, p0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 33
    iget-object v2, p0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    .line 34
    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/TripsScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    .line 33
    const/4 v5, 0x6

    invoke-virtual {v1, v2, v5, v4, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 35
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, -0x2

    invoke-direct {v2, v3, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 37
    invoke-direct {p0}, Lcom/example/ui/m3/TripsScreen;->content()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 38
    return-object v0
.end method

.method refresh()V
    .registers 1

    .line 43
    return-void
.end method
