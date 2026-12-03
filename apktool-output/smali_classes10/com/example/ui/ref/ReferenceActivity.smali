.class public final Lcom/example/ui/ref/ReferenceActivity;
.super Landroid/app/Activity;
.source "ReferenceActivity.java"


# instance fields
.field private lastBackAt:J

.field private shell:Lcom/example/ui/ref/RefShell;


# direct methods
.method public constructor <init>()V
    .registers 3

    .line 19
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 96
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/example/ui/ref/ReferenceActivity;->lastBackAt:J

    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/ref/ReferenceActivity;)V
    .registers 1

    .line 19
    invoke-direct {p0}, Lcom/example/ui/ref/ReferenceActivity;->handleBack()V

    return-void
.end method

.method private applyWindow()V
    .registers 7

    .line 48
    invoke-virtual {p0}, Lcom/example/ui/ref/ReferenceActivity;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 49
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->darkMode()Z

    move-result v1

    .line 50
    if-eqz v1, :cond_e

    const v2, -0xe6e3d2

    goto :goto_11

    :cond_e
    const v2, -0x70701

    .line 51
    :goto_11
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v3, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v3}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 53
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1e

    const/4 v5, 0x0

    if-lt v3, v4, :cond_39

    .line 55
    :try_start_20
    invoke-virtual {v0, v5}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 56
    invoke-virtual {v0, v5}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 57
    invoke-virtual {v0}, Landroid/view/Window;->getInsetsController()Landroid/view/WindowInsetsController;

    move-result-object v0

    .line 58
    if-eqz v0, :cond_38

    .line 59
    nop

    .line 61
    const/16 v2, 0x18

    if-eqz v1, :cond_32

    goto :goto_33

    :cond_32
    move v5, v2

    :goto_33
    invoke-interface {v0, v5, v2}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V
    :try_end_36
    .catchall {:try_start_20 .. :try_end_36} :catchall_37

    goto :goto_38

    .line 63
    :catchall_37
    move-exception v0

    :cond_38
    :goto_38
    goto :goto_5f

    .line 66
    :cond_39
    :try_start_39
    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 67
    if-eqz v1, :cond_42

    const v2, -0xeeecdf

    goto :goto_43

    :cond_42
    const/4 v2, -0x1

    :goto_43
    invoke-virtual {v0, v2}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 68
    nop

    .line 69
    if-nez v1, :cond_55

    .line 70
    nop

    .line 71
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_53

    .line 72
    const/16 v5, 0x2010

    goto :goto_55

    .line 71
    :cond_53
    const/16 v5, 0x2000

    .line 75
    :cond_55
    :goto_55
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroid/view/View;->setSystemUiVisibility(I)V
    :try_end_5c
    .catchall {:try_start_39 .. :try_end_5c} :catchall_5d

    goto :goto_5e

    .line 76
    :catchall_5d
    move-exception v0

    :goto_5e
    nop

    .line 78
    :goto_5f
    return-void
.end method

.method private handleBack()V
    .registers 7

    .line 99
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    .line 100
    iget-wide v2, p0, Lcom/example/ui/ref/ReferenceActivity;->lastBackAt:J

    sub-long v2, v0, v2

    const-wide/16 v4, 0x15e

    cmp-long v2, v2, v4

    if-gez v2, :cond_f

    return-void

    .line 101
    :cond_f
    iput-wide v0, p0, Lcom/example/ui/ref/ReferenceActivity;->lastBackAt:J

    .line 102
    iget-object v0, p0, Lcom/example/ui/ref/ReferenceActivity;->shell:Lcom/example/ui/ref/RefShell;

    if-eqz v0, :cond_1e

    iget-object v0, p0, Lcom/example/ui/ref/ReferenceActivity;->shell:Lcom/example/ui/ref/RefShell;

    invoke-virtual {v0}, Lcom/example/ui/ref/RefShell;->onBack()Z

    move-result v0

    if-eqz v0, :cond_1e

    return-void

    .line 103
    :cond_1e
    invoke-virtual {p0}, Lcom/example/ui/ref/ReferenceActivity;->finish()V

    .line 104
    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .registers 1

    .line 93
    invoke-direct {p0}, Lcom/example/ui/ref/ReferenceActivity;->handleBack()V

    .line 94
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .registers 4

    .line 25
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 26
    invoke-static {p0}, Lcom/example/ui/settings/AppPrefs;->init(Landroid/content/Context;)V

    .line 27
    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lcom/example/ui/ref/ReferenceActivity;->requestWindowFeature(I)Z

    .line 28
    invoke-direct {p0}, Lcom/example/ui/ref/ReferenceActivity;->applyWindow()V

    .line 30
    new-instance p1, Lcom/example/ui/ref/RefShell;

    invoke-direct {p1, p0}, Lcom/example/ui/ref/RefShell;-><init>(Landroid/app/Activity;)V

    iput-object p1, p0, Lcom/example/ui/ref/ReferenceActivity;->shell:Lcom/example/ui/ref/RefShell;

    .line 31
    iget-object p1, p0, Lcom/example/ui/ref/ReferenceActivity;->shell:Lcom/example/ui/ref/RefShell;

    invoke-virtual {p1}, Lcom/example/ui/ref/RefShell;->build()Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/example/ui/ref/ReferenceActivity;->setContentView(Landroid/view/View;)V

    .line 33
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x21

    if-lt p1, v0, :cond_33

    .line 35
    :try_start_23
    invoke-virtual {p0}, Lcom/example/ui/ref/ReferenceActivity;->getOnBackInvokedDispatcher()Landroid/window/OnBackInvokedDispatcher;

    move-result-object p1

    new-instance v0, Lcom/example/ui/ref/ReferenceActivity$1;

    invoke-direct {v0, p0}, Lcom/example/ui/ref/ReferenceActivity$1;-><init>(Lcom/example/ui/ref/ReferenceActivity;)V

    const/4 v1, 0x0

    invoke-interface {p1, v1, v0}, Landroid/window/OnBackInvokedDispatcher;->registerOnBackInvokedCallback(ILandroid/window/OnBackInvokedCallback;)V
    :try_end_30
    .catchall {:try_start_23 .. :try_end_30} :catchall_31

    goto :goto_32

    .line 43
    :catchall_31
    move-exception p1

    :goto_32
    nop

    .line 45
    :cond_33
    return-void
.end method

.method protected onResume()V
    .registers 4

    .line 82
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 84
    :try_start_3
    const-string v0, "com.example.update.UpdateGate"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 85
    const-string v1, "check"

    const-class v2, Landroid/app/Activity;

    filled-new-array {v2}, [Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1d
    .catchall {:try_start_3 .. :try_end_1d} :catchall_1e

    .line 88
    goto :goto_1f

    .line 86
    :catchall_1e
    move-exception v0

    .line 89
    :goto_1f
    return-void
.end method
