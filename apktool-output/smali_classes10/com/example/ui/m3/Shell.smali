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
.field static final EXPLORE:I = 0x1

.field static final HOME:I = 0x0

.field private static final NAV_ICONS:[Ljava/lang/String;

.field private static final NAV_LABELS:[Ljava/lang/String;

.field static final SETTINGS:I = 0x3

.field static final TRIPS:I = 0x2


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final content:Landroid/widget/FrameLayout;

.field private current:I

.field private explore:Lcom/example/ui/m3/ExploreScreen;

.field private home:Lcom/example/ui/m3/HomeScreen;

.field private final host:Lcom/example/ui/m3/Shell$Host;

.field private final icons:[Landroid/widget/ImageView;

.field private final indicators:[Landroid/view/View;

.field private final labels:[Landroid/widget/TextView;

.field private final navBar:Landroid/widget/LinearLayout;

.field private final navHost:Landroid/widget/FrameLayout;

.field private final root:Landroid/widget/FrameLayout;

.field private settings:Lcom/example/ui/m3/SettingsScreen;

.field final t:Lcom/example/ui/m3/Tokens;

.field private final tabs:[Landroid/view/View;

.field private trips:Lcom/example/ui/m3/TripsScreen;


# direct methods
.method static constructor <clinit>()V
    .registers 4

    .line 54
    const-string v0, "rf_check"

    const-string v1, "rf_settings"

    const-string v2, "rf_home"

    const-string v3, "rf_compass"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/m3/Shell;->NAV_ICONS:[Ljava/lang/String;

    .line 55
    const-string v0, "Trips"

    const-string v1, "Settings"

    const-string v2, "Home"

    const-string v3, "Explore"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/m3/Shell;->NAV_LABELS:[Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;)V
    .registers 5

    .line 57
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 43
    const/4 v0, 0x4

    new-array v1, v0, [Landroid/view/View;

    iput-object v1, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    .line 44
    new-array v1, v0, [Landroid/view/View;

    iput-object v1, p0, Lcom/example/ui/m3/Shell;->indicators:[Landroid/view/View;

    .line 45
    new-array v1, v0, [Landroid/widget/ImageView;

    iput-object v1, p0, Lcom/example/ui/m3/Shell;->icons:[Landroid/widget/ImageView;

    .line 46
    new-array v0, v0, [Landroid/widget/TextView;

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->labels:[Landroid/widget/TextView;

    .line 47
    const/4 v0, 0x0

    iput v0, p0, Lcom/example/ui/m3/Shell;->current:I

    .line 262
    new-instance v1, Lcom/example/ui/m3/Shell$4;

    invoke-direct {v1, p0}, Lcom/example/ui/m3/Shell$4;-><init>(Lcom/example/ui/m3/Shell;)V

    iput-object v1, p0, Lcom/example/ui/m3/Shell;->host:Lcom/example/ui/m3/Shell$Host;

    .line 58
    iput-object p1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 59
    invoke-static {p1}, Lcom/example/ui/m3/Tokens;->of(Landroid/content/Context;)Lcom/example/ui/m3/Tokens;

    move-result-object v1

    iput-object v1, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    .line 60
    const-string v1, "pandal_prefs"

    invoke-virtual {p1, v1, v0}, Landroid/app/Activity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 61
    const-string v2, "m3_tab"

    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    .line 62
    if-ltz v1, :cond_38

    const/4 v2, 0x3

    if-gt v1, v2, :cond_38

    move v0, v1

    :cond_38
    iput v0, p0, Lcom/example/ui/m3/Shell;->current:I

    .line 63
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    .line 64
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    .line 65
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;

    .line 66
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    .line 67
    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/m3/Shell;)Landroid/widget/FrameLayout;
    .registers 1

    .line 16
    iget-object p0, p0, Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;

    return-object p0
.end method

.method static synthetic access$100(Lcom/example/ui/m3/Shell;)Landroid/app/Activity;
    .registers 1

    .line 16
    iget-object p0, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$200(Lcom/example/ui/m3/Shell;)Landroid/widget/FrameLayout;
    .registers 1

    .line 16
    iget-object p0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    return-object p0
.end method

.method static synthetic access$300(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;
    .registers 1

    .line 16
    iget-object p0, p0, Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;

    return-object p0
.end method

.method static synthetic access$402(Lcom/example/ui/m3/Shell;Lcom/example/ui/m3/TripsScreen;)Lcom/example/ui/m3/TripsScreen;
    .registers 2

    .line 16
    iput-object p1, p0, Lcom/example/ui/m3/Shell;->trips:Lcom/example/ui/m3/TripsScreen;

    return-object p1
.end method

.method private create(I)Landroid/view/View;
    .registers 6

    .line 178
    packed-switch p1, :pswitch_data_5c

    .line 189
    :try_start_3
    new-instance v0, Lcom/example/ui/m3/HomeScreen;

    goto :goto_44

    .line 186
    :pswitch_6
    new-instance v0, Lcom/example/ui/m3/SettingsScreen;

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->host:Lcom/example/ui/m3/Shell$Host;

    invoke-direct {v0, v1, v2, v3}, Lcom/example/ui/m3/SettingsScreen;-><init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->settings:Lcom/example/ui/m3/SettingsScreen;

    .line 187
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->settings:Lcom/example/ui/m3/SettingsScreen;

    invoke-virtual {v0}, Lcom/example/ui/m3/SettingsScreen;->build()Landroid/view/View;

    move-result-object p1

    return-object p1

    .line 183
    :pswitch_1a
    new-instance v0, Lcom/example/ui/m3/TripsScreen;

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->host:Lcom/example/ui/m3/Shell$Host;

    invoke-direct {v0, v1, v2, v3}, Lcom/example/ui/m3/TripsScreen;-><init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->trips:Lcom/example/ui/m3/TripsScreen;

    .line 184
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->trips:Lcom/example/ui/m3/TripsScreen;

    invoke-virtual {v0}, Lcom/example/ui/m3/TripsScreen;->build()Landroid/view/View;

    move-result-object p1

    return-object p1

    .line 180
    :pswitch_2e
    new-instance v0, Lcom/example/ui/m3/ExploreScreen;

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->host:Lcom/example/ui/m3/Shell$Host;

    invoke-direct {v0, v1, v2, v3}, Lcom/example/ui/m3/ExploreScreen;-><init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;

    .line 181
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;

    invoke-virtual {v0}, Lcom/example/ui/m3/ExploreScreen;->build()Landroid/view/View;

    move-result-object p1

    return-object p1

    .line 192
    :catchall_42
    move-exception v0

    goto :goto_56

    .line 189
    :goto_44
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->host:Lcom/example/ui/m3/Shell$Host;

    invoke-direct {v0, v1, v2, v3}, Lcom/example/ui/m3/HomeScreen;-><init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->home:Lcom/example/ui/m3/HomeScreen;

    .line 190
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->home:Lcom/example/ui/m3/HomeScreen;

    invoke-virtual {v0}, Lcom/example/ui/m3/HomeScreen;->build()Landroid/view/View;

    move-result-object p1
    :try_end_55
    .catchall {:try_start_3 .. :try_end_55} :catchall_42

    return-object p1

    .line 193
    :goto_56
    invoke-direct {p0, p1, v0}, Lcom/example/ui/m3/Shell;->errorView(ILjava/lang/Throwable;)Landroid/view/View;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_5c
    .packed-switch 0x1
        :pswitch_2e
        :pswitch_1a
        :pswitch_6
    .end packed-switch
.end method

.method private errorView(ILjava/lang/Throwable;)Landroid/view/View;
    .registers 15

    .line 198
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 199
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 200
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v2, 0x42000000    # 32.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v4, 0x42400000    # 48.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 201
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v6, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 200
    invoke-virtual {v0, v1, v3, v5, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 202
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->error:I

    const-string v5, "rf_info"

    invoke-static {v1, v5, v2, v3}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 203
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v6, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-direct {v3, v5, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 202
    invoke-virtual {v0, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 204
    iget-object v6, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v9, v1, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v10, 0x1

    const/4 v11, 0x0

    const-string v7, "This screen could not load"

    const/high16 v8, 0x41900000    # 18.0f

    invoke-static/range {v6 .. v11}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v1

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 206
    const/4 v6, -0x2

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41400000    # 12.0f

    const/4 v10, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    .line 204
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 208
    if-nez p2, :cond_6e

    const-string p2, ""

    goto :goto_72

    :cond_6e
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    .line 209
    :goto_72
    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 210
    if-eqz p2, :cond_7f

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_7d

    goto :goto_7f

    .line 211
    :cond_7d
    move-object v6, p2

    goto :goto_82

    .line 210
    :cond_7f
    :goto_7f
    const-string p2, "Please try again."

    move-object v6, p2

    .line 211
    :goto_82
    iget-object p2, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v8, p2, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    .line 209
    const/high16 v7, 0x41480000    # 12.5f

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p2

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 213
    const/4 v6, -0x2

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41000000    # 8.0f

    const/4 v11, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 209
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 215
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

    .line 222
    invoke-static {p2, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    .line 221
    const/4 v6, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41c00000    # 24.0f

    const/4 v10, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p2

    .line 215
    invoke-virtual {v0, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 223
    return-object v0
.end method

.method private paintNav()V
    .registers 6

    .line 238
    const/4 v0, 0x0

    move v1, v0

    :goto_2
    const/4 v2, 0x4

    if-ge v1, v2, :cond_3b

    .line 239
    iget v3, p0, Lcom/example/ui/m3/Shell;->current:I

    if-ne v1, v3, :cond_b

    const/4 v3, 0x1

    goto :goto_c

    :cond_b
    move v3, v0

    .line 240
    :goto_c
    iget-object v4, p0, Lcom/example/ui/m3/Shell;->indicators:[Landroid/view/View;

    aget-object v4, v4, v1

    if-eqz v3, :cond_13

    move v2, v0

    :cond_13
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 241
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->icons:[Landroid/widget/ImageView;

    aget-object v2, v2, v1

    iget-object v4, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    if-eqz v3, :cond_21

    iget v4, v4, Lcom/example/ui/m3/Tokens;->onSecondaryContainer:I

    goto :goto_23

    :cond_21
    iget v4, v4, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    :goto_23
    invoke-virtual {v2, v4}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 242
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->labels:[Landroid/widget/TextView;

    aget-object v2, v2, v1

    if-eqz v3, :cond_31

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->onSecondaryContainer:I

    goto :goto_35

    :cond_31
    iget-object v3, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    :goto_35
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 238
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 244
    :cond_3b
    return-void
.end method

.method private transition(Landroid/view/View;)V
    .registers 6

    .line 227
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result v0

    const/high16 v1, 0x3f800000    # 1.0f

    if-eqz v0, :cond_c

    .line 228
    invoke-virtual {p1, v1}, Landroid/view/View;->setAlpha(F)V

    .line 229
    return-void

    .line 231
    :cond_c
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 232
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41200000    # 10.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {p1, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 233
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 234
    const/16 v0, 0xf0

    invoke-static {v0}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result v0

    int-to-long v0, v0

    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 235
    return-void
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 22

    .line 70
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    iget-object v2, v0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->background:I

    iget-object v3, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/4 v4, 0x0

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 71
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 72
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->setClipToPadding(Z)V

    .line 73
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 74
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    iget-object v3, v0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    invoke-direct {v4, v5, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v3, v4}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 77
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 78
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v1, v5, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 80
    const/16 v4, 0x50

    iput v4, v1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 81
    iget-object v4, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41800000    # 16.0f

    invoke-static {v4, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iput v4, v1, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 82
    iget-object v4, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v4, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iput v4, v1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 83
    iget-object v4, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41400000    # 12.0f

    invoke-static {v4, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iput v4, v1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 84
    iget-object v4, v0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    iget-object v6, v0, Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;

    invoke-virtual {v4, v6, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 86
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 87
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    const/16 v4, 0x11

    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 88
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    iget-object v6, v0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    iget-object v7, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v8, 0x42200000    # 40.0f

    invoke-static {v6, v7, v8}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v6

    invoke-virtual {v1, v6}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 89
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    iget-object v6, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v7, v0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget-boolean v7, v7, Lcom/example/ui/m3/Tokens;->dark:Z

    const/high16 v9, 0x40400000    # 3.0f

    const/high16 v10, 0x40c00000    # 6.0f

    if-eqz v7, :cond_8e

    move v7, v9

    goto :goto_8f

    :cond_8e
    move v7, v10

    :goto_8f
    invoke-static {v6, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v1, v6}, Landroid/widget/LinearLayout;->setElevation(F)V

    .line 90
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    iget-object v6, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v6, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v7, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v7, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v11, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 91
    invoke-static {v11, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    iget-object v12, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v12, v10}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    .line 90
    invoke-virtual {v1, v6, v7, v11, v10}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 92
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->navHost:Landroid/widget/FrameLayout;

    iget-object v6, v0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    new-instance v7, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v10, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 93
    const/high16 v11, 0x42900000    # 72.0f

    invoke-static {v10, v11}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v10

    invoke-direct {v7, v5, v10}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 92
    invoke-virtual {v1, v6, v7}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 95
    move v1, v2

    :goto_c9
    const/4 v6, 0x4

    if-ge v1, v6, :cond_190

    .line 96
    nop

    .line 97
    new-instance v6, Landroid/widget/FrameLayout;

    iget-object v7, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-direct {v6, v7}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 98
    const/4 v7, 0x1

    invoke-virtual {v6, v7}, Landroid/widget/FrameLayout;->setClickable(Z)V

    .line 99
    sget-object v7, Lcom/example/ui/m3/Shell;->NAV_LABELS:[Ljava/lang/String;

    aget-object v7, v7, v1

    invoke-virtual {v6, v7}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 101
    new-instance v7, Landroid/view/View;

    iget-object v10, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-direct {v7, v10}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 102
    iget-object v10, v0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v10, v10, Lcom/example/ui/m3/Tokens;->secondaryContainer:I

    iget-object v11, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const v12, 0x4479c000    # 999.0f

    invoke-static {v10, v11, v12}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v10

    invoke-virtual {v7, v10}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 103
    new-instance v10, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v11, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 104
    const/high16 v12, 0x42780000    # 62.0f

    invoke-static {v11, v12}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v11

    iget-object v12, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v12, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v12

    invoke-direct {v10, v11, v12}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 105
    iput v4, v10, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 106
    invoke-virtual {v6, v7, v10}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 108
    iget-object v10, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v10}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v10

    .line 109
    invoke-virtual {v10, v4}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 110
    iget-object v11, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    sget-object v12, Lcom/example/ui/m3/Shell;->NAV_ICONS:[Ljava/lang/String;

    aget-object v12, v12, v1

    iget-object v13, v0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v13, v13, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/high16 v14, 0x41b00000    # 22.0f

    invoke-static {v11, v12, v14, v13}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v11

    .line 111
    new-instance v12, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v13, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 112
    invoke-static {v13, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v13

    iget-object v15, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v15, v14}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v14

    invoke-direct {v12, v13, v14}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 111
    invoke-virtual {v10, v11, v12}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 113
    iget-object v15, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    sget-object v12, Lcom/example/ui/m3/Shell;->NAV_LABELS:[Ljava/lang/String;

    aget-object v16, v12, v1

    iget-object v12, v0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v12, v12, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/16 v19, 0x0

    const v20, 0x3c23d70a    # 0.01f

    const/high16 v17, 0x41300000    # 11.0f

    move/from16 v18, v12

    invoke-static/range {v15 .. v20}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v12

    .line 115
    new-instance v13, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v13, v3, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 117
    iget-object v14, v0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v14, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v14

    iput v14, v13, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 118
    invoke-virtual {v10, v12, v13}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 119
    new-instance v13, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v13, v3, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 121
    iput v4, v13, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 122
    invoke-virtual {v6, v10, v13}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 124
    iget-object v10, v0, Lcom/example/ui/m3/Shell;->indicators:[Landroid/view/View;

    aput-object v7, v10, v1

    .line 125
    iget-object v7, v0, Lcom/example/ui/m3/Shell;->icons:[Landroid/widget/ImageView;

    aput-object v11, v7, v1

    .line 126
    iget-object v7, v0, Lcom/example/ui/m3/Shell;->labels:[Landroid/widget/TextView;

    aput-object v12, v7, v1

    .line 127
    new-instance v7, Lcom/example/ui/m3/Shell$1;

    invoke-direct {v7, v0, v1}, Lcom/example/ui/m3/Shell$1;-><init>(Lcom/example/ui/m3/Shell;I)V

    invoke-virtual {v6, v7}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 136
    iget-object v7, v0, Lcom/example/ui/m3/Shell;->navBar:Landroid/widget/LinearLayout;

    new-instance v10, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-direct {v10, v2, v5, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v7, v6, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 95
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_c9

    .line 140
    :cond_190
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    new-instance v2, Lcom/example/ui/m3/Shell$2;

    invoke-direct {v2, v0}, Lcom/example/ui/m3/Shell$2;-><init>(Lcom/example/ui/m3/Shell;)V

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 154
    iget v1, v0, Lcom/example/ui/m3/Shell;->current:I

    invoke-virtual {v0, v1}, Lcom/example/ui/m3/Shell;->go(I)V

    .line 155
    iget-object v1, v0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    return-object v1
.end method

.method go(I)V
    .registers 7

    .line 159
    iget v0, p0, Lcom/example/ui/m3/Shell;->current:I

    if-ne p1, v0, :cond_b

    iget-object v0, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aget-object v0, v0, p1

    if-eqz v0, :cond_b

    return-void

    .line 160
    :cond_b
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    iget v1, p0, Lcom/example/ui/m3/Shell;->current:I

    aget-object v0, v0, v1

    .line 161
    if-eqz v0, :cond_18

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 162
    :cond_18
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aget-object v1, v1, p1

    .line 163
    if-nez v1, :cond_26

    .line 164
    invoke-direct {p0, p1}, Lcom/example/ui/m3/Shell;->create(I)Landroid/view/View;

    move-result-object v1

    .line 165
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aput-object v1, v2, p1

    .line 167
    :cond_26
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v4, -0x1

    invoke-direct {v3, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v1, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 169
    iput p1, p0, Lcom/example/ui/m3/Shell;->current:I

    .line 170
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const-string v3, "pandal_prefs"

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Landroid/app/Activity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 171
    const-string v3, "m3_tab"

    invoke-interface {v2, v3, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 172
    invoke-direct {p0}, Lcom/example/ui/m3/Shell;->paintNav()V

    .line 173
    if-eqz v0, :cond_51

    invoke-direct {p0, v1}, Lcom/example/ui/m3/Shell;->transition(Landroid/view/View;)V

    .line 174
    :cond_51
    return-void
.end method

.method invalidate(I)V
    .registers 5

    .line 247
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    aget-object v0, v0, p1

    .line 248
    if-eqz v0, :cond_13

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    if-ne v1, v2, :cond_13

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 249
    :cond_13
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->tabs:[Landroid/view/View;

    const/4 v1, 0x0

    aput-object v1, v0, p1

    .line 250
    iget v0, p0, Lcom/example/ui/m3/Shell;->current:I

    if-ne v0, p1, :cond_1f

    invoke-virtual {p0, p1}, Lcom/example/ui/m3/Shell;->go(I)V

    .line 251
    :cond_1f
    return-void
.end method

.method onBack()Z
    .registers 4

    .line 254
    iget v0, p0, Lcom/example/ui/m3/Shell;->current:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_12

    iget-object v0, p0, Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;

    if-eqz v0, :cond_12

    iget-object v0, p0, Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;

    invoke-virtual {v0}, Lcom/example/ui/m3/ExploreScreen;->onBack()Z

    move-result v0

    if-eqz v0, :cond_12

    return v1

    .line 255
    :cond_12
    iget v0, p0, Lcom/example/ui/m3/Shell;->current:I

    const/4 v2, 0x0

    if-eqz v0, :cond_1b

    .line 256
    invoke-virtual {p0, v2}, Lcom/example/ui/m3/Shell;->go(I)V

    .line 257
    return v1

    .line 259
    :cond_1b
    return v2
.end method
