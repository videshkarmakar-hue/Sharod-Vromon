.class Lcom/example/ui/settings/SettingsScreen$13;
.super Ljava/lang/Object;
.source "SettingsScreen.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/example/ui/settings/SettingsScreen;->expandable(Landroid/content/Context;ZLjava/lang/String;Landroid/widget/LinearLayout;Z)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$body:Landroid/widget/LinearLayout;

.field final synthetic val$chev:Landroid/widget/ImageView;

.field final synthetic val$ctx:Landroid/content/Context;

.field final synthetic val$open:[Z


# direct methods
.method constructor <init>([ZLandroid/widget/LinearLayout;Landroid/content/Context;Landroid/widget/ImageView;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 290
    iput-object p1, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$open:[Z

    iput-object p2, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$body:Landroid/widget/LinearLayout;

    iput-object p3, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$ctx:Landroid/content/Context;

    iput-object p4, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$chev:Landroid/widget/ImageView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 6

    .line 292
    iget-object v0, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$open:[Z

    iget-object v1, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$open:[Z

    const/4 v2, 0x0

    aget-boolean v1, v1, v2

    xor-int/lit8 v1, v1, 0x1

    aput-boolean v1, v0, v2

    .line 293
    iget-object v0, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$open:[Z

    aget-boolean v0, v0, v2

    const/16 v1, 0x8

    const/4 v3, 0x0

    if-eqz v0, :cond_59

    .line 294
    iget-object v0, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$body:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 295
    iget-object v0, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$body:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setAlpha(F)V

    .line 296
    iget-object v0, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$body:Landroid/widget/LinearLayout;

    iget-object v2, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$ctx:Landroid/content/Context;

    # invokes: Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I
    invoke-static {v2, v1}, Lcom/example/ui/settings/SettingsScreen;->access$200(Landroid/content/Context;I)I

    move-result v1

    neg-int v1, v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setTranslationY(F)V

    .line 297
    iget-object v0, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$body:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const-wide/16 v1, 0x118

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    new-instance v1, Landroid/view/animation/OvershootInterpolator;

    const v2, 0x3f99999a    # 1.2f

    invoke-direct {v1, v2}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    .line 298
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 299
    iget-object v0, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$chev:Landroid/widget/ImageView;

    const v1, 0x1080003

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    goto :goto_8b

    .line 301
    :cond_59
    iget-object v0, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$body:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    iget-object v2, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$ctx:Landroid/content/Context;

    # invokes: Lcom/example/ui/settings/SettingsScreen;->dp(Landroid/content/Context;I)I
    invoke-static {v2, v1}, Lcom/example/ui/settings/SettingsScreen;->access$200(Landroid/content/Context;I)I

    move-result v1

    neg-int v1, v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const-wide/16 v1, 0xb4

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    new-instance v1, Lcom/example/ui/settings/SettingsScreen$13$1;

    iget-object v2, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$body:Landroid/widget/LinearLayout;

    invoke-direct {v1, p0, v2}, Lcom/example/ui/settings/SettingsScreen$13$1;-><init>(Lcom/example/ui/settings/SettingsScreen$13;Landroid/widget/LinearLayout;)V

    .line 302
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    .line 304
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 305
    iget-object v0, p0, Lcom/example/ui/settings/SettingsScreen$13;->val$chev:Landroid/widget/ImageView;

    const v1, 0x1080002

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 307
    :goto_8b
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const v1, 0x3f7ae148    # 0.98f

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const-wide/16 v1, 0x50

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    new-instance v1, Lcom/example/ui/settings/SettingsScreen$13$2;

    invoke-direct {v1, p0, p1}, Lcom/example/ui/settings/SettingsScreen$13$2;-><init>(Lcom/example/ui/settings/SettingsScreen$13;Landroid/view/View;)V

    .line 308
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 313
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 314
    return-void
.end method
