.class public final Lcom/example/ui/settings/DeveloperCreditsScreen;
.super Ljava/lang/Object;
.source "DeveloperCreditsScreen.java"


# static fields
.field private static final ACCENT:I = -0xf3fa6

.field private static final BG_BOTTOM:I = -0xebe4cd

.field private static final BG_TOP:I = -0xd5dcc0

.field private static final CARD:I = -0xe3ddc8

.field private static final MUTED:I = -0x574a3e

.field private static final TEXT:I = -0x161209


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 5

    .line 190
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 191
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 192
    const/high16 p2, 0x41500000    # 13.0f

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 193
    const p2, -0x161209

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 194
    const-string p2, "sans-serif"

    const/4 v1, 0x0

    invoke-static {p2, v1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 195
    const/4 p2, 0x3

    invoke-static {p0, p2}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result p2

    int-to-float p2, p2

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, p2, v1}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 196
    const/16 p2, 0x8

    invoke-static {p0, p2}, Lcom/example/ui/settings/DeveloperCreditsScreen;->top(Landroid/app/Activity;I)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p0

    invoke-virtual {p1, v0, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 197
    return-void
.end method

.method private static bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V
    .registers 6

    .line 200
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 201
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string v1, " \u2014 "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 202
    const/high16 p2, 0x41400000    # 12.0f

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 203
    const p2, -0x574a3e

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 204
    const-string p2, "sans-serif"

    const/4 p3, 0x1

    invoke-static {p2, p3}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 205
    const/4 p2, 0x2

    invoke-static {p0, p2}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result p2

    int-to-float p2, p2

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {v0, p2, p3}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 206
    const/4 p2, 0x6

    invoke-static {p0, p2}, Lcom/example/ui/settings/DeveloperCreditsScreen;->top(Landroid/app/Activity;I)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p0

    invoke-virtual {p1, v0, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 207
    return-void
.end method

.method private static center(Landroid/app/Activity;Ljava/lang/String;III)Landroid/widget/TextView;
    .registers 6

    .line 219
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 220
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 221
    int-to-float p0, p2

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 222
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 223
    const-string p0, "sans-serif"

    invoke-static {p0, p4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 224
    const/16 p0, 0x11

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setGravity(I)V

    .line 225
    return-object v0
.end method

.method private static dp(Landroid/app/Activity;I)I
    .registers 2

    .line 241
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    int-to-float p1, p1

    mul-float/2addr p0, p1

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method private static heading(Landroid/app/Activity;Ljava/lang/String;II)Landroid/widget/TextView;
    .registers 5

    .line 210
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 211
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 212
    int-to-float p0, p2

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 213
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 214
    const-string p0, "sans-serif"

    const/4 p1, 0x1

    invoke-static {p0, p1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 215
    return-object v0
.end method

.method private static section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 5

    .line 184
    const/16 v0, 0xd

    const v1, -0xf3fa6

    invoke-static {p0, p2, v0, v1}, Lcom/example/ui/settings/DeveloperCreditsScreen;->heading(Landroid/app/Activity;Ljava/lang/String;II)Landroid/widget/TextView;

    move-result-object p2

    .line 185
    const v0, 0x3e0f5c29    # 0.14f

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 186
    const/16 v0, 0x12

    invoke-static {p0, v0}, Lcom/example/ui/settings/DeveloperCreditsScreen;->top(Landroid/app/Activity;I)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p0

    invoke-virtual {p1, p2, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 187
    return-void
.end method

.method public static show(Landroid/content/Context;)V
    .registers 17

    .line 34
    move-object/from16 v0, p0

    const-string v1, "Videsh Karmakar"

    instance-of v2, v0, Landroid/app/Activity;

    if-nez v2, :cond_9

    return-void

    .line 35
    :cond_9
    check-cast v0, Landroid/app/Activity;

    .line 37
    :try_start_b
    new-instance v2, Landroid/app/Dialog;

    invoke-direct {v2, v0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 38
    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 40
    new-instance v4, Landroid/widget/FrameLayout;

    invoke-direct {v4, v0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 41
    new-instance v5, Landroid/graphics/drawable/GradientDrawable;

    sget-object v6, Landroid/graphics/drawable/GradientDrawable$Orientation;->TOP_BOTTOM:Landroid/graphics/drawable/GradientDrawable$Orientation;

    const v7, -0xebe4cd

    const v8, -0xd5dcc0

    filled-new-array {v8, v7}, [I

    move-result-object v8

    invoke-direct {v5, v6, v8}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    .line 43
    invoke-virtual {v4, v5}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 44
    const/16 v5, 0xe

    invoke-static {v0, v5}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v6

    const/16 v8, 0x12

    invoke-static {v0, v8}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v9

    invoke-static {v0, v5}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v10

    invoke-static {v0, v8}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v11

    invoke-virtual {v4, v6, v9, v10, v11}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 46
    new-instance v6, Landroid/widget/ScrollView;

    invoke-direct {v6, v0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 47
    const/4 v9, 0x0

    invoke-virtual {v6, v9}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 48
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 49
    invoke-virtual {v10, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 50
    new-instance v11, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v11}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 51
    const v12, -0xe3ddc8

    invoke-virtual {v11, v12}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 52
    const/16 v12, 0x1c

    invoke-static {v0, v12}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v12

    int-to-float v12, v12

    invoke-virtual {v11, v12}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 53
    invoke-virtual {v10, v11}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 54
    invoke-static {v0, v8}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v11

    invoke-static {v0, v8}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v12

    invoke-static {v0, v8}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v13

    invoke-static {v0, v8}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v8

    invoke-virtual {v10, v11, v12, v13, v8}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 55
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v11, -0x2

    const/4 v12, -0x1

    invoke-direct {v8, v12, v11}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v6, v10, v8}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 57
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v8, v12, v12}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v4, v6, v8}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 60
    const-string v6, "DEVELOPER CREDITS"

    const/16 v8, 0x14

    const v11, -0xf3fa6

    invoke-static {v0, v6, v8, v11}, Lcom/example/ui/settings/DeveloperCreditsScreen;->heading(Landroid/app/Activity;Ljava/lang/String;II)Landroid/widget/TextView;

    move-result-object v6

    .line 61
    const/16 v8, 0x11

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setGravity(I)V

    .line 62
    invoke-static {}, Lcom/example/ui/settings/DeveloperCreditsScreen;->wrap()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v13

    invoke-virtual {v10, v6, v13}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 64
    new-instance v6, Landroid/widget/ImageView;

    invoke-direct {v6, v0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 65
    invoke-virtual {v0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v13

    const-string v14, "developer_profile"

    const-string v15, "drawable"

    .line 66
    invoke-virtual {v0}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object v12

    .line 65
    invoke-virtual {v13, v14, v15, v12}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v12

    .line 67
    const/16 v13, 0xc

    if-eqz v12, :cond_e2

    .line 68
    invoke-virtual {v6, v12}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 69
    sget-object v12, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v6, v12}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 70
    invoke-static {}, Lcom/example/ui/settings/DeveloperCreditsScreen;->wrap()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v12

    .line 71
    const/16 v14, 0xb4

    invoke-static {v0, v14}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v14

    iput v14, v12, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 72
    invoke-static {v0, v13}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v14

    iput v14, v12, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 73
    invoke-virtual {v6, v3}, Landroid/widget/ImageView;->setClipToOutline(Z)V

    .line 74
    invoke-virtual {v10, v6, v12}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 77
    :cond_e2
    const-string v6, "Designed, Engineered & Developed By"

    const/16 v12, 0xd

    const v14, -0x574a3e

    invoke-static {v0, v6, v12, v14, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->center(Landroid/app/Activity;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v6

    const/16 v12, 0x10

    invoke-static {v0, v12}, Lcom/example/ui/settings/DeveloperCreditsScreen;->top(Landroid/app/Activity;I)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v14

    invoke-virtual {v10, v6, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 78
    const v6, -0x161209

    const/16 v14, 0x18

    invoke-static {v0, v1, v14, v6, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->center(Landroid/app/Activity;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v6

    const/4 v15, 0x4

    invoke-static {v0, v15}, Lcom/example/ui/settings/DeveloperCreditsScreen;->top(Landroid/app/Activity;I)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v15

    invoke-virtual {v10, v6, v15}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 79
    const-string v6, "Independent Software Developer \u00b7 Founder \u00b7 UI/UX Designer"

    invoke-static {v0, v6, v13, v11, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->center(Landroid/app/Activity;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v3

    .line 81
    const/4 v6, 0x2

    invoke-static {v0, v6}, Lcom/example/ui/settings/DeveloperCreditsScreen;->top(Landroid/app/Activity;I)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    .line 79
    invoke-virtual {v10, v3, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 83
    const-string v3, "This application is an independent development project, proudly conceptualized, designed, engineered, and maintained by Videsh Karmakar \u2014 driven by a passion for technology, software innovation, creative engineering, and delivering meaningful digital experiences."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 85
    const-string v3, "Behind every feature, every interface element, and every interaction lies a commitment to quality, functionality, simplicity, and thoughtful design. The objective is not simply to create another application, but to build a practical and reliable digital product that delivers genuine value to its users."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 88
    const-string v3, "ABOUT THE DEVELOPER"

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 89
    const-string v3, "Videsh Karmakar is an independent developer passionate about transforming creative ideas into functional software experiences. With an interest in modern application development, intuitive UI/UX design, software architecture, and performance optimization, the focus is on building applications that combine visual elegance with technical efficiency."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 91
    const-string v3, "The development philosophy revolves around three fundamental principles:"

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 93
    const-string v3, "Simplicity"

    const-string v6, "Creating clean, intuitive, and easy-to-understand user experiences."

    invoke-static {v0, v10, v3, v6}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    const-string v3, "Performance"

    const-string v6, "Prioritizing efficient resource utilization, responsiveness, and smooth operation across different hardware configurations."

    invoke-static {v0, v10, v3, v6}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    const-string v3, "Innovation"

    const-string v6, "Continuously exploring new technologies, creative approaches, and practical solutions to improve everyday digital experiences."

    invoke-static {v0, v10, v3, v6}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    const-string v3, "DEVELOPMENT PHILOSOPHY"

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 98
    const-string v3, "Every aspect of this application is approached with careful consideration of usability, accessibility, stability, and overall performance."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 100
    const-string v3, "Special attention is given to interface consistency, thoughtful navigation, optimized resource consumption, and compatibility with a wide range of Android devices, including entry-level and low-end hardware."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 102
    const-string v3, "The goal is to maintain a balance between modern aesthetics and practical engineering without compromising the application\'s core functionality."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 105
    const-string v3, "DESIGN & ENGINEERING"

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 106
    const-string v3, "Concept & Product Vision"

    const-string v6, "The initial concept, product direction, feature planning, and overall development vision."

    invoke-static {v0, v10, v3, v6}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    const-string v3, "UI/UX Design"

    const-string v6, "Interface structure, visual consistency, typography, component styling, navigation, and user interaction design."

    invoke-static {v0, v10, v3, v6}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    const-string v3, "Software Development"

    const-string v6, "Application architecture, feature implementation, functionality, integration, and development workflows."

    invoke-static {v0, v10, v3, v6}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    const-string v3, "Performance Optimization"

    const-string v6, "Resource efficiency, application responsiveness, stability improvements, and device compatibility."

    invoke-static {v0, v10, v3, v6}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    const-string v3, "Maintenance & Improvements"

    const-string v6, "Continuous development, feature enhancements, bug fixes, refinements, and future updates."

    invoke-static {v0, v10, v3, v6}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    const-string v3, "A MESSAGE FROM THE DEVELOPER"

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 118
    const-string v3, "Every great application begins with a simple idea. Turning that idea into a complete, functional, and meaningful product requires creativity, determination, patience, experimentation, and countless hours of development."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 120
    const-string v3, "This project represents more than lines of code or a collection of features. It represents a continuous journey of learning, independent creation, problem-solving, and technological exploration."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 122
    const-string v3, "My vision is to continuously improve this application, introduce meaningful features, refine the overall experience, and make the software more useful, reliable, and accessible with every update."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 124
    const-string v3, "I strongly believe that great software should not only look good but should also work efficiently, feel intuitive, and provide a genuinely valuable experience."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 126
    const-string v3, "Thank you for choosing this application and becoming a part of its journey. Every download, suggestion, review, and piece of feedback contributes motivation toward making this project even better."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 128
    const-string v3, "Your trust and support are sincerely appreciated."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 130
    const-string v3, "FINAL ACKNOWLEDGEMENT"

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 131
    const-string v3, "Independently envisioned. Thoughtfully designed. Carefully engineered. Passionately developed."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 133
    const-string v3, "Thank you for being here."

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 135
    const-string v3, "DEVELOPER INFORMATION"

    invoke-static {v0, v10, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->section(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 136
    const-string v3, "Developer Name"

    invoke-static {v0, v10, v3, v1}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    const-string v1, "Professional Identity"

    const-string v3, "Independent Software Developer"

    invoke-static {v0, v10, v1, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    const-string v1, "Roles"

    const-string v3, "Founder \u00b7 Developer \u00b7 UI/UX Designer"

    invoke-static {v0, v10, v1, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    const-string v1, "Responsibilities"

    const-string v3, "Concept \u00b7 Product Design \u00b7 Engineering \u00b7 Development \u00b7 Maintenance"

    invoke-static {v0, v10, v1, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    const-string v1, "Developer Profile"

    const-string v3, "https://cdn.phototourl.com/member/2026-11-17-5a49e987-e682-44a4-be07-82fb958b4929.png"

    invoke-static {v0, v10, v1, v3}, Lcom/example/ui/settings/DeveloperCreditsScreen;->bullet(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;)V

    .line 143
    const-string v1, "\u00a9 2026 Videsh Karmakar. All Rights Reserved."

    invoke-static {v0, v10, v1}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 144
    const-string v1, "Built with passion. Driven by innovation. Improved with dedication."

    invoke-static {v0, v10, v1}, Lcom/example/ui/settings/DeveloperCreditsScreen;->body(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 146
    const-string v1, "Done"

    invoke-static {v0, v1, v5, v7}, Lcom/example/ui/settings/DeveloperCreditsScreen;->heading(Landroid/app/Activity;Ljava/lang/String;II)Landroid/widget/TextView;

    move-result-object v1

    .line 147
    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setGravity(I)V

    .line 148
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 149
    invoke-virtual {v3, v11}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 150
    invoke-static {v0, v12}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v3, v6}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 151
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 152
    invoke-static {v0, v13}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v3

    invoke-static {v0, v13}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v6

    invoke-virtual {v1, v9, v3, v9, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 153
    nop

    .line 154
    new-instance v3, Lcom/example/ui/settings/DeveloperCreditsScreen$1;

    invoke-direct {v3, v2}, Lcom/example/ui/settings/DeveloperCreditsScreen$1;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 157
    invoke-static {v0, v12}, Lcom/example/ui/settings/DeveloperCreditsScreen;->top(Landroid/app/Activity;I)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v10, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 159
    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    const/4 v3, -0x1

    invoke-direct {v1, v3, v3}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v4, v1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 161
    invoke-virtual {v2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    .line 162
    if-eqz v1, :cond_237

    .line 163
    const v3, 0x106000d

    invoke-virtual {v1, v3}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 164
    const/4 v3, -0x1

    invoke-virtual {v1, v3, v3}, Landroid/view/Window;->setLayout(II)V

    .line 165
    const v3, 0x3f19999a    # 0.6f

    invoke-virtual {v1, v3}, Landroid/view/Window;->setDimAmount(F)V

    .line 167
    :cond_237
    invoke-virtual {v2}, Landroid/app/Dialog;->show()V

    .line 169
    const/4 v1, 0x0

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->setAlpha(F)V

    .line 170
    invoke-static {v0, v14}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v10, v2}, Landroid/widget/LinearLayout;->setTranslationY(F)V

    .line 171
    invoke-virtual {v10}, Landroid/widget/LinearLayout;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const-wide/16 v6, 0x1a4

    invoke-virtual {v2, v6, v7}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    new-instance v4, Landroid/view/animation/OvershootInterpolator;

    const v6, 0x3f8ccccd    # 1.1f

    invoke-direct {v4, v6}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    .line 172
    invoke-virtual {v2, v4}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 173
    nop

    :goto_26a
    invoke-virtual {v10}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v2

    if-ge v9, v2, :cond_2ac

    .line 174
    invoke-virtual {v10, v9}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 175
    invoke-virtual {v2, v1}, Landroid/view/View;->setAlpha(F)V

    .line 176
    invoke-static {v0, v5}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {v2, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 177
    invoke-virtual {v2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const-wide/16 v6, 0x1e

    int-to-long v11, v9

    mul-long/2addr v11, v6

    invoke-virtual {v2, v11, v12}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    .line 178
    const-wide/16 v6, 0x118

    invoke-virtual {v2, v6, v7}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    new-instance v4, Landroid/view/animation/DecelerateInterpolator;

    const v6, 0x3fa66666    # 1.3f

    invoke-direct {v4, v6}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    invoke-virtual {v2, v4}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->start()V
    :try_end_2a8
    .catchall {:try_start_b .. :try_end_2a8} :catchall_2ab

    .line 173
    add-int/lit8 v9, v9, 0x1

    goto :goto_26a

    .line 180
    :catchall_2ab
    move-exception v0

    :cond_2ac
    nop

    .line 181
    return-void
.end method

.method private static top(Landroid/app/Activity;I)Landroid/widget/LinearLayout$LayoutParams;
    .registers 5

    .line 229
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 231
    invoke-static {p0, p1}, Lcom/example/ui/settings/DeveloperCreditsScreen;->dp(Landroid/app/Activity;I)I

    move-result p0

    iput p0, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 232
    return-object v0
.end method

.method private static wrap()Landroid/widget/LinearLayout$LayoutParams;
    .registers 3

    .line 236
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    return-object v0
.end method
