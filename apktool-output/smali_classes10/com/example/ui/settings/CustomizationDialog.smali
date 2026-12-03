.class public final Lcom/example/ui/settings/CustomizationDialog;
.super Ljava/lang/Object;
.source "CustomizationDialog.java"


# static fields
.field private static final PREF:Ljava/lang/String; = "pandal_prefs"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/view/View;)V
    .registers 1

    .line 26
    invoke-static {p0}, Lcom/example/ui/settings/CustomizationDialog;->pulse(Landroid/view/View;)V

    return-void
.end method

.method private static addSection(Landroid/widget/LinearLayout;Landroid/content/Context;Ljava/lang/String;)V
    .registers 10

    .line 151
    const/16 v0, 0xb

    const-string v1, "#5E7281"

    invoke-static {p1, p2, v0, v1}, Lcom/example/ui/settings/CustomizationDialog;->boldText(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/widget/TextView;

    move-result-object p2

    .line 152
    const v0, 0x3e19999a    # 0.15f

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 153
    const/4 v0, 0x4

    invoke-static {p1, v0}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v3

    const/16 v0, 0xe

    invoke-static {p1, v0}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v4

    const/4 v0, 0x6

    invoke-static {p1, v0}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v6

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v5, 0x0

    invoke-static/range {v1 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->lp(IIIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 154
    return-void
.end method

.method private static addSlider(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;III)V
    .registers 16

    .line 188
    move v0, p7

    new-instance p7, Landroid/widget/LinearLayout;

    invoke-direct {p7, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 189
    const/4 v1, 0x1

    invoke-virtual {p7, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 190
    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 191
    const-string v2, "#243748"

    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 192
    const/16 v2, 0x10

    invoke-static {p1, v2}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v1, v3}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 193
    invoke-virtual {p7, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 194
    const/16 v1, 0xe

    invoke-static {p1, v1}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v3

    const/16 v4, 0xc

    invoke-static {p1, v4}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-static {p1, v1}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v5

    const/16 v6, 0xa

    invoke-static {p1, v6}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-virtual {p7, v3, v4, v5, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 196
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 197
    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 198
    invoke-virtual {v3, v2}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 199
    const-string v2, "#E8EEF3"

    invoke-static {p1, p3, v1, v2}, Lcom/example/ui/settings/CustomizationDialog;->boldText(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/widget/TextView;

    move-result-object p3

    .line 200
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {v1, v4, v2, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 201
    invoke-virtual {v3, p3, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 202
    invoke-interface {p2, p4, p5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p3

    .line 203
    new-instance p5, Ljava/lang/StringBuilder;

    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p5, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p5

    const-string v1, "%"

    invoke-virtual {p5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p5

    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p5

    const/16 v1, 0xd

    const-string v2, "#7E96A6"

    invoke-static {p1, p5, v1, v2}, Lcom/example/ui/settings/CustomizationDialog;->boldText(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/widget/TextView;

    move-result-object p5

    .line 204
    invoke-virtual {v3, p5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 205
    invoke-virtual {p7, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 207
    new-instance v1, Landroid/widget/SeekBar;

    invoke-direct {v1, p1}, Landroid/widget/SeekBar;-><init>(Landroid/content/Context;)V

    .line 208
    sub-int/2addr v0, p6

    invoke-virtual {v1, v0}, Landroid/widget/SeekBar;->setMax(I)V

    .line 209
    sub-int/2addr p3, p6

    invoke-virtual {v1, p3}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 210
    move p3, p6

    move-object p6, p4

    move-object p4, p5

    move-object p5, p2

    new-instance p2, Lcom/example/ui/settings/CustomizationDialog$3;

    invoke-direct/range {p2 .. p7}, Lcom/example/ui/settings/CustomizationDialog$3;-><init>(ILandroid/widget/TextView;Landroid/content/SharedPreferences;Ljava/lang/String;Landroid/widget/LinearLayout;)V

    invoke-virtual {v1, p2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 219
    const/4 p2, 0x4

    invoke-static {p1, p2}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v2, -0x1

    const/4 v3, -0x2

    invoke-static/range {v2 .. v7}, Lcom/example/ui/settings/CustomizationDialog;->lp(IIIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p2

    invoke-virtual {p7, v1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 220
    const/16 p2, 0x8

    invoke-static {p1, p2}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v5

    const/4 v0, -0x1

    const/4 v1, -0x2

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Lcom/example/ui/settings/CustomizationDialog;->lp(IIIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p1

    invoke-virtual {p0, p7, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 221
    return-void
.end method

.method private static addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .registers 14

    .line 157
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 158
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 159
    const/16 v2, 0x10

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 160
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 161
    const-string v4, "#243748"

    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v4

    invoke-virtual {v3, v4}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 162
    invoke-static {p1, v2}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v3, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 163
    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 164
    const/16 v2, 0xe

    invoke-static {p1, v2}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v3

    const/16 v4, 0xc

    invoke-static {p1, v4}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-static {p1, v2}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-static {p1, v4}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-virtual {v0, v3, v5, v6, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 166
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 167
    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 168
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, -0x2

    invoke-direct {v4, v1, v6, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 169
    const-string v1, "#E8EEF3"

    invoke-static {p1, p3, v2, v1}, Lcom/example/ui/settings/CustomizationDialog;->boldText(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/widget/TextView;

    move-result-object p3

    .line 170
    const/16 v1, 0xb

    const-string v2, "#A8B5C2"

    invoke-static {p1, p4, v1, v2}, Lcom/example/ui/settings/CustomizationDialog;->boldText(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/widget/TextView;

    move-result-object p4

    .line 171
    invoke-virtual {v3, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 172
    invoke-virtual {v3, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 173
    invoke-virtual {v0, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 175
    new-instance p3, Landroid/widget/Switch;

    invoke-direct {p3, p1}, Landroid/widget/Switch;-><init>(Landroid/content/Context;)V

    .line 176
    invoke-interface {p2, p5, p6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p4

    invoke-virtual {p3, p4}, Landroid/widget/Switch;->setChecked(Z)V

    .line 177
    new-instance p4, Lcom/example/ui/settings/CustomizationDialog$$ExternalSyntheticLambda0;

    invoke-direct {p4, p2, p5}, Lcom/example/ui/settings/CustomizationDialog$$ExternalSyntheticLambda0;-><init>(Landroid/content/SharedPreferences;Ljava/lang/String;)V

    invoke-virtual {p3, p4}, Landroid/widget/Switch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 181
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {p2, v6, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p3, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 182
    const/16 p2, 0x8

    invoke-static {p1, p2}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v6

    const/4 v1, -0x1

    const/4 v2, -0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v1 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->lp(IIIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 184
    new-instance p0, Lcom/example/ui/settings/CustomizationDialog$$ExternalSyntheticLambda1;

    invoke-direct {p0, p3, v0}, Lcom/example/ui/settings/CustomizationDialog$$ExternalSyntheticLambda1;-><init>(Landroid/widget/Switch;Landroid/widget/LinearLayout;)V

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 185
    return-void
.end method

.method private static boldText(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/widget/TextView;
    .registers 5

    .line 259
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 260
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 261
    int-to-float p0, p2

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 262
    invoke-static {p3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 263
    sget-object p0, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 264
    return-object v0
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    .line 268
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

.method static synthetic lambda$addSwitch$0(Landroid/content/SharedPreferences;Ljava/lang/String;Landroid/widget/CompoundButton;Z)V
    .registers 4

    .line 178
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0, p1, p3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 179
    invoke-static {p2}, Lcom/example/ui/settings/CustomizationDialog;->pulse(Landroid/view/View;)V

    .line 180
    return-void
.end method

.method static synthetic lambda$addSwitch$1(Landroid/widget/Switch;Landroid/widget/LinearLayout;Landroid/view/View;)V
    .registers 3

    .line 184
    invoke-virtual {p0}, Landroid/widget/Switch;->toggle()V

    invoke-static {p1}, Lcom/example/ui/settings/CustomizationDialog;->pulse(Landroid/view/View;)V

    return-void
.end method

.method static synthetic lambda$pulse$0(Landroid/view/View;)V
    .registers 3

    .line 254
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p0, v0}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    invoke-virtual {p0, v0}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    const-wide/16 v0, 0xdc

    invoke-virtual {p0, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    new-instance v0, Landroid/view/animation/OvershootInterpolator;

    const/high16 v1, 0x40000000    # 2.0f

    invoke-direct {v0, v1}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    invoke-virtual {p0, v0}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    return-void
.end method

.method private static linearWeight(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;
    .registers 5

    .line 225
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x2

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 226
    const/4 v1, 0x3

    invoke-static {p0, v1}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v1}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {v0, v2, v3, p0, v3}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    .line 227
    return-object v0
.end method

.method private static lp(IIIIII)Landroid/widget/LinearLayout$LayoutParams;
    .registers 7

    .line 272
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, p0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 273
    invoke-virtual {v0, p2, p3, p4, p5}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    .line 274
    return-object v0
.end method

.method private static presetButton(Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)Landroid/widget/TextView;
    .registers 17

    .line 233
    const/16 v0, 0xc

    const-string v1, "#E8EEF3"

    invoke-static {p0, p2, v0, v1}, Lcom/example/ui/settings/CustomizationDialog;->boldText(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/widget/TextView;

    move-result-object p2

    .line 234
    const/16 v0, 0x11

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setGravity(I)V

    .line 235
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 236
    const-string v1, "#3F5568"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 237
    const/16 v1, 0xe

    invoke-static {p0, v1}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 238
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 239
    const/16 v0, 0x9

    invoke-static {p0, v0}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-static {p0, v0}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v0

    const/4 v2, 0x0

    invoke-virtual {p2, v2, v1, v2, v0}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 240
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v0, v2, v1, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 241
    const/4 v1, 0x3

    invoke-static {p0, v1}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {p0, v1}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {v0, v3, v2, p0, v2}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    .line 242
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 243
    new-instance v4, Lcom/example/ui/settings/CustomizationDialog$4;

    move-object v5, p1

    move-object v6, p3

    move v7, p4

    move-object v8, p5

    move/from16 v9, p6

    invoke-direct/range {v4 .. v9}, Lcom/example/ui/settings/CustomizationDialog$4;-><init>(Landroid/content/SharedPreferences;Ljava/lang/String;ZLjava/lang/String;Z)V

    invoke-virtual {p2, v4}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 249
    return-object p2
.end method

.method private static pulse(Landroid/view/View;)V
    .registers 4

    .line 253
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const v1, 0x3f7851ec    # 0.97f

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const-wide/16 v1, 0x50

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    new-instance v1, Lcom/example/ui/settings/CustomizationDialog$$ExternalSyntheticLambda2;

    invoke-direct {v1, p0}, Lcom/example/ui/settings/CustomizationDialog$$ExternalSyntheticLambda2;-><init>(Landroid/view/View;)V

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 255
    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 256
    return-void
.end method

.method public static show(Landroid/content/Context;)V
    .registers 30

    .line 32
    move-object/from16 v1, p0

    const-string v8, "#A8B5C2"

    const-string v9, "#111A23"

    if-nez v1, :cond_9

    return-void

    .line 34
    :cond_9
    :try_start_9
    invoke-static {v1}, Lcom/example/ui/settings/AppPrefs;->init(Landroid/content/Context;)V

    .line 35
    new-instance v10, Landroid/app/Dialog;

    invoke-direct {v10, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 36
    const/4 v0, 0x1

    invoke-virtual {v10, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 37
    new-instance v11, Landroid/widget/FrameLayout;

    invoke-direct {v11, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 38
    new-instance v2, Landroid/graphics/drawable/GradientDrawable;

    sget-object v3, Landroid/graphics/drawable/GradientDrawable$Orientation;->TOP_BOTTOM:Landroid/graphics/drawable/GradientDrawable$Orientation;

    const-string v4, "#1C2D3E"

    .line 39
    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v4

    invoke-static {v9}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v5

    filled-new-array {v4, v5}, [I

    move-result-object v4

    invoke-direct {v2, v3, v4}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    .line 40
    const/16 v3, 0x1c

    invoke-static {v1, v3}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v2, v3}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 41
    invoke-virtual {v11, v2}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 42
    const/16 v12, 0x10

    invoke-static {v1, v12}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {v1, v12}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {v1, v12}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-static {v1, v12}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-virtual {v11, v2, v3, v4, v5}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 44
    new-instance v2, Landroid/widget/ScrollView;

    invoke-direct {v2, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 45
    const/4 v13, 0x0

    invoke-virtual {v2, v13}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 46
    new-instance v7, Landroid/widget/LinearLayout;

    invoke-direct {v7, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 47
    invoke-virtual {v7, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 48
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v14, -0x2

    const/4 v15, -0x1

    invoke-direct {v0, v15, v14}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v7, v0}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 49
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v0, v15, v14}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v11, v2, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 51
    const-string v0, "Customize App"

    const-string v2, "#E8EEF3"

    const/16 v3, 0x16

    invoke-static {v1, v0, v3, v2}, Lcom/example/ui/settings/CustomizationDialog;->boldText(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/widget/TextView;

    move-result-object v0

    .line 52
    const/16 v2, 0x11

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setGravity(I)V

    .line 53
    const/4 v3, 0x4

    invoke-static {v1, v3}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v21

    const/16 v16, -0x1

    const/16 v17, -0x2

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v16 .. v21}, Lcom/example/ui/settings/CustomizationDialog;->lp(IIIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v7, v0, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 54
    const-string v0, "Tweak every element to your style"

    const/16 v4, 0xd

    invoke-static {v1, v0, v4, v8}, Lcom/example/ui/settings/CustomizationDialog;->boldText(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/widget/TextView;

    move-result-object v0

    .line 55
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setGravity(I)V

    .line 56
    const/16 v5, 0xa

    invoke-static {v1, v5}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v21

    const/16 v16, -0x1

    const/16 v17, -0x2

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v16 .. v21}, Lcom/example/ui/settings/CustomizationDialog;->lp(IIIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v7, v0, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 58
    const-string v0, "pandal_prefs"

    invoke-virtual {v1, v0, v13}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 60
    new-instance v6, Landroid/widget/LinearLayout;

    invoke-direct {v6, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 61
    invoke-virtual {v6, v13}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 62
    move/from16 v16, v2

    const-string v2, "Dark"

    move/from16 v17, v3

    const-string v3, "dark_mode"

    move/from16 v18, v5

    const-string v5, "amoled_black"

    move-object/from16 v19, v6

    const/4 v6, 0x0

    move/from16 v20, v4

    const/4 v4, 0x1

    move-object v12, v1

    move-object v1, v0

    move-object v0, v12

    move/from16 v13, v16

    move/from16 v12, v18

    move-object/from16 v14, v19

    move/from16 v15, v20

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->presetButton(Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v2

    invoke-static/range {p0 .. p0}, Lcom/example/ui/settings/CustomizationDialog;->linearWeight(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v14, v2, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 63
    const-string v2, "Light"

    const-string v3, "dark_mode"

    const-string v5, "amoled_black"

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->presetButton(Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v2

    invoke-static/range {p0 .. p0}, Lcom/example/ui/settings/CustomizationDialog;->linearWeight(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {v14, v2, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 64
    const-string v2, "AMOLED"

    const-string v3, "dark_mode"

    const-string v5, "amoled_black"

    const/4 v6, 0x1

    const/4 v4, 0x1

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->presetButton(Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v2

    move-object/from16 v28, v1

    move-object v1, v0

    move-object/from16 v0, v28

    invoke-static {v1}, Lcom/example/ui/settings/CustomizationDialog;->linearWeight(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v14, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 65
    const/4 v2, 0x6

    invoke-static {v1, v2}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v25

    invoke-static {v1, v12}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v27

    const/16 v22, -0x1

    const/16 v23, -0x2

    const/16 v24, 0x0

    const/16 v26, 0x0

    invoke-static/range {v22 .. v27}, Lcom/example/ui/settings/CustomizationDialog;->lp(IIIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v7, v14, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 67
    const-string v2, "THEME & COLORS"

    invoke-static {v7, v1, v2}, Lcom/example/ui/settings/CustomizationDialog;->addSection(Landroid/widget/LinearLayout;Landroid/content/Context;Ljava/lang/String;)V

    .line 68
    const-string v3, "Dark Mode"

    const-string v4, "Use dark theme across the app"

    const-string v5, "dark_mode"

    const/4 v6, 0x1

    move-object v2, v0

    move-object v0, v7

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 69
    const-string v3, "AMOLED Black"

    const-string v4, "Pure black backgrounds for OLED"

    const-string v5, "amoled_black"

    const/4 v6, 0x0

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 70
    const-string v3, "Dynamic Accent"

    const-string v4, "Use vibrant accent highlights"

    const-string v5, "dynamic_accent"

    const/4 v6, 0x1

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 71
    const-string v3, "Accent Intensity"

    const-string v4, "accent_intensity"

    const/4 v6, 0x0

    const/16 v7, 0x64

    const/16 v5, 0x46

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v7}, Lcom/example/ui/settings/CustomizationDialog;->addSlider(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;III)V

    .line 73
    const-string v3, "TYPOGRAPHY"

    invoke-static {v0, v1, v3}, Lcom/example/ui/settings/CustomizationDialog;->addSection(Landroid/widget/LinearLayout;Landroid/content/Context;Ljava/lang/String;)V

    .line 74
    const-string v3, "Font Scale"

    const-string v4, "font_scale"

    const/16 v6, 0x50

    const/16 v7, 0x8c

    const/16 v5, 0x64

    invoke-static/range {v0 .. v7}, Lcom/example/ui/settings/CustomizationDialog;->addSlider(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;III)V

    .line 75
    const-string v3, "Extra Bold Text"

    const-string v4, "Force maximum font weight"

    const-string v5, "extra_bold"

    const/4 v6, 0x1

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 76
    const-string v3, "Compact Text"

    const-string v4, "Tighter line spacing and padding"

    const-string v5, "compact_text"

    const/4 v6, 0x0

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 78
    const-string v3, "LAYOUT & SHAPE"

    invoke-static {v0, v1, v3}, Lcom/example/ui/settings/CustomizationDialog;->addSection(Landroid/widget/LinearLayout;Landroid/content/Context;Ljava/lang/String;)V

    .line 79
    const-string v3, "Corner Roundness"

    const-string v4, "corner_radius"

    const/4 v6, 0x0

    const/16 v7, 0x96

    const/16 v5, 0x64

    invoke-static/range {v0 .. v7}, Lcom/example/ui/settings/CustomizationDialog;->addSlider(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;III)V

    .line 80
    const-string v3, "Card Spacing"

    const-string v4, "card_spacing"

    const/16 v6, 0x32

    const/16 v7, 0x96

    const/16 v5, 0x64

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v7}, Lcom/example/ui/settings/CustomizationDialog;->addSlider(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;III)V

    .line 81
    const-string v3, "Compact Mode"

    const-string v4, "Reduce paddings for more content"

    const-string v5, "compact_mode"

    const/4 v6, 0x0

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 83
    const-string v3, "MOTION & ANIMATION"

    invoke-static {v0, v1, v3}, Lcom/example/ui/settings/CustomizationDialog;->addSection(Landroid/widget/LinearLayout;Landroid/content/Context;Ljava/lang/String;)V

    .line 84
    const-string v3, "Animation Speed"

    const-string v4, "anim_speed"

    const/16 v6, 0x19

    const/16 v7, 0xc8

    const/16 v5, 0x64

    invoke-static/range {v0 .. v7}, Lcom/example/ui/settings/CustomizationDialog;->addSlider(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;III)V

    .line 85
    const-string v3, "Crazy Animations"

    const-string v4, "Extra bouncy springs and transitions"

    const-string v5, "crazy_anim"

    const/4 v6, 0x1

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 86
    const-string v3, "Reduce Motion"

    const-string v4, "Minimize animations for comfort"

    const-string v5, "reduce_motion"

    const/4 v6, 0x0

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 87
    const-string v3, "Haptic Feedback"

    const-string v4, "Vibrate on interactions"

    const-string v5, "haptics"

    const/4 v6, 0x1

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 89
    const-string v3, "CONTENT & DISPLAY"

    invoke-static {v0, v1, v3}, Lcom/example/ui/settings/CustomizationDialog;->addSection(Landroid/widget/LinearLayout;Landroid/content/Context;Ljava/lang/String;)V

    .line 90
    const-string v3, "Show Images"

    const-string v4, "Display pandal images and banners"

    const-string v5, "show_images"

    const/4 v6, 0x1

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 91
    const-string v3, "Show Distances"

    const-string v4, "Display distance info on cards"

    const-string v5, "show_distances"

    const/4 v6, 0x1

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 92
    const-string v3, "Show Badges"

    const-string v4, "Display status and category badges"

    const-string v5, "show_badges"

    const/4 v6, 0x1

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 93
    const-string v3, "Compact Cards"

    const-string v4, "Smaller pandal cards in lists"

    const-string v5, "compact_cards"

    const/4 v6, 0x0

    move-object/from16 v1, p0

    invoke-static/range {v0 .. v6}, Lcom/example/ui/settings/CustomizationDialog;->addSwitch(Landroid/widget/LinearLayout;Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 95
    const-string v3, "Reset All"

    invoke-static {v1, v3, v15, v8}, Lcom/example/ui/settings/CustomizationDialog;->boldText(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/widget/TextView;

    move-result-object v3

    .line 96
    invoke-virtual {v3, v13}, Landroid/widget/TextView;->setGravity(I)V

    .line 97
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v4}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 98
    const-string v5, "#3F5568"

    invoke-static {v5}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 99
    const/16 v5, 0xe

    invoke-static {v1, v5}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v4, v5}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 100
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 101
    invoke-static {v1, v12}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-static {v1, v12}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v5

    const/4 v6, 0x0

    invoke-virtual {v3, v6, v4, v6, v5}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 102
    const/16 v4, 0xc

    invoke-static {v1, v4}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v25

    const/4 v5, 0x4

    invoke-static {v1, v5}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v27

    const/16 v22, -0x1

    const/16 v23, -0x2

    const/16 v24, 0x0

    const/16 v26, 0x0

    invoke-static/range {v22 .. v27}, Lcom/example/ui/settings/CustomizationDialog;->lp(IIIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v0, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 103
    new-instance v5, Lcom/example/ui/settings/CustomizationDialog$1;

    invoke-direct {v5, v2}, Lcom/example/ui/settings/CustomizationDialog$1;-><init>(Landroid/content/SharedPreferences;)V

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 110
    const-string v2, "Done"

    const/16 v3, 0xf

    invoke-static {v1, v2, v3, v9}, Lcom/example/ui/settings/CustomizationDialog;->boldText(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Landroid/widget/TextView;

    move-result-object v2

    .line 111
    invoke-virtual {v2, v13}, Landroid/widget/TextView;->setGravity(I)V

    .line 112
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 113
    const-string v5, "#7E96A6"

    invoke-static {v5}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v5

    invoke-virtual {v3, v5}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 114
    const/16 v5, 0x10

    invoke-static {v1, v5}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v3, v5}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 115
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 116
    invoke-static {v1, v4}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {v1, v4}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v4

    const/4 v6, 0x0

    invoke-virtual {v2, v6, v3, v6, v4}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 117
    const/16 v3, 0x12

    invoke-static {v1, v3}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v7

    const/4 v5, 0x4

    invoke-static {v1, v5}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v9

    const/4 v4, -0x1

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/4 v8, 0x0

    invoke-static/range {v4 .. v9}, Lcom/example/ui/settings/CustomizationDialog;->lp(IIIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 118
    invoke-virtual {v0, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 119
    new-instance v3, Lcom/example/ui/settings/CustomizationDialog$2;

    invoke-direct {v3, v10}, Lcom/example/ui/settings/CustomizationDialog$2;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 123
    new-instance v2, Landroid/view/ViewGroup$LayoutParams;

    const/4 v3, -0x2

    const/4 v4, -0x1

    invoke-direct {v2, v4, v3}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v10, v11, v2}, Landroid/app/Dialog;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 124
    invoke-virtual {v10}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v2

    .line 125
    if-eqz v2, :cond_2eb

    .line 126
    const v3, 0x106000d

    invoke-virtual {v2, v3}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 127
    const/4 v3, -0x2

    const/4 v4, -0x1

    invoke-virtual {v2, v4, v3}, Landroid/view/Window;->setLayout(II)V

    .line 129
    :cond_2eb
    invoke-virtual {v10}, Landroid/app/Dialog;->show()V

    .line 132
    const/4 v2, 0x0

    invoke-virtual {v11, v2}, Landroid/widget/FrameLayout;->setAlpha(F)V

    .line 133
    const v2, 0x3f59999a    # 0.85f

    invoke-virtual {v11, v2}, Landroid/widget/FrameLayout;->setScaleX(F)V

    .line 134
    invoke-virtual {v11, v2}, Landroid/widget/FrameLayout;->setScaleY(F)V

    .line 135
    invoke-virtual {v11}, Landroid/widget/FrameLayout;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const-wide/16 v3, 0x1a4

    invoke-virtual {v2, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    new-instance v3, Landroid/view/animation/OvershootInterpolator;

    const v4, 0x3f99999a    # 1.2f

    invoke-direct {v3, v4}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 136
    invoke-static {v0, v1}, Lcom/example/ui/settings/CustomizationDialog;->stagger(Landroid/widget/LinearLayout;Landroid/content/Context;)V
    :try_end_325
    .catchall {:try_start_9 .. :try_end_325} :catchall_326

    goto :goto_327

    .line 137
    :catchall_326
    move-exception v0

    :goto_327
    nop

    .line 138
    return-void
.end method

.method private static stagger(Landroid/widget/LinearLayout;Landroid/content/Context;)V
    .registers 8

    .line 141
    const/4 v0, 0x0

    :goto_1
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_47

    .line 142
    invoke-virtual {p0, v0}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    .line 143
    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 144
    const/16 v3, 0x1e

    invoke-static {p1, v3}, Lcom/example/ui/settings/CustomizationDialog;->dp(Landroid/content/Context;I)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v1, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 145
    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v1, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const-wide/16 v2, 0x28

    int-to-long v4, v0

    mul-long/2addr v4, v2

    invoke-virtual {v1, v4, v5}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const-wide/16 v2, 0x17c

    invoke-virtual {v1, v2, v3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    new-instance v2, Landroid/view/animation/DecelerateInterpolator;

    const v3, 0x3fb33333    # 1.4f

    invoke-direct {v2, v3}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 146
    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 141
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 148
    :cond_47
    return-void
.end method
