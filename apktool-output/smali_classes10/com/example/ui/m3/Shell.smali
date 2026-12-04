.class final Lcom/example/ui/m3/Shell;
.super Ljava/lang/Object;
.source "Shell.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/example/ui/m3/Shell$Host;
    }
.end annotation


# static fields
.field static final BONEDI:I = 0x2

.field static final EXPLORE:I = 0x0

.field static final HOME:I = 0x0

.field static final METRO:I = 0x3

.field private static final NAV_ICONS:[Ljava/lang/String;

.field private static final NAV_KEYS:[Ljava/lang/String;

.field private static final NAV_LABELS:[Ljava/lang/String;

.field static final NORTH:I = 0x0

.field static final SETTINGS:I = 0x5

.field static final SOUTH:I = 0x1

.field static final TAB_COUNT:I = 0x5

.field static final TRAIN:I = 0x4

.field static final TRIPS:I


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final content:Landroid/widget/FrameLayout;

.field private current:I

.field private final host:Lcom/example/ui/m3/Shell$Host;

.field private final icons:[Landroid/widget/ImageView;

.field private final indicators:[Landroid/view/View;

.field private final labels:[Landroid/widget/TextView;

.field private final navBar:Landroid/widget/LinearLayout;

.field private final navHost:Landroid/widget/FrameLayout;

.field private final root:Landroid/widget/FrameLayout;

.field private final screens:[Lcom/example/ui/m3/ExploreScreen;

.field private settings:Lcom/example/ui/m3/SettingsScreen;

.field private settingsShown:Z

.field private settingsView:Landroid/view/View;

.field final t:Lcom/example/ui/m3/Tokens;

.field private final tabs:[Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .registers 5

    .line 49
    const-string v0, "rf_layers"

    const-string v1, "rf_train"

    const-string v2, "rf_city"

    const-string v3, "rf_temple"

    filled-new-array {v2, v3, v0, v1, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/m3/Shell;->NAV_ICONS:[Ljava/lang/String;

    .line 51
    const-string v0, "Metro"

    const-string v1, "Train"

    const-string v2, "North"

    const-string v3, "South"

    const-string v4, "Bonedi Bari"

    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/m3/Shell;->NAV_LABELS:[Ljava/lang/String;

    .line 53
    const-string v0, "METRO_ROUTES"

    const-string v1, "TRAIN_ROUTES"

    const-string v2, "NORTH_KOLKATA"

    const-string v3, "SOUTH_KOLKATA"

    const-string v4, "BONEDI_BARI"

    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/m3/Shell;->NAV_KEYS:[Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;)V
    .registers 5

    .line 75
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 63
    const/4 v0, 0x5

    new-array v1, v0, [Landroid/view/View;

    iput-object v1, p0, Lcom/example/ui/m3/Shell;->indicators:[Landroid/view/View;

    .line 64
    new-array v1, v0, [Landroid/widget/ImageView;

    iput-object v1, p0, Lcom/example/ui/m3/Shell;->icons:[Landroid/widget/ImageView;

    .line 65
    new-array v1, v0, [Landroid/widget/TextView;

    iput-object v1, p0, Lcom/example/ui/m3/Shell;->labels:[Landroid/widget/TextView;

    .line 67
    const/4 v1, 0x0

    iput v1, p0, Lcom/example/ui/m3/Shell;->current:I

    .line 68
    new-array v2, v0, [Landroid/view/View;

    iput-object v2, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    .line 69
    new-array v0, v0, [Lcom/example/ui/m3/ExploreScreen;

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->screens:[Lcom/example/ui/m3/ExploreScreen;

    .line 73
    iput-boolean v1, p0, Lcom/example/ui/m3/Shell;->settingsShown:Z

    .line 319
    new-instance v0, Lcom/example/ui/m3/Shell$4;

    invoke-direct {v0, p0}, Lcom/example/ui/m3/Shell$4;-><init>(Lcom/example/ui/m3/Shell;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->host:Lcom/example/ui/m3/Shell$Host;

    .line 76
    iput-object p1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 77
    invoke-static {p1}, Lcom/example/ui/m3/Tokens;->of(Landroid/content/Context;)Lcom/example/ui/m3/Tokens;

    move-result-object v0

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    .line 78
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    .line 79
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    .line 80
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;

    .line 81
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    .line 82
    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/m3/Shell;)Landroid/widget/FrameLayout;
    .registers 1

    .line 19
    iget-object p0, p0, Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;

    return-object p0
.end method

.method static synthetic access$100(Lcom/example/ui/m3/Shell;)Landroid/app/Activity;
    .registers 1

    .line 19
    iget-object p0, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$200(Lcom/example/ui/m3/Shell;)Landroid/widget/FrameLayout;
    .registers 1

    .line 19
    iget-object p0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    return-object p0
.end method

.method static synthetic access$300(Lcom/example/ui/m3/Shell;)V
    .registers 1

    .line 19
    invoke-direct {p0}, Lcom/example/ui/m3/Shell;->hideSettings()V

    return-void
.end method

.method static synthetic access$400(Lcom/example/ui/m3/Shell;)I
    .registers 1

    .line 19
    iget p0, p0, Lcom/example/ui/m3/Shell;->current:I

    return p0
.end method

.method static synthetic access$500(Lcom/example/ui/m3/Shell;)[Lcom/example/ui/m3/ExploreScreen;
    .registers 1

    .line 19
    iget-object p0, p0, Lcom/example/ui/m3/Shell;->screens:[Lcom/example/ui/m3/ExploreScreen;

    return-object p0
.end method

.method private currentContent()Landroid/view/View;
    .registers 3

    .line 215
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getChildCount()I

    move-result v0

    if-lez v0, :cond_10

    iget-object v0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    goto :goto_11

    :cond_10
    const/4 v0, 0x0

    :goto_11
    return-object v0
.end method

.method private errorView(ILjava/lang/Throwable;)Landroid/view/View;
    .registers 15

    .line 242
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 243
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 244
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v2, 0x42000000    # 32.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v4, 0x42400000    # 48.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 245
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v6, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 244
    invoke-virtual {v0, v1, v3, v5, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 246
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->error:I

    const-string v5, "rf_info"

    invoke-static {v1, v5, v2, v3}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 247
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v6, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-direct {v3, v5, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 246
    invoke-virtual {v0, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 248
    iget-object v6, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v9, v1, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v10, 0x1

    const/4 v11, 0x0

    const-string v7, "This section could not load"

    const/high16 v8, 0x41900000    # 18.0f

    invoke-static/range {v6 .. v11}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v1

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 250
    const/4 v6, -0x2

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41400000    # 12.0f

    const/4 v10, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    .line 248
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 252
    if-nez p2, :cond_6e

    const-string p2, ""

    goto :goto_72

    :cond_6e
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    .line 253
    :goto_72
    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    if-eqz p2, :cond_7e

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_7d

    goto :goto_7e

    .line 254
    :cond_7d
    goto :goto_80

    :cond_7e
    :goto_7e
    const-string p2, "Please try again."

    :goto_80
    move-object v6, p2

    iget-object p2, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v8, p2, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    .line 253
    const/high16 v7, 0x41480000    # 12.5f

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p2

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 256
    const/4 v6, -0x2

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41000000    # 8.0f

    const/4 v11, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 253
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 258
    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v6, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    new-instance v10, Lcom/example/ui/m3/Shell$3;

    invoke-direct {v10, p0, p1}, Lcom/example/ui/m3/Shell$3;-><init>(Lcom/example/ui/m3/Shell;I)V

    const-string v7, "Retry"

    const-string v8, "rf_back"

    const/4 v9, 0x0

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object p1

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object p2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 265
    invoke-static {p2, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    .line 264
    const/4 v6, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41c00000    # 24.0f

    const/4 v10, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p2

    .line 258
    invoke-virtual {v0, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 266
    return-object v0
.end method

.method private hideSettings()V
    .registers 2

    .line 238
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/example/ui/m3/Shell;->settingsShown:Z

    .line 239
    return-void
.end method

.method private navItem(I)Landroid/view/View;
    .registers 19

    .line 137
    move-object/from16 v0, p0

    move/from16 v1, p1

    new-instance v2, Landroid/widget/FrameLayout;

    iget-object v3, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-direct {v2, v3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 138
    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/widget/FrameLayout;->setClickable(Z)V

    .line 139
    sget-object v4, Lcom/example/ui/m3/Shell;->NAV_LABELS:[Ljava/lang/String;

    aget-object v4, v4, v1

    invoke-virtual {v2, v4}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 141
    new-instance v4, Landroid/view/View;

    iget-object v5, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-direct {v4, v5}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 142
    iget-object v5, v0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->secondaryContainer:I

    iget-object v6, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const v7, 0x4479c000    # 999.0f

    invoke-static {v5, v6, v7}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 143
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v6, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 144
    const/high16 v7, 0x42600000    # 56.0f

    invoke-static {v6, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v7, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v8, 0x42000000    # 32.0f

    invoke-static {v7, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    invoke-direct {v5, v6, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 145
    const/16 v6, 0x11

    iput v6, v5, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 146
    invoke-virtual {v2, v4, v5}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 148
    iget-object v5, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 149
    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 150
    iget-object v7, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    sget-object v8, Lcom/example/ui/m3/Shell;->NAV_ICONS:[Ljava/lang/String;

    aget-object v8, v8, v1

    iget-object v9, v0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v9, v9, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/high16 v10, 0x41b00000    # 22.0f

    invoke-static {v7, v8, v10, v9}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v7

    .line 151
    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v9, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v9, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v11, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v11, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    invoke-direct {v8, v9, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v7, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 152
    iget-object v11, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    sget-object v8, Lcom/example/ui/m3/Shell;->NAV_LABELS:[Ljava/lang/String;

    aget-object v12, v8, v1

    iget-object v8, v0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v14, v8, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v15, 0x0

    const v16, 0x3c23d70a    # 0.01f

    const/high16 v13, 0x41300000    # 11.0f

    invoke-static/range {v11 .. v16}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v8

    .line 154
    invoke-virtual {v8, v3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 155
    sget-object v3, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v8, v3}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 156
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v9, -0x2

    invoke-direct {v3, v9, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 158
    iget-object v10, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v11, 0x40400000    # 3.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 159
    invoke-virtual {v5, v8, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 160
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v3, v9, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 162
    iput v6, v3, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 163
    invoke-virtual {v2, v5, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 165
    iget-object v3, v0, Lcom/example/ui/m3/Shell;->indicators:[Landroid/view/View;

    aput-object v4, v3, v1

    .line 166
    iget-object v3, v0, Lcom/example/ui/m3/Shell;->icons:[Landroid/widget/ImageView;

    aput-object v7, v3, v1

    .line 167
    iget-object v3, v0, Lcom/example/ui/m3/Shell;->labels:[Landroid/widget/TextView;

    aput-object v8, v3, v1

    .line 169
    new-instance v3, Lcom/example/ui/m3/Shell$2;

    invoke-direct {v3, v0, v1}, Lcom/example/ui/m3/Shell$2;-><init>(Lcom/example/ui/m3/Shell;I)V

    invoke-virtual {v2, v3}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 178
    return-object v2
.end method

.method private paintNav()V
    .registers 7

    .line 281
    const/4 v0, 0x0

    move v1, v0

    :goto_2
    const/4 v2, 0x5

    if-ge v1, v2, :cond_51

    .line 282
    iget-boolean v2, p0, Lcom/example/ui/m3/Shell;->settingsShown:Z

    const/4 v3, 0x1

    if-nez v2, :cond_10

    iget v2, p0, Lcom/example/ui/m3/Shell;->current:I

    if-ne v1, v2, :cond_10

    move v2, v3

    goto :goto_11

    :cond_10
    move v2, v0

    .line 283
    :goto_11
    iget-object v4, p0, Lcom/example/ui/m3/Shell;->indicators:[Landroid/view/View;

    aget-object v4, v4, v1

    if-eqz v2, :cond_19

    move v5, v0

    goto :goto_1a

    :cond_19
    const/4 v5, 0x4

    :goto_1a
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 284
    iget-object v4, p0, Lcom/example/ui/m3/Shell;->icons:[Landroid/widget/ImageView;

    aget-object v4, v4, v1

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    if-eqz v2, :cond_28

    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSecondaryContainer:I

    goto :goto_2a

    :cond_28
    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    :goto_2a
    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 285
    iget-object v4, p0, Lcom/example/ui/m3/Shell;->labels:[Landroid/widget/TextView;

    aget-object v4, v4, v1

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    if-eqz v2, :cond_38

    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSecondaryContainer:I

    goto :goto_3a

    :cond_38
    iget v5, v5, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    :goto_3a
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 286
    iget-object v4, p0, Lcom/example/ui/m3/Shell;->labels:[Landroid/widget/TextView;

    aget-object v4, v4, v1

    .line 287
    if-eqz v2, :cond_44

    goto :goto_45

    .line 288
    :cond_44
    move v3, v0

    .line 286
    :goto_45
    const-string v2, "sans-serif"

    invoke-static {v2, v3}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v2

    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 281
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 290
    :cond_51
    return-void
.end method

.method private showSettings()V
    .registers 6

    .line 219
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;

    if-nez v0, :cond_22

    .line 221
    :try_start_4
    new-instance v0, Lcom/example/ui/m3/SettingsScreen;

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->host:Lcom/example/ui/m3/Shell$Host;

    invoke-direct {v0, v1, v2, v3}, Lcom/example/ui/m3/SettingsScreen;-><init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->settings:Lcom/example/ui/m3/SettingsScreen;

    .line 222
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->settings:Lcom/example/ui/m3/SettingsScreen;

    invoke-virtual {v0}, Lcom/example/ui/m3/SettingsScreen;->build()Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;
    :try_end_19
    .catchall {:try_start_4 .. :try_end_19} :catchall_1a

    .line 225
    goto :goto_22

    .line 223
    :catchall_1a
    move-exception v0

    .line 224
    const/4 v1, 0x5

    invoke-direct {p0, v1, v0}, Lcom/example/ui/m3/Shell;->errorView(ILjava/lang/Throwable;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;

    .line 227
    :cond_22
    :goto_22
    invoke-direct {p0}, Lcom/example/ui/m3/Shell;->currentContent()Landroid/view/View;

    move-result-object v0

    .line 228
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 229
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;

    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v4, -0x1

    invoke-direct {v3, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v2, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 231
    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/example/ui/m3/Shell;->settingsShown:Z

    .line 233
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 234
    if-eqz v0, :cond_48

    iget-object v0, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;

    invoke-direct {p0, v0}, Lcom/example/ui/m3/Shell;->transition(Landroid/view/View;)V

    .line 235
    :cond_48
    return-void
.end method

.method private transition(Landroid/view/View;)V
    .registers 6

    .line 270
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result v0

    const/high16 v1, 0x3f800000    # 1.0f

    if-eqz v0, :cond_c

    .line 271
    invoke-virtual {p1, v1}, Landroid/view/View;->setAlpha(F)V

    .line 272
    return-void

    .line 274
    :cond_c
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 275
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41200000    # 10.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {p1, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 276
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 277
    const/16 v0, 0xf0

    invoke-static {v0}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result v0

    int-to-long v0, v0

    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 278
    return-void
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 9

    .line 85
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v1, v1, Lcom/example/ui/m3/Tokens;->background:I

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 86
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 87
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipToPadding(Z)V

    .line 88
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 89
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v4, -0x1

    invoke-direct {v3, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 93
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 94
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v0, v4, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 96
    const/16 v2, 0x50

    iput v2, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 97
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41800000    # 16.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 98
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 99
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41400000    # 12.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 100
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;

    invoke-virtual {v2, v3, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 102
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 103
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    const/16 v2, 0x11

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 104
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v5, 0x42200000    # 40.0f

    invoke-static {v2, v3, v5}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 105
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget-boolean v3, v3, Lcom/example/ui/m3/Tokens;->dark:Z

    const/high16 v5, 0x40c00000    # 6.0f

    if-eqz v3, :cond_8b

    const/high16 v3, 0x40400000    # 3.0f

    goto :goto_8c

    :cond_8b
    move v3, v5

    :goto_8c
    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setElevation(F)V

    .line 106
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v2, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v3, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v6, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 107
    invoke-static {v6, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v7, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v7, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    .line 106
    invoke-virtual {v0, v2, v3, v6, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 108
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 109
    const/high16 v6, 0x42900000    # 72.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-direct {v3, v4, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 108
    invoke-virtual {v0, v2, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 111
    move v0, v1

    :goto_c6
    const/4 v2, 0x5

    if-ge v0, v2, :cond_dc

    .line 112
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    invoke-direct {p0, v0}, Lcom/example/ui/m3/Shell;->navItem(I)Landroid/view/View;

    move-result-object v3

    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v5, v1, v4, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v2, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 111
    add-int/lit8 v0, v0, 0x1

    goto :goto_c6

    .line 116
    :cond_dc
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    new-instance v2, Lcom/example/ui/m3/Shell$1;

    invoke-direct {v2, p0}, Lcom/example/ui/m3/Shell$1;-><init>(Lcom/example/ui/m3/Shell;)V

    invoke-virtual {v0, v2}, Landroid/widget/FrameLayout;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 132
    invoke-virtual {p0, v1}, Lcom/example/ui/m3/Shell;->go(I)V

    .line 133
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    return-object v0
.end method

.method go(I)V
    .registers 8

    .line 182
    const/4 v0, 0x5

    if-ne p1, v0, :cond_7

    .line 183
    invoke-direct {p0}, Lcom/example/ui/m3/Shell;->showSettings()V

    .line 184
    return-void

    .line 186
    :cond_7
    const/4 v1, 0x0

    if-ltz p1, :cond_c

    if-lt p1, v0, :cond_d

    :cond_c
    move p1, v1

    .line 188
    :cond_d
    invoke-direct {p0}, Lcom/example/ui/m3/Shell;->hideSettings()V

    .line 190
    invoke-direct {p0}, Lcom/example/ui/m3/Shell;->currentContent()Landroid/view/View;

    move-result-object v0

    .line 191
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aget-object v2, v2, p1

    if-nez v2, :cond_46

    .line 193
    :try_start_1a
    new-instance v2, Lcom/example/ui/m3/ExploreScreen;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v4, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->host:Lcom/example/ui/m3/Shell$Host;

    invoke-direct {v2, v3, v4, v5}, Lcom/example/ui/m3/ExploreScreen;-><init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V

    .line 194
    iget-object v3, p0, Lcom/example/ui/m3/Shell;->screens:[Lcom/example/ui/m3/ExploreScreen;

    aput-object v2, v3, p1

    .line 195
    invoke-virtual {v2}, Lcom/example/ui/m3/ExploreScreen;->build()Landroid/view/View;

    move-result-object v2

    .line 196
    iget-object v3, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aput-object v2, v3, p1

    .line 197
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->screens:[Lcom/example/ui/m3/ExploreScreen;

    aget-object v2, v2, p1

    sget-object v3, Lcom/example/ui/m3/Shell;->NAV_KEYS:[Ljava/lang/String;

    aget-object v3, v3, p1

    invoke-virtual {v2, v3}, Lcom/example/ui/m3/ExploreScreen;->showTrail(Ljava/lang/String;)V
    :try_end_3c
    .catchall {:try_start_1a .. :try_end_3c} :catchall_3d

    .line 200
    goto :goto_46

    .line 198
    :catchall_3d
    move-exception v2

    .line 199
    iget-object v3, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    invoke-direct {p0, p1, v2}, Lcom/example/ui/m3/Shell;->errorView(ILjava/lang/Throwable;)Landroid/view/View;

    move-result-object v2

    aput-object v2, v3, p1

    .line 203
    :cond_46
    :goto_46
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v2}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 204
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aget-object v3, v3, p1

    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    invoke-direct {v4, v5, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v3, v4}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 207
    iget v2, p0, Lcom/example/ui/m3/Shell;->current:I

    if-eq v2, p1, :cond_60

    const/4 v2, 0x1

    goto :goto_61

    :cond_60
    move v2, v1

    .line 208
    :goto_61
    iput p1, p0, Lcom/example/ui/m3/Shell;->current:I

    .line 209
    invoke-direct {p0}, Lcom/example/ui/m3/Shell;->paintNav()V

    .line 210
    iget-object v3, p0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    invoke-virtual {v3, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 211
    if-eqz v2, :cond_76

    if-eqz v0, :cond_76

    iget-object v0, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aget-object p1, v0, p1

    invoke-direct {p0, p1}, Lcom/example/ui/m3/Shell;->transition(Landroid/view/View;)V

    .line 212
    :cond_76
    return-void
.end method

.method invalidate(I)V
    .registers 5

    .line 293
    const/4 v0, 0x0

    const/4 v1, 0x5

    if-ne p1, v1, :cond_13

    .line 294
    iput-object v0, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;

    .line 295
    iget-boolean p1, p0, Lcom/example/ui/m3/Shell;->settingsShown:Z

    if-eqz p1, :cond_12

    .line 296
    iget-object p1, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 297
    invoke-direct {p0}, Lcom/example/ui/m3/Shell;->showSettings()V

    .line 299
    :cond_12
    return-void

    .line 301
    :cond_13
    if-ltz p1, :cond_47

    if-lt p1, v1, :cond_18

    goto :goto_47

    .line 302
    :cond_18
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aget-object v1, v1, p1

    if-eqz v1, :cond_33

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aget-object v1, v1, p1

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    if-ne v1, v2, :cond_33

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aget-object v2, v2, p1

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 303
    :cond_33
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aput-object v0, v1, p1

    .line 304
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->screens:[Lcom/example/ui/m3/ExploreScreen;

    aput-object v0, v1, p1

    .line 305
    iget v0, p0, Lcom/example/ui/m3/Shell;->current:I

    if-ne v0, p1, :cond_46

    iget-boolean v0, p0, Lcom/example/ui/m3/Shell;->settingsShown:Z

    if-nez v0, :cond_46

    invoke-virtual {p0, p1}, Lcom/example/ui/m3/Shell;->go(I)V

    .line 306
    :cond_46
    return-void

    .line 301
    :cond_47
    :goto_47
    return-void
.end method

.method onBack()Z
    .registers 4

    .line 309
    iget-boolean v0, p0, Lcom/example/ui/m3/Shell;->settingsShown:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_e

    .line 310
    iget v0, p0, Lcom/example/ui/m3/Shell;->current:I

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/Shell;->go(I)V

    .line 311
    invoke-direct {p0}, Lcom/example/ui/m3/Shell;->paintNav()V

    .line 312
    return v1

    .line 314
    :cond_e
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->screens:[Lcom/example/ui/m3/ExploreScreen;

    iget v2, p0, Lcom/example/ui/m3/Shell;->current:I

    aget-object v0, v0, v2

    .line 315
    if-eqz v0, :cond_1d

    invoke-virtual {v0}, Lcom/example/ui/m3/ExploreScreen;->onBack()Z

    move-result v0

    if-eqz v0, :cond_1d

    return v1

    .line 316
    :cond_1d
    const/4 v0, 0x0

    return v0
.end method
