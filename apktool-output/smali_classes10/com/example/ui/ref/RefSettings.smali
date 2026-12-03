.class final Lcom/example/ui/ref/RefSettings;
.super Ljava/lang/Object;
.source "RefSettings.java"


# static fields
.field private static final PREF:Ljava/lang/String; = "pandal_prefs"


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final host:Lcom/example/ui/ref/RefShell$Host;

.field private final p:Lcom/example/ui/ref/Palette;


# direct methods
.method constructor <init>(Landroid/app/Activity;Lcom/example/ui/ref/Palette;Lcom/example/ui/ref/RefShell$Host;)V
    .registers 4

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    iput-object p1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 36
    iput-object p2, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    .line 37
    iput-object p3, p0, Lcom/example/ui/ref/RefSettings;->host:Lcom/example/ui/ref/RefShell$Host;

    .line 38
    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/ref/RefSettings;)Landroid/app/Activity;
    .registers 1

    .line 26
    iget-object p0, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$100(Lcom/example/ui/ref/RefSettings;)V
    .registers 1

    .line 26
    invoke-direct {p0}, Lcom/example/ui/ref/RefSettings;->checkUpdates()V

    return-void
.end method

.method static synthetic access$200(Lcom/example/ui/ref/RefSettings;)V
    .registers 1

    .line 26
    invoke-direct {p0}, Lcom/example/ui/ref/RefSettings;->clearCache()V

    return-void
.end method

.method static synthetic access$300(Lcom/example/ui/ref/RefSettings;Ljava/lang/String;Ljava/lang/String;)V
    .registers 3

    .line 26
    invoke-direct {p0, p1, p2}, Lcom/example/ui/ref/RefSettings;->show(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private checkUpdates()V
    .registers 4

    .line 266
    :try_start_0
    const-string v0, "com.example.update.UpdateGate"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 267
    const-string v1, "checkNow"

    const-class v2, Landroid/app/Activity;

    filled-new-array {v2}, [Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 268
    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1c
    .catchall {:try_start_0 .. :try_end_1c} :catchall_1d

    .line 271
    goto :goto_25

    .line 269
    :catchall_1d
    move-exception v0

    .line 270
    const-string v0, "Check for Updates"

    const-string v1, "Update check is unavailable right now."

    invoke-direct {p0, v0, v1}, Lcom/example/ui/ref/RefSettings;->show(Ljava/lang/String;Ljava/lang/String;)V

    .line 272
    :goto_25
    return-void
.end method

.method private clearCache()V
    .registers 8

    .line 276
    :try_start_0
    iget-object v0, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v0

    .line 277
    if-nez v0, :cond_a

    const/4 v1, 0x0

    goto :goto_e

    :cond_a
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v1

    .line 278
    :goto_e
    if-eqz v1, :cond_34

    .line 279
    array-length v2, v1

    const/4 v3, 0x0

    :goto_12
    if-ge v3, v2, :cond_34

    aget-object v4, v1, v3

    .line 280
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    const-string v6, ".apk"

    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_2e

    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    const-string v6, "update"

    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_31

    .line 281
    :cond_2e
    invoke-direct {p0, v4}, Lcom/example/ui/ref/RefSettings;->delete(Ljava/io/File;)V

    .line 279
    :cond_31
    add-int/lit8 v3, v3, 0x1

    goto :goto_12

    .line 285
    :cond_34
    if-eqz v0, :cond_42

    new-instance v1, Ljava/io/File;

    const-string v2, "updates"

    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-direct {p0, v1}, Lcom/example/ui/ref/RefSettings;->delete(Ljava/io/File;)V
    :try_end_40
    .catchall {:try_start_0 .. :try_end_40} :catchall_41

    goto :goto_42

    .line 286
    :catchall_41
    move-exception v0

    :cond_42
    :goto_42
    nop

    .line 287
    return-void
.end method

.method private delete(Ljava/io/File;)V
    .registers 6

    .line 290
    if-eqz p1, :cond_25

    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_9

    goto :goto_25

    .line 291
    :cond_9
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_21

    .line 292
    invoke-virtual {p1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    .line 293
    if-eqz v0, :cond_21

    array-length v1, v0

    const/4 v2, 0x0

    :goto_17
    if-ge v2, v1, :cond_21

    aget-object v3, v0, v2

    invoke-direct {p0, v3}, Lcom/example/ui/ref/RefSettings;->delete(Ljava/io/File;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_17

    .line 295
    :cond_21
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 296
    return-void

    .line 290
    :cond_25
    :goto_25
    return-void
.end method

.method private divider()Landroid/view/View;
    .registers 10

    .line 247
    new-instance v0, Landroid/view/View;

    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 248
    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v1, v1, Lcom/example/ui/ref/Palette;->divider:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 249
    iget-object v2, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 250
    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v1, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 249
    const/4 v3, -0x1

    const/high16 v5, 0x42700000    # 60.0f

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v2 .. v8}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 251
    return-object v0
.end method

.method private profileCard()Landroid/view/View;
    .registers 16

    .line 151
    iget-object v0, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 152
    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    const/high16 v2, 0x41a00000    # 20.0f

    invoke-static {v0, v1, v2}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 153
    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41400000    # 12.0f

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 154
    invoke-static {v4, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v5, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    .line 153
    invoke-virtual {v0, v1, v3, v4, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 156
    new-instance v1, Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-direct {v1, v2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 157
    iget-object v2, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->primarySoft:I

    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41800000    # 16.0f

    invoke-static {v2, v3, v4}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 158
    new-instance v2, Landroid/widget/ImageView;

    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-direct {v2, v3}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 159
    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const-string v5, "developer_profile"

    invoke-static {v3, v5}, Lcom/example/ui/ref/Ref;->iconId(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    .line 160
    if-eqz v3, :cond_54

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 161
    :cond_54
    sget-object v3, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 162
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    invoke-direct {v3, v5, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 164
    invoke-virtual {v1, v2, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 165
    invoke-static {v1, v4}, Lcom/example/ui/ref/Ref;->outline(Landroid/view/View;F)V

    .line 166
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 167
    const/high16 v4, 0x42500000    # 52.0f

    invoke-static {v3, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 166
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 169
    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 170
    iget-object v2, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->primary:I

    const-string v4, "Developer Credits"

    const/high16 v5, 0x41000000    # 8.0f

    invoke-static {v2, v4, v5, v3}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 171
    iget-object v2, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->text:I

    const/4 v4, 0x1

    const-string v5, "Videsh Karmakar"

    const/high16 v6, 0x41700000    # 15.0f

    invoke-static {v2, v5, v6, v3, v4}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v2

    iget-object v7, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 172
    const/4 v8, -0x2

    const/4 v9, -0x2

    const/4 v10, 0x0

    const/high16 v11, 0x40800000    # 4.0f

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-static/range {v7 .. v13}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 171
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 174
    iget-object v2, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->muted:I

    const-string v4, "Developer \u00b7 UI/UX Designer"

    const/high16 v5, 0x41280000    # 10.5f

    const/4 v7, 0x0

    invoke-static {v2, v4, v5, v3, v7}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v2

    iget-object v8, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 175
    const/4 v10, -0x2

    const/4 v11, 0x0

    const/high16 v12, 0x40000000    # 2.0f

    const/4 v14, 0x0

    invoke-static/range {v8 .. v14}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 174
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 177
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v2, v7, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 179
    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41500000    # 13.0f

    invoke-static {v3, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 180
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 182
    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->faint:I

    const-string v3, "rf_arrow_right"

    invoke-static {v1, v3, v6, v2}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 183
    invoke-static {v3, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v4, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 182
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 185
    new-instance v1, Lcom/example/ui/ref/RefSettings$7;

    invoke-direct {v1, p0}, Lcom/example/ui/ref/RefSettings$7;-><init>(Lcom/example/ui/ref/RefSettings;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 191
    invoke-static {v0}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 192
    return-object v0
.end method

.method private row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 23

    .line 197
    move-object/from16 v0, p0

    move-object/from16 v1, p4

    move-object/from16 v2, p5

    iget-object v3, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 198
    iget-object v4, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41400000    # 12.0f

    invoke-static {v4, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41300000    # 11.0f

    invoke-static {v6, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v8, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 199
    invoke-static {v8, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v9, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v9, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    .line 198
    invoke-virtual {v3, v4, v6, v8, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 201
    iget-object v9, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v10, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    const/high16 v13, 0x41880000    # 17.0f

    const/high16 v14, 0x41300000    # 11.0f

    move-object/from16 v11, p1

    move/from16 v12, p2

    invoke-static/range {v9 .. v14}, Lcom/example/ui/ref/Ref;->iconTile(Landroid/content/Context;Lcom/example/ui/ref/Palette;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 202
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v7, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 203
    const/high16 v8, 0x42100000    # 36.0f

    invoke-static {v7, v8}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v9, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v9, v8}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v8

    invoke-direct {v6, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 202
    invoke-virtual {v3, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 205
    iget-object v4, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v6, v6, Lcom/example/ui/ref/Palette;->text:I

    const/high16 v7, 0x41580000    # 13.5f

    move-object/from16 v8, p3

    invoke-static {v4, v8, v7, v6}, Lcom/example/ui/ref/Ref;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v4

    .line 206
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v7, 0x3f800000    # 1.0f

    const/4 v8, 0x0

    const/4 v9, -0x2

    invoke-direct {v6, v8, v9, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 208
    iget-object v7, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v7, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iput v5, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 209
    invoke-virtual {v3, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 211
    if-eqz v1, :cond_98

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_98

    .line 212
    iget-object v4, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v5, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v5, v5, Lcom/example/ui/ref/Palette;->muted:I

    const/high16 v6, 0x41380000    # 11.5f

    invoke-static {v4, v1, v6, v5, v8}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    iget-object v10, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 213
    const/4 v11, -0x2

    const/4 v12, -0x2

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/high16 v15, 0x40c00000    # 6.0f

    const/16 v16, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    .line 212
    invoke-virtual {v3, v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 216
    :cond_98
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v4, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v4, v4, Lcom/example/ui/ref/Palette;->faint:I

    const-string v5, "rf_arrow_right"

    const/high16 v6, 0x41500000    # 13.0f

    invoke-static {v1, v5, v6, v4}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v5, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 217
    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-direct {v4, v5, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 216
    invoke-virtual {v3, v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 219
    new-instance v1, Landroid/graphics/drawable/RippleDrawable;

    iget-object v4, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v4, v4, Lcom/example/ui/ref/Palette;->ripple:I

    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    const/4 v5, 0x0

    invoke-direct {v1, v4, v5, v5}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v3, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 220
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x1

    invoke-direct {v1, v4, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, v1}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 223
    if-eqz v2, :cond_dc

    .line 224
    invoke-virtual {v3, v2}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 225
    invoke-static {v3}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 227
    :cond_dc
    return-object v3
.end method

.method private show(Ljava/lang/String;Ljava/lang/String;)V
    .registers 5

    .line 300
    :try_start_0
    new-instance v0, Landroid/app/AlertDialog$Builder;

    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 301
    invoke-virtual {v0, p1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 302
    invoke-virtual {p1, p2}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    const-string p2, "OK"

    .line 303
    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 304
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;
    :try_end_19
    .catchall {:try_start_0 .. :try_end_19} :catchall_1a

    goto :goto_1b

    .line 305
    :catchall_1a
    move-exception p1

    :goto_1b
    nop

    .line 306
    return-void
.end method

.method private versionName()Ljava/lang/String;
    .registers 5

    .line 256
    const-string v0, ""

    :try_start_2
    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    iget-object v2, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 257
    invoke-virtual {v2}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v1

    .line 258
    iget-object v2, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    if-nez v2, :cond_18

    goto :goto_1a

    :cond_18
    iget-object v0, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_1a
    .catchall {:try_start_2 .. :try_end_1a} :catchall_1b

    :goto_1a
    return-object v0

    .line 259
    :catchall_1b
    move-exception v1

    .line 260
    return-object v0
.end method

.method private versionRow()Landroid/view/View;
    .registers 13

    .line 231
    iget-object v0, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 232
    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41400000    # 12.0f

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41300000    # 11.0f

    invoke-static {v3, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 233
    invoke-static {v5, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v6, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 232
    invoke-virtual {v0, v1, v3, v5, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 234
    iget-object v6, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v7, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v9, v1, Lcom/example/ui/ref/Palette;->faint:I

    const/high16 v10, 0x41880000    # 17.0f

    const/high16 v11, 0x41300000    # 11.0f

    const-string v8, "rf_star"

    invoke-static/range {v6 .. v11}, Lcom/example/ui/ref/Ref;->iconTile(Landroid/content/Context;Lcom/example/ui/ref/Palette;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 235
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v4, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 236
    const/high16 v5, 0x42100000    # 36.0f

    invoke-static {v4, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v6, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-direct {v3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 235
    invoke-virtual {v0, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 237
    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->text:I

    const-string v4, "Version"

    const/high16 v5, 0x41580000    # 13.5f

    invoke-static {v1, v4, v5, v3}, Lcom/example/ui/ref/Ref;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v1

    .line 238
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x2

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    invoke-direct {v3, v6, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 240
    iget-object v4, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v4, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 241
    invoke-virtual {v0, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 242
    iget-object v1, p0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-direct {p0}, Lcom/example/ui/ref/RefSettings;->versionName()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->muted:I

    const/high16 v4, 0x41380000    # 11.5f

    invoke-static {v1, v2, v4, v3, v6}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 243
    return-object v0
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 23

    .line 41
    move-object/from16 v0, p0

    new-instance v6, Landroid/widget/ScrollView;

    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-direct {v6, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 42
    const/4 v7, 0x0

    invoke-virtual {v6, v7}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 43
    invoke-virtual {v6, v7}, Landroid/widget/ScrollView;->setClipToPadding(Z)V

    .line 44
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 45
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41a00000    # 20.0f

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41200000    # 10.0f

    invoke-static {v3, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 46
    invoke-static {v4, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v4, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 45
    invoke-virtual {v8, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 47
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v3, -0x2

    invoke-direct {v1, v2, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v6, v8, v1}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 50
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v2, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->text:I

    const/4 v3, 0x1

    const-string v4, "Settings"

    const/high16 v5, 0x41d00000    # 26.0f

    invoke-static {v1, v4, v5, v2, v3}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 51
    const v2, -0x435c28f6    # -0.02f

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 52
    invoke-virtual {v8, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 53
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v2, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->muted:I

    const-string v3, "Make the guide yours"

    const/high16 v4, 0x41400000    # 12.0f

    invoke-static {v1, v3, v4, v2, v7}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    iget-object v10, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 54
    const/4 v11, -0x2

    const/4 v12, -0x2

    const/4 v13, 0x0

    const/high16 v14, 0x40800000    # 4.0f

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    .line 53
    invoke-virtual {v8, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 57
    invoke-direct {v0}, Lcom/example/ui/ref/RefSettings;->profileCard()Landroid/view/View;

    move-result-object v1

    iget-object v10, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/4 v11, -0x1

    const/high16 v14, 0x41900000    # 18.0f

    invoke-static/range {v10 .. v16}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v8, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 60
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v2, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->muted:I

    const-string v3, "Preferences"

    const/high16 v10, 0x41100000    # 9.0f

    invoke-static {v1, v3, v10, v2}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v1

    iget-object v11, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 61
    const/4 v12, -0x1

    const/4 v13, -0x2

    const/high16 v14, 0x3f800000    # 1.0f

    const/high16 v15, 0x41c00000    # 24.0f

    const/high16 v17, 0x41000000    # 8.0f

    invoke-static/range {v11 .. v17}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    .line 60
    invoke-virtual {v8, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 64
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v11

    .line 65
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    const/high16 v12, 0x41900000    # 18.0f

    invoke-static {v11, v1, v12}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 66
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v13, 0x40c00000    # 6.0f

    invoke-static {v1, v13}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v2, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v14, 0x40800000    # 4.0f

    invoke-static {v2, v14}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v3, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 67
    invoke-static {v3, v13}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v4, v14}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 66
    invoke-virtual {v11, v1, v2, v3, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 68
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v1, Lcom/example/ui/ref/Palette;->primary:I

    new-instance v5, Lcom/example/ui/ref/RefSettings$1;

    invoke-direct {v5, v0}, Lcom/example/ui/ref/RefSettings$1;-><init>(Lcom/example/ui/ref/RefSettings;)V

    const-string v1, "rf_settings"

    const-string v3, "Customize App"

    const-string v4, "18"

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/ref/RefSettings;->row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 75
    invoke-direct {v0}, Lcom/example/ui/ref/RefSettings;->divider()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 76
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v1, Lcom/example/ui/ref/Palette;->violet:I

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->darkMode()Z

    move-result v1

    if-eqz v1, :cond_fb

    const-string v1, "Dark"

    goto :goto_fd

    :cond_fb
    const-string v1, "Light"

    :goto_fd
    move-object v4, v1

    new-instance v5, Lcom/example/ui/ref/RefSettings$2;

    invoke-direct {v5, v0}, Lcom/example/ui/ref/RefSettings$2;-><init>(Lcom/example/ui/ref/RefSettings;)V

    const-string v1, "rf_moon"

    const-string v3, "Theme"

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/ref/RefSettings;->row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 85
    invoke-direct {v0}, Lcom/example/ui/ref/RefSettings;->divider()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 86
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v1, Lcom/example/ui/ref/Palette;->blue:I

    new-instance v5, Lcom/example/ui/ref/RefSettings$3;

    invoke-direct {v5, v0}, Lcom/example/ui/ref/RefSettings$3;-><init>(Lcom/example/ui/ref/RefSettings;)V

    const-string v1, "rf_download"

    const-string v3, "Check for Updates"

    const-string v4, ""

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/ref/RefSettings;->row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 93
    invoke-direct {v0}, Lcom/example/ui/ref/RefSettings;->divider()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 94
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v1, Lcom/example/ui/ref/Palette;->teal:I

    new-instance v5, Lcom/example/ui/ref/RefSettings$4;

    invoke-direct {v5, v0}, Lcom/example/ui/ref/RefSettings$4;-><init>(Lcom/example/ui/ref/RefSettings;)V

    const-string v1, "rf_storage"

    const-string v3, "Storage & Cache"

    const-string v4, ""

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/ref/RefSettings;->row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 102
    iget-object v15, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v16, -0x1

    const/16 v17, -0x2

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v15 .. v21}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v8, v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 105
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v2, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->muted:I

    const-string v3, "About"

    invoke-static {v1, v3, v10, v2}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v1

    iget-object v15, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 106
    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, 0x41c00000    # 24.0f

    const/high16 v21, 0x41000000    # 8.0f

    invoke-static/range {v15 .. v21}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    .line 105
    invoke-virtual {v8, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 109
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v10

    .line 110
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    invoke-static {v10, v1, v12}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 111
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v1, v13}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v2, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v2, v14}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v3, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    .line 112
    invoke-static {v3, v13}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    invoke-static {v4, v14}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 111
    invoke-virtual {v10, v1, v2, v3, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 113
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v1, Lcom/example/ui/ref/Palette;->teal:I

    new-instance v5, Lcom/example/ui/ref/RefSettings$5;

    invoke-direct {v5, v0}, Lcom/example/ui/ref/RefSettings$5;-><init>(Lcom/example/ui/ref/RefSettings;)V

    const-string v1, "rf_info"

    const-string v3, "About App"

    const-string v4, ""

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/ref/RefSettings;->row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 122
    invoke-direct {v0}, Lcom/example/ui/ref/RefSettings;->divider()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 123
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v1, Lcom/example/ui/ref/Palette;->blue:I

    new-instance v5, Lcom/example/ui/ref/RefSettings$6;

    invoke-direct {v5, v0}, Lcom/example/ui/ref/RefSettings$6;-><init>(Lcom/example/ui/ref/RefSettings;)V

    const-string v1, "rf_compass"

    const-string v3, "Open Full Guide"

    const-string v4, ""

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/ref/RefSettings;->row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 136
    invoke-direct {v0}, Lcom/example/ui/ref/RefSettings;->divider()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 137
    invoke-direct {v0}, Lcom/example/ui/ref/RefSettings;->versionRow()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 138
    iget-object v11, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/4 v12, -0x1

    const/4 v13, -0x2

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-static/range {v11 .. v17}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v8, v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 141
    iget-object v1, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    iget-object v2, v0, Lcom/example/ui/ref/RefSettings;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->faint:I

    const-string v3, "Sharod Vromon \u00b7 Kolkata"

    invoke-static {v1, v3, v9, v2, v7}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 142
    const/16 v2, 0x11

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setGravity(I)V

    .line 143
    iget-object v9, v0, Lcom/example/ui/ref/RefSettings;->activity:Landroid/app/Activity;

    const/high16 v15, 0x41000000    # 8.0f

    const/4 v10, -0x1

    const/4 v11, -0x2

    const/4 v12, 0x0

    const/high16 v13, 0x41c00000    # 24.0f

    invoke-static/range {v9 .. v15}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v8, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 146
    const/16 v1, 0x14

    const/16 v2, 0x23

    invoke-static {v8, v1, v2}, Lcom/example/ui/ref/Ref;->stagger(Landroid/widget/LinearLayout;II)V

    .line 147
    return-object v6
.end method
