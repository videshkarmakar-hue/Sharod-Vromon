.class final Lcom/example/ui/m3/HomeScreen;
.super Ljava/lang/Object;
.source "HomeScreen.java"


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final host:Lcom/example/ui/m3/Shell$Host;

.field private final t:Lcom/example/ui/m3/Tokens;


# direct methods
.method constructor <init>(Landroid/app/Activity;Lcom/example/ui/m3/Tokens;Lcom/example/ui/m3/Shell$Host;)V
    .registers 4

    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    iput-object p1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 22
    iput-object p2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    .line 23
    iput-object p3, p0, Lcom/example/ui/m3/HomeScreen;->host:Lcom/example/ui/m3/Shell$Host;

    .line 24
    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/m3/HomeScreen;)Lcom/example/ui/m3/Shell$Host;
    .registers 1

    .line 14
    iget-object p0, p0, Lcom/example/ui/m3/HomeScreen;->host:Lcom/example/ui/m3/Shell$Host;

    return-object p0
.end method

.method private addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V
    .registers 16

    .line 220
    iget-object v0, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 221
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v1, v1, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 222
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41600000    # 14.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 223
    invoke-static {v4, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    .line 222
    invoke-virtual {v0, v1, v3, v4, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 224
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41900000    # 18.0f

    invoke-static {v1, p4, v2, p5}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object p4

    new-instance p5, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 225
    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-direct {p5, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 224
    invoke-virtual {v0, p4, p5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 226
    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object p4, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, p4, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v7, 0x1

    const v8, -0x435c28f6    # -0.02f

    const/high16 v5, 0x41c00000    # 24.0f

    move-object v4, p3

    invoke-static/range {v3 .. v8}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p3

    .line 228
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v2, -0x2

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x41000000    # 8.0f

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p4

    invoke-virtual {v0, p3, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 230
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object p3, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, p3, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v5, 0x1

    const v6, 0x3df5c28f    # 0.12f

    const/high16 v3, 0x41300000    # 11.0f

    move-object v2, p2

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p2

    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 232
    const/4 v2, -0x2

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x40000000    # 2.0f

    const/4 v6, 0x0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p3

    .line 230
    invoke-virtual {v0, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 234
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p3, -0x2

    const/high16 p4, 0x3f800000    # 1.0f

    const/4 p5, 0x0

    invoke-direct {p2, p5, p3, p4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 236
    if-eqz p6, :cond_a4

    iget-object p3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 p4, 0x41000000    # 8.0f

    invoke-static {p3, p4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p3

    iput p3, p2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 237
    :cond_a4
    invoke-virtual {p1, v0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 238
    return-void
.end method

.method private featured()Landroid/view/View;
    .registers 16

    .line 152
    invoke-static {}, Lcom/example/ui/m3/Data;->featured()Lcom/example/ui/m3/Data$Pandal;

    move-result-object v0

    .line 153
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 154
    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->primaryContainer:I

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x42000000    # 32.0f

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 155
    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 156
    invoke-static {v5, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 155
    invoke-virtual {v1, v2, v4, v5, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 158
    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 159
    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v5, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    const/4 v8, 0x1

    const v9, 0x3e0f5c29    # 0.14f

    const-string v5, "FEATURED PANDAL"

    const/high16 v6, 0x41300000    # 11.0f

    invoke-static/range {v4 .. v9}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 161
    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v5, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    const-string v6, "rf_star"

    const/high16 v7, 0x41900000    # 18.0f

    invoke-static {v4, v6, v7, v5}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v4

    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 162
    invoke-static {v6, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v8, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v8, v7}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    invoke-direct {v5, v6, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 161
    invoke-virtual {v2, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 163
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 165
    if-nez v0, :cond_7b

    const-string v2, "Sharod Vromon"

    goto :goto_7d

    :cond_7b
    iget-object v2, v0, Lcom/example/ui/m3/Data$Pandal;->name:Ljava/lang/String;

    :goto_7d
    move-object v5, v2

    .line 166
    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v2, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    const/4 v8, 0x1

    const v9, -0x438a3d71    # -0.015f

    const/high16 v6, 0x41c00000    # 24.0f

    invoke-static/range {v4 .. v9}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    .line 168
    const/4 v4, 0x2

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 169
    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v6, -0x1

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41200000    # 10.0f

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v1, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 171
    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 172
    if-nez v0, :cond_a9

    const-string v2, "Kolkata"

    goto :goto_ad

    :cond_a9
    invoke-virtual {v0}, Lcom/example/ui/m3/Data$Pandal;->meta()Ljava/lang/String;

    move-result-object v2

    :goto_ad
    move-object v6, v2

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v4, Lcom/example/ui/m3/Tokens;->primaryContainer:I

    iget-object v7, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    .line 173
    const v8, 0x3e0f5c29    # 0.14f

    invoke-virtual {v2, v4, v7, v8}, Lcom/example/ui/m3/Tokens;->blend(IIF)I

    move-result v8

    .line 171
    const/high16 v7, 0x41600000    # 14.0f

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 175
    const/4 v5, -0x1

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/high16 v8, 0x40800000    # 4.0f

    const/4 v9, 0x0

    invoke-static/range {v4 .. v10}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    .line 171
    invoke-virtual {v1, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 177
    const/4 v2, -0x2

    if-eqz v0, :cond_14d

    iget-object v4, v0, Lcom/example/ui/m3/Data$Pandal;->toilet:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_14d

    .line 178
    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v4}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v4

    .line 179
    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    const-string v7, "m3_toilet"

    const/high16 v8, 0x41600000    # 14.0f

    invoke-static {v5, v7, v8, v6}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v5

    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v7, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 180
    invoke-static {v7, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v9, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v9, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    invoke-direct {v6, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 179
    invoke-virtual {v4, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 181
    iget-object v9, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v6, Lcom/example/ui/m3/Tokens;->primaryContainer:I

    iget-object v7, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v7, v7, Lcom/example/ui/m3/Tokens;->onPrimaryContainer:I

    .line 182
    const v8, 0x3e3851ec    # 0.18f

    invoke-virtual {v5, v6, v7, v8}, Lcom/example/ui/m3/Tokens;->blend(IIF)I

    move-result v12

    .line 181
    const-string v10, "Toilets nearby"

    const/high16 v11, 0x41480000    # 12.5f

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v9 .. v14}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v5

    .line 184
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v6, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 186
    iget-object v7, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v8, 0x40a00000    # 5.0f

    invoke-static {v7, v8}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v7

    iput v7, v6, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 187
    invoke-virtual {v4, v5, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 188
    const-string v5, "Nearby toilet available"

    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 189
    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v7, -0x2

    const/4 v8, -0x2

    const/4 v9, 0x0

    const/high16 v10, 0x41000000    # 8.0f

    invoke-static/range {v6 .. v12}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v1, v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 193
    :cond_14d
    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v7, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    new-instance v11, Lcom/example/ui/m3/HomeScreen$5;

    invoke-direct {v11, p0, v0}, Lcom/example/ui/m3/HomeScreen$5;-><init>(Lcom/example/ui/m3/HomeScreen;Lcom/example/ui/m3/Data$Pandal;)V

    const-string v8, "View details"

    const/4 v9, 0x0

    const/4 v10, 0x1

    invoke-static/range {v6 .. v11}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v0

    .line 201
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 202
    const/high16 v6, 0x42300000    # 44.0f

    invoke-static {v5, v6}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-direct {v4, v2, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 203
    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v4, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 204
    invoke-virtual {v1, v0, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 205
    return-object v1
.end method

.method private headlineBlock()Landroid/view/View;
    .registers 12

    .line 112
    iget-object v0, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 113
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const-string v2, "Kolkata \u00b7 Season 2026"

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->overline(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v1

    .line 114
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 115
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const-string v2, "Where to\nnext?"

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->display(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v1

    .line 116
    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v3, -0x40000000    # -2.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v1, v2, v3}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 117
    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v5, -0x1

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/high16 v8, 0x40c00000    # 6.0f

    invoke-static/range {v4 .. v10}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 119
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const-string v2, "Curated pandals, metro notes and must-visit picks for the season."

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->body(Landroid/content/Context;Ljava/lang/String;Lcom/example/ui/m3/Tokens;)Landroid/widget/TextView;

    move-result-object v1

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 121
    const/4 v3, -0x1

    const/4 v4, -0x2

    const/4 v5, 0x0

    const/high16 v6, 0x41000000    # 8.0f

    const/4 v8, 0x0

    invoke-static/range {v2 .. v8}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    .line 119
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 123
    return-object v0
.end method

.method private iconButton(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 8

    .line 98
    new-instance v0, Landroid/widget/FrameLayout;

    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 99
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v1, v1, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const v3, 0x4479c000    # 999.0f

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 100
    invoke-virtual {v0, p2}, Landroid/widget/FrameLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 101
    iget-object p2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v1, v1, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/high16 v2, 0x41a00000    # 20.0f

    invoke-static {p2, p1, v2, v1}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object p1

    .line 102
    new-instance p2, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 103
    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-direct {p2, v1, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 104
    const/16 v1, 0x11

    iput v1, p2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 105
    invoke-virtual {v0, p1, p2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 106
    invoke-virtual {v0, p3}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    invoke-static {v0}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 108
    return-object v0
.end method

.method private primaryActions()Landroid/view/View;
    .registers 14

    .line 127
    iget-object v0, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 128
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    new-instance v6, Lcom/example/ui/m3/HomeScreen$3;

    invoke-direct {v6, p0}, Lcom/example/ui/m3/HomeScreen$3;-><init>(Lcom/example/ui/m3/HomeScreen;)V

    const-string v3, "Explore pandals"

    const-string v4, "rf_compass"

    const/4 v5, 0x0

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    .line 135
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 136
    const/high16 v4, 0x42400000    # 48.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v2, v5, v3, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 135
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 137
    iget-object v7, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v8, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    new-instance v12, Lcom/example/ui/m3/HomeScreen$4;

    invoke-direct {v12, p0}, Lcom/example/ui/m3/HomeScreen$4;-><init>(Lcom/example/ui/m3/HomeScreen;)V

    const-string v9, "Routes"

    const-string v10, "rf_train"

    const/4 v11, 0x1

    invoke-static/range {v7 .. v12}, Lcom/example/ui/m3/M3;->button(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    .line 144
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 145
    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-direct {v2, v5, v3, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 146
    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41400000    # 12.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 147
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 148
    return-object v0
.end method

.method private quickFilters()Landroid/view/View;
    .registers 13

    .line 241
    iget-object v0, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 242
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    const-string v3, "Quick filters"

    const/4 v4, 0x0

    invoke-static {v1, v2, v3, v4, v4}, Lcom/example/ui/m3/M3;->sectionTitle(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 243
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 244
    const-string v2, "Must visit"

    const-string v3, "MUST_VISIT"

    filled-new-array {v2, v3}, [Ljava/lang/String;

    move-result-object v2

    const-string v3, "Near metro"

    const-string v4, "METRO_ROUTES"

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v3

    const-string v4, "Heritage"

    const-string v5, "BONEDI_BARI"

    filled-new-array {v4, v5}, [Ljava/lang/String;

    move-result-object v4

    const-string v5, "Theme"

    const-string v6, "KOLKATA_THEME_2026"

    filled-new-array {v5, v6}, [Ljava/lang/String;

    move-result-object v5

    filled-new-array {v2, v3, v4, v5}, [[Ljava/lang/String;

    move-result-object v2

    .line 250
    const/4 v3, 0x0

    move v4, v3

    :goto_40
    const/4 v5, 0x4

    if-ge v4, v5, :cond_75

    .line 251
    aget-object v5, v2, v4

    const/4 v6, 0x1

    aget-object v5, v5, v6

    .line 252
    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v8, -0x2

    invoke-direct {v7, v8, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 255
    if-lez v4, :cond_5a

    iget-object v8, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41000000    # 8.0f

    invoke-static {v8, v9}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v8

    iput v8, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 256
    :cond_5a
    iget-object v8, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v9, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    aget-object v10, v2, v4

    aget-object v10, v10, v3

    if-nez v4, :cond_65

    goto :goto_66

    :cond_65
    move v6, v3

    :goto_66
    new-instance v11, Lcom/example/ui/m3/HomeScreen$6;

    invoke-direct {v11, p0, v5}, Lcom/example/ui/m3/HomeScreen$6;-><init>(Lcom/example/ui/m3/HomeScreen;Ljava/lang/String;)V

    invoke-static {v8, v9, v10, v6, v11}, Lcom/example/ui/m3/M3;->chip(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v5

    invoke-virtual {v1, v5, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 250
    add-int/lit8 v4, v4, 0x1

    goto :goto_40

    .line 264
    :cond_75
    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v6, -0x1

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41400000    # 12.0f

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 266
    return-object v0
.end method

.method private stats()Landroid/view/View;
    .registers 9

    .line 209
    iget-object v0, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 210
    invoke-static {}, Lcom/example/ui/m3/Data;->all()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-static {}, Lcom/example/ui/m3/Data;->theme()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/2addr v0, v1

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    iget-object v0, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v0, Lcom/example/ui/m3/Tokens;->primary:I

    const/4 v7, 0x0

    const-string v3, "PANDALS"

    const-string v5, "rf_pin"

    move-object v1, p0

    invoke-direct/range {v1 .. v7}, Lcom/example/ui/m3/HomeScreen;->addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 212
    invoke-static {}, Lcom/example/ui/m3/Data;->zones()I

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    iget-object v0, v1, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v0, Lcom/example/ui/m3/Tokens;->secondary:I

    const/4 v7, 0x1

    const-string v3, "ZONES"

    const-string v5, "rf_layers"

    invoke-direct/range {v1 .. v7}, Lcom/example/ui/m3/HomeScreen;->addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 213
    invoke-static {}, Lcom/example/ui/m3/Data;->mustVisit()I

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    iget-object v0, v1, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v0, Lcom/example/ui/m3/Tokens;->tertiary:I

    const-string v3, "MUST VISIT"

    const-string v5, "rf_star"

    invoke-direct/range {v1 .. v7}, Lcom/example/ui/m3/HomeScreen;->addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 215
    return-object v2
.end method

.method private topBar()Landroid/view/View;
    .registers 11

    .line 55
    iget-object v0, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 56
    new-instance v1, Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-direct {v1, v2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 57
    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->surfaceContainerHigh:I

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41c00000    # 24.0f

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 58
    new-instance v2, Landroid/widget/ImageView;

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-direct {v2, v3}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 59
    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const-string v4, "ic_launcher_artwork"

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->iconId(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    .line 60
    if-eqz v3, :cond_30

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 61
    :cond_30
    sget-object v3, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 62
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 63
    const/high16 v5, 0x41e00000    # 28.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-direct {v3, v4, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 64
    const/16 v4, 0x11

    iput v4, v3, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 65
    invoke-virtual {v1, v2, v3}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 66
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 67
    const/high16 v4, 0x42300000    # 44.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 66
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 69
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 70
    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v5, v3, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v6, 0x1

    const v7, 0x3e051eb8    # 0.13f

    const-string v3, "SHAROD VROMON"

    const/high16 v4, 0x41300000    # 11.0f

    invoke-static/range {v2 .. v7}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 72
    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v6, v2, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v7, 0x1

    const v8, -0x43dc28f6    # -0.01f

    const-string v4, "Durga Puja Guide"

    const/high16 v5, 0x41700000    # 15.0f

    invoke-static/range {v3 .. v8}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 74
    const/4 v4, -0x2

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/high16 v7, 0x40000000    # 2.0f

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 72
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 76
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    invoke-direct {v2, v5, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 78
    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41400000    # 12.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 79
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 81
    new-instance v1, Lcom/example/ui/m3/HomeScreen$1;

    invoke-direct {v1, p0}, Lcom/example/ui/m3/HomeScreen$1;-><init>(Lcom/example/ui/m3/HomeScreen;)V

    const-string v2, "rf_search"

    const-string v3, "Search"

    invoke-direct {p0, v2, v3, v1}, Lcom/example/ui/m3/HomeScreen;->iconButton(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 87
    new-instance v1, Lcom/example/ui/m3/HomeScreen$2;

    invoke-direct {v1, p0}, Lcom/example/ui/m3/HomeScreen$2;-><init>(Lcom/example/ui/m3/HomeScreen;)V

    const-string v2, "rf_settings"

    const-string v3, "Settings"

    invoke-direct {p0, v2, v3, v1}, Lcom/example/ui/m3/HomeScreen;->iconButton(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 92
    const/4 v3, -0x2

    const/4 v4, -0x2

    const/high16 v5, 0x40800000    # 4.0f

    const/4 v7, 0x0

    invoke-static/range {v2 .. v8}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    .line 87
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 94
    return-object v0
.end method

.method private trailRow(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;
    .registers 16

    .line 297
    iget-object v0, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 298
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v1, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41400000    # 12.0f

    invoke-static {v3, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 299
    invoke-static {v5, v2}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 298
    invoke-virtual {v0, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 300
    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v8, v1, Lcom/example/ui/m3/Tokens;->primary:I

    const/high16 v9, 0x41900000    # 18.0f

    const/high16 v10, 0x41400000    # 12.0f

    move-object v7, p4

    invoke-static/range {v5 .. v10}, Lcom/example/ui/m3/M3;->iconTile(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object p4

    .line 301
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 302
    const/high16 v3, 0x42280000    # 42.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v4, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 301
    invoke-virtual {v0, p4, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 303
    iget-object p4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {p4}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object p4

    .line 304
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, v2, Lcom/example/ui/m3/Tokens;->onSurface:I

    const/4 v5, 0x1

    const/4 v6, 0x0

    const/high16 v3, 0x41700000    # 15.0f

    move-object v2, p1

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {p4, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 306
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object p1, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v4, p1, Lcom/example/ui/m3/Tokens;->onSurfaceVariant:I

    const/4 v5, 0x0

    const/high16 v3, 0x41480000    # 12.5f

    move-object v2, p2

    invoke-static/range {v1 .. v6}, Lcom/example/ui/m3/M3;->type(Landroid/content/Context;Ljava/lang/String;FIIF)Landroid/widget/TextView;

    move-result-object p1

    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 308
    const/4 v2, -0x1

    const/4 v3, -0x2

    const/4 v4, 0x0

    const/high16 v5, 0x40000000    # 2.0f

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p2

    .line 306
    invoke-virtual {p4, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 310
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p2, -0x2

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x0

    invoke-direct {p1, v2, p2, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 312
    iget-object p2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v1, 0x41600000    # 14.0f

    invoke-static {p2, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p2

    iput p2, p1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 313
    invoke-virtual {v0, p4, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 314
    iget-object p1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object p2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget p2, p2, Lcom/example/ui/m3/Tokens;->outline:I

    const-string p4, "rf_arrow_right"

    const/high16 v1, 0x41800000    # 16.0f

    invoke-static {p1, p4, v1, p2}, Lcom/example/ui/m3/M3;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object p1

    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object p4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 315
    invoke-static {p4, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result p4

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v2, v1}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-direct {p2, p4, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 314
    invoke-virtual {v0, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 316
    new-instance p1, Lcom/example/ui/m3/HomeScreen$8;

    invoke-direct {p1, p0, p3}, Lcom/example/ui/m3/HomeScreen$8;-><init>(Lcom/example/ui/m3/HomeScreen;Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 322
    invoke-static {v0}, Lcom/example/ui/m3/M3;->press(Landroid/view/View;)V

    .line 323
    return-object v0
.end method

.method private trails()Landroid/view/View;
    .registers 13

    .line 270
    iget-object v0, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 271
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    new-instance v3, Lcom/example/ui/m3/HomeScreen$7;

    invoke-direct {v3, p0}, Lcom/example/ui/m3/HomeScreen$7;-><init>(Lcom/example/ui/m3/HomeScreen;)V

    const-string v4, "Popular trails"

    const-string v5, "See all"

    invoke-static {v1, v2, v4, v5, v3}, Lcom/example/ui/m3/M3;->sectionTitle(Landroid/content/Context;Lcom/example/ui/m3/Tokens;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 278
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 279
    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    iget v2, v2, Lcom/example/ui/m3/Tokens;->surfaceContainerLow:I

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41c00000    # 24.0f

    invoke-static {v2, v3, v4}, Lcom/example/ui/m3/M3;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 280
    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x40c00000    # 6.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x40800000    # 4.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 281
    invoke-static {v6, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    .line 280
    invoke-virtual {v1, v2, v4, v3, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 282
    const-string v2, "NORTH_KOLKATA"

    const-string v3, "rf_city"

    const-string v4, "North Kolkata"

    const-string v5, "Heritage lanes and classic pandals"

    filled-new-array {v4, v5, v2, v3}, [Ljava/lang/String;

    move-result-object v2

    const-string v3, "SOUTH_KOLKATA"

    const-string v4, "rf_temple"

    const-string v5, "South Kolkata"

    const-string v6, "Theme installs and big crowds"

    filled-new-array {v5, v6, v3, v4}, [Ljava/lang/String;

    move-result-object v3

    const-string v4, "ROUTES"

    const-string v5, "rf_train"

    const-string v6, "Metro & trains"

    const-string v7, "Plan a route by transit"

    filled-new-array {v6, v7, v4, v5}, [Ljava/lang/String;

    move-result-object v4

    filled-new-array {v2, v3, v4}, [[Ljava/lang/String;

    move-result-object v2

    .line 287
    const/4 v3, 0x0

    move v4, v3

    :goto_78
    const/4 v5, 0x3

    if-ge v4, v5, :cond_a6

    .line 288
    aget-object v6, v2, v4

    aget-object v6, v6, v3

    aget-object v7, v2, v4

    const/4 v8, 0x1

    aget-object v7, v7, v8

    aget-object v8, v2, v4

    const/4 v9, 0x2

    aget-object v8, v8, v9

    aget-object v10, v2, v4

    aget-object v5, v10, v5

    invoke-direct {p0, v6, v7, v8, v5}, Lcom/example/ui/m3/HomeScreen;->trailRow(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    move-result-object v5

    invoke-virtual {v1, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 289
    if-ge v4, v9, :cond_a3

    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->t:Lcom/example/ui/m3/Tokens;

    const/high16 v7, 0x42780000    # 62.0f

    invoke-static {v5, v6, v7}, Lcom/example/ui/m3/M3;->divider(Landroid/content/Context;Lcom/example/ui/m3/Tokens;F)Landroid/view/View;

    move-result-object v5

    invoke-virtual {v1, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 287
    :cond_a3
    add-int/lit8 v4, v4, 0x1

    goto :goto_78

    .line 291
    :cond_a6
    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v6, -0x1

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/high16 v9, 0x41400000    # 12.0f

    invoke-static/range {v5 .. v11}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 293
    return-object v0
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 11

    .line 27
    new-instance v0, Landroid/widget/ScrollView;

    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 28
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 29
    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setClipToPadding(Z)V

    .line 30
    iget-object v1, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/m3/M3;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 31
    iget-object v2, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v3, 0x41c00000    # 24.0f

    invoke-static {v2, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v5, 0x41400000    # 12.0f

    invoke-static {v4, v5}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v5, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    .line 32
    invoke-static {v5, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static {v6, v3}, Lcom/example/ui/m3/M3;->dp(Landroid/content/Context;F)I

    move-result v3

    .line 31
    invoke-virtual {v1, v2, v4, v5, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 33
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, -0x2

    invoke-direct {v2, v3, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 36
    invoke-direct {p0}, Lcom/example/ui/m3/HomeScreen;->topBar()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 37
    invoke-direct {p0}, Lcom/example/ui/m3/HomeScreen;->headlineBlock()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v4, -0x1

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/high16 v7, 0x41b00000    # 22.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 39
    invoke-direct {p0}, Lcom/example/ui/m3/HomeScreen;->primaryActions()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41c00000    # 24.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 41
    invoke-direct {p0}, Lcom/example/ui/m3/HomeScreen;->featured()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 43
    invoke-direct {p0}, Lcom/example/ui/m3/HomeScreen;->stats()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41800000    # 16.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 45
    invoke-direct {p0}, Lcom/example/ui/m3/HomeScreen;->quickFilters()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    const/high16 v7, 0x41c00000    # 24.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 47
    invoke-direct {p0}, Lcom/example/ui/m3/HomeScreen;->trails()Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/example/ui/m3/HomeScreen;->activity:Landroid/app/Activity;

    invoke-static/range {v3 .. v9}, Lcom/example/ui/m3/M3;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 50
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result v2

    if-nez v2, :cond_ac

    const/16 v2, 0x14

    const/16 v3, 0x2d

    invoke-static {v1, v2, v3}, Lcom/example/ui/m3/M3;->stagger(Landroid/widget/LinearLayout;II)V

    .line 51
    :cond_ac
    return-object v0
.end method
