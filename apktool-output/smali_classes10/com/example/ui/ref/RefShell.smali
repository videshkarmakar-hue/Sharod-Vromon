.class public final Lcom/example/ui/ref/RefShell;
.super Ljava/lang/Object;
.source "RefShell.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/example/ui/ref/RefShell$Host;
    }
.end annotation


# static fields
.field private static final NAV_ICONS:[Ljava/lang/String;

.field private static final NAV_LABELS:[Ljava/lang/String;


# instance fields
.field private final activity:Landroid/app/Activity;

.field private bottomInset:I

.field private final content:Landroid/widget/FrameLayout;

.field private current:I

.field private explore:Lcom/example/ui/ref/RefExplore;

.field private home:Lcom/example/ui/ref/RefHome;

.field private final host:Lcom/example/ui/ref/RefShell$Host;

.field private final navBar:Landroid/widget/LinearLayout;

.field private final navHost:Landroid/widget/FrameLayout;

.field private final navIcons:[Landroid/widget/ImageView;

.field private final navLabels:[Landroid/widget/TextView;

.field public final p:Lcom/example/ui/ref/Palette;

.field private profile:Lcom/example/ui/ref/RefProfile;

.field private final root:Landroid/widget/FrameLayout;

.field private settings:Lcom/example/ui/ref/RefSettings;

.field private final tabs:[Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .registers 4

    .line 48
    const-string v0, "rf_settings"

    const-string v1, "rf_profile"

    const-string v2, "rf_home"

    const-string v3, "rf_compass"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/ref/RefShell;->NAV_ICONS:[Ljava/lang/String;

    .line 49
    const-string v0, "Settings"

    const-string v1, "Profile"

    const-string v2, "Home"

    const-string v3, "Explore"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/example/ui/ref/RefShell;->NAV_LABELS:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .registers 5

    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    const/4 v0, 0x4

    new-array v1, v0, [Landroid/widget/ImageView;

    iput-object v1, p0, Lcom/example/ui/ref/RefShell;->navIcons:[Landroid/widget/ImageView;

    .line 38
    new-array v1, v0, [Landroid/widget/TextView;

    iput-object v1, p0, Lcom/example/ui/ref/RefShell;->navLabels:[Landroid/widget/TextView;

    .line 39
    new-array v0, v0, [Landroid/view/View;

    iput-object v0, p0, Lcom/example/ui/ref/RefShell;->tabs:[Landroid/view/View;

    .line 41
    const/4 v0, 0x0

    iput v0, p0, Lcom/example/ui/ref/RefShell;->bottomInset:I

    .line 203
    new-instance v1, Lcom/example/ui/ref/RefShell$3;

    invoke-direct {v1, p0}, Lcom/example/ui/ref/RefShell$3;-><init>(Lcom/example/ui/ref/RefShell;)V

    iput-object v1, p0, Lcom/example/ui/ref/RefShell;->host:Lcom/example/ui/ref/RefShell$Host;

    .line 52
    iput-object p1, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    .line 53
    invoke-static {p1}, Lcom/example/ui/ref/Palette;->of(Landroid/content/Context;)Lcom/example/ui/ref/Palette;

    move-result-object v1

    iput-object v1, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    .line 54
    const-string v1, "pandal_prefs"

    invoke-virtual {p1, v1, v0}, Landroid/app/Activity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v2, "ref_tab"

    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    .line 55
    if-ltz v1, :cond_34

    const/4 v2, 0x3

    if-gt v1, v2, :cond_34

    move v0, v1

    :cond_34
    iput v0, p0, Lcom/example/ui/ref/RefShell;->current:I

    .line 56
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/ref/RefShell;->root:Landroid/widget/FrameLayout;

    .line 57
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/ref/RefShell;->content:Landroid/widget/FrameLayout;

    .line 58
    new-instance v0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/ref/RefShell;->navHost:Landroid/widget/FrameLayout;

    .line 59
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/example/ui/ref/RefShell;->navBar:Landroid/widget/LinearLayout;

    .line 60
    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/ref/RefShell;)I
    .registers 1

    .line 17
    iget p0, p0, Lcom/example/ui/ref/RefShell;->bottomInset:I

    return p0
.end method

.method static synthetic access$002(Lcom/example/ui/ref/RefShell;I)I
    .registers 2

    .line 17
    iput p1, p0, Lcom/example/ui/ref/RefShell;->bottomInset:I

    return p1
.end method

.method static synthetic access$100(Lcom/example/ui/ref/RefShell;)Landroid/widget/FrameLayout;
    .registers 1

    .line 17
    iget-object p0, p0, Lcom/example/ui/ref/RefShell;->navHost:Landroid/widget/FrameLayout;

    return-object p0
.end method

.method static synthetic access$200(Lcom/example/ui/ref/RefShell;)Landroid/app/Activity;
    .registers 1

    .line 17
    iget-object p0, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$300(Lcom/example/ui/ref/RefShell;)Landroid/widget/FrameLayout;
    .registers 1

    .line 17
    iget-object p0, p0, Lcom/example/ui/ref/RefShell;->content:Landroid/widget/FrameLayout;

    return-object p0
.end method

.method static synthetic access$400(Lcom/example/ui/ref/RefShell;)Lcom/example/ui/ref/RefExplore;
    .registers 1

    .line 17
    iget-object p0, p0, Lcom/example/ui/ref/RefShell;->explore:Lcom/example/ui/ref/RefExplore;

    return-object p0
.end method

.method private create(I)Landroid/view/View;
    .registers 5

    .line 170
    packed-switch p1, :pswitch_data_54

    .line 181
    new-instance p1, Lcom/example/ui/ref/RefProfile;

    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    iget-object v2, p0, Lcom/example/ui/ref/RefShell;->host:Lcom/example/ui/ref/RefShell$Host;

    invoke-direct {p1, v0, v1, v2}, Lcom/example/ui/ref/RefProfile;-><init>(Landroid/app/Activity;Lcom/example/ui/ref/Palette;Lcom/example/ui/ref/RefShell$Host;)V

    iput-object p1, p0, Lcom/example/ui/ref/RefShell;->profile:Lcom/example/ui/ref/RefProfile;

    .line 182
    iget-object p1, p0, Lcom/example/ui/ref/RefShell;->profile:Lcom/example/ui/ref/RefProfile;

    invoke-virtual {p1}, Lcom/example/ui/ref/RefProfile;->build()Landroid/view/View;

    move-result-object p1

    return-object p1

    .line 178
    :pswitch_17
    new-instance p1, Lcom/example/ui/ref/RefSettings;

    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    iget-object v2, p0, Lcom/example/ui/ref/RefShell;->host:Lcom/example/ui/ref/RefShell$Host;

    invoke-direct {p1, v0, v1, v2}, Lcom/example/ui/ref/RefSettings;-><init>(Landroid/app/Activity;Lcom/example/ui/ref/Palette;Lcom/example/ui/ref/RefShell$Host;)V

    iput-object p1, p0, Lcom/example/ui/ref/RefShell;->settings:Lcom/example/ui/ref/RefSettings;

    .line 179
    iget-object p1, p0, Lcom/example/ui/ref/RefShell;->settings:Lcom/example/ui/ref/RefSettings;

    invoke-virtual {p1}, Lcom/example/ui/ref/RefSettings;->build()Landroid/view/View;

    move-result-object p1

    return-object p1

    .line 175
    :pswitch_2b
    new-instance p1, Lcom/example/ui/ref/RefExplore;

    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    iget-object v2, p0, Lcom/example/ui/ref/RefShell;->host:Lcom/example/ui/ref/RefShell$Host;

    invoke-direct {p1, v0, v1, v2}, Lcom/example/ui/ref/RefExplore;-><init>(Landroid/app/Activity;Lcom/example/ui/ref/Palette;Lcom/example/ui/ref/RefShell$Host;)V

    iput-object p1, p0, Lcom/example/ui/ref/RefShell;->explore:Lcom/example/ui/ref/RefExplore;

    .line 176
    iget-object p1, p0, Lcom/example/ui/ref/RefShell;->explore:Lcom/example/ui/ref/RefExplore;

    invoke-virtual {p1}, Lcom/example/ui/ref/RefExplore;->build()Landroid/view/View;

    move-result-object p1

    return-object p1

    .line 172
    :pswitch_3f
    new-instance p1, Lcom/example/ui/ref/RefHome;

    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    iget-object v2, p0, Lcom/example/ui/ref/RefShell;->host:Lcom/example/ui/ref/RefShell$Host;

    invoke-direct {p1, v0, v1, v2}, Lcom/example/ui/ref/RefHome;-><init>(Landroid/content/Context;Lcom/example/ui/ref/Palette;Lcom/example/ui/ref/RefShell$Host;)V

    iput-object p1, p0, Lcom/example/ui/ref/RefShell;->home:Lcom/example/ui/ref/RefHome;

    .line 173
    iget-object p1, p0, Lcom/example/ui/ref/RefShell;->home:Lcom/example/ui/ref/RefHome;

    invoke-virtual {p1}, Lcom/example/ui/ref/RefHome;->build()Landroid/view/View;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_54
    .packed-switch 0x0
        :pswitch_3f
        :pswitch_2b
        :pswitch_17
    .end packed-switch
.end method

.method private paintNav()V
    .registers 6

    .line 187
    const/4 v0, 0x0

    move v1, v0

    :goto_2
    const/4 v2, 0x4

    if-ge v1, v2, :cond_31

    .line 188
    iget v2, p0, Lcom/example/ui/ref/RefShell;->current:I

    if-ne v1, v2, :cond_b

    const/4 v2, 0x1

    goto :goto_c

    :cond_b
    move v2, v0

    .line 189
    :goto_c
    iget-object v3, p0, Lcom/example/ui/ref/RefShell;->navIcons:[Landroid/widget/ImageView;

    aget-object v3, v3, v1

    iget-object v4, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    if-eqz v2, :cond_17

    iget v4, v4, Lcom/example/ui/ref/Palette;->primary:I

    goto :goto_19

    :cond_17
    iget v4, v4, Lcom/example/ui/ref/Palette;->navInactive:I

    :goto_19
    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 190
    iget-object v3, p0, Lcom/example/ui/ref/RefShell;->navLabels:[Landroid/widget/TextView;

    aget-object v3, v3, v1

    if-eqz v2, :cond_27

    iget-object v2, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->primary:I

    goto :goto_2b

    :cond_27
    iget-object v2, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->navInactive:I

    :goto_2b
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 187
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 192
    :cond_31
    return-void
.end method


# virtual methods
.method public build()Landroid/view/View;
    .registers 13

    .line 63
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->root:Landroid/widget/FrameLayout;

    iget-object v1, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    iget v1, v1, Lcom/example/ui/ref/Palette;->bgTop:I

    iget-object v2, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->bgBottom:I

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->vertical(II)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 64
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->root:Landroid/widget/FrameLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 65
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->root:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipToPadding(Z)V

    .line 67
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 68
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->root:Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/example/ui/ref/RefShell;->content:Landroid/widget/FrameLayout;

    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v4, -0x1

    invoke-direct {v3, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 71
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->navHost:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClipChildren(Z)V

    .line 72
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v0, v4, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 74
    const/16 v3, 0x50

    iput v3, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 75
    iget-object v3, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41400000    # 12.0f

    invoke-static {v3, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 76
    iget-object v3, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41800000    # 16.0f

    invoke-static {v3, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 77
    iget-object v3, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    invoke-static {v3, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 78
    iget-object v3, p0, Lcom/example/ui/ref/RefShell;->root:Landroid/widget/FrameLayout;

    iget-object v5, p0, Lcom/example/ui/ref/RefShell;->navHost:Landroid/widget/FrameLayout;

    invoke-virtual {v3, v5, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 80
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->navBar:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 81
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->navBar:Landroid/widget/LinearLayout;

    const/16 v3, 0x11

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 82
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->navBar:Landroid/widget/LinearLayout;

    iget-object v5, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    iget v5, v5, Lcom/example/ui/ref/Palette;->card:I

    iget-object v6, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41a80000    # 21.0f

    invoke-static {v5, v6, v7}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v5

    invoke-virtual {v0, v5}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 83
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->navBar:Landroid/widget/LinearLayout;

    iget-object v5, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41200000    # 10.0f

    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v0, v5}, Landroid/widget/LinearLayout;->setElevation(F)V

    .line 84
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->navBar:Landroid/widget/LinearLayout;

    iget-object v5, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    const/high16 v6, 0x40c00000    # 6.0f

    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v8, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    invoke-static {v8, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-virtual {v0, v5, v1, v6, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 85
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->navBar:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setClipToOutline(Z)V

    .line 86
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->navHost:Landroid/widget/FrameLayout;

    iget-object v5, p0, Lcom/example/ui/ref/RefShell;->navBar:Landroid/widget/LinearLayout;

    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v8, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    .line 87
    const/high16 v9, 0x42800000    # 64.0f

    invoke-static {v8, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v8

    invoke-direct {v6, v4, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 86
    invoke-virtual {v0, v5, v6}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 89
    move v0, v1

    :goto_b8
    const/4 v5, 0x4

    if-ge v0, v5, :cond_12f

    .line 90
    nop

    .line 91
    iget-object v5, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    invoke-static {v5}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    .line 92
    invoke-virtual {v5, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 93
    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setClickable(Z)V

    .line 94
    invoke-virtual {v5, v1}, Landroid/widget/LinearLayout;->setBackgroundColor(I)V

    .line 96
    iget-object v6, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    sget-object v8, Lcom/example/ui/ref/RefShell;->NAV_ICONS:[Ljava/lang/String;

    aget-object v8, v8, v0

    iget-object v9, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    iget v9, v9, Lcom/example/ui/ref/Palette;->navInactive:I

    invoke-static {v6, v8, v7, v9}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v6

    .line 97
    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v9, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    .line 98
    invoke-static {v9, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v9

    iget-object v10, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    invoke-static {v10, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    invoke-direct {v8, v9, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 97
    invoke-virtual {v5, v6, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 100
    iget-object v8, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    sget-object v9, Lcom/example/ui/ref/RefShell;->NAV_LABELS:[Ljava/lang/String;

    aget-object v9, v9, v0

    iget-object v10, p0, Lcom/example/ui/ref/RefShell;->p:Lcom/example/ui/ref/Palette;

    iget v10, v10, Lcom/example/ui/ref/Palette;->navInactive:I

    const/high16 v11, 0x41100000    # 9.0f

    invoke-static {v8, v9, v11, v10}, Lcom/example/ui/ref/Ref;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v8

    .line 101
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v9, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 103
    iget-object v10, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    const/high16 v11, 0x40400000    # 3.0f

    invoke-static {v10, v11}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v10

    iput v10, v9, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 104
    invoke-virtual {v5, v8, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 106
    iget-object v9, p0, Lcom/example/ui/ref/RefShell;->navIcons:[Landroid/widget/ImageView;

    aput-object v6, v9, v0

    .line 107
    iget-object v6, p0, Lcom/example/ui/ref/RefShell;->navLabels:[Landroid/widget/TextView;

    aput-object v8, v6, v0

    .line 109
    new-instance v6, Lcom/example/ui/ref/RefShell$1;

    invoke-direct {v6, p0, v0}, Lcom/example/ui/ref/RefShell$1;-><init>(Lcom/example/ui/ref/RefShell;I)V

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 119
    iget-object v6, p0, Lcom/example/ui/ref/RefShell;->navBar:Landroid/widget/LinearLayout;

    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-direct {v8, v1, v4, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v6, v5, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 89
    add-int/lit8 v0, v0, 0x1

    goto :goto_b8

    .line 123
    :cond_12f
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->root:Landroid/widget/FrameLayout;

    new-instance v1, Lcom/example/ui/ref/RefShell$2;

    invoke-direct {v1, p0}, Lcom/example/ui/ref/RefShell$2;-><init>(Lcom/example/ui/ref/RefShell;)V

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 137
    iget v0, p0, Lcom/example/ui/ref/RefShell;->current:I

    invoke-virtual {p0, v0}, Lcom/example/ui/ref/RefShell;->select(I)V

    .line 138
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->root:Landroid/widget/FrameLayout;

    return-object v0
.end method

.method public onBack()Z
    .registers 4

    .line 195
    iget v0, p0, Lcom/example/ui/ref/RefShell;->current:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_12

    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->explore:Lcom/example/ui/ref/RefExplore;

    if-eqz v0, :cond_12

    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->explore:Lcom/example/ui/ref/RefExplore;

    invoke-virtual {v0}, Lcom/example/ui/ref/RefExplore;->onBack()Z

    move-result v0

    if-eqz v0, :cond_12

    return v1

    .line 196
    :cond_12
    iget v0, p0, Lcom/example/ui/ref/RefShell;->current:I

    const/4 v2, 0x0

    if-eqz v0, :cond_1b

    .line 197
    invoke-virtual {p0, v2}, Lcom/example/ui/ref/RefShell;->select(I)V

    .line 198
    return v1

    .line 200
    :cond_1b
    return v2
.end method

.method public select(I)V
    .registers 7

    .line 142
    iget v0, p0, Lcom/example/ui/ref/RefShell;->current:I

    if-ne p1, v0, :cond_b

    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->tabs:[Landroid/view/View;

    aget-object v0, v0, p1

    if-eqz v0, :cond_b

    return-void

    .line 143
    :cond_b
    iget-object v0, p0, Lcom/example/ui/ref/RefShell;->tabs:[Landroid/view/View;

    iget v1, p0, Lcom/example/ui/ref/RefShell;->current:I

    aget-object v0, v0, v1

    .line 144
    if-eqz v0, :cond_18

    .line 145
    iget-object v1, p0, Lcom/example/ui/ref/RefShell;->content:Landroid/widget/FrameLayout;

    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    .line 147
    :cond_18
    iget-object v1, p0, Lcom/example/ui/ref/RefShell;->tabs:[Landroid/view/View;

    aget-object v1, v1, p1

    .line 148
    if-nez v1, :cond_26

    .line 149
    invoke-direct {p0, p1}, Lcom/example/ui/ref/RefShell;->create(I)Landroid/view/View;

    move-result-object v1

    .line 150
    iget-object v2, p0, Lcom/example/ui/ref/RefShell;->tabs:[Landroid/view/View;

    aput-object v1, v2, p1

    .line 152
    :cond_26
    iget-object v2, p0, Lcom/example/ui/ref/RefShell;->content:Landroid/widget/FrameLayout;

    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v4, -0x1

    invoke-direct {v3, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v1, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 154
    iput p1, p0, Lcom/example/ui/ref/RefShell;->current:I

    .line 155
    iget-object v2, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    const-string v3, "pandal_prefs"

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Landroid/app/Activity;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "ref_tab"

    invoke-interface {v2, v3, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 156
    invoke-direct {p0}, Lcom/example/ui/ref/RefShell;->paintNav()V

    .line 158
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result p1

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    if-nez p1, :cond_81

    if-eqz v0, :cond_81

    .line 159
    invoke-virtual {v1, v3}, Landroid/view/View;->setAlpha(F)V

    .line 160
    iget-object p1, p0, Lcom/example/ui/ref/RefShell;->activity:Landroid/app/Activity;

    const/high16 v0, 0x40e00000    # 7.0f

    invoke-static {p1, v0}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {v1, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 161
    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v3}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 162
    const/16 v0, 0xbe

    invoke-static {v0}, Lcom/example/ui/settings/AppPrefs;->scaledDuration(I)I

    move-result v0

    int-to-long v0, v0

    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    goto :goto_87

    .line 164
    :cond_81
    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 165
    invoke-virtual {v1, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 167
    :goto_87
    return-void
.end method
