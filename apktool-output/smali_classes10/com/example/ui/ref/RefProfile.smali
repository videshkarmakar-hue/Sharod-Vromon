.class final Lcom/example/ui/ref/RefProfile;
.super Ljava/lang/Object;
.source "RefProfile.java"


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final host:Lcom/example/ui/ref/RefShell$Host;

.field private final p:Lcom/example/ui/ref/Palette;


# direct methods
.method constructor <init>(Landroid/app/Activity;Lcom/example/ui/ref/Palette;Lcom/example/ui/ref/RefShell$Host;)V
    .registers 4

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    iput-object p1, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 27
    iput-object p2, p0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    .line 28
    iput-object p3, p0, Lcom/example/ui/ref/RefProfile;->host:Lcom/example/ui/ref/RefShell$Host;

    .line 29
    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/ref/RefProfile;)Landroid/app/Activity;
    .registers 1

    .line 19
    iget-object p0, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$100(Lcom/example/ui/ref/RefProfile;Ljava/lang/String;Ljava/lang/String;)V
    .registers 3

    .line 19
    invoke-direct {p0, p1, p2}, Lcom/example/ui/ref/RefProfile;->show(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Z)V
    .registers 16

    .line 166
    iget-object v0, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 167
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 168
    iget-object v1, p0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    const/high16 v2, 0x41800000    # 16.0f

    invoke-static {v0, v1, v2}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 169
    iget-object v1, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41400000    # 12.0f

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v3, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v1, v3, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 170
    iget-object v1, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->text:I

    const/4 v4, 0x1

    const/high16 v5, 0x41880000    # 17.0f

    invoke-static {v1, p3, v5, v2, v4}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object p3

    invoke-virtual {v0, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 171
    iget-object p3, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v1, v1, Lcom/example/ui/ref/Palette;->muted:I

    const/high16 v2, 0x41000000    # 8.0f

    invoke-static {p3, p2, v2, v1}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object p2

    iget-object v4, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 172
    const/4 v5, -0x2

    const/4 v6, -0x2

    const/4 v7, 0x0

    const/high16 v8, 0x40a00000    # 5.0f

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v4 .. v10}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object p3

    .line 171
    invoke-virtual {v0, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 174
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    iget-object p3, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 175
    const/high16 v1, 0x428c0000    # 70.0f

    invoke-static {p3, v1}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p3

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {p2, v3, p3, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 176
    if-eqz p4, :cond_6b

    iget-object p3, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 p4, 0x41100000    # 9.0f

    invoke-static {p3, p4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result p3

    iput p3, p2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 177
    :cond_6b
    invoke-virtual {p1, v0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 178
    return-void
.end method

.method private divider()Landroid/view/View;
    .registers 10

    .line 211
    new-instance v0, Landroid/view/View;

    iget-object v1, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 212
    iget-object v1, p0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v1, v1, Lcom/example/ui/ref/Palette;->divider:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 213
    iget-object v2, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 214
    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v1, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 213
    const/4 v3, -0x1

    const/high16 v5, 0x42700000    # 60.0f

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v2 .. v8}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 215
    return-object v0
.end method

.method private identityCard()Landroid/view/View;
    .registers 11

    .line 121
    iget-object v0, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v0

    .line 122
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 123
    iget-object v2, p0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    const/high16 v3, 0x41a00000    # 20.0f

    invoke-static {v0, v2, v3}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 124
    iget-object v2, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41900000    # 18.0f

    invoke-static {v2, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v5, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v6, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 125
    invoke-static {v6, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v6, v3}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 124
    invoke-virtual {v0, v2, v5, v4, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 127
    new-instance v2, Landroid/widget/FrameLayout;

    iget-object v4, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-direct {v2, v4}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 128
    iget-object v4, p0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v4, v4, Lcom/example/ui/ref/Palette;->primarySoft:I

    iget-object v5, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41c00000    # 24.0f

    invoke-static {v4, v5, v6}, Lcom/example/ui/ref/Ref;->round(ILandroid/content/Context;F)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/FrameLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 129
    new-instance v4, Landroid/widget/ImageView;

    iget-object v5, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-direct {v4, v5}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 130
    iget-object v5, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const-string v6, "ic_launcher_artwork"

    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->iconId(Landroid/content/Context;Ljava/lang/String;)I

    move-result v5

    .line 131
    if-eqz v5, :cond_59

    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 132
    :cond_59
    sget-object v5, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 133
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v6, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 134
    const/high16 v7, 0x42840000    # 66.0f

    invoke-static {v6, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v8, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v8, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    invoke-direct {v5, v6, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 135
    iput v1, v5, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 136
    invoke-virtual {v2, v4, v5}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 137
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v5, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 138
    const/high16 v6, 0x42b00000    # 88.0f

    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v7, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-direct {v4, v5, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 137
    invoke-virtual {v0, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 140
    iget-object v2, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v4, p0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v4, v4, Lcom/example/ui/ref/Palette;->text:I

    const/4 v5, 0x1

    const-string v6, "Sharod Vromon"

    invoke-static {v2, v6, v3, v4, v5}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v2

    .line 141
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 142
    iget-object v3, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v4, -0x2

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/high16 v7, 0x41400000    # 12.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 145
    iget-object v2, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->muted:I

    const/4 v4, 0x0

    const-string v5, "Kolkata Durga Puja Guide"

    const/high16 v6, 0x41380000    # 11.5f

    invoke-static {v2, v5, v6, v3, v4}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v2

    .line 146
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 147
    iget-object v3, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/4 v4, -0x2

    const/4 v5, -0x2

    const/4 v6, 0x0

    const/high16 v7, 0x40800000    # 4.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 150
    iget-object v2, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v3, p0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->primary:I

    const-string v4, "\u00a9 Crafted by VIDESH KARMAKAR"

    const/high16 v5, 0x41280000    # 10.5f

    invoke-static {v2, v4, v5, v3}, Lcom/example/ui/ref/Ref;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v2

    .line 151
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 152
    iget-object v3, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/4 v4, -0x2

    const/4 v5, -0x2

    const/high16 v7, 0x41400000    # 12.0f

    invoke-static/range {v3 .. v9}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 155
    new-instance v1, Lcom/example/ui/ref/RefProfile$5;

    invoke-direct {v1, p0}, Lcom/example/ui/ref/RefProfile$5;-><init>(Lcom/example/ui/ref/RefProfile;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 161
    invoke-static {v0}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 162
    return-object v0
.end method

.method private row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 22

    .line 182
    move-object/from16 v0, p0

    move-object/from16 v1, p4

    iget-object v2, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v2}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v2

    .line 183
    iget-object v3, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 v4, 0x41400000    # 12.0f

    invoke-static {v3, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 v6, 0x41300000    # 11.0f

    invoke-static {v5, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    iget-object v7, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 184
    invoke-static {v7, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    iget-object v8, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v8, v6}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    .line 183
    invoke-virtual {v2, v3, v5, v7, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 185
    iget-object v8, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v9, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    const/high16 v12, 0x41880000    # 17.0f

    const/high16 v13, 0x41300000    # 11.0f

    move-object/from16 v10, p1

    move/from16 v11, p2

    invoke-static/range {v8 .. v13}, Lcom/example/ui/ref/Ref;->iconTile(Landroid/content/Context;Lcom/example/ui/ref/Palette;Ljava/lang/String;IFF)Landroid/widget/LinearLayout;

    move-result-object v3

    .line 186
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v6, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 187
    const/high16 v7, 0x42100000    # 36.0f

    invoke-static {v6, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v6

    iget-object v8, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v8, v7}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v7

    invoke-direct {v5, v6, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 186
    invoke-virtual {v2, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 188
    iget-object v3, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v5, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v5, v5, Lcom/example/ui/ref/Palette;->text:I

    const/high16 v6, 0x41580000    # 13.5f

    move-object/from16 v7, p3

    invoke-static {v3, v7, v6, v5}, Lcom/example/ui/ref/Ref;->medium(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v3

    .line 189
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v6, 0x3f800000    # 1.0f

    const/4 v7, 0x0

    const/4 v8, -0x2

    invoke-direct {v5, v7, v8, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 191
    iget-object v6, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v6, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iput v4, v5, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 192
    invoke-virtual {v2, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 193
    if-eqz v1, :cond_95

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_95

    .line 194
    iget-object v3, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v4, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v4, v4, Lcom/example/ui/ref/Palette;->muted:I

    const/high16 v5, 0x41280000    # 10.5f

    invoke-static {v3, v1, v5, v4, v7}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    iget-object v9, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 195
    const/4 v10, -0x2

    const/4 v11, -0x2

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/high16 v14, 0x40c00000    # 6.0f

    const/4 v15, 0x0

    invoke-static/range {v9 .. v15}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    .line 194
    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 198
    :cond_95
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v3, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->faint:I

    const-string v4, "rf_arrow_right"

    const/high16 v5, 0x41500000    # 13.0f

    invoke-static {v1, v4, v5, v3}, Lcom/example/ui/ref/Ref;->icon(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/ImageView;

    move-result-object v1

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v4, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 199
    invoke-static {v4, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    iget-object v6, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v6, v5}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v5

    invoke-direct {v3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 198
    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 201
    new-instance v1, Landroid/graphics/drawable/RippleDrawable;

    iget-object v3, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v3, v3, Lcom/example/ui/ref/Palette;->ripple:I

    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    const/4 v4, 0x0

    invoke-direct {v1, v3, v4, v4}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 202
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x1

    invoke-direct {v1, v3, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 205
    move-object/from16 v1, p5

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 206
    invoke-static {v2}, Lcom/example/ui/ref/Ref;->press(Landroid/view/View;)V

    .line 207
    return-object v2
.end method

.method private show(Ljava/lang/String;Ljava/lang/String;)V
    .registers 5

    .line 230
    :try_start_0
    new-instance v0, Landroid/app/AlertDialog$Builder;

    iget-object v1, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 231
    invoke-virtual {v0, p1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 232
    invoke-virtual {p1, p2}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    const-string p2, "OK"

    .line 233
    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 234
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;
    :try_end_19
    .catchall {:try_start_0 .. :try_end_19} :catchall_1a

    goto :goto_1b

    .line 235
    :catchall_1a
    move-exception p1

    :goto_1b
    nop

    .line 236
    return-void
.end method

.method private versionName()Ljava/lang/String;
    .registers 5

    .line 220
    const-string v0, ""

    :try_start_2
    iget-object v1, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    iget-object v2, p0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 221
    invoke-virtual {v2}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v1

    .line 222
    iget-object v2, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    if-nez v2, :cond_18

    goto :goto_1a

    :cond_18
    iget-object v0, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_1a
    .catchall {:try_start_2 .. :try_end_1a} :catchall_1b

    :goto_1a
    return-object v0

    .line 223
    :catchall_1b
    move-exception v1

    .line 224
    return-object v0
.end method


# virtual methods
.method build()Landroid/view/View;
    .registers 19

    .line 32
    move-object/from16 v0, p0

    new-instance v6, Landroid/widget/ScrollView;

    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-direct {v6, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 33
    const/4 v7, 0x0

    invoke-virtual {v6, v7}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 34
    invoke-virtual {v6, v7}, Landroid/widget/ScrollView;->setClipToPadding(Z)V

    .line 35
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v8

    .line 36
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 v2, 0x41a00000    # 20.0f

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 v9, 0x41200000    # 10.0f

    invoke-static {v3, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v4, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 37
    invoke-static {v4, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v4, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v4, v9}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 36
    invoke-virtual {v8, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 38
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v3, -0x2

    invoke-direct {v1, v2, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v6, v8, v1}, Landroid/widget/ScrollView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 41
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v2, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->text:I

    const-string v3, "Profile"

    const/high16 v4, 0x41d00000    # 26.0f

    const/4 v5, 0x1

    invoke-static {v1, v3, v4, v2, v5}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 42
    const v2, -0x435c28f6    # -0.02f

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 43
    invoke-virtual {v8, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 45
    invoke-direct {v0}, Lcom/example/ui/ref/RefProfile;->identityCard()Landroid/view/View;

    move-result-object v1

    iget-object v10, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/4 v11, -0x1

    const/4 v12, -0x2

    const/4 v13, 0x0

    const/high16 v14, 0x41900000    # 18.0f

    invoke-static/range {v10 .. v16}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v8, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 48
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->row(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 49
    invoke-static {}, Lcom/example/ui/ref/RefData;->all()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    invoke-static {}, Lcom/example/ui/ref/RefData;->theme()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    add-int/2addr v2, v3

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    const-string v3, "Pandals"

    invoke-direct {v0, v1, v3, v2, v7}, Lcom/example/ui/ref/RefProfile;->addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 50
    invoke-static {}, Lcom/example/ui/ref/RefData;->zones()I

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    const-string v3, "Zones"

    invoke-direct {v0, v1, v3, v2, v5}, Lcom/example/ui/ref/RefProfile;->addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 51
    invoke-static {}, Lcom/example/ui/ref/RefData;->mustVisit()I

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    const-string v3, "Must Visit"

    invoke-direct {v0, v1, v3, v2, v5}, Lcom/example/ui/ref/RefProfile;->addStat(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 52
    iget-object v10, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 v14, 0x41600000    # 14.0f

    invoke-static/range {v10 .. v16}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v8, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 55
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v2, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->muted:I

    const-string v3, "About"

    const/high16 v4, 0x41100000    # 9.0f

    invoke-static {v1, v3, v4, v2}, Lcom/example/ui/ref/Ref;->label(Landroid/content/Context;Ljava/lang/String;FI)Landroid/widget/TextView;

    move-result-object v1

    iget-object v10, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 56
    const/high16 v13, 0x3f800000    # 1.0f

    const/high16 v14, 0x41c00000    # 24.0f

    const/high16 v16, 0x41000000    # 8.0f

    invoke-static/range {v10 .. v16}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    .line 55
    invoke-virtual {v8, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 59
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/example/ui/ref/Ref;->column(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v10

    .line 60
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    const/high16 v2, 0x41900000    # 18.0f

    invoke-static {v10, v1, v2}, Lcom/example/ui/ref/Ref;->card(Landroid/view/View;Lcom/example/ui/ref/Palette;F)V

    .line 61
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 v2, 0x40c00000    # 6.0f

    invoke-static {v1, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v1

    iget-object v3, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 v4, 0x40800000    # 4.0f

    invoke-static {v3, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v3

    iget-object v5, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    .line 62
    invoke-static {v5, v2}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v2

    iget-object v5, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    invoke-static {v5, v4}, Lcom/example/ui/ref/Ref;->dp(Landroid/content/Context;F)I

    move-result v4

    .line 61
    invoke-virtual {v10, v1, v3, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 63
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v2, v1, Lcom/example/ui/ref/Palette;->amber:I

    new-instance v5, Lcom/example/ui/ref/RefProfile$1;

    invoke-direct {v5, v0}, Lcom/example/ui/ref/RefProfile$1;-><init>(Lcom/example/ui/ref/RefProfile;)V

    const-string v1, "rf_pencil"

    const-string v3, "Developer Credits"

    const-string v4, "View"

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/ref/RefProfile;->row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 70
    invoke-direct {v0}, Lcom/example/ui/ref/RefProfile;->divider()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 71
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v2, v1, Lcom/example/ui/ref/Palette;->teal:I

    new-instance v5, Lcom/example/ui/ref/RefProfile$2;

    invoke-direct {v5, v0}, Lcom/example/ui/ref/RefProfile$2;-><init>(Lcom/example/ui/ref/RefProfile;)V

    const-string v1, "rf_info"

    const-string v3, "About App"

    const-string v4, ""

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/ref/RefProfile;->row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 80
    invoke-direct {v0}, Lcom/example/ui/ref/RefProfile;->divider()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 81
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v2, v1, Lcom/example/ui/ref/Palette;->blue:I

    invoke-direct {v0}, Lcom/example/ui/ref/RefProfile;->versionName()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lcom/example/ui/ref/RefProfile$3;

    invoke-direct {v5, v0}, Lcom/example/ui/ref/RefProfile$3;-><init>(Lcom/example/ui/ref/RefProfile;)V

    const-string v1, "rf_download"

    const-string v3, "Check for Updates"

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/ref/RefProfile;->row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 93
    invoke-direct {v0}, Lcom/example/ui/ref/RefProfile;->divider()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 94
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v2, v1, Lcom/example/ui/ref/Palette;->violet:I

    new-instance v5, Lcom/example/ui/ref/RefProfile$4;

    invoke-direct {v5, v0}, Lcom/example/ui/ref/RefProfile$4;-><init>(Lcom/example/ui/ref/RefProfile;)V

    const-string v1, "rf_external"

    const-string v3, "Open Full Guide"

    const-string v4, ""

    invoke-direct/range {v0 .. v5}, Lcom/example/ui/ref/RefProfile;->row(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 107
    iget-object v11, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/4 v12, -0x1

    const/4 v13, -0x2

    const/4 v14, 0x0

    invoke-static/range {v11 .. v17}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v1

    invoke-virtual {v8, v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 110
    iget-object v1, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    iget-object v2, v0, Lcom/example/ui/ref/RefProfile;->p:Lcom/example/ui/ref/Palette;

    iget v2, v2, Lcom/example/ui/ref/Palette;->faint:I

    const-string v3, "\u00a9 2026 Videsh Karmakar. All rights reserved."

    invoke-static {v1, v3, v9, v2, v7}, Lcom/example/ui/ref/Ref;->text(Landroid/content/Context;Ljava/lang/String;FIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 112
    const/16 v2, 0x11

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setGravity(I)V

    .line 113
    iget-object v9, v0, Lcom/example/ui/ref/RefProfile;->activity:Landroid/app/Activity;

    const/high16 v15, 0x41000000    # 8.0f

    const/4 v10, -0x1

    const/4 v11, -0x2

    const/4 v12, 0x0

    const/high16 v13, 0x41d00000    # 26.0f

    invoke-static/range {v9 .. v15}, Lcom/example/ui/ref/Ref;->lp(Landroid/content/Context;IIFFFF)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v8, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 116
    const/16 v1, 0x14

    const/16 v2, 0x23

    invoke-static {v8, v1, v2}, Lcom/example/ui/ref/Ref;->stagger(Landroid/widget/LinearLayout;II)V

    .line 117
    return-object v6
.end method
