.class final Lcom/example/ui/ref/RefExplore;
.super Ljava/lang/Object;
.source "RefExplore.java"


# static fields
.field private static final CATEGORIES:[[Ljava/lang/String;


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final body:Landroid/widget/FrameLayout;

.field private depth:I

.field private final host:Lcom/example/ui/ref/RefShell$Host;

.field private lastList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Pandal;",
            ">;"
        }
    .end annotation
.end field

.field private lastTitle:Ljava/lang/String;

.field private lastTrail:Ljava/lang/String;

.field private final p:Lcom/example/ui/ref/Palette;

.field private final title:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .registers 9

    .line 32
    const-string v0, "NORTH_KOLKATA"

    const-string v1, "rf_pin"

    const-string v2, "North Kolkata"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v3

    const-string v0, "SOUTH_KOLKATA"

    const-string v1, "rf_layers"

    const-string v2, "South Kolkata"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v4

    const-string v0, "BONEDI_BARI"

    const-string v1, "rf_temple"

    const-string v2, "Bonedi Bari"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v5

    const-string v0, "KOLKATA_THEME_2026"

    const-string v1, "rf_palette"

    const-string v2, "Theme Pandals"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v6

    const-string v0, "KALYANI"

    const-string v1, "rf_city"

    const-string v2, "Kalyani Puja"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v7

    const-string v0, "ROUTES"

    const-string v1, "rf_train"

    const-string v2, "Metro & Trains"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v8

    filled-new-array/range {v3 .. v8}, [[Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/ref/RefExplore;->CATEGORIES:[[Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;Lcom/example/ui/ref/Palette;Lcom/example/ui/ref/RefShell$Host;)V
    .registers 6

    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 46
    const/4 v0, 0x0

    iput v0, p0, Lcom/example/ui/ref/RefExplore;->depth:I

    .line 52
    iput-object p1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 53
    iput-object p2, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    .line 54
    iput-object p3, p0, Lcom/example/ui/ref/RefExplore;->host:Lcom/example/ui/ref/RefShell$Host;

    .line 55
    new-instance p3, Landroid/widget/FrameLayout;

    invoke-direct {p3, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lcom/example/ui/ref/RefExplore;->body:Landroid/widget/FrameLayout;

    .line 56
    iget p2, p2, Lcom/example/ui/ref/Palette;->text:I

    const/4 p3, 0x1

    const-string v0, "Explore"

    const/high16 v1, 0x41880000    # 17.0f

    invoke-static {p1, v0, v1, p2, p3}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object p1

    iput-object p1, p0, Lcom/example/ui/ref/RefExplore;->title:Landroid/widget/TextView;

    .line 57
    iget-object p1, p0, Lcom/example/ui/ref/RefExplore;->title:Landroid/widget/TextView;

    const/16 p2, 0x11

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setGravity(I)V

    .line 58
    return-void
.end method

.method private accentFor(Ljava/lang/String;)I
    .registers 3

    .line 630
    const-string v0, "NORTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object p1, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget p1, p1, Lcom/example/ui/ref/Palette;->primary:I

    return p1

    .line 631
    :cond_d
    const-string v0, "SOUTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1a

    iget-object p1, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget p1, p1, Lcom/example/ui/ref/Palette;->blue:I

    return p1

    .line 632
    :cond_1a
    const-string v0, "BONEDI_BARI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_27

    iget-object p1, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget p1, p1, Lcom/example/ui/ref/Palette;->teal:I

    return p1

    .line 633
    :cond_27
    const-string v0, "KOLKATA_THEME_2026"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_34

    iget-object p1, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget p1, p1, Lcom/example/ui/ref/Palette;->violet:I

    return p1

    .line 634
    :cond_34
    const-string v0, "KALYANI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_41

    iget-object p1, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget p1, p1, Lcom/example/ui/ref/Palette;->amber:I

    return p1

    .line 635
    :cond_41
    iget-object p1, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget p1, p1, Lcom/example/ui/ref/Palette;->rose:I

    return p1
.end method

.method static synthetic access$000(Lcom/example/ui/ref/RefExplore;)I
    .registers 1

    .line 30
    iget p0, p0, Lcom/example/ui/ref/RefExplore;->depth:I

    return p0
.end method

.method static synthetic access$100(Lcom/example/ui/ref/RefExplore;)Lcom/example/ui/ref/RefShell$Host;
    .registers 1

    .line 30
    iget-object p0, p0, Lcom/example/ui/ref/RefExplore;->host:Lcom/example/ui/ref/RefShell$Host;

    return-object p0
.end method

.method static synthetic access$200(Lcom/example/ui/ref/RefExplore;Landroid/widget/LinearLayout;Ljava/util/List;)V
    .registers 3

    .line 30
    invoke-direct {p0, p1, p2}, Lcom/example/ui/ref/RefExplore;->renderResults(Landroid/widget/LinearLayout;Ljava/util/List;)V

    return-void
.end method

.method static synthetic access$300(Lcom/example/ui/ref/RefExplore;)Landroid/app/Activity;
    .registers 1

    .line 30
    iget-object p0, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$400(Lcom/example/ui/ref/RefExplore;Ljava/lang/String;)V
    .registers 2

    .line 30
    invoke-direct {p0, p1}, Lcom/example/ui/ref/RefExplore;->openMaps(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$500(Lcom/example/ui/ref/RefExplore;)V
    .registers 1

    .line 30
    invoke-direct {p0}, Lcom/example/ui/ref/RefExplore;->showRoutes()V

    return-void
.end method

.method private category([Ljava/lang/String;)Landroid/view/View;
    .registers 23

    .line 347
    move-object/from16 v0, p0

    const/4 v1, 0x0

    aget-object v2, p1, v1

    .line 348
    const/4 v3, 0x1

    aget-object v4, p1, v3

    .line 349
    const/4 v5, 0x2

    aget-object v8, p1, v5

    .line 351
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 352
    const/16 v12, 0x11

    invoke-virtual {v5, v12}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 353
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    const/high16 v7, 0x41900000    # 18.0f

    invoke-static {v5, v6, v7}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 354
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v13, 0x41200000    # 10.0f

    invoke-static {v6, v13}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41400000    # 12.0f

    invoke-static {v7, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 355
    invoke-static {v10, v13}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v11, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v11, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v9

    .line 354
    invoke-virtual {v5, v6, v7, v10, v9}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 357
    invoke-direct {v0, v4}, Lcom/example/ui/ref/RefExplore;->accentFor(Ljava/lang/String;)I

    move-result v9

    .line 358
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    const/high16 v10, 0x41c80000    # 25.0f

    const/high16 v11, 0x41500000    # 13.0f

    invoke-static/range {v6 .. v11}, Lcom/example/ui/ref/Ref;->iconTile(Landroid/content/Context;Lcom/example/ui/ref/Palette;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 359
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v9, 0x42400000    # 48.0f

    invoke-static {v8, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-direct {v7, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 361
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v7, v7, Lcom/example/ui/ref/Palette;->text:I

    const/high16 v8, 0x41480000    # 12.5f

    invoke-static {v6, v2, v8, v7, v3}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v2

    .line 362
    invoke-virtual {v2, v12}, Landroid/widget/TextView;->setGravity(I)V

    .line 363
    iget-object v14, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/4 v15, -0x2

    const/16 v16, -0x2

    const/16 v17, 0x0

    const/high16 v18, 0x41100000    # 9.0f

    invoke-static/range {v14 .. v20}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v5, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 367
    const-string v2, "ROUTES"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_90

    .line 368
    const-string v2, "Metro \u00b7 Local"

    goto :goto_ab

    .line 370
    :cond_90
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v4}, Lcom/example/ui/ref/RefData;->forTrail(Ljava/lang/String;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " places"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 372
    :goto_ab
    iget-object v3, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v6, v6, Lcom/example/ui/ref/Palette;->muted:I

    invoke-static {v3, v2, v13, v6, v1}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 373
    invoke-virtual {v1, v12}, Landroid/widget/TextView;->setGravity(I)V

    .line 374
    iget-object v13, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v14, -0x2

    const/4 v15, -0x2

    const/16 v16, 0x0

    const/high16 v17, 0x40400000    # 3.0f

    invoke-static/range {v13 .. v19}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v5, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 377
    new-instance v1, Lcom/example/ui/ref/RefExplore$7;

    invoke-direct {v1, v0, v4}, Lcom/example/ui/ref/RefExplore$7;-><init>(Lcom/example/ui/ref/RefExplore;Ljava/lang/String;)V

    invoke-virtual {v5, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 384
    invoke-static {v5}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 385
    return-object v5
.end method

.method private gridParams(Z)Landroid/widget/LinearLayout$LayoutParams;
    .registers 6

    .line 389
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v2, 0x43000000    # 128.0f

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 390
    if-eqz p1, :cond_1c

    iget-object p1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v1, 0x41400000    # 12.0f

    invoke-static {p1, v1}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p1

    iput p1, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 391
    :cond_1c
    return-object v0
.end method

.method private info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 16

    .line 308
    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 309
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41100000    # 9.0f

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v1, v3, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 310
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->primary:I

    const/high16 v4, 0x41800000    # 16.0f

    invoke-static {v1, p2, v4, v2}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object p2

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 311
    invoke-static {v2, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v1, v2, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 310
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 312
    iget-object p2, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {p2}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p2

    .line 313
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->muted:I

    const/high16 v4, 0x41080000    # 8.5f

    invoke-static {v1, p3, v4, v2}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object p3

    invoke-virtual {p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 314
    iget-object p3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v1, v1, Lcom/example/ui/ref/Palette;->text:I

    const/high16 v2, 0x41480000    # 12.5f

    invoke-static {p3, p4, v2, v1, v3}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object p3

    .line 315
    iget-object p4, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v1, 0x40000000    # 2.0f

    invoke-static {p4, v1}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p4

    int-to-float p4, p4

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {p3, p4, v1}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 316
    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v5, -0x1

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/high16 v8, 0x40400000    # 3.0f

    invoke-static/range {v4 .. v10}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p4

    invoke-virtual {p2, p3, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 318
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p4, -0x2

    invoke-direct {p3, v3, p4, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 320
    iget-object p4, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v1, 0x41400000    # 12.0f

    invoke-static {p4, v1}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p4

    iput p4, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 321
    invoke-virtual {v0, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 322
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 323
    return-void
.end method

.method private openMaps(Ljava/lang/String;)V
    .registers 7

    .line 616
    const-string v0, "android.intent.action.VIEW"

    :try_start_2
    new-instance v1, Landroid/content/Intent;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "geo:0,0?q="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 617
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 618
    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-virtual {v2, v1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_27
    .catchall {:try_start_2 .. :try_end_27} :catchall_28

    .line 626
    goto :goto_5c

    .line 619
    :catchall_28
    move-exception v1

    .line 621
    :try_start_29
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    new-instance v2, Landroid/content/Intent;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "https://www.google.com/maps/search/?api=1&query="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 622
    invoke-static {p1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v2, v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 621
    invoke-virtual {v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_4e
    .catchall {:try_start_29 .. :try_end_4e} :catchall_4f

    .line 625
    goto :goto_5c

    .line 623
    :catchall_4f
    move-exception p1

    .line 624
    iget-object p1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const-string v0, "No maps app available"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 627
    :goto_5c
    return-void
.end method

.method private pandalRow(Lcom/example/ui/ref/RefData$Pandal;)Landroid/view/View;
    .registers 16

    .line 438
    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 439
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 440
    invoke-static {v4, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v5, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    .line 439
    invoke-virtual {v0, v1, v3, v4, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 442
    iget-boolean v1, p1, Lcom/example/ui/ref/RefData$Pandal;->mustVisit:Z

    if-eqz v1, :cond_2c

    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v1, v1, Lcom/example/ui/ref/Palette;->amber:I

    goto :goto_30

    :cond_2c
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v1, v1, Lcom/example/ui/ref/Palette;->primary:I

    :goto_30
    move v5, v1

    .line 443
    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget-boolean v1, p1, Lcom/example/ui/ref/RefData$Pandal;->mustVisit:Z

    if-eqz v1, :cond_3c

    const-string v1, "rf_star"

    goto :goto_3e

    :cond_3c
    const-string v1, "rf_pin"

    :goto_3e
    move-object v4, v1

    const/high16 v6, 0x41800000    # 16.0f

    const/high16 v7, 0x41400000    # 12.0f

    invoke-static/range {v2 .. v7}, Lcom/example/ui/ref/Ref;->iconTile(Landroid/content/Context;Lcom/example/ui/ref/Palette;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 445
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v4, 0x42200000    # 40.0f

    invoke-static {v3, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 447
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 448
    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v3, p1, Lcom/example/ui/ref/RefData$Pandal;->name:Ljava/lang/String;

    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v4, v4, Lcom/example/ui/ref/Palette;->text:I

    const/high16 v5, 0x41580000    # 13.5f

    const/4 v6, 0x1

    invoke-static {v2, v3, v5, v4, v6}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v2

    .line 449
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 450
    sget-object v3, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 451
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 452
    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-virtual {p1}, Lcom/example/ui/ref/RefData$Pandal;->meta()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v4, v4, Lcom/example/ui/ref/Palette;->muted:I

    const/high16 v5, 0x41280000    # 10.5f

    const/4 v6, 0x0

    invoke-static {v2, v3, v5, v4, v6}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v2

    .line 453
    iget-object v7, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v8, -0x2

    const/4 v9, -0x2

    const/4 v10, 0x0

    const/high16 v11, 0x40400000    # 3.0f

    invoke-static/range {v7 .. v13}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 455
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, -0x2

    invoke-direct {v2, v6, v4, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 457
    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41400000    # 12.0f

    invoke-static {v3, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 458
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 460
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->faint:I

    const-string v3, "rf_arrow_right"

    const/high16 v5, 0x41600000    # 14.0f

    invoke-static {v1, v3, v5, v2}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 461
    invoke-static {v3, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v6, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v6, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-direct {v2, v3, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 460
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 463
    new-instance v1, Landroid/graphics/drawable/RippleDrawable;

    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->ripple:I

    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3, v3}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 464
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 467
    new-instance v1, Lcom/example/ui/ref/RefExplore$8;

    invoke-direct {v1, p0, p1}, Lcom/example/ui/ref/RefExplore$8;-><init>(Lcom/example/ui/ref/RefExplore;Lcom/example/ui/ref/RefData$Pandal;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 473
    invoke-static {v0}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 474
    return-object v0
.end method

.method private renderResults(Landroid/widget/LinearLayout;Ljava/util/List;)V
    .registers 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/LinearLayout;",
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Pandal;",
            ">;)V"
        }
    .end annotation

    .line 582
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2b

    .line 583
    iget-object p2, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v0, v0, Lcom/example/ui/ref/Palette;->muted:I

    const-string v2, "No matches. Try another name or zone."

    const/high16 v3, 0x41500000    # 13.0f

    invoke-static {p2, v2, v3, v0, v1}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object p2

    .line 585
    const/16 v0, 0x11

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setGravity(I)V

    .line 586
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v2, -0x1

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x41f00000    # 30.0f

    invoke-static/range {v1 .. v7}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 588
    return-void

    .line 590
    :cond_2b
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    const/16 v2, 0x28

    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    move-result v0

    .line 591
    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 592
    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    const/high16 v4, 0x41900000    # 18.0f

    invoke-static {v2, v3, v4}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 593
    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40c00000    # 6.0f

    invoke-static {v3, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v6, 0x40800000    # 4.0f

    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 594
    invoke-static {v7, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v7, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 593
    invoke-virtual {v2, v3, v5, v4, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 595
    move v3, v1

    :goto_62
    if-ge v3, v0, :cond_9d

    .line 596
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/example/ui/ref/RefData$Pandal;

    invoke-direct {p0, v4}, Lcom/example/ui/ref/RefExplore;->pandalRow(Lcom/example/ui/ref/RefData$Pandal;)Landroid/view/View;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 597
    add-int/lit8 v4, v0, -0x1

    if-ge v3, v4, :cond_9a

    .line 598
    new-instance v4, Landroid/view/View;

    iget-object v5, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v4, v5}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 599
    iget-object v5, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v5, v5, Lcom/example/ui/ref/Palette;->divider:I

    invoke-virtual {v4, v5}, Landroid/view/View;->setBackgroundColor(I)V

    .line 600
    iget-object v6, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v5, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 601
    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v5, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v8

    .line 600
    const/4 v7, -0x1

    const/high16 v9, 0x42780000    # 62.0f

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-static/range {v6 .. v12}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 595
    :cond_9a
    add-int/lit8 v3, v3, 0x1

    goto :goto_62

    .line 604
    :cond_9d
    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v5, -0x1

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v4 .. v10}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {p1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 606
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    if-le v2, v0, :cond_f6

    .line 607
    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Showing "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, " of "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 608
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string v0, " results"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v0, v0, Lcom/example/ui/ref/Palette;->faint:I

    .line 607
    const/high16 v3, 0x41280000    # 10.5f

    invoke-static {v2, p2, v3, v0, v1}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object p2

    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 609
    const/4 v1, -0x2

    const/4 v2, -0x2

    const/high16 v3, 0x40800000    # 4.0f

    const/high16 v4, 0x41200000    # 10.0f

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    .line 607
    invoke-virtual {p1, p2, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 612
    :cond_f6
    return-void
.end method

.method private routeCard(Ljava/util/List;Ljava/lang/String;I)Landroid/widget/LinearLayout;
    .registers 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Route;",
            ">;",
            "Ljava/lang/String;",
            "I)",
            "Landroid/widget/LinearLayout;"
        }
    .end annotation

    .line 517
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 518
    iget-object v2, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    const/high16 v3, 0x41900000    # 18.0f

    invoke-static {v1, v2, v3}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 519
    iget-object v2, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v3, 0x40c00000    # 6.0f

    invoke-static {v2, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v5, 0x40800000    # 4.0f

    invoke-static {v4, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 520
    invoke-static {v6, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v6, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    .line 519
    invoke-virtual {v1, v2, v4, v3, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 521
    const/4 v2, 0x0

    move v3, v2

    :goto_30
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_133

    .line 522
    move-object/from16 v4, p1

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/example/ui/ref/RefData$Route;

    .line 523
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 524
    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v8, 0x41200000    # 10.0f

    invoke-static {v7, v8}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v9, v8}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 525
    invoke-static {v10, v8}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v11, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v11, v8}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v11

    .line 524
    invoke-virtual {v6, v7, v9, v10, v11}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 526
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v9, -0x1

    const/4 v10, -0x2

    invoke-direct {v7, v9, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v6, v7}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 529
    iget-object v11, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v12, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    const/high16 v15, 0x41800000    # 16.0f

    const/high16 v16, 0x41400000    # 12.0f

    move-object/from16 v13, p2

    move/from16 v14, p3

    invoke-static/range {v11 .. v16}, Lcom/example/ui/ref/Ref;->iconTile(Landroid/content/Context;Lcom/example/ui/ref/Palette;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v7

    .line 530
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v11, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v12, 0x42200000    # 40.0f

    invoke-static {v11, v12}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v11

    iget-object v13, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v13, v12}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v12

    invoke-direct {v9, v11, v12}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v6, v7, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 532
    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v7}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v7

    .line 533
    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v11, v5, Lcom/example/ui/ref/RefData$Route;->title:Ljava/lang/String;

    iget-object v12, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v12, v12, Lcom/example/ui/ref/Palette;->text:I

    const/high16 v13, 0x41500000    # 13.0f

    const/4 v14, 0x1

    invoke-static {v9, v11, v13, v12, v14}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v9

    invoke-virtual {v7, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 534
    iget-object v9, v5, Lcom/example/ui/ref/RefData$Route;->subtitle:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_d4

    .line 535
    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v11, v5, Lcom/example/ui/ref/RefData$Route;->subtitle:Ljava/lang/String;

    iget-object v12, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v12, v12, Lcom/example/ui/ref/Palette;->muted:I

    const/high16 v13, 0x41280000    # 10.5f

    invoke-static {v9, v11, v13, v12, v2}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v9

    iget-object v15, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 536
    const/16 v16, -0x2

    const/16 v17, -0x2

    const/16 v18, 0x0

    const/high16 v19, 0x40400000    # 3.0f

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-static/range {v15 .. v21}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v11

    .line 535
    invoke-virtual {v7, v9, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 539
    :cond_d4
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-direct {v9, v2, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 541
    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v12, 0x41400000    # 12.0f

    invoke-static {v10, v12}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v9, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 542
    invoke-virtual {v6, v7, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 544
    iget-object v7, v5, Lcom/example/ui/ref/RefData$Route;->count:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_ff

    .line 545
    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v5, v5, Lcom/example/ui/ref/RefData$Route;->count:Ljava/lang/String;

    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v9, v9, Lcom/example/ui/ref/Palette;->faint:I

    invoke-static {v7, v5, v8, v9, v2}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v5

    invoke-virtual {v6, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 547
    :cond_ff
    invoke-virtual {v1, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 549
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    sub-int/2addr v5, v14

    if-ge v3, v5, :cond_12f

    .line 550
    new-instance v5, Landroid/view/View;

    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v5, v6}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 551
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v6, v6, Lcom/example/ui/ref/Palette;->divider:I

    invoke-virtual {v5, v6}, Landroid/view/View;->setBackgroundColor(I)V

    .line 552
    iget-object v12, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 553
    invoke-static {v6, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v14

    .line 552
    const/4 v13, -0x1

    const/high16 v15, 0x42780000    # 62.0f

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v12 .. v18}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v1, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 521
    :cond_12f
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_30

    .line 556
    :cond_133
    return-object v1
.end method

.method private setBody(Landroid/view/View;Ljava/lang/String;I)V
    .registers 7

    .line 561
    :try_start_0
    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const-string v1, "input_method"

    .line 562
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 563
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    move-result-object v1

    .line 564
    if-eqz v0, :cond_1e

    if-eqz v1, :cond_1e

    .line 565
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z
    :try_end_1c
    .catchall {:try_start_0 .. :try_end_1c} :catchall_1d

    goto :goto_1e

    .line 567
    :catchall_1d
    move-exception v0

    :cond_1e
    :goto_1e
    nop

    .line 568
    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->body:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 569
    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->body:Landroid/widget/FrameLayout;

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 571
    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->title:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 572
    iput p3, p0, Lcom/example/ui/ref/RefExplore;->depth:I

    .line 573
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result p2

    if-nez p2, :cond_68

    .line 574
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 575
    iget-object p3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v0, 0x40c00000    # 6.0f

    invoke-static {p3, v0}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p3

    int-to-float p3, p3

    invoke-virtual {p1, p3}, Landroid/view/View;->setTranslationY(F)V

    .line 576
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {p1, p3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 577
    const/16 p2, 0xb4

    invoke-static {p2}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result p2

    int-to-long p2, p2

    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 579
    :cond_68
    return-void
.end method

.method private showGrid()V
    .registers 15

    .line 326
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 327
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 328
    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 329
    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40800000    # 4.0f

    invoke-static {v3, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41200000    # 10.0f

    invoke-static {v4, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-virtual {v2, v1, v3, v1, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 330
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v4, -0x1

    const/4 v5, -0x2

    invoke-direct {v3, v4, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 333
    move v3, v1

    :goto_2f
    sget-object v4, Lcom/example/ui/ref/RefExplore;->CATEGORIES:[[Ljava/lang/String;

    array-length v4, v4

    if-ge v3, v4, :cond_78

    .line 334
    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v4}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 335
    sget-object v5, Lcom/example/ui/ref/RefExplore;->CATEGORIES:[[Ljava/lang/String;

    aget-object v5, v5, v3

    invoke-direct {p0, v5}, Lcom/example/ui/ref/RefExplore;->category([Ljava/lang/String;)Landroid/view/View;

    move-result-object v5

    const/4 v6, 0x1

    if-lez v3, :cond_47

    move v7, v6

    goto :goto_48

    :cond_47
    move v7, v1

    :goto_48
    invoke-direct {p0, v7}, Lcom/example/ui/ref/RefExplore;->gridParams(Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    invoke-virtual {v4, v5, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 336
    sget-object v5, Lcom/example/ui/ref/RefExplore;->CATEGORIES:[[Ljava/lang/String;

    add-int/lit8 v7, v3, 0x1

    aget-object v5, v5, v7

    invoke-direct {p0, v5}, Lcom/example/ui/ref/RefExplore;->category([Ljava/lang/String;)Landroid/view/View;

    move-result-object v5

    invoke-direct {p0, v6}, Lcom/example/ui/ref/RefExplore;->gridParams(Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v4, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 337
    iget-object v7, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 339
    if-nez v3, :cond_66

    const/4 v5, 0x0

    goto :goto_68

    :cond_66
    const/high16 v5, 0x41400000    # 12.0f

    :goto_68
    move v11, v5

    .line 337
    const/4 v8, -0x1

    const/4 v9, -0x2

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-static/range {v7 .. v13}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 333
    add-int/lit8 v3, v3, 0x2

    goto :goto_2f

    .line 342
    :cond_78
    const/16 v3, 0x14

    const/16 v4, 0x23

    invoke-static {v2, v3, v4}, Lcom/example/ui/ref/Ref;->stagger(Landroid/widget/LinearLayout;II)V

    .line 343
    const-string v2, "Explore"

    invoke-direct {p0, v0, v2, v1}, Lcom/example/ui/ref/RefExplore;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 344
    return-void
.end method

.method private showList(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V
    .registers 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/example/ui/ref/RefData$Pandal;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 395
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iput-object v1, v0, Lcom/example/ui/ref/RefExplore;->lastTitle:Ljava/lang/String;

    .line 396
    iput-object v2, v0, Lcom/example/ui/ref/RefExplore;->lastList:Ljava/util/List;

    .line 397
    move-object/from16 v3, p3

    iput-object v3, v0, Lcom/example/ui/ref/RefExplore;->lastTrail:Ljava/lang/String;

    .line 399
    new-instance v3, Landroid/widget/ScrollView;

    iget-object v4, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v3, v4}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 400
    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 401
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 402
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v7, 0x40000000    # 2.0f

    invoke-static {v6, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v8, 0x41200000    # 10.0f

    invoke-static {v7, v8}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    invoke-virtual {v5, v4, v6, v4, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 403
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v7, -0x1

    const/4 v8, -0x2

    invoke-direct {v6, v7, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, v5, v6}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 406
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v8, " pandals"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v8, v8, Lcom/example/ui/ref/Palette;->muted:I

    const/high16 v9, 0x41300000    # 11.0f

    invoke-static {v6, v7, v9, v8}, Lcom/example/ui/ref/Ref;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v6

    .line 407
    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v12, 0x0

    const/high16 v13, 0x41200000    # 10.0f

    const/4 v8, -0x2

    const/4 v9, -0x2

    const/high16 v10, 0x3f800000    # 1.0f

    const/4 v11, 0x0

    invoke-static/range {v7 .. v13}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    invoke-virtual {v5, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 410
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v6

    const/4 v7, 0x1

    if-eqz v6, :cond_9c

    .line 411
    iget-object v2, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v6, v6, Lcom/example/ui/ref/Palette;->muted:I

    const-string v8, "No pandals found here yet."

    const/high16 v9, 0x41500000    # 13.0f

    invoke-static {v2, v8, v9, v6, v4}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v2

    .line 412
    const/16 v4, 0x11

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setGravity(I)V

    .line 413
    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v9, -0x1

    const/4 v10, -0x2

    const/4 v11, 0x0

    const/high16 v12, 0x42200000    # 40.0f

    invoke-static/range {v8 .. v14}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v5, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 415
    goto/16 :goto_11b

    .line 416
    :cond_9c
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v6}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v6

    .line 417
    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    const/high16 v9, 0x41900000    # 18.0f

    invoke-static {v6, v8, v9}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 418
    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v9, 0x40c00000    # 6.0f

    invoke-static {v8, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v11, 0x40800000    # 4.0f

    invoke-static {v10, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v12, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 419
    invoke-static {v12, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v12, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v12, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v11

    .line 418
    invoke-virtual {v6, v8, v10, v9, v11}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 420
    nop

    :goto_c9
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    if-ge v4, v8, :cond_10c

    .line 421
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/example/ui/ref/RefData$Pandal;

    invoke-direct {v0, v8}, Lcom/example/ui/ref/RefExplore;->pandalRow(Lcom/example/ui/ref/RefData$Pandal;)Landroid/view/View;

    move-result-object v8

    invoke-virtual {v6, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 422
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    sub-int/2addr v8, v7

    if-ge v4, v8, :cond_109

    .line 423
    new-instance v8, Landroid/view/View;

    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v8, v9}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 424
    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v9, v9, Lcom/example/ui/ref/Palette;->divider:I

    invoke-virtual {v8, v9}, Landroid/view/View;->setBackgroundColor(I)V

    .line 425
    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 426
    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v9, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v12

    .line 425
    const/4 v11, -0x1

    const/high16 v13, 0x42780000    # 62.0f

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v9

    invoke-virtual {v6, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 420
    :cond_109
    add-int/lit8 v4, v4, 0x1

    goto :goto_c9

    .line 429
    :cond_10c
    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v9, -0x1

    const/4 v10, -0x2

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-static/range {v8 .. v14}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v5, v6, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 433
    :goto_11b
    invoke-direct {v0, v3, v1, v7}, Lcom/example/ui/ref/RefExplore;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 434
    const/16 v1, 0xa

    invoke-static {v3, v1}, Lcom/example/ui/ref/Ref;->enter(Landroid/view/View;I)V

    .line 435
    return-void
.end method

.method private showRoutes()V
    .registers 15

    .line 478
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 479
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 480
    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 481
    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40000000    # 2.0f

    invoke-static {v3, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41200000    # 10.0f

    invoke-static {v4, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-virtual {v2, v1, v3, v1, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 482
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v4, -0x1

    const/4 v5, -0x2

    invoke-direct {v3, v4, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 485
    invoke-static {}, Lcom/example/ui/ref/RefData;->metro()Ljava/util/List;

    move-result-object v3

    .line 486
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v4

    const-string v5, "rf_train"

    const/high16 v6, 0x41100000    # 9.0f

    if-nez v4, :cond_6c

    .line 487
    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v7, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v7, v7, Lcom/example/ui/ref/Palette;->muted:I

    const-string v8, "Metro"

    invoke-static {v4, v8, v6, v7}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v4

    iget-object v7, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 488
    const/4 v8, -0x1

    const/4 v9, -0x2

    const/high16 v10, 0x3f800000    # 1.0f

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/high16 v13, 0x41000000    # 8.0f

    invoke-static/range {v7 .. v13}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    .line 487
    invoke-virtual {v2, v4, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 490
    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v4, v4, Lcom/example/ui/ref/Palette;->primary:I

    invoke-direct {p0, v3, v5, v4}, Lcom/example/ui/ref/RefExplore;->routeCard(Ljava/util/List;Ljava/lang/String;I)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 491
    iget-object v7, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v13, 0x0

    const/4 v10, 0x0

    invoke-static/range {v7 .. v13}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    invoke-virtual {v2, v4, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 495
    :cond_6c
    invoke-static {}, Lcom/example/ui/ref/RefData;->trains()Ljava/util/List;

    move-result-object v4

    .line 496
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_aa

    .line 497
    iget-object v7, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v8, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v8, v8, Lcom/example/ui/ref/Palette;->muted:I

    const-string v9, "Local trains"

    invoke-static {v7, v9, v6, v8}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v6

    iget-object v7, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 498
    const/4 v8, -0x1

    const/4 v9, -0x2

    const/high16 v10, 0x3f800000    # 1.0f

    const/high16 v11, 0x41900000    # 18.0f

    const/4 v12, 0x0

    const/high16 v13, 0x41000000    # 8.0f

    invoke-static/range {v7 .. v13}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    .line 497
    invoke-virtual {v2, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 500
    iget-object v6, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v6, v6, Lcom/example/ui/ref/Palette;->blue:I

    invoke-direct {p0, v4, v5, v6}, Lcom/example/ui/ref/RefExplore;->routeCard(Ljava/util/List;Ljava/lang/String;I)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 501
    iget-object v6, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v11, 0x0

    const/4 v7, -0x1

    const/4 v8, -0x2

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v6 .. v12}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v2, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 505
    :cond_aa
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_d9

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_d9

    .line 506
    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v4, v4, Lcom/example/ui/ref/Palette;->muted:I

    const-string v5, "Route information is unavailable."

    const/high16 v6, 0x41500000    # 13.0f

    invoke-static {v3, v5, v6, v4, v1}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 507
    const/16 v3, 0x11

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 508
    iget-object v4, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v5, -0x1

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/high16 v8, 0x42200000    # 40.0f

    invoke-static/range {v4 .. v10}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 512
    :cond_d9
    const-string v1, "Metro & Trains"

    const/4 v2, 0x1

    invoke-direct {p0, v0, v1, v2}, Lcom/example/ui/ref/RefExplore;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 513
    const/16 v1, 0xa

    invoke-static {v0, v1}, Lcom/example/ui/ref/Ref;->enter(Landroid/view/View;I)V

    .line 514
    return-void
.end method

.method private trailTitle(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 639
    if-nez p1, :cond_5

    const-string p1, "All Pandals"

    return-object p1

    .line 640
    :cond_5
    const-string v0, "NORTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    const-string p1, "North Kolkata"

    return-object p1

    .line 641
    :cond_10
    const-string v0, "SOUTH_KOLKATA"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    const-string p1, "South Kolkata"

    return-object p1

    .line 642
    :cond_1b
    const-string v0, "BONEDI_BARI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26

    const-string p1, "Bonedi Bari"

    return-object p1

    .line 643
    :cond_26
    const-string v0, "KALYANI"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_31

    const-string p1, "Kalyani Puja"

    return-object p1

    .line 644
    :cond_31
    const-string v0, "KOLKATA_THEME_2026"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3c

    const-string p1, "Theme Pandals"

    return-object p1

    .line 645
    :cond_3c
    const-string v0, "METRO_ROUTES"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_47

    const-string p1, "Near Metro"

    return-object p1

    .line 646
    :cond_47
    const-string v0, "LOCAL_TRAINS"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_52

    const-string p1, "Local Trains"

    return-object p1

    .line 647
    :cond_52
    const-string p1, "Pandals"

    return-object p1
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 16

    .line 61
    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 62
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41a00000    # 20.0f

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v0, v1, v4, v3, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 64
    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 65
    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v5, 0x40c00000    # 6.0f

    invoke-static {v3, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v6, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v6, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v1, v4, v3, v4, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 67
    new-instance v3, Landroid/widget/FrameLayout;

    iget-object v5, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v3, v5}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 68
    iget-object v5, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v6, p0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v6, v6, Lcom/example/ui/ref/Palette;->text:I

    const-string v7, "rf_back"

    invoke-static {v5, v7, v2, v6}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v5

    .line 69
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v7, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 70
    invoke-static {v7, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v8, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-direct {v6, v7, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 71
    const/16 v2, 0x11

    iput v2, v6, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 72
    invoke-virtual {v3, v5, v6}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 73
    const/4 v2, 0x1

    invoke-virtual {v3, v2}, Landroid/widget/FrameLayout;->setClickable(Z)V

    .line 74
    new-instance v2, Lcom/example/ui/ref/RefExplore$1;

    invoke-direct {v2, p0}, Lcom/example/ui/ref/RefExplore$1;-><init>(Lcom/example/ui/ref/RefExplore;)V

    invoke-virtual {v3, v2}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    invoke-static {v3}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 82
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v5, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 83
    const/high16 v6, 0x42200000    # 40.0f

    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v8, 0x42300000    # 44.0f

    invoke-static {v7, v8}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    invoke-direct {v2, v5, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 82
    invoke-virtual {v1, v3, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 85
    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->title:Landroid/widget/TextView;

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v5, -0x2

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-direct {v3, v4, v5, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 88
    new-instance v2, Landroid/view/View;

    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v2, v3}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 89
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v5, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 90
    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v6, v8}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-direct {v3, v5, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 89
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 92
    iget-object v8, p0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v9, -0x1

    const/4 v10, -0x2

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-static/range {v8 .. v14}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 95
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v4, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 97
    iget-object v2, p0, Lcom/example/ui/ref/RefExplore;->body:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 98
    invoke-direct {p0}, Lcom/example/ui/ref/RefExplore;->showGrid()V

    .line 99
    return-object v0
.end method

.method onBack()Z
    .registers 5

    .line 103
    iget v0, p0, Lcom/example/ui/ref/RefExplore;->depth:I

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 104
    :cond_6
    iget v0, p0, Lcom/example/ui/ref/RefExplore;->depth:I

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-ne v0, v1, :cond_1e

    .line 105
    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->lastList:Ljava/util/List;

    if-eqz v0, :cond_1a

    iget-object v0, p0, Lcom/example/ui/ref/RefExplore;->lastTitle:Ljava/lang/String;

    iget-object v1, p0, Lcom/example/ui/ref/RefExplore;->lastList:Ljava/util/List;

    iget-object v3, p0, Lcom/example/ui/ref/RefExplore;->lastTrail:Ljava/lang/String;

    invoke-direct {p0, v0, v1, v3}, Lcom/example/ui/ref/RefExplore;->showList(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    goto :goto_1d

    .line 106
    :cond_1a
    invoke-direct {p0}, Lcom/example/ui/ref/RefExplore;->showGrid()V

    .line 107
    :goto_1d
    return v2

    .line 109
    :cond_1e
    invoke-direct {p0}, Lcom/example/ui/ref/RefExplore;->showGrid()V

    .line 110
    return v2
.end method

.method showDetail(Lcom/example/ui/ref/RefData$Pandal;)V
    .registers 29

    .line 220
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    if-nez v1, :cond_7

    return-void

    .line 221
    :cond_7
    new-instance v2, Landroid/widget/ScrollView;

    iget-object v3, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v2, v3}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 222
    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 223
    iget-object v4, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v4}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 224
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v6, 0x40000000    # 2.0f

    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41400000    # 12.0f

    invoke-static {v6, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-virtual {v4, v3, v5, v3, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 225
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v6, -0x1

    const/4 v8, -0x2

    invoke-direct {v5, v6, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v4, v5}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 228
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Lcom/example/ui/ref/RefData$Pandal;->meta()Ljava/lang/String;

    move-result-object v9

    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v10, v10, Lcom/example/ui/ref/Palette;->primary:I

    const/high16 v11, 0x41200000    # 10.0f

    invoke-static {v5, v9, v11, v10}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v5

    .line 229
    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 231
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v9, v1, Lcom/example/ui/ref/RefData$Pandal;->name:Ljava/lang/String;

    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v10, v10, Lcom/example/ui/ref/Palette;->text:I

    const/high16 v11, 0x41c00000    # 24.0f

    const/4 v12, 0x1

    invoke-static {v5, v9, v11, v10, v12}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v5

    .line 232
    const v9, -0x438a3d71    # -0.015f

    invoke-virtual {v5, v9}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 233
    iget-object v13, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v14, -0x1

    const/4 v15, -0x2

    const/16 v16, 0x0

    const/high16 v17, 0x40c00000    # 6.0f

    invoke-static/range {v13 .. v19}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v9

    invoke-virtual {v4, v5, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 236
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 237
    iget-boolean v9, v1, Lcom/example/ui/ref/RefData$Pandal;->mustVisit:Z

    const/high16 v10, 0x41280000    # 10.5f

    const/high16 v11, 0x40400000    # 3.0f

    const/high16 v13, 0x41100000    # 9.0f

    if-eqz v9, :cond_f6

    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->showBadges()Z

    move-result v9

    if-eqz v9, :cond_f6

    .line 238
    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v14, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v14, v14, Lcom/example/ui/ref/Palette;->amber:I

    const-string v15, "rf_star"

    invoke-static {v9, v15, v7, v14}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v9

    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v15, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 239
    invoke-static {v15, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v15

    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v6, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-direct {v14, v15, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 238
    invoke-virtual {v5, v9, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 240
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v7, v7, Lcom/example/ui/ref/Palette;->muted:I

    const-string v9, "Must visit"

    invoke-static {v6, v9, v10, v7}, Lcom/example/ui/ref/Ref;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v6

    .line 241
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v7, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 243
    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v9, 0x40a00000    # 5.0f

    invoke-static {v8, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v8

    iput v8, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 244
    invoke-virtual {v5, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 245
    new-instance v6, Landroid/view/View;

    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v6, v7}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 246
    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v7, v7, Lcom/example/ui/ref/Palette;->faint:I

    invoke-virtual {v6, v7}, Landroid/view/View;->setBackgroundColor(I)V

    .line 247
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 248
    invoke-static {v8, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v8

    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v9, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-direct {v7, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 249
    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v8, v13}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v8

    iput v8, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 250
    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v8, v13}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v8

    iput v8, v7, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 251
    invoke-virtual {v5, v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 253
    :cond_f6
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v7, v1, Lcom/example/ui/ref/RefData$Pandal;->trail:Ljava/lang/String;

    invoke-direct {v0, v7}, Lcom/example/ui/ref/RefExplore;->trailTitle(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v8, v8, Lcom/example/ui/ref/Palette;->muted:I

    invoke-static {v6, v7, v10, v8}, Lcom/example/ui/ref/Ref;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 254
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v18, -0x2

    const/16 v19, -0x2

    const/16 v20, 0x0

    const/high16 v21, 0x40c00000    # 6.0f

    move-object/from16 v17, v6

    invoke-static/range {v17 .. v23}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v4, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 257
    iget-object v5, v1, Lcom/example/ui/ref/RefData$Pandal;->highlight:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    const/high16 v6, 0x41500000    # 13.0f

    const/high16 v7, 0x41900000    # 18.0f

    const/high16 v8, 0x41700000    # 15.0f

    const/high16 v9, 0x41800000    # 16.0f

    if-lez v5, :cond_1a3

    .line 258
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 259
    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    invoke-static {v5, v10, v7}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 260
    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v14, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v15, 0x41600000    # 14.0f

    invoke-static {v14, v15}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v14

    iget-object v15, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 261
    invoke-static {v15, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v15

    iget-object v12, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v12, v8}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v12

    .line 260
    invoke-virtual {v5, v10, v14, v15, v12}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 262
    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v12, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v12, v12, Lcom/example/ui/ref/Palette;->muted:I

    const-string v14, "About"

    invoke-static {v10, v14, v13, v12}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v10

    invoke-virtual {v5, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 263
    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v12, v1, Lcom/example/ui/ref/RefData$Pandal;->highlight:Ljava/lang/String;

    iget-object v14, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v14, v14, Lcom/example/ui/ref/Palette;->text:I

    invoke-static {v10, v12, v6, v14, v3}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v10

    .line 264
    iget-object v12, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v12, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v11

    int-to-float v11, v11

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-virtual {v10, v11, v12}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 265
    iget-object v11, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v19, -0x1

    const/16 v20, -0x2

    const/16 v21, 0x0

    const/high16 v22, 0x41000000    # 8.0f

    move-object/from16 v18, v11

    invoke-static/range {v18 .. v24}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v11

    invoke-virtual {v5, v10, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 267
    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v22, 0x41900000    # 18.0f

    move-object/from16 v18, v10

    invoke-static/range {v18 .. v24}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v10

    invoke-virtual {v4, v5, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 271
    :cond_1a3
    iget-object v5, v1, Lcom/example/ui/ref/RefData$Pandal;->metro:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_1ad

    const/4 v5, 0x1

    goto :goto_1ae

    :cond_1ad
    move v5, v3

    .line 272
    :goto_1ae
    iget-object v10, v1, Lcom/example/ui/ref/RefData$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_1b8

    const/4 v10, 0x1

    goto :goto_1b9

    :cond_1b8
    move v10, v3

    .line 273
    :goto_1b9
    iget-object v11, v1, Lcom/example/ui/ref/RefData$Pandal;->food:Ljava/lang/String;

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v11

    if-lez v11, :cond_1c3

    const/4 v11, 0x1

    goto :goto_1c4

    :cond_1c3
    move v11, v3

    .line 274
    :goto_1c4
    if-nez v5, :cond_1ca

    if-nez v10, :cond_1ca

    if-eqz v11, :cond_24d

    .line 275
    :cond_1ca
    iget-object v12, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v12}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v12

    .line 276
    iget-object v14, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    invoke-static {v12, v14, v7}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 277
    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v7, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v14, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v15, 0x40c00000    # 6.0f

    invoke-static {v14, v15}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v14

    iget-object v3, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 278
    invoke-static {v3, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v8, v15}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v8

    .line 277
    invoke-virtual {v12, v7, v14, v3, v8}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 279
    iget-object v3, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v7, v7, Lcom/example/ui/ref/Palette;->muted:I

    const-string v8, "Getting there"

    invoke-static {v3, v8, v13, v7}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v3

    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 280
    const/16 v21, -0x1

    const/16 v22, -0x2

    const/16 v23, 0x0

    const/high16 v24, 0x41200000    # 10.0f

    const/16 v25, 0x0

    const/high16 v26, 0x40000000    # 2.0f

    move-object/from16 v20, v7

    invoke-static/range {v20 .. v26}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    .line 279
    invoke-virtual {v12, v3, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 282
    if-eqz v5, :cond_220

    const-string v3, "Nearest metro"

    iget-object v5, v1, Lcom/example/ui/ref/RefData$Pandal;->metro:Ljava/lang/String;

    const-string v7, "rf_train"

    invoke-direct {v0, v12, v7, v3, v5}, Lcom/example/ui/ref/RefExplore;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 283
    :cond_220
    if-eqz v10, :cond_22b

    const-string v3, "Public toilets"

    iget-object v5, v1, Lcom/example/ui/ref/RefData$Pandal;->toilet:Ljava/lang/String;

    const-string v7, "rf_pin"

    invoke-direct {v0, v12, v7, v3, v5}, Lcom/example/ui/ref/RefExplore;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 284
    :cond_22b
    if-eqz v11, :cond_236

    const-string v3, "Food nearby"

    iget-object v5, v1, Lcom/example/ui/ref/RefData$Pandal;->food:Ljava/lang/String;

    const-string v7, "rf_heart"

    invoke-direct {v0, v12, v7, v3, v5}, Lcom/example/ui/ref/RefExplore;->info(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 285
    :cond_236
    iget-object v3, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v21, -0x1

    const/16 v22, -0x2

    const/16 v23, 0x0

    const/high16 v24, 0x41400000    # 12.0f

    move-object/from16 v20, v3

    invoke-static/range {v20 .. v26}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v4, v12, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 289
    :cond_24d
    iget-object v3, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const-string v5, "Open in Maps"

    const/4 v7, -0x1

    const/4 v8, 0x1

    invoke-static {v3, v5, v6, v7, v8}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v3

    .line 290
    const/16 v5, 0x11

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setGravity(I)V

    .line 291
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v5, v5, Lcom/example/ui/ref/Palette;->primary:I

    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v5, v6, v9}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 292
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41700000    # 15.0f

    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    const/4 v7, 0x0

    invoke-virtual {v3, v7, v5, v7, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 293
    new-instance v5, Lcom/example/ui/ref/RefExplore$6;

    invoke-direct {v5, v0, v1}, Lcom/example/ui/ref/RefExplore$6;-><init>(Lcom/example/ui/ref/RefExplore;Lcom/example/ui/ref/RefData$Pandal;)V

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 299
    invoke-static {v3}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 300
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v7, -0x1

    const/4 v8, -0x2

    const/4 v9, 0x0

    const/high16 v10, 0x41900000    # 18.0f

    invoke-static/range {v6 .. v12}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v4, v3, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 303
    const/16 v1, 0x14

    const/16 v3, 0x1e

    invoke-static {v4, v1, v3}, Lcom/example/ui/ref/Ref;->stagger(Landroid/widget/LinearLayout;II)V

    .line 304
    const-string v1, "Pandal Details"

    const/4 v3, 0x2

    invoke-direct {v0, v2, v1, v3}, Lcom/example/ui/ref/RefExplore;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 305
    return-void
.end method

.method showDetailRoot(Lcom/example/ui/ref/RefData$Pandal;)V
    .registers 3

    .line 213
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/example/ui/ref/RefExplore;->lastList:Ljava/util/List;

    .line 214
    iput-object v0, p0, Lcom/example/ui/ref/RefExplore;->lastTitle:Ljava/lang/String;

    .line 215
    iput-object v0, p0, Lcom/example/ui/ref/RefExplore;->lastTrail:Ljava/lang/String;

    .line 216
    invoke-virtual {p0, p1}, Lcom/example/ui/ref/RefExplore;->showDetail(Lcom/example/ui/ref/RefData$Pandal;)V

    .line 217
    return-void
.end method

.method showSearch()V
    .registers 18

    .line 114
    move-object/from16 v0, p0

    new-instance v1, Landroid/widget/ScrollView;

    iget-object v2, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v1, v2}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 115
    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 116
    iget-object v3, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v3}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 117
    iget-object v4, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v5, 0x40800000    # 4.0f

    invoke-static {v4, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41200000    # 10.0f

    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-virtual {v3, v2, v4, v2, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 118
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    const/4 v7, -0x2

    invoke-direct {v4, v5, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v3, v4}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 121
    iget-object v4, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v4}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 122
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v5, v5, Lcom/example/ui/ref/Palette;->card:I

    iget-object v8, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41800000    # 16.0f

    invoke-static {v5, v8, v9}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 123
    invoke-static {v4, v9}, Lcom/example/ui/ref/Ref;->outline(Landroid/view/View;F)V

    .line 124
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v8, 0x41600000    # 14.0f

    invoke-static {v5, v8}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v9, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-virtual {v4, v5, v2, v9, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 126
    iget-object v5, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v9, v9, Lcom/example/ui/ref/Palette;->muted:I

    const-string v10, "rf_search"

    const/high16 v11, 0x41900000    # 18.0f

    invoke-static {v5, v10, v11, v9}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v5

    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 127
    invoke-static {v10, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v12, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v12, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v11

    invoke-direct {v9, v10, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 126
    invoke-virtual {v4, v5, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 129
    new-instance v5, Landroid/widget/EditText;

    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-direct {v5, v9}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 130
    const-string v9, "Search pandals or zones"

    invoke-virtual {v5, v9}, Landroid/widget/EditText;->setHint(Ljava/lang/CharSequence;)V

    .line 131
    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v9, v9, Lcom/example/ui/ref/Palette;->faint:I

    invoke-virtual {v5, v9}, Landroid/widget/EditText;->setHintTextColor(I)V

    .line 132
    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v9, v9, Lcom/example/ui/ref/Palette;->text:I

    invoke-virtual {v5, v9}, Landroid/widget/EditText;->setTextColor(I)V

    .line 133
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->fontScale()F

    move-result v9

    mul-float/2addr v9, v8

    invoke-virtual {v5, v9}, Landroid/widget/EditText;->setTextSize(F)V

    .line 134
    invoke-virtual {v5, v2}, Landroid/widget/EditText;->setBackgroundColor(I)V

    .line 135
    const/4 v8, 0x1

    invoke-virtual {v5, v8}, Landroid/widget/EditText;->setSingleLine(Z)V

    .line 136
    invoke-virtual {v5, v8}, Landroid/widget/EditText;->setInputType(I)V

    .line 137
    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v9, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-virtual {v5, v6, v2, v2, v2}, Landroid/widget/EditText;->setPadding(IIII)V

    .line 138
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v9, 0x42480000    # 50.0f

    invoke-static {v6, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-virtual {v5, v6}, Landroid/widget/EditText;->setMinHeight(I)V

    .line 139
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-direct {v6, v2, v7, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 141
    invoke-virtual {v4, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 143
    iget-object v2, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->p:Lcom/example/ui/ref/Palette;

    iget v6, v6, Lcom/example/ui/ref/Palette;->faint:I

    const-string v7, "rf_close"

    const/high16 v9, 0x41700000    # 15.0f

    invoke-static {v2, v7, v9, v6}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v2

    .line 144
    iget-object v6, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41000000    # 8.0f

    invoke-static {v6, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v9, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 145
    invoke-static {v10, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    iget-object v11, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v11, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    .line 144
    invoke-virtual {v2, v6, v9, v10, v7}, Landroid/widget/ImageView;->setPadding(IIII)V

    .line 146
    invoke-virtual {v2, v8}, Landroid/widget/ImageView;->setClickable(Z)V

    .line 147
    new-instance v6, Lcom/example/ui/ref/RefExplore$2;

    invoke-direct {v6, v0, v5}, Lcom/example/ui/ref/RefExplore$2;-><init>(Lcom/example/ui/ref/RefExplore;Landroid/widget/EditText;)V

    invoke-virtual {v2, v6}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 153
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v7, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    .line 154
    const/high16 v9, 0x41f80000    # 31.0f

    invoke-static {v7, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v10, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v9

    invoke-direct {v6, v7, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 153
    invoke-virtual {v4, v2, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 156
    iget-object v10, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/4 v11, -0x1

    const/4 v12, -0x2

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v10 .. v16}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v3, v4, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 159
    iget-object v2, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 160
    iget-object v9, v0, Lcom/example/ui/ref/RefExplore;->activity:Landroid/app/Activity;

    const/4 v10, -0x1

    const/4 v11, -0x2

    const/4 v12, 0x0

    const/high16 v13, 0x41800000    # 16.0f

    invoke-static/range {v9 .. v15}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v3, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 163
    new-instance v3, Lcom/example/ui/ref/RefExplore$3;

    invoke-direct {v3, v0, v2, v5}, Lcom/example/ui/ref/RefExplore$3;-><init>(Lcom/example/ui/ref/RefExplore;Landroid/widget/LinearLayout;Landroid/widget/EditText;)V

    .line 170
    new-instance v2, Lcom/example/ui/ref/RefExplore$4;

    invoke-direct {v2, v0, v3}, Lcom/example/ui/ref/RefExplore$4;-><init>(Lcom/example/ui/ref/RefExplore;Ljava/lang/Runnable;)V

    invoke-virtual {v5, v2}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 183
    const-string v2, "Search"

    invoke-direct {v0, v1, v2, v8}, Lcom/example/ui/ref/RefExplore;->setBody(Landroid/view/View;Ljava/lang/String;I)V

    .line 184
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    .line 186
    invoke-virtual {v5}, Landroid/widget/EditText;->requestFocus()Z

    .line 187
    new-instance v1, Lcom/example/ui/ref/RefExplore$5;

    invoke-direct {v1, v0, v5}, Lcom/example/ui/ref/RefExplore$5;-><init>(Lcom/example/ui/ref/RefExplore;Landroid/widget/EditText;)V

    const-wide/16 v2, 0xb4

    invoke-virtual {v5, v1, v2, v3}, Landroid/widget/EditText;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 197
    return-void
.end method

.method showTrail(Ljava/lang/String;)V
    .registers 5

    .line 200
    invoke-direct {p0, p1}, Lcom/example/ui/ref/RefExplore;->trailTitle(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 202
    if-nez p1, :cond_1a

    .line 203
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 204
    invoke-static {}, Lcom/example/ui/ref/RefData;->all()Ljava/util/List;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 205
    invoke-static {}, Lcom/example/ui/ref/RefData;->theme()Ljava/util/List;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1e

    .line 207
    :cond_1a
    invoke-static {p1}, Lcom/example/ui/ref/RefData;->forTrail(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    .line 209
    :goto_1e
    invoke-direct {p0, v0, v1, p1}, Lcom/example/ui/ref/RefExplore;->showList(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    .line 210
    return-void
.end method
