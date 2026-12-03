.class public final Lcom/example/ui/settings/SettingsScreen;
.super Ljava/lang/Object;
.source "SettingsScreen.java"


# static fields
.field private static final D_BG_BOTTOM:I = -0xebe4cd

.field private static final D_BG_TOP:I = -0xd5dcc0

.field private static final D_CARD:I = -0xe3ddc8

.field private static final D_CARD_2:I = -0xdcd5be

.field private static final D_DIVIDER:I = -0xd4ccb0

.field private static final D_MUTED:I = -0x726953

.field private static final D_TEXT:I = -0x161209

.field private static final L_BG_BOTTOM:I = -0x90805

.field private static final L_BG_TOP:I = -0x12180a

.field private static final L_CARD:I = -0x1

.field private static final L_CARD_2:I = -0x80704

.field private static final L_DIVIDER:I = -0x12100b

.field private static final L_MUTED:I = -0x756f60

.field private static final L_TEXT:I = -0xe1dbcd


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V
    .registers 3

    .line 31
    invoke-static {p0, p1, p2}, Lcom/example/ui/settings/SettingsScreen;->showInfo(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$100(Landroid/content/Context;I)I
    .registers 2

    .line 31
    invoke-static {p0, p1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p0

    return p0
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    .line 405
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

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

.method private static expandParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;
    .registers 4

    .line 362
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 364
    const/16 v1, 0xc

    invoke-static {p0, v1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 365
    return-object v0
.end method

.method private static expandable(Landroid/content/Context;ZLjava/lang/String;Landroid/widget/LinearLayout;Z)Landroid/view/View;
    .registers 13

    .line 254
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 255
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 256
    if-eqz p1, :cond_f

    const v2, -0xdcd5be

    goto :goto_12

    :cond_f
    const v2, -0x80704

    :goto_12
    const/16 v3, 0x16

    invoke-static {v0, v2, v3, p0}, Lcom/example/ui/settings/SettingsScreen;->rounded(Landroid/view/View;IILandroid/content/Context;)V

    .line 258
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 259
    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 260
    const/16 v4, 0x10

    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 261
    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v5

    const/16 v6, 0xd

    invoke-static {p0, v6}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-static {p0, v6}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-virtual {v2, v5, v7, v4, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 263
    if-eqz p1, :cond_40

    const p1, -0x161209

    goto :goto_43

    :cond_40
    const p1, -0xe1dbcd

    :goto_43
    const/16 v4, 0xe

    invoke-static {p0, p2, v4, p1, v1}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object p1

    .line 264
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v5, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {p2, v3, v5, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 265
    invoke-virtual {v2, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 267
    new-instance p1, Landroid/widget/ImageView;

    invoke-direct {p1, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 268
    if-eqz p4, :cond_5f

    const p2, 0x1080003

    goto :goto_62

    :cond_5f
    const p2, 0x1080002

    :goto_62
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 269
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-direct {p2, v5, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 271
    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p2

    invoke-virtual {v0, v2, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 272
    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p2

    invoke-virtual {v0, p3, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 273
    if-eqz p4, :cond_87

    move p2, v3

    goto :goto_89

    :cond_87
    const/16 p2, 0x8

    :goto_89
    invoke-virtual {p3, p2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 275
    new-array p2, v1, [Z

    aput-boolean p4, p2, v3

    .line 276
    new-instance p4, Lcom/example/ui/settings/SettingsScreen$8;

    invoke-direct {p4, p2, p3, p0, p1}, Lcom/example/ui/settings/SettingsScreen$8;-><init>([ZLandroid/widget/LinearLayout;Landroid/content/Context;Landroid/widget/ImageView;)V

    invoke-virtual {v2, p4}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 303
    return-object v0
.end method

.method private static header(Landroid/content/Context;Z)Landroid/view/View;
    .registers 12

    .line 208
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 209
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 210
    const/16 v2, 0x10

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 211
    if-eqz p1, :cond_14

    const v3, -0xdcd5be

    goto :goto_17

    :cond_14
    const v3, -0x80704

    :goto_17
    const/16 v4, 0x12

    invoke-static {v0, v3, v4, p0}, Lcom/example/ui/settings/SettingsScreen;->rounded(Landroid/view/View;IILandroid/content/Context;)V

    .line 212
    const/16 v3, 0xc

    invoke-static {p0, v3}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    const/16 v5, 0xa

    invoke-static {p0, v5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-static {p0, v3}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {p0, v5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-virtual {v0, v4, v6, v3, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 215
    const-string v3, "J"

    const/4 v4, -0x1

    const/4 v6, 0x1

    invoke-static {p0, v3, v2, v4, v6}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v3

    .line 216
    const/16 v4, 0x11

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setGravity(I)V

    .line 217
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v4}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 218
    invoke-virtual {v4, v6}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 219
    const v7, -0x74623d

    invoke-virtual {v4, v7}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 220
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 221
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v7, 0x2a

    invoke-static {p0, v7}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v8

    invoke-static {p0, v7}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-direct {v4, v8, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 222
    invoke-virtual {v0, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 224
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 225
    invoke-virtual {v3, v6}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 226
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v7, -0x2

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-direct {v4, v1, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 227
    invoke-static {p0, v5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v7

    iput v7, v4, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 228
    if-eqz p1, :cond_7f

    const v7, -0x161209

    goto :goto_82

    :cond_7f
    const v7, -0xe1dbcd

    :goto_82
    const-string v8, "Sharod Vromon"

    const/16 v9, 0xf

    invoke-static {p0, v8, v9, v7, v6}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v6

    .line 229
    if-eqz p1, :cond_90

    const p1, -0x726953

    goto :goto_93

    :cond_90
    const p1, -0x756f60

    :goto_93
    const-string v7, "sharodvromon@gmail.com"

    const/16 v8, 0xb

    invoke-static {p0, v7, v8, p1, v1}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object p1

    .line 230
    invoke-virtual {v3, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 231
    invoke-virtual {v3, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 232
    invoke-virtual {v0, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 234
    new-instance p1, Landroid/widget/ImageView;

    invoke-direct {p1, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 235
    const v1, 0x1080002

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 236
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-direct {v1, v3, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 238
    new-instance p1, Landroid/widget/ImageView;

    invoke-direct {p1, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 239
    const v1, 0x108004f

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 240
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v2, 0x16

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-direct {v1, v3, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 241
    invoke-static {p0, v5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, v1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 242
    invoke-virtual {v0, p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 244
    return-object v0
.end method

.method private static labelParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;
    .registers 4

    .line 353
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 355
    const/16 v1, 0x8

    invoke-static {p0, v1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v2

    iput v2, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 356
    const/16 v2, 0xe

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v2

    iput v2, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 357
    invoke-static {p0, v1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, v0, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 358
    return-object v0
.end method

.method private static ripple(I)Landroid/graphics/drawable/RippleDrawable;
    .registers 3

    .line 381
    new-instance v0, Landroid/graphics/drawable/RippleDrawable;

    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p0

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, v1}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    return-object v0
.end method

.method private static rounded(Landroid/view/View;IILandroid/content/Context;)V
    .registers 5

    .line 374
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 375
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 376
    invoke-static {p3, p2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 377
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 378
    return-void
.end method

.method private static row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 13

    .line 308
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 309
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 310
    const/16 v2, 0x10

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 311
    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    const/16 v4, 0xc

    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-static {p0, v2}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-virtual {v0, v3, v5, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 312
    if-eqz p1, :cond_29

    const v2, 0x33ffffff

    goto :goto_2b

    :cond_29
    const/high16 v2, 0x14000000

    :goto_2b
    invoke-static {v2}, Lcom/example/ui/settings/SettingsScreen;->ripple(I)Landroid/graphics/drawable/RippleDrawable;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 314
    new-instance v2, Landroid/widget/ImageView;

    invoke-direct {v2, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 315
    invoke-virtual {v2, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 316
    invoke-virtual {v2, p5}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 317
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/16 p5, 0x14

    invoke-static {p0, p5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {p0, p5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p5

    invoke-direct {p2, v3, p5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v2, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 319
    if-eqz p1, :cond_55

    const p2, -0x161209

    goto :goto_58

    :cond_55
    const p2, -0xe1dbcd

    :goto_58
    const/16 p5, 0xe

    const/4 v2, 0x1

    invoke-static {p0, p3, p5, p2, v2}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object p2

    .line 320
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {p3, v1, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 321
    invoke-static {p0, p5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result p5

    iput p5, p3, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 322
    invoke-virtual {v0, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 324
    if-eqz p4, :cond_8a

    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p2

    if-lez p2, :cond_8a

    .line 325
    if-eqz p1, :cond_7e

    const p1, -0x726953

    goto :goto_81

    :cond_7e
    const p1, -0x756f60

    :goto_81
    const/16 p2, 0xd

    invoke-static {p0, p4, p2, p1, v2}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object p0

    .line 326
    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 329
    :cond_8a
    if-eqz p6, :cond_8f

    .line 330
    invoke-virtual {v0, p6}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 332
    :cond_8f
    return-object v0
.end method

.method private static rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;
    .registers 3

    .line 347
    new-instance p0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p1, -0x1

    const/4 v0, -0x2

    invoke-direct {p0, p1, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 349
    return-object p0
.end method

.method private static sectionLabel(Landroid/content/Context;ZLjava/lang/String;Z)Landroid/view/View;
    .registers 5

    .line 248
    if-eqz p1, :cond_6

    const p1, -0x726953

    goto :goto_9

    :cond_6
    const p1, -0x756f60

    :goto_9
    const/4 p3, 0x1

    const/16 v0, 0xc

    invoke-static {p0, p2, v0, p1, p3}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object p0

    .line 249
    return-object p0
.end method

.method public static show(Landroid/content/Context;)V
    .registers 18

    .line 54
    move-object/from16 v0, p0

    instance-of v1, v0, Landroid/app/Activity;

    if-nez v1, :cond_7

    return-void

    .line 55
    :cond_7
    move-object v2, v0

    check-cast v2, Landroid/app/Activity;

    .line 57
    :try_start_a
    invoke-virtual {v2}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-ne v0, v1, :cond_1e

    move v3, v10

    goto :goto_1f

    :cond_1e
    move v3, v9

    .line 60
    :goto_1f
    new-instance v0, Landroid/app/Dialog;

    invoke-direct {v0, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 61
    invoke-virtual {v0, v10}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 63
    new-instance v1, Landroid/widget/FrameLayout;

    invoke-direct {v1, v2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 64
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    sget-object v5, Landroid/graphics/drawable/GradientDrawable$Orientation;->TOP_BOTTOM:Landroid/graphics/drawable/GradientDrawable$Orientation;

    .line 66
    if-eqz v3, :cond_36

    const v6, -0xd5dcc0

    goto :goto_39

    :cond_36
    const v6, -0x12180a

    :goto_39
    if-eqz v3, :cond_3f

    const v7, -0xebe4cd

    goto :goto_42

    :cond_3f
    const v7, -0x90805

    :goto_42
    filled-new-array {v6, v7}, [I

    move-result-object v6

    invoke-direct {v4, v5, v6}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    .line 67
    invoke-virtual {v1, v4}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 68
    const/16 v12, 0x10

    invoke-static {v2, v12}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    const/16 v5, 0x16

    invoke-static {v2, v5}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-static {v2, v12}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-static {v2, v12}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v8

    invoke-virtual {v1, v4, v6, v7, v8}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 70
    new-instance v4, Landroid/widget/ScrollView;

    invoke-direct {v4, v2}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 71
    invoke-virtual {v4, v9}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 72
    invoke-virtual {v4, v9}, Landroid/widget/ScrollView;->setClipToPadding(Z)V

    .line 73
    new-instance v13, Landroid/widget/LinearLayout;

    invoke-direct {v13, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 74
    invoke-virtual {v13, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 75
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v7, -0x2

    const/4 v14, -0x1

    invoke-direct {v6, v14, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v4, v13, v6}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 77
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v6, v14, v14}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v4, v6}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 81
    new-instance v15, Landroid/widget/LinearLayout;

    invoke-direct {v15, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 82
    invoke-virtual {v15, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 83
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v4}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 84
    if-eqz v3, :cond_9b

    const v6, -0xe3ddc8

    goto :goto_9c

    :cond_9b
    move v6, v14

    :goto_9c
    invoke-virtual {v4, v6}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 85
    const/16 v6, 0x1e

    invoke-static {v2, v6}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v4, v6}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 86
    invoke-virtual {v15, v4}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 87
    const/16 v4, 0xe

    invoke-static {v2, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-static {v2, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-static {v2, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v8

    invoke-static {v2, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-virtual {v15, v6, v7, v8, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 90
    invoke-static {v2, v3}, Lcom/example/ui/settings/SettingsScreen;->header(Landroid/content/Context;Z)Landroid/view/View;

    move-result-object v4

    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v15, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 93
    const-string v4, "My Day"

    invoke-static {v2, v3, v4, v9}, Lcom/example/ui/settings/SettingsScreen;->sectionLabel(Landroid/content/Context;ZLjava/lang/String;Z)Landroid/view/View;

    move-result-object v4

    invoke-static {v2}, Lcom/example/ui/settings/SettingsScreen;->labelParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v15, v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 94
    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 95
    invoke-virtual {v4, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 96
    if-eqz v3, :cond_e7

    const v6, -0xdcd5be

    goto :goto_ea

    :cond_e7
    const v6, -0x80704

    :goto_ea
    invoke-static {v4, v6, v5, v2}, Lcom/example/ui/settings/SettingsScreen;->rounded(Landroid/view/View;IILandroid/content/Context;)V

    .line 97
    const-string v5, "My Day"

    const-string v6, "5"

    const v7, -0xf4da4

    const/4 v8, 0x0

    move-object/from16 v16, v4

    const v4, 0x1080054

    move-object/from16 v11, v16

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 98
    const-string v5, "Important"

    const-string v6, "45"

    const v7, -0xa3695

    const/4 v8, 0x0

    const v4, 0x1080074

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 99
    const-string v5, "Planned"

    const-string v6, "23"

    const v7, -0x87490b

    const/4 v8, 0x0

    const v4, 0x1080046

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 100
    const-string v5, "Shared tasks"

    const-string v6, "2"

    const v7, -0x705f41

    const/4 v8, 0x0

    const v4, 0x1080052

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 101
    const-string v5, "Tasks"

    const-string v6, "8"

    const v7, -0x705f41

    const/4 v8, 0x0

    const v4, 0x108009d

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    invoke-static {v2, v9}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 102
    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v15, v11, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 105
    new-instance v11, Landroid/widget/LinearLayout;

    invoke-direct {v11, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 106
    invoke-virtual {v11, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 107
    const/16 v4, 0x8

    invoke-virtual {v11, v4}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 108
    const-string v5, "Application Info"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$1;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$1;-><init>(Landroid/app/Activity;)V

    move v7, v4

    const v4, 0x1080034

    move/from16 v16, v7

    const v7, -0x168f90

    move/from16 v14, v16

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 117
    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 108
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 118
    const-string v5, "Check for Updates"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$2;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$2;-><init>(Landroid/app/Activity;)V

    const v4, 0x1080081

    const v7, -0x804d0b

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 127
    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 118
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 128
    const-string v5, "Customize App"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$3;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$3;-><init>(Landroid/app/Activity;)V

    const v4, 0x1080042

    const v7, -0x486310

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 133
    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 128
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 134
    const-string v5, "About App"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$4;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$4;-><init>(Landroid/app/Activity;)V

    const v4, 0x1080041

    const v7, -0x802c50

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 139
    invoke-static {v2, v9}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 134
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 140
    const-string v4, "Work"

    invoke-static {v2, v3, v4, v11, v10}, Lcom/example/ui/settings/SettingsScreen;->expandable(Landroid/content/Context;ZLjava/lang/String;Landroid/widget/LinearLayout;Z)Landroid/view/View;

    move-result-object v4

    invoke-static {v2}, Lcom/example/ui/settings/SettingsScreen;->expandParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v15, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 143
    new-instance v11, Landroid/widget/LinearLayout;

    invoke-direct {v11, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 144
    invoke-virtual {v11, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 145
    invoke-virtual {v11, v14}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 146
    const-string v5, "Developer Credits"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$5;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$5;-><init>(Landroid/app/Activity;)V

    const v4, 0x108003e

    const v7, -0x164da4

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 151
    invoke-static {v2, v10}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 146
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 152
    const-string v5, "Rate this App"

    const-string v6, ""

    new-instance v8, Lcom/example/ui/settings/SettingsScreen$6;

    invoke-direct {v8, v2}, Lcom/example/ui/settings/SettingsScreen$6;-><init>(Landroid/app/Activity;)V

    const v4, 0x108000c

    const v7, -0xa3695

    invoke-static/range {v2 .. v8}, Lcom/example/ui/settings/SettingsScreen;->row(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v4

    .line 163
    invoke-static {v2, v9}, Lcom/example/ui/settings/SettingsScreen;->rowParams(Landroid/content/Context;Z)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    .line 152
    invoke-virtual {v11, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 164
    const-string v4, "Personal"

    invoke-static {v2, v3, v4, v11, v9}, Lcom/example/ui/settings/SettingsScreen;->expandable(Landroid/content/Context;ZLjava/lang/String;Landroid/widget/LinearLayout;Z)Landroid/view/View;

    move-result-object v4

    invoke-static {v2}, Lcom/example/ui/settings/SettingsScreen;->expandParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v15, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 167
    const-string v4, "Done"

    if-eqz v3, :cond_241

    const v11, -0xebe4cd

    goto :goto_242

    :cond_241
    const/4 v11, -0x1

    :goto_242
    const/16 v5, 0xf

    invoke-static {v2, v4, v5, v11, v10}, Lcom/example/ui/settings/SettingsScreen;->text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;

    move-result-object v4

    .line 168
    const/16 v5, 0x11

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setGravity(I)V

    .line 169
    new-instance v5, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v5}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 170
    if-eqz v3, :cond_258

    const v3, -0x81695a

    goto :goto_25b

    :cond_258
    const v3, -0xe3d2c2

    :goto_25b
    invoke-virtual {v5, v3}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 171
    const/16 v3, 0x12

    invoke-static {v2, v3}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v5, v3}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 172
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 173
    const/16 v3, 0xd

    invoke-static {v2, v3}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-static {v2, v3}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-virtual {v4, v9, v5, v9, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 174
    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 175
    invoke-static {v2, v12}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v5

    iput v5, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 176
    invoke-virtual {v15, v4, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 177
    nop

    .line 178
    new-instance v3, Lcom/example/ui/settings/SettingsScreen$7;

    invoke-direct {v3, v0}, Lcom/example/ui/settings/SettingsScreen$7;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 182
    invoke-static {}, Lcom/example/ui/settings/SettingsScreen;->wrapMatch()Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v13, v15, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 184
    new-instance v3, Landroid/view/ViewGroup$LayoutParams;

    const/4 v4, -0x1

    invoke-direct {v3, v4, v4}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v3}, Landroid/app/Dialog;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 186
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    .line 187
    if-eqz v1, :cond_2b4

    .line 188
    const v3, 0x106000d

    invoke-virtual {v1, v3}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 189
    const/4 v4, -0x1

    invoke-virtual {v1, v4, v4}, Landroid/view/Window;->setLayout(II)V

    .line 190
    const v3, 0x3f0ccccd    # 0.55f

    invoke-virtual {v1, v3}, Landroid/view/Window;->setDimAmount(F)V

    .line 192
    :cond_2b4
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 195
    const/4 v0, 0x0

    invoke-virtual {v15, v0}, Landroid/widget/LinearLayout;->setAlpha(F)V

    .line 196
    const/16 v1, 0x1c

    invoke-static {v2, v1}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v15, v1}, Landroid/widget/LinearLayout;->setTranslationY(F)V

    .line 197
    const v1, 0x3f70a3d7    # 0.94f

    invoke-virtual {v15, v1}, Landroid/widget/LinearLayout;->setScaleX(F)V

    .line 198
    invoke-virtual {v15, v1}, Landroid/widget/LinearLayout;->setScaleY(F)V

    .line 199
    invoke-virtual {v15}, Landroid/widget/LinearLayout;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v1, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    .line 200
    const-wide/16 v3, 0x1a4

    invoke-virtual {v0, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    new-instance v1, Landroid/view/animation/OvershootInterpolator;

    const v3, 0x3f8ccccd    # 1.1f

    invoke-direct {v1, v3}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 201
    invoke-static {v13, v2}, Lcom/example/ui/settings/SettingsScreen;->stagger(Landroid/widget/LinearLayout;Landroid/content/Context;)V
    :try_end_2fc
    .catchall {:try_start_a .. :try_end_2fc} :catchall_2fd

    .line 204
    goto :goto_2fe

    .line 202
    :catchall_2fd
    move-exception v0

    .line 205
    :goto_2fe
    return-void
.end method

.method private static showInfo(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V
    .registers 4

    .line 396
    :try_start_0
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 397
    invoke-virtual {v0, p1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 398
    invoke-virtual {p0, p2}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    const-string p1, "OK"

    .line 399
    const/4 p2, 0x0

    invoke-virtual {p0, p1, p2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 400
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;
    :try_end_17
    .catchall {:try_start_0 .. :try_end_17} :catchall_18

    goto :goto_19

    .line 401
    :catchall_18
    move-exception p0

    :goto_19
    nop

    .line 402
    return-void
.end method

.method private static stagger(Landroid/widget/LinearLayout;Landroid/content/Context;)V
    .registers 9

    .line 336
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v0

    .line 337
    const/4 v1, 0x0

    :goto_5
    if-ge v1, v0, :cond_47

    .line 338
    invoke-virtual {p0, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    .line 339
    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/view/View;->setAlpha(F)V

    .line 340
    const/16 v4, 0x18

    invoke-static {p1, v4}, Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {v2, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 341
    invoke-virtual {v2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-virtual {v2, v4}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const-wide/16 v3, 0x32

    int-to-long v5, v1

    mul-long/2addr v5, v3

    invoke-virtual {v2, v5, v6}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    .line 342
    const-wide/16 v3, 0x168

    invoke-virtual {v2, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    new-instance v3, Landroid/view/animation/DecelerateInterpolator;

    const v4, 0x3fa66666    # 1.3f

    invoke-direct {v3, v4}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 337
    add-int/lit8 v1, v1, 0x1

    goto :goto_5

    .line 344
    :cond_47
    return-void
.end method

.method private static text(Landroid/content/Context;Ljava/lang/String;III)Landroid/widget/TextView;
    .registers 6

    .line 385
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 386
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 387
    int-to-float p0, p2

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 388
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 389
    const-string p0, "sans-serif"

    invoke-static {p0, p4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 390
    return-object v0
.end method

.method private static wrapMatch()Landroid/widget/LinearLayout$LayoutParams;
    .registers 3

    .line 369
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    return-object v0
.end method
