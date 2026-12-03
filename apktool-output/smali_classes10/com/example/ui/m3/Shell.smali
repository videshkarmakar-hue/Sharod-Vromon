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

.field static final SETTINGS:I = 0x3

.field static final TRIPS:I = 0x2


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final content:Landroid/widget/FrameLayout;

.field private current:I

.field private explore:Lcom/example/ui/m3/ExploreScreen;

.field private exploreView:Landroid/view/View;

.field private final host:Lcom/example/ui/m3/Shell$Host;

.field private final root:Landroid/widget/FrameLayout;

.field private settings:Lcom/example/ui/m3/SettingsScreen;

.field private settingsView:Landroid/view/View;

.field final t:Lcom/example/ui/m3/Tokens;


# direct methods
.method constructor <init>(Landroid/app/Activity;)V
    .registers 3

    .line 49
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 43
    const/4 v0, 0x1

    iput v0, p0, Lcom/example/ui/m3/Shell;->current:I

    .line 188
    new-instance v0, Lcom/example/ui/m3/Shell$3;

    invoke-direct {v0, p0}, Lcom/example/ui/m3/Shell$3;-><init>(Lcom/example/ui/m3/Shell;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->host:Lcom/example/ui/m3/Shell$Host;

    .line 50
    iput-object p1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 51
    invoke-static {p1}, Lcom/example/ui/m3/Tokens;->of(Landroid/content/Context;)Lcom/example/ui/m3/Tokens;

    move-result-object v0

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    .line 52
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    .line 53
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    .line 54
    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/m3/Shell;)Landroid/widget/FrameLayout;
    .registers 1

    .line 17
    iget-object p0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    return-object p0
.end method

.method static synthetic access$100(Lcom/example/ui/m3/Shell;Z)V
    .registers 2

    .line 17
    invoke-direct {p0, p1}, Lcom/example/ui/m3/Shell;->showExplore(Z)V

    return-void
.end method

.method static synthetic access$200(Lcom/example/ui/m3/Shell;)Lcom/example/ui/m3/ExploreScreen;
    .registers 1

    .line 17
    iget-object p0, p0, Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;

    return-object p0
.end method

.method private errorView(ILjava/lang/Throwable;)Landroid/view/View;
    .registers 15

    .line 124
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 125
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 126
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v2, 0x42000000    # 32.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v4, 0x42400000    # 48.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 127
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v6, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 126
    invoke-virtual {v0, v1, v3, v5, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 128
    iget-object v1, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v3, v3, Lcom/example/ui/m3/Tokens;->error:I

    const-string v5, "rf_info"

    invoke-static {v1, v5, v2, v3}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 129
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    invoke-static {v6, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-direct {v3, v5, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 128
    invoke-virtual {v0, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 130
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

    .line 132
    const/4 v6, -0x2

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41400000    # 12.0f

    const/4 v10, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    .line 130
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 134
    if-nez p2, :cond_6e

    const-string p2, ""

    goto :goto_72

    :cond_6e
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    .line 135
    :goto_72
    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 136
    if-eqz p2, :cond_7c

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_7e

    :cond_7c
    const-string p2, "Please try again."

    :cond_7e
    move-object v6, p2

    iget-object p2, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v8, p2, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    .line 135
    const/high16 v7, 0x41480000    # 12.5f

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p2

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 139
    const/4 v6, -0x2

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41000000    # 8.0f

    const/4 v11, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    .line 135
    invoke-virtual {v0, p2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 141
    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v6, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    new-instance v10, Lcom/example/ui/m3/Shell$2;

    invoke-direct {v10, p0, p1}, Lcom/example/ui/m3/Shell$2;-><init>(Lcom/example/ui/m3/Shell;I)V

    const-string v7, "Retry"

    const-string v8, "rf_back"

    const/4 v9, 0x0

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object p1

    iget-object v5, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object p2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    .line 148
    invoke-static {p2, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    .line 147
    const/4 v6, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41c00000    # 24.0f

    const/4 v10, 0x0

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p2

    .line 141
    invoke-virtual {v0, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 149
    return-object v0
.end method

.method private showExplore(Z)V
    .registers 8

    .line 81
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->exploreView:Landroid/view/View;

    const/4 v1, 0x1

    if-nez v0, :cond_22

    .line 83
    :try_start_5
    new-instance v0, Lcom/example/ui/m3/ExploreScreen;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget-object v4, p0, Lcom/example/ui/m3/Shell;->host:Lcom/example/ui/m3/Shell$Host;

    invoke-direct {v0, v2, v3, v4}, Lcom/example/ui/m3/ExploreScreen;-><init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;

    .line 84
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;

    invoke-virtual {v0}, Lcom/example/ui/m3/ExploreScreen;->build()Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->exploreView:Landroid/view/View;
    :try_end_1a
    .catchall {:try_start_5 .. :try_end_1a} :catchall_1b

    .line 87
    goto :goto_22

    .line 85
    :catchall_1b
    move-exception v0

    .line 86
    invoke-direct {p0, v1, v0}, Lcom/example/ui/m3/Shell;->errorView(ILjava/lang/Throwable;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->exploreView:Landroid/view/View;

    .line 89
    :cond_22
    :goto_22
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getChildCount()I

    move-result v0

    if-lez v0, :cond_32

    iget-object v0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/widget/FrameLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    goto :goto_33

    :cond_32
    const/4 v0, 0x0

    .line 90
    :goto_33
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->exploreView:Landroid/view/View;

    if-ne v0, v2, :cond_3a

    .line 91
    iput v1, p0, Lcom/example/ui/m3/Shell;->current:I

    .line 92
    return-void

    .line 94
    :cond_3a
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v2}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 95
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->exploreView:Landroid/view/View;

    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    invoke-direct {v4, v5, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v3, v4}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 97
    iput v1, p0, Lcom/example/ui/m3/Shell;->current:I

    .line 98
    if-eqz p1, :cond_57

    if-eqz v0, :cond_57

    iget-object p1, p0, Lcom/example/ui/m3/Shell;->exploreView:Landroid/view/View;

    invoke-direct {p0, p1}, Lcom/example/ui/m3/Shell;->transition(Landroid/view/View;)V

    .line 99
    :cond_57
    return-void
.end method

.method private showSettings()V
    .registers 7

    .line 102
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;

    const/4 v1, 0x3

    if-nez v0, :cond_22

    .line 104
    :try_start_5
    new-instance v0, Lcom/example/ui/m3/SettingsScreen;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget-object v4, p0, Lcom/example/ui/m3/Shell;->host:Lcom/example/ui/m3/Shell$Host;

    invoke-direct {v0, v2, v3, v4}, Lcom/example/ui/m3/SettingsScreen;-><init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->settings:Lcom/example/ui/m3/SettingsScreen;

    .line 105
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->settings:Lcom/example/ui/m3/SettingsScreen;

    invoke-virtual {v0}, Lcom/example/ui/m3/SettingsScreen;->build()Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;
    :try_end_1a
    .catchall {:try_start_5 .. :try_end_1a} :catchall_1b

    .line 108
    goto :goto_22

    .line 106
    :catchall_1b
    move-exception v0

    .line 107
    invoke-direct {p0, v1, v0}, Lcom/example/ui/m3/Shell;->errorView(ILjava/lang/Throwable;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;

    .line 110
    :cond_22
    :goto_22
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getChildCount()I

    move-result v0

    if-lez v0, :cond_32

    iget-object v0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/widget/FrameLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    goto :goto_33

    :cond_32
    const/4 v0, 0x0

    .line 111
    :goto_33
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v2}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 112
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    iget-object v3, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;

    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v5, -0x1

    invoke-direct {v4, v5, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v3, v4}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 114
    iput v1, p0, Lcom/example/ui/m3/Shell;->current:I

    .line 115
    if-eqz v0, :cond_4e

    iget-object v0, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;

    invoke-direct {p0, v0}, Lcom/example/ui/m3/Shell;->transition(Landroid/view/View;)V

    .line 116
    :cond_4e
    return-void
.end method

.method private transition(Landroid/view/View;)V
    .registers 6

    .line 153
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result v0

    const/high16 v1, 0x3f800000    # 1.0f

    if-eqz v0, :cond_c

    .line 154
    invoke-virtual {p1, v1}, Landroid/view/View;->setAlpha(F)V

    .line 155
    return-void

    .line 157
    :cond_c
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 158
    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41200000    # 10.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {p1, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 159
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 160
    const/16 v0, 0xf0

    invoke-static {v0}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result v0

    int-to-long v0, v0

    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 161
    return-void
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 6

    .line 57
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    iget-object v1, p0, Lcom/example/ui/m3/Shell;->t:Lcom/example/ui/m3/Tokens;

    iget v1, v1, Lcom/example/ui/m3/Tokens;->background:I

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->activity:Landroid/app/Activity;

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 58
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 59
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipToPadding(Z)V

    .line 60
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 61
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v4, -0x1

    invoke-direct {v3, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 64
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    new-instance v2, Lcom/example/ui/m3/Shell$1;

    invoke-direct {v2, p0}, Lcom/example/ui/m3/Shell$1;-><init>(Lcom/example/ui/m3/Shell;)V

    invoke-virtual {v0, v2}, Landroid/widget/FrameLayout;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 76
    invoke-direct {p0, v1}, Lcom/example/ui/m3/Shell;->showExplore(Z)V

    .line 77
    iget-object v0, p0, Lcom/example/ui/m3/Shell;->root:Landroid/widget/FrameLayout;

    return-object v0
.end method

.method go(I)V
    .registers 3

    .line 119
    const/4 v0, 0x3

    if-ne p1, v0, :cond_7

    invoke-direct {p0}, Lcom/example/ui/m3/Shell;->showSettings()V

    goto :goto_b

    .line 120
    :cond_7
    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lcom/example/ui/m3/Shell;->showExplore(Z)V

    .line 121
    :goto_b
    return-void
.end method

.method invalidate(I)V
    .registers 4

    .line 164
    const/4 v0, 0x0

    const/4 v1, 0x3

    if-ne p1, v1, :cond_13

    .line 165
    iput-object v0, p0, Lcom/example/ui/m3/Shell;->settingsView:Landroid/view/View;

    .line 166
    iget p1, p0, Lcom/example/ui/m3/Shell;->current:I

    if-ne p1, v1, :cond_25

    .line 167
    iget-object p1, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 168
    invoke-direct {p0}, Lcom/example/ui/m3/Shell;->showSettings()V

    goto :goto_25

    .line 171
    :cond_13
    iput-object v0, p0, Lcom/example/ui/m3/Shell;->exploreView:Landroid/view/View;

    .line 172
    iput-object v0, p0, Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;

    .line 173
    iget p1, p0, Lcom/example/ui/m3/Shell;->current:I

    const/4 v0, 0x1

    if-ne p1, v0, :cond_25

    .line 174
    iget-object p1, p0, Lcom/example/ui/m3/Shell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->removeAllViews()V

    .line 175
    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lcom/example/ui/m3/Shell;->showExplore(Z)V

    .line 178
    :cond_25
    :goto_25
    return-void
.end method

.method onBack()Z
    .registers 4

    .line 181
    iget v0, p0, Lcom/example/ui/m3/Shell;->current:I

    const/4 v1, 0x3

    const/4 v2, 0x1

    if-ne v0, v1, :cond_a

    .line 182
    invoke-direct {p0, v2}, Lcom/example/ui/m3/Shell;->showExplore(Z)V

    .line 183
    return v2

    .line 185
    :cond_a
    iget v0, p0, Lcom/example/ui/m3/Shell;->current:I

    if-ne v0, v2, :cond_1b

    iget-object v0, p0, Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;

    if-eqz v0, :cond_1b

    iget-object v0, p0, Lcom/example/ui/m3/Shell;->explore:Lcom/example/ui/m3/ExploreScreen;

    invoke-virtual {v0}, Lcom/example/ui/m3/ExploreScreen;->onBack()Z

    move-result v0

    if-eqz v0, :cond_1b

    goto :goto_1c

    :cond_1b
    const/4 v2, 0x0

    :goto_1c
    return v2
.end method
