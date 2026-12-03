.class final Lcom/example/ui/m3/SettingsScreen;
.super Ljava/lang/Object;
.source "SettingsScreen.java"


# static fields
.field private static final PREFS:Ljava/lang/String; = "pandal_prefs"


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final host:Lcom/example/ui/m3/Shell$Host;

.field private final t:Lcom/example/ui/m3/Tokens;


# direct methods
.method constructor <init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V
    .registers 4

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    iput-object p1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 28
    iput-object p2, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 29
    iput-object p3, p0, Lcom/example/ui/m3/SettingsScreen;->host:Lcom/example/ui/m3/Shell$Host;

    .line 30
    return-void
.end method

.method private about()Landroid/view/View;
    .registers 10

    .line 257
    invoke-direct {p0}, Lcom/example/ui/m3/SettingsScreen;->group()Landroid/widget/LinearLayout;

    move-result-object v0

    .line 258
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v1, Lcom/example/ui/m3/Tokens;->secondary:I

    new-instance v7, Lcom/example/ui/m3/SettingsScreen$12;

    invoke-direct {v7, p0}, Lcom/example/ui/m3/SettingsScreen$12;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    const-string v3, "rf_info"

    const-string v5, "About the app"

    const/4 v6, 0x0

    move-object v2, p0

    invoke-direct/range {v2 .. v7}, Lcom/example/ui/m3/SettingsScreen;->actionRow(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 268
    iget-object v1, v2, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v3, v2, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v8, 0x42780000    # 62.0f

    invoke-static {v1, v3, v8}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 269
    iget-object v1, v2, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v1, Lcom/example/ui/m3/Tokens;->tertiary:I

    new-instance v7, Lcom/example/ui/m3/SettingsScreen$13;

    invoke-direct {v7, p0}, Lcom/example/ui/m3/SettingsScreen$13;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    const-string v3, "rf_pencil"

    const-string v5, "Developer credits"

    const-string v6, "Biography"

    invoke-direct/range {v2 .. v7}, Lcom/example/ui/m3/SettingsScreen;->actionRow(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 276
    iget-object v1, v2, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v3, v2, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v1, v3, v8}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 277
    iget-object v1, v2, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v1, Lcom/example/ui/m3/Tokens;->primary:I

    new-instance v7, Lcom/example/ui/m3/SettingsScreen$14;

    invoke-direct {v7, p0}, Lcom/example/ui/m3/SettingsScreen$14;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    const-string v3, "rf_external"

    const-string v5, "Open full guide"

    const-string v6, "Maps and all trails"

    invoke-direct/range {v2 .. v7}, Lcom/example/ui/m3/SettingsScreen;->actionRow(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 291
    return-object v0
.end method

.method static synthetic access$000(Lcom/example/ui/m3/SettingsScreen;)Lcom/example/ui/m3/Shell$Host;
    .registers 1

    .line 18
    iget-object p0, p0, Lcom/example/ui/m3/SettingsScreen;->host:Lcom/example/ui/m3/Shell$Host;

    return-object p0
.end method

.method static synthetic access$100(Lcom/example/ui/m3/SettingsScreen;)Landroid/app/Activity;
    .registers 1

    .line 18
    iget-object p0, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$200(Lcom/example/ui/m3/SettingsScreen;)Lcom/example/ui/m3/Tokens;
    .registers 1

    .line 18
    iget-object p0, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    return-object p0
.end method

.method static synthetic access$300(Lcom/example/ui/m3/SettingsScreen;)Landroid/content/SharedPreferences;
    .registers 1

    .line 18
    invoke-direct {p0}, Lcom/example/ui/m3/SettingsScreen;->prefs()Landroid/content/SharedPreferences;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$400(Lcom/example/ui/m3/SettingsScreen;Ljava/lang/String;Ljava/lang/String;)V
    .registers 3

    .line 18
    invoke-direct {p0, p1, p2}, Lcom/example/ui/m3/SettingsScreen;->message(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$500(Lcom/example/ui/m3/SettingsScreen;)V
    .registers 1

    .line 18
    invoke-direct {p0}, Lcom/example/ui/m3/SettingsScreen;->clearCache()V

    return-void
.end method

.method private actionRow(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 19

    .line 309
    move-object/from16 v0, p5

    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 310
    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41800000    # 16.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41400000    # 12.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 311
    invoke-static {v6, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v7, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v7, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    .line 310
    invoke-virtual {v1, v2, v4, v6, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 312
    iget-object v7, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v8, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v11, 0x41900000    # 18.0f

    const/high16 v12, 0x41400000    # 12.0f

    move-object v9, p1

    move v10, p2

    invoke-static/range {v7 .. v12}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object p1

    .line 313
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 314
    const/high16 v4, 0x42200000    # 40.0f

    invoke-static {v2, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {p2, v2, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 313
    invoke-virtual {v1, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 315
    iget-object v5, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object p1, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, p1, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v9, 0x1

    const/4 v10, 0x0

    const/high16 v7, 0x41700000    # 15.0f

    move-object/from16 v6, p3

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p1

    .line 317
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    invoke-direct {p2, v5, v2, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 319
    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41600000    # 14.0f

    invoke-static {v2, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, p2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 320
    invoke-virtual {v1, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 321
    if-eqz p4, :cond_8c

    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_8c

    .line 322
    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object p1, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, p1, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/high16 v6, 0x41480000    # 12.5f

    move-object/from16 v5, p4

    invoke-static/range {v4 .. v9}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 325
    :cond_8c
    iget-object p1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object p2, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget p2, p2, Lcom/example/ui/m3/Tokens;->outline:I

    const-string v2, "rf_arrow_right"

    invoke-static {p1, v2, v3, p2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object p1

    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 326
    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-direct {p2, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 325
    invoke-virtual {v1, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 327
    if-eqz v0, :cond_b4

    .line 328
    invoke-virtual {v1, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 329
    invoke-static {v1}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 331
    :cond_b4
    return-object v1
.end method

.method private appearance()Landroid/view/View;
    .registers 25

    .line 124
    move-object/from16 v0, p0

    invoke-direct {v0}, Lcom/example/ui/m3/SettingsScreen;->group()Landroid/widget/LinearLayout;

    move-result-object v1

    .line 125
    iget-object v2, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v4, v0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v4, Lcom/example/ui/m3/Tokens;->primary:I

    iget-object v4, v0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-boolean v8, v4, Lcom/example/ui/m3/Tokens;->dark:Z

    new-instance v9, Lcom/example/ui/m3/SettingsScreen$3;

    invoke-direct {v9, v0}, Lcom/example/ui/m3/SettingsScreen$3;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    const-string v4, "rf_moon"

    const-string v6, "Dark theme"

    const-string v7, "Use the dark colour scheme"

    invoke-static/range {v2 .. v9}, Lcom/example/ui/m3/M3;->switchRow(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 133
    iget-object v2, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v4, 0x42780000    # 62.0f

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 135
    invoke-direct {v0}, Lcom/example/ui/m3/SettingsScreen;->prefs()Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v3, "corner_radius"

    const/16 v5, 0x64

    invoke-interface {v2, v3, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2

    .line 136
    iget-object v3, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 137
    iget-object v6, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41800000    # 16.0f

    invoke-static {v6, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v8, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41400000    # 12.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 138
    invoke-static {v10, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 137
    invoke-virtual {v3, v6, v8, v7, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 139
    iget-object v10, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v13, v6, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v14, 0x1

    const/4 v15, 0x0

    const-string v11, "Corner style"

    const/high16 v12, 0x41700000    # 15.0f

    invoke-static/range {v10 .. v15}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v6

    invoke-virtual {v3, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 141
    iget-object v6, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 142
    const-string v7, "Default"

    const-string v8, "Expressive"

    const-string v9, "Compact"

    filled-new-array {v9, v7, v8}, [Ljava/lang/String;

    move-result-object v7

    .line 143
    const/16 v8, 0x46

    const/16 v9, 0x8c

    filled-new-array {v8, v5, v9}, [I

    move-result-object v8

    .line 144
    const/4 v10, 0x0

    :goto_8e
    const/4 v11, 0x3

    if-ge v10, v11, :cond_c4

    .line 145
    aget v11, v8, v10

    .line 146
    new-instance v12, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v13, -0x2

    invoke-direct {v12, v13, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 149
    if-lez v10, :cond_a5

    iget-object v13, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v14, 0x41000000    # 8.0f

    invoke-static {v13, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    iput v13, v12, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 150
    :cond_a5
    iget-object v13, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v14, v0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    aget-object v15, v7, v10

    if-ne v2, v11, :cond_b2

    const/16 v16, 0x1

    move/from16 v9, v16

    goto :goto_b3

    :cond_b2
    const/4 v9, 0x0

    :goto_b3
    new-instance v5, Lcom/example/ui/m3/SettingsScreen$4;

    invoke-direct {v5, v0, v11}, Lcom/example/ui/m3/SettingsScreen$4;-><init>(Lcom/example/ui/m3/SettingsScreen;I)V

    invoke-static {v13, v14, v15, v9, v5}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v5

    invoke-virtual {v6, v5, v12}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 144
    add-int/lit8 v10, v10, 0x1

    const/16 v5, 0x64

    goto :goto_8e

    .line 159
    :cond_c4
    iget-object v2, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v18, -0x1

    const/16 v19, -0x2

    const/16 v20, 0x0

    const/high16 v21, 0x41400000    # 12.0f

    move-object/from16 v17, v2

    invoke-static/range {v17 .. v23}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v3, v6, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 161
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 162
    iget-object v2, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 164
    invoke-direct {v0}, Lcom/example/ui/m3/SettingsScreen;->prefs()Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v3, "font_scale"

    const/16 v5, 0x64

    invoke-interface {v2, v3, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v9

    .line 165
    iget-object v6, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    new-instance v12, Lcom/example/ui/m3/SettingsScreen$5;

    invoke-direct {v12, v0}, Lcom/example/ui/m3/SettingsScreen$5;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    const-string v8, "Text size"

    const/16 v10, 0x50

    const/16 v11, 0x8c

    invoke-static/range {v6 .. v12}, Lcom/example/ui/m3/M3;->sliderRow(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IIILandroid/widget/SeekBar$OnSeekBarChangeListener;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 179
    iget-object v2, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 180
    iget-object v3, v0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v4, v0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v2, v0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v2, Lcom/example/ui/m3/Tokens;->tertiary:I

    .line 182
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result v9

    new-instance v10, Lcom/example/ui/m3/SettingsScreen$6;

    invoke-direct {v10, v0}, Lcom/example/ui/m3/SettingsScreen$6;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    .line 180
    const-string v5, "rf_info"

    const-string v7, "Reduce motion"

    const-string v8, "Use immediate transitions"

    invoke-static/range {v3 .. v10}, Lcom/example/ui/m3/M3;->switchRow(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 191
    return-object v1
.end method

.method private clearCache()V
    .registers 7

    .line 350
    :try_start_0
    iget-object v0, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v0

    .line 351
    new-instance v1, Ljava/io/File;

    const-string v2, "updates"

    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-direct {p0, v1}, Lcom/example/ui/m3/SettingsScreen;->delete(Ljava/io/File;)V

    .line 352
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    .line 353
    if-eqz v0, :cond_37

    .line 354
    array-length v1, v0

    const/4 v2, 0x0

    :goto_18
    if-ge v2, v1, :cond_37

    aget-object v3, v0, v2

    .line 355
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v4

    .line 356
    const-string v5, ".apk"

    invoke-virtual {v4, v5}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_30

    const-string v5, "update"

    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_33

    :cond_30
    invoke-direct {p0, v3}, Lcom/example/ui/m3/SettingsScreen;->delete(Ljava/io/File;)V
    :try_end_33
    .catchall {:try_start_0 .. :try_end_33} :catchall_36

    .line 354
    :cond_33
    add-int/lit8 v2, v2, 0x1

    goto :goto_18

    .line 359
    :catchall_36
    move-exception v0

    :cond_37
    nop

    .line 360
    return-void
.end method

.method private creditCard()Landroid/view/View;
    .registers 12

    .line 82
    iget-object v0, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 83
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v1, v1, Lcom/example/ui/m3/Tokens;->primaryContainer:I

    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x42000000    # 32.0f

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 84
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41800000    # 16.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 85
    invoke-static {v4, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    .line 84
    invoke-virtual {v0, v1, v3, v4, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 87
    new-instance v1, Landroid/widget/ImageView;

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-direct {v1, v3}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 88
    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const-string v4, "developer_profile"

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->iconId(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    .line 89
    if-eqz v3, :cond_46

    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 90
    :cond_46
    sget-object v3, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 91
    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->surface:I

    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41c00000    # 24.0f

    invoke-static {v3, v4, v5}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 92
    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setClipToOutline(Z)V

    .line 93
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 94
    const/high16 v5, 0x42580000    # 54.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-direct {v3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 93
    invoke-virtual {v0, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 96
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 97
    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v4, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    const/4 v7, 0x1

    const v8, 0x3e0f5c29    # 0.14f

    const-string v4, "DEVELOPER CREDITS"

    const/high16 v5, 0x41300000    # 11.0f

    invoke-static/range {v3 .. v8}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 99
    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v3, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    const/4 v8, 0x1

    const/4 v9, 0x0

    const-string v5, "Videsh Karmakar"

    const/high16 v6, 0x41900000    # 18.0f

    invoke-static/range {v4 .. v9}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v3

    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 101
    const/4 v5, -0x2

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/high16 v8, 0x40800000    # 4.0f

    const/4 v10, 0x0

    invoke-static/range {v4 .. v10}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    .line 99
    invoke-virtual {v1, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 103
    iget-object v5, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v4, Lcom/example/ui/m3/Tokens;->primaryContainer:I

    iget-object v6, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    .line 104
    const v7, 0x3e23d70a    # 0.16f

    invoke-virtual {v3, v4, v6, v7}, Lcom/example/ui/m3/Tokens;->blend(IIF)I

    move-result v8

    .line 103
    const-string v6, "Developer \u00b7 UI/UX Designer"

    const/high16 v7, 0x41480000    # 12.5f

    const/4 v9, 0x0

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v3

    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 106
    const/4 v5, -0x2

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/high16 v8, 0x40000000    # 2.0f

    const/4 v9, 0x0

    invoke-static/range {v4 .. v10}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    .line 103
    invoke-virtual {v1, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 108
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x2

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    invoke-direct {v3, v6, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 110
    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 111
    invoke-virtual {v0, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 113
    new-instance v1, Lcom/example/ui/m3/SettingsScreen$2;

    invoke-direct {v1, p0}, Lcom/example/ui/m3/SettingsScreen$2;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 119
    invoke-static {v0}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 120
    return-object v0
.end method

.method private data()Landroid/view/View;
    .registers 9

    .line 231
    invoke-direct {p0}, Lcom/example/ui/m3/SettingsScreen;->group()Landroid/widget/LinearLayout;

    move-result-object v0

    .line 232
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v1, Lcom/example/ui/m3/Tokens;->primary:I

    new-instance v7, Lcom/example/ui/m3/SettingsScreen$10;

    invoke-direct {v7, p0}, Lcom/example/ui/m3/SettingsScreen$10;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    const-string v3, "rf_download"

    const-string v5, "Check for updates"

    const-string v6, "Manual check"

    move-object v2, p0

    invoke-direct/range {v2 .. v7}, Lcom/example/ui/m3/SettingsScreen;->actionRow(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 244
    iget-object v1, v2, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v3, v2, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v4, 0x42780000    # 62.0f

    invoke-static {v1, v3, v4}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 245
    iget-object v1, v2, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v1, Lcom/example/ui/m3/Tokens;->secondary:I

    new-instance v7, Lcom/example/ui/m3/SettingsScreen$11;

    invoke-direct {v7, p0}, Lcom/example/ui/m3/SettingsScreen$11;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    const-string v3, "rf_storage"

    const-string v5, "Clear cache"

    const-string v6, "Remove temporary update files"

    invoke-direct/range {v2 .. v7}, Lcom/example/ui/m3/SettingsScreen;->actionRow(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 253
    return-object v0
.end method

.method private delete(Ljava/io/File;)V
    .registers 6

    .line 363
    if-eqz p1, :cond_25

    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_9

    goto :goto_25

    .line 364
    :cond_9
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_21

    .line 365
    invoke-virtual {p1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    .line 366
    if-eqz v0, :cond_21

    array-length v1, v0

    const/4 v2, 0x0

    :goto_17
    if-ge v2, v1, :cond_21

    aget-object v3, v0, v2

    invoke-direct {p0, v3}, Lcom/example/ui/m3/SettingsScreen;->delete(Ljava/io/File;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_17

    .line 368
    :cond_21
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 369
    return-void

    .line 363
    :cond_25
    :goto_25
    return-void
.end method

.method private feedback()Landroid/view/View;
    .registers 13

    .line 195
    invoke-direct {p0}, Lcom/example/ui/m3/SettingsScreen;->group()Landroid/widget/LinearLayout;

    move-result-object v0

    .line 196
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v3, Lcom/example/ui/m3/Tokens;->secondary:I

    .line 198
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->haptics()Z

    move-result v7

    new-instance v8, Lcom/example/ui/m3/SettingsScreen$7;

    invoke-direct {v8, p0}, Lcom/example/ui/m3/SettingsScreen$7;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    .line 196
    const-string v3, "rf_check"

    const-string v5, "Haptic feedback"

    const-string v6, "A small vibration on taps"

    invoke-static/range {v1 .. v8}, Lcom/example/ui/m3/M3;->switchRow(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 205
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v3, 0x42780000    # 62.0f

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 206
    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v5, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v1, Lcom/example/ui/m3/Tokens;->primary:I

    .line 208
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->showImages()Z

    move-result v10

    new-instance v11, Lcom/example/ui/m3/SettingsScreen$8;

    invoke-direct {v11, p0}, Lcom/example/ui/m3/SettingsScreen$8;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    .line 206
    const-string v6, "rf_grid"

    const-string v8, "Show images"

    const-string v9, "Artwork on featured cards"

    invoke-static/range {v4 .. v11}, Lcom/example/ui/m3/M3;->switchRow(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 216
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 217
    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v1, Lcom/example/ui/m3/Tokens;->tertiary:I

    .line 219
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->showBadges()Z

    move-result v8

    new-instance v9, Lcom/example/ui/m3/SettingsScreen$9;

    invoke-direct {v9, p0}, Lcom/example/ui/m3/SettingsScreen$9;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    .line 217
    const-string v4, "rf_star"

    const-string v6, "Show badges"

    const-string v7, "Must-visit and visited markers"

    invoke-static/range {v2 .. v9}, Lcom/example/ui/m3/M3;->switchRow(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 227
    return-object v0
.end method

.method private group()Landroid/widget/LinearLayout;
    .registers 7

    .line 300
    iget-object v0, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 301
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v1, v1, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 302
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x40c00000    # 6.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40800000    # 4.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 303
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 302
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 304
    return-object v0
.end method

.method private label(Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 9

    .line 295
    iget-object v0, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-virtual {p2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v1

    iget-object p2, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v3, p2, Lcom/example/ui/m3/Tokens;->primary:I

    const/4 v4, 0x1

    const v5, 0x3e0f5c29    # 0.14f

    const/high16 v2, 0x41300000    # 11.0f

    invoke-static/range {v0 .. v5}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 297
    return-void
.end method

.method private message(Ljava/lang/String;Ljava/lang/String;)V
    .registers 5

    .line 373
    :try_start_0
    new-instance v0, Landroid/app/AlertDialog$Builder;

    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, p1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    const-string p2, "OK"

    .line 374
    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;
    :try_end_19
    .catchall {:try_start_0 .. :try_end_19} :catchall_1a

    goto :goto_1b

    .line 375
    :catchall_1a
    move-exception p1

    :goto_1b
    nop

    .line 376
    return-void
.end method

.method private prefs()Landroid/content/SharedPreferences;
    .registers 4

    .line 335
    iget-object v0, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const-string v1, "pandal_prefs"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/app/Activity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0
.end method

.method private version()Ljava/lang/String;
    .registers 5

    .line 340
    const-string v0, ""

    :try_start_2
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 341
    invoke-virtual {v2}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v1

    .line 342
    iget-object v2, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    if-nez v2, :cond_18

    goto :goto_1a

    :cond_18
    iget-object v0, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_1a
    .catchall {:try_start_2 .. :try_end_1a} :catchall_1b

    :goto_1a
    return-object v0

    .line 343
    :catchall_1b
    move-exception v1

    .line 344
    return-object v0
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 12

    .line 33
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 34
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 35
    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setClipToPadding(Z)V

    .line 36
    iget-object v1, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 37
    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 38
    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    .line 37
    const/4 v5, 0x6

    invoke-virtual {v1, v2, v5, v4, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 39
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, -0x2

    invoke-direct {v2, v3, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 42
    iget-object v5, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v6, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    new-instance v10, Lcom/example/ui/m3/SettingsScreen$1;

    invoke-direct {v10, p0}, Lcom/example/ui/m3/SettingsScreen$1;-><init>(Lcom/example/ui/m3/SettingsScreen;)V

    const-string v7, "Back to pandals"

    const-string v8, "rf_back"

    const/4 v9, 0x3

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 48
    const/4 v5, -0x2

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/high16 v9, 0x41000000    # 8.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 42
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 51
    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->primary:I

    const/4 v8, 0x1

    const v9, 0x3e0f5c29    # 0.14f

    const-string v5, "SETTINGS"

    const/high16 v6, 0x41300000    # 11.0f

    invoke-static/range {v4 .. v9}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 53
    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const-string v3, "Make it yours."

    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->display(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    .line 54
    const/4 v4, -0x1

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/high16 v7, 0x41000000    # 8.0f

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 53
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 57
    invoke-direct {p0}, Lcom/example/ui/m3/SettingsScreen;->creditCard()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41c00000    # 24.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 59
    const-string v2, "Appearance"

    invoke-direct {p0, v1, v2}, Lcom/example/ui/m3/SettingsScreen;->label(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 60
    invoke-direct {p0}, Lcom/example/ui/m3/SettingsScreen;->appearance()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 62
    const-string v2, "Interaction"

    invoke-direct {p0, v1, v2}, Lcom/example/ui/m3/SettingsScreen;->label(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 63
    invoke-direct {p0}, Lcom/example/ui/m3/SettingsScreen;->feedback()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 65
    const-string v2, "Data & updates"

    invoke-direct {p0, v1, v2}, Lcom/example/ui/m3/SettingsScreen;->label(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 66
    invoke-direct {p0}, Lcom/example/ui/m3/SettingsScreen;->data()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 68
    const-string v2, "About"

    invoke-direct {p0, v1, v2}, Lcom/example/ui/m3/SettingsScreen;->label(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 69
    invoke-direct {p0}, Lcom/example/ui/m3/SettingsScreen;->about()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 72
    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Sharod Vromon \u00b7 "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 73
    invoke-direct {p0}, Lcom/example/ui/m3/SettingsScreen;->version()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    iget-object v2, p0, Lcom/example/ui/m3/SettingsScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    .line 72
    const/high16 v6, 0x41480000    # 12.5f

    const/4 v8, 0x0

    invoke-static/range {v4 .. v9}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    .line 75
    const/16 v3, 0x11

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 76
    iget-object v4, p0, Lcom/example/ui/m3/SettingsScreen;->activity:Landroid/app/Activity;

    const/4 v10, 0x0

    const/4 v5, -0x1

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/high16 v8, 0x41c00000    # 24.0f

    invoke-static/range {v4 .. v10}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 78
    return-object v0
.end method
