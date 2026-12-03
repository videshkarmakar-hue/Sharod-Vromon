.class public final Lcom/example/ui/m3/SplashActivity;
.super Landroid/app/Activity;
.source "SplashActivity.java"


# static fields
.field private static final BG:I = -0xf4f3f0

.field private static final HAIRLINE:I = -0xd5d0c6

.field private static final INK:I = -0xc0b08

.field private static final MUTED:I = -0x655f52

.field private static final RIPPLE:I = 0x33ffffff

.field private static final SURFACE:I = -0xe8e5df


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 29
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/m3/SplashActivity;)V
    .registers 1

    .line 29
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->openGuide()V

    return-void
.end method

.method private applyWindow()V
    .registers 6

    .line 188
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 189
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    const v2, -0xf4f3f0

    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 190
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1e

    const/4 v4, 0x0

    if-lt v1, v3, :cond_2b

    .line 192
    :try_start_16
    invoke-virtual {v0, v4}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 193
    invoke-virtual {v0, v4}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 194
    invoke-virtual {v0}, Landroid/view/Window;->getInsetsController()Landroid/view/WindowInsetsController;

    move-result-object v0

    .line 195
    if-eqz v0, :cond_2a

    .line 196
    nop

    .line 198
    const/16 v1, 0x18

    invoke-interface {v0, v4, v1}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V
    :try_end_28
    .catchall {:try_start_16 .. :try_end_28} :catchall_29

    goto :goto_2a

    .line 200
    :catchall_29
    move-exception v0

    .line 201
    :cond_2a
    :goto_2a
    goto :goto_3a

    .line 204
    :cond_2b
    :try_start_2b
    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 205
    invoke-virtual {v0, v2}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 206
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/view/View;->setSystemUiVisibility(I)V
    :try_end_38
    .catchall {:try_start_2b .. :try_end_38} :catchall_39

    .line 208
    goto :goto_3a

    .line 207
    :catchall_39
    move-exception v0

    .line 210
    :goto_3a
    return-void
.end method

.method private bottom()Landroid/widget/FrameLayout$LayoutParams;
    .registers 4

    .line 176
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 178
    const/16 v1, 0x50

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 179
    return-object v0
.end method

.method private centerBlock()Landroid/view/View;
    .registers 8

    .line 61
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 62
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 63
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 65
    new-instance v2, Landroid/widget/ImageView;

    invoke-direct {v2, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 66
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const-string v4, "drawable"

    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getPackageName()Ljava/lang/String;

    move-result-object v5

    const-string v6, "app_logo"

    invoke-virtual {v3, v6, v4, v5}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    .line 67
    if-eqz v3, :cond_26

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 68
    :cond_26
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v3

    iget v3, v3, Landroid/content/pm/ApplicationInfo;->labelRes:I

    invoke-virtual {p0, v3}, Lcom/example/ui/m3/SplashActivity;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 69
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v4, 0x42d00000    # 104.0f

    invoke-direct {p0, v4}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v5

    invoke-direct {p0, v4}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v4

    invoke-direct {v3, v5, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 71
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v2

    .line 72
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    .line 71
    invoke-virtual {v2, v3}, Landroid/content/pm/ApplicationInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const/high16 v3, 0x41f00000    # 30.0f

    const v4, -0xc0b08

    invoke-direct {p0, v2, v3, v4, v1}, Lcom/example/ui/m3/SplashActivity;->text(Ljava/lang/String;FII)Landroid/widget/TextView;

    move-result-object v1

    .line 73
    const v2, 0x3c23d70a    # 0.01f

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 74
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v2, v3, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 77
    const/high16 v4, 0x41d00000    # 26.0f

    invoke-direct {p0, v4}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v5

    iput v5, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 78
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 80
    const v1, -0x655f52

    const/4 v2, 0x0

    const-string v5, "DURGA PUJA GUIDE"

    const/high16 v6, 0x41300000    # 11.0f

    invoke-direct {p0, v5, v6, v1, v2}, Lcom/example/ui/m3/SplashActivity;->text(Ljava/lang/String;FII)Landroid/widget/TextView;

    move-result-object v1

    .line 81
    const v2, 0x3e8f5c29    # 0.28f

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 82
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v2, v3, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 85
    const/high16 v3, 0x41000000    # 8.0f

    invoke-direct {p0, v3}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 86
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 88
    new-instance v1, Landroid/view/View;

    invoke-direct {v1, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 89
    const v2, -0x4779d5

    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 90
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {p0, v4}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v3

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {p0, v4}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 91
    const/high16 v3, 0x41b00000    # 22.0f

    invoke-direct {p0, v3}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 92
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 94
    return-object v0
.end method

.method private centered()Landroid/widget/FrameLayout$LayoutParams;
    .registers 3

    .line 169
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 171
    const/16 v1, 0x11

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 172
    return-object v0
.end method

.method private dp(F)I
    .registers 4

    .line 183
    nop

    .line 184
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    .line 183
    const/4 v1, 0x1

    invoke-static {v1, p1, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    return p1
.end method

.method private footer()Landroid/view/View;
    .registers 12

    .line 98
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 99
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 100
    const/high16 v2, 0x42000000    # 32.0f

    invoke-direct {p0, v2}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v3

    invoke-direct {p0, v2}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v2

    const/high16 v4, 0x41f00000    # 30.0f

    invoke-direct {p0, v4}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v4

    const/4 v5, 0x0

    invoke-virtual {v0, v3, v5, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 102
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 103
    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 104
    const/16 v3, 0x11

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 105
    const/high16 v4, 0x42600000    # 56.0f

    invoke-direct {p0, v4}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v6

    invoke-virtual {v2, v6}, Landroid/widget/LinearLayout;->setMinimumHeight(I)V

    .line 106
    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setClickable(Z)V

    .line 107
    const-string v6, "Get Started"

    invoke-virtual {v2, v6}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 108
    new-instance v7, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v7}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 109
    const v8, -0xe8e5df

    invoke-virtual {v7, v8}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 110
    const/high16 v8, 0x41e00000    # 28.0f

    invoke-direct {p0, v8}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v8

    int-to-float v8, v8

    invoke-virtual {v7, v8}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 111
    const/high16 v8, 0x3f800000    # 1.0f

    invoke-direct {p0, v8}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v8

    const v9, -0xd5d0c6

    invoke-virtual {v7, v8, v9}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 112
    new-instance v8, Landroid/graphics/drawable/RippleDrawable;

    const v9, 0x33ffffff

    invoke-static {v9}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v9

    const/4 v10, 0x0

    invoke-direct {v8, v9, v7, v10}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v2, v8}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 114
    const/high16 v7, 0x41800000    # 16.0f

    const v8, -0xc0b08

    invoke-direct {p0, v6, v7, v8, v1}, Lcom/example/ui/m3/SplashActivity;->text(Ljava/lang/String;FII)Landroid/widget/TextView;

    move-result-object v1

    .line 115
    const v6, 0x3c23d70a    # 0.01f

    invoke-virtual {v1, v6}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 116
    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 118
    new-instance v1, Landroid/widget/ImageView;

    invoke-direct {v1, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 119
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const-string v7, "drawable"

    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->getPackageName()Ljava/lang/String;

    move-result-object v9

    const-string v10, "rf_arrow_right"

    invoke-virtual {v6, v10, v7, v9}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v6

    .line 120
    if-eqz v6, :cond_9b

    .line 121
    invoke-virtual {v1, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 122
    invoke-virtual {v1, v8}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 124
    :cond_9b
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v7, 0x41900000    # 18.0f

    invoke-direct {p0, v7}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v8

    invoke-direct {p0, v7}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v9

    invoke-direct {v6, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 125
    const/high16 v8, 0x41200000    # 10.0f

    invoke-direct {p0, v8}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v8

    iput v8, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 126
    invoke-virtual {v2, v1, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 128
    new-instance v1, Lcom/example/ui/m3/SplashActivity$2;

    invoke-direct {v1, p0}, Lcom/example/ui/m3/SplashActivity$2;-><init>(Lcom/example/ui/m3/SplashActivity;)V

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 134
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 135
    invoke-direct {p0, v4}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v4

    const/4 v6, -0x1

    invoke-direct {v1, v6, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 134
    invoke-virtual {v0, v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 137
    const/high16 v1, 0x41400000    # 12.0f

    const v2, -0x837d71

    const-string v4, "Crafted by Videsh Karmakar"

    invoke-direct {p0, v4, v1, v2, v5}, Lcom/example/ui/m3/SplashActivity;->text(Ljava/lang/String;FII)Landroid/widget/TextView;

    move-result-object v1

    .line 139
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 140
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    invoke-direct {v2, v6, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 142
    invoke-direct {p0, v7}, Lcom/example/ui/m3/SplashActivity;->dp(F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 143
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 145
    return-object v0
.end method

.method private openGuide()V
    .registers 3

    .line 150
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 151
    const-string v1, "com.example.MainActivity"

    invoke-virtual {v0, p0, v1}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 152
    invoke-virtual {p0, v0}, Lcom/example/ui/m3/SplashActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_d
    .catchall {:try_start_0 .. :try_end_d} :catchall_e

    .line 154
    goto :goto_f

    .line 153
    :catchall_e
    move-exception v0

    .line 155
    :goto_f
    invoke-virtual {p0}, Lcom/example/ui/m3/SplashActivity;->finish()V

    .line 156
    return-void
.end method

.method private text(Ljava/lang/String;FII)Landroid/widget/TextView;
    .registers 6

    .line 159
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 160
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 161
    const/4 p1, 0x2

    invoke-virtual {v0, p1, p2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 162
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 163
    const-string p1, "sans-serif"

    invoke-static {p1, p4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 164
    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 165
    return-object v0
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .registers 4

    .line 40
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 41
    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lcom/example/ui/m3/SplashActivity;->requestWindowFeature(I)Z

    .line 42
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->applyWindow()V

    .line 44
    new-instance p1, Landroid/widget/FrameLayout;

    invoke-direct {p1, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 45
    const v0, -0xf4f3f0

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setBackgroundColor(I)V

    .line 46
    new-instance v0, Lcom/example/ui/m3/SplashActivity$1;

    invoke-direct {v0, p0}, Lcom/example/ui/m3/SplashActivity$1;-><init>(Lcom/example/ui/m3/SplashActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 55
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->centerBlock()Landroid/view/View;

    move-result-object v0

    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->centered()Landroid/widget/FrameLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 56
    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->footer()Landroid/view/View;

    move-result-object v0

    invoke-direct {p0}, Lcom/example/ui/m3/SplashActivity;->bottom()Landroid/widget/FrameLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 57
    invoke-virtual {p0, p1}, Lcom/example/ui/m3/SplashActivity;->setContentView(Landroid/view/View;)V

    .line 58
    return-void
.end method
