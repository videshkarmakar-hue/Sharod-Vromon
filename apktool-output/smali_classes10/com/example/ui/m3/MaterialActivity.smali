.class public final Lcom/example/ui/m3/MaterialActivity;
.super Landroid/app/Activity;
.source "MaterialActivity.java"


# instance fields
.field private lastBackAt:J

.field private shell:Lcom/example/ui/m3/Shell;


# direct methods
.method public constructor <init>()V
    .registers 3

    .line 17
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 20
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/example/ui/m3/MaterialActivity;->lastBackAt:J

    return-void
.end method

.method static synthetic access$000(Lcom/example/ui/m3/MaterialActivity;)V
    .registers 1

    .line 17
    invoke-direct {p0}, Lcom/example/ui/m3/MaterialActivity;->handleBack()V

    return-void
.end method

.method private applyWindow()V
    .registers 7

    .line 58
    invoke-virtual {p0}, Lcom/example/ui/m3/MaterialActivity;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 59
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->darkMode()Z

    move-result v1

    .line 60
    if-eqz v1, :cond_e

    const v2, -0xeeece5

    goto :goto_11

    :cond_e
    const v2, -0x60501

    .line 61
    :goto_11
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v3, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v3}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 62
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1e

    const/4 v5, 0x0

    if-lt v3, v4, :cond_39

    .line 64
    :try_start_20
    invoke-virtual {v0, v5}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 65
    invoke-virtual {v0, v5}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 66
    invoke-virtual {v0}, Landroid/view/Window;->getInsetsController()Landroid/view/WindowInsetsController;

    move-result-object v0

    .line 67
    if-eqz v0, :cond_38

    .line 68
    nop

    .line 70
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

    .line 72
    :catchall_37
    move-exception v0

    :cond_38
    :goto_38
    goto :goto_5f

    .line 75
    :cond_39
    :try_start_39
    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 76
    if-eqz v1, :cond_42

    const v2, -0xebe9e1

    goto :goto_43

    :cond_42
    const/4 v2, -0x1

    :goto_43
    invoke-virtual {v0, v2}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 77
    nop

    .line 78
    if-nez v1, :cond_55

    .line 79
    nop

    .line 80
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_53

    .line 81
    const/16 v5, 0x2010

    goto :goto_55

    .line 80
    :cond_53
    const/16 v5, 0x2000

    .line 84
    :cond_55
    :goto_55
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroid/view/View;->setSystemUiVisibility(I)V
    :try_end_5c
    .catchall {:try_start_39 .. :try_end_5c} :catchall_5d

    goto :goto_5e

    .line 85
    :catchall_5d
    move-exception v0

    :goto_5e
    nop

    .line 87
    :goto_5f
    return-void
.end method

.method private handleBack()V
    .registers 7

    .line 106
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    .line 107
    iget-wide v2, p0, Lcom/example/ui/m3/MaterialActivity;->lastBackAt:J

    sub-long v2, v0, v2

    const-wide/16 v4, 0x140

    cmp-long v2, v2, v4

    if-gez v2, :cond_f

    return-void

    .line 108
    :cond_f
    iput-wide v0, p0, Lcom/example/ui/m3/MaterialActivity;->lastBackAt:J

    .line 109
    iget-object v0, p0, Lcom/example/ui/m3/MaterialActivity;->shell:Lcom/example/ui/m3/Shell;

    if-eqz v0, :cond_1e

    iget-object v0, p0, Lcom/example/ui/m3/MaterialActivity;->shell:Lcom/example/ui/m3/Shell;

    invoke-virtual {v0}, Lcom/example/ui/m3/Shell;->onBack()Z

    move-result v0

    if-eqz v0, :cond_1e

    return-void

    .line 110
    :cond_1e
    invoke-virtual {p0}, Lcom/example/ui/m3/MaterialActivity;->finish()V

    .line 111
    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .registers 1

    .line 102
    invoke-direct {p0}, Lcom/example/ui/m3/MaterialActivity;->handleBack()V

    .line 103
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .registers 5

    .line 24
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 25
    invoke-static {p0}, Lcom/example/ui/settings/AppPrefs;->init(Landroid/content/Context;)V

    .line 26
    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lcom/example/ui/m3/MaterialActivity;->requestWindowFeature(I)Z

    .line 27
    invoke-direct {p0}, Lcom/example/ui/m3/MaterialActivity;->applyWindow()V

    .line 29
    :try_start_d
    new-instance v0, Lcom/example/ui/m3/Shell;

    invoke-direct {v0, p0}, Lcom/example/ui/m3/Shell;-><init>(Landroid/app/Activity;)V

    iput-object v0, p0, Lcom/example/ui/m3/MaterialActivity;->shell:Lcom/example/ui/m3/Shell;

    .line 30
    iget-object v0, p0, Lcom/example/ui/m3/MaterialActivity;->shell:Lcom/example/ui/m3/Shell;

    invoke-virtual {v0}, Lcom/example/ui/m3/Shell;->build()Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/example/ui/m3/MaterialActivity;->setContentView(Landroid/view/View;)V
    :try_end_1d
    .catchall {:try_start_d .. :try_end_1d} :catchall_35

    .line 41
    nop

    .line 43
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x21

    if-lt p1, v0, :cond_34

    .line 45
    :try_start_24
    invoke-virtual {p0}, Lcom/example/ui/m3/MaterialActivity;->getOnBackInvokedDispatcher()Landroid/window/OnBackInvokedDispatcher;

    move-result-object p1

    new-instance v0, Lcom/example/ui/m3/MaterialActivity$1;

    invoke-direct {v0, p0}, Lcom/example/ui/m3/MaterialActivity$1;-><init>(Lcom/example/ui/m3/MaterialActivity;)V

    const/4 v1, 0x0

    invoke-interface {p1, v1, v0}, Landroid/window/OnBackInvokedDispatcher;->registerOnBackInvokedCallback(ILandroid/window/OnBackInvokedCallback;)V
    :try_end_31
    .catchall {:try_start_24 .. :try_end_31} :catchall_32

    goto :goto_33

    .line 53
    :catchall_32
    move-exception p1

    :goto_33
    nop

    .line 55
    :cond_34
    return-void

    .line 31
    :catchall_35
    move-exception v0

    .line 32
    const-string v1, "SharodVromon"

    const-string v2, "Shell failed to initialise"

    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 34
    :try_start_3d
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 35
    const-string v1, "com.example.MainActivity"

    invoke-virtual {v0, p0, v1}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 36
    const-string v1, "full_guide"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 37
    invoke-virtual {p0, v0}, Lcom/example/ui/m3/MaterialActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_4f
    .catchall {:try_start_3d .. :try_end_4f} :catchall_50

    goto :goto_51

    .line 38
    :catchall_50
    move-exception p1

    :goto_51
    nop

    .line 39
    invoke-virtual {p0}, Lcom/example/ui/m3/MaterialActivity;->finish()V

    .line 40
    return-void
.end method

.method protected onResume()V
    .registers 4

    .line 91
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 93
    :try_start_3
    const-string v0, "com.example.update.UpdateGate"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 94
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

    .line 97
    goto :goto_1f

    .line 95
    :catchall_1e
    move-exception v0

    .line 98
    :goto_1f
    return-void
.end method
