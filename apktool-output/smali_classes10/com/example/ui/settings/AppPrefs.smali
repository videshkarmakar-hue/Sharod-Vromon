.class public final Lcom/example/ui/settings/AppPrefs;
.super Ljava/lang/Object;
.source "AppPrefs.java"


# static fields
.field private static final PREF:Ljava/lang/String; = "pandal_prefs"

.field private static appContext:Landroid/content/Context;


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static accentIntensity()F
    .registers 3

    .line 57
    const-string v0, "accent_intensity"

    const/16 v1, 0x46

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->number(Ljava/lang/String;I)I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x42c80000    # 100.0f

    div-float/2addr v0, v1

    const/4 v1, 0x0

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v0, v1, v2}, Lcom/example/ui/settings/AppPrefs;->clamp(FFF)F

    move-result v0

    return v0
.end method

.method public static amoled()Z
    .registers 2

    .line 39
    const-string v0, "amoled_black"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static animScale()F
    .registers 3

    .line 69
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->reduceMotion()Z

    move-result v0

    if-eqz v0, :cond_8

    const/4 v0, 0x0

    return v0

    .line 70
    :cond_8
    const-string v0, "anim_speed"

    const/16 v1, 0x64

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->number(Ljava/lang/String;I)I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x42c80000    # 100.0f

    div-float/2addr v0, v1

    const/high16 v1, 0x3e800000    # 0.25f

    const/high16 v2, 0x40000000    # 2.0f

    invoke-static {v0, v1, v2}, Lcom/example/ui/settings/AppPrefs;->clamp(FFF)F

    move-result v0

    return v0
.end method

.method private static bool(Ljava/lang/String;Z)Z
    .registers 3

    .line 29
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->prefs()Landroid/content/SharedPreferences;

    move-result-object v0

    .line 30
    if-nez v0, :cond_7

    goto :goto_b

    :cond_7
    invoke-interface {v0, p0, p1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    :goto_b
    return p1
.end method

.method private static clamp(FFF)F
    .registers 4

    .line 80
    cmpg-float v0, p0, p1

    if-gez v0, :cond_6

    move p0, p1

    goto :goto_b

    :cond_6
    cmpl-float p1, p0, p2

    if-lez p1, :cond_b

    move p0, p2

    :cond_b
    :goto_b
    return p0
.end method

.method public static compactCards()Z
    .registers 2

    .line 44
    const-string v0, "compact_cards"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static compactMode()Z
    .registers 2

    .line 43
    const-string v0, "compact_mode"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static compactText()Z
    .registers 2

    .line 42
    const-string v0, "compact_text"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static cornerScale()F
    .registers 3

    .line 61
    const-string v0, "corner_radius"

    const/16 v1, 0x64

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->number(Ljava/lang/String;I)I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x42c80000    # 100.0f

    div-float/2addr v0, v1

    const/4 v1, 0x0

    const/high16 v2, 0x3fc00000    # 1.5f

    invoke-static {v0, v1, v2}, Lcom/example/ui/settings/AppPrefs;->clamp(FFF)F

    move-result v0

    return v0
.end method

.method public static crazyAnim()Z
    .registers 2

    .line 45
    const-string v0, "crazy_anim"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static darkMode()Z
    .registers 2

    .line 38
    const-string v0, "dark_mode"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static dynamicAccent()Z
    .registers 2

    .line 40
    const-string v0, "dynamic_accent"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static extraBold()Z
    .registers 2

    .line 41
    const-string v0, "extra_bold"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static fontScale()F
    .registers 3

    .line 53
    const-string v0, "font_scale"

    const/16 v1, 0x64

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->number(Ljava/lang/String;I)I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x42c80000    # 100.0f

    div-float/2addr v0, v1

    const v1, 0x3f4ccccd    # 0.8f

    const v2, 0x3fb33333    # 1.4f

    invoke-static {v0, v1, v2}, Lcom/example/ui/settings/AppPrefs;->clamp(FFF)F

    move-result v0

    return v0
.end method

.method public static haptics()Z
    .registers 2

    .line 47
    const-string v0, "haptics"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static init(Landroid/content/Context;)V
    .registers 2

    .line 19
    sget-object v0, Lcom/example/ui/settings/AppPrefs;->appContext:Landroid/content/Context;

    if-nez v0, :cond_c

    if-eqz p0, :cond_c

    .line 20
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sput-object p0, Lcom/example/ui/settings/AppPrefs;->appContext:Landroid/content/Context;

    .line 22
    :cond_c
    return-void
.end method

.method private static number(Ljava/lang/String;I)I
    .registers 3

    .line 34
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->prefs()Landroid/content/SharedPreferences;

    move-result-object v0

    .line 35
    if-nez v0, :cond_7

    goto :goto_b

    :cond_7
    invoke-interface {v0, p0, p1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p1

    :goto_b
    return p1
.end method

.method private static prefs()Landroid/content/SharedPreferences;
    .registers 3

    .line 25
    sget-object v0, Lcom/example/ui/settings/AppPrefs;->appContext:Landroid/content/Context;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    goto :goto_f

    :cond_6
    sget-object v0, Lcom/example/ui/settings/AppPrefs;->appContext:Landroid/content/Context;

    const-string v1, "pandal_prefs"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    :goto_f
    return-object v0
.end method

.method public static reduceMotion()Z
    .registers 2

    .line 46
    const-string v0, "reduce_motion"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static scaledDuration(I)I
    .registers 4

    .line 74
    invoke-static {}, Lcom/example/ui/settings/AppPrefs;->animScale()F

    move-result v0

    .line 75
    const/4 v1, 0x0

    cmpg-float v1, v0, v1

    const/4 v2, 0x0

    if-gtz v1, :cond_b

    return v2

    .line 76
    :cond_b
    int-to-float p0, p0

    div-float/2addr p0, v0

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    invoke-static {v2, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0
.end method

.method public static showBadges()Z
    .registers 2

    .line 50
    const-string v0, "show_badges"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static showDistances()Z
    .registers 2

    .line 49
    const-string v0, "show_distances"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static showImages()Z
    .registers 2

    .line 48
    const-string v0, "show_images"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->bool(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public static spacingScale()F
    .registers 3

    .line 65
    const-string v0, "card_spacing"

    const/16 v1, 0x64

    invoke-static {v0, v1}, Lcom/example/ui/settings/AppPrefs;->number(Ljava/lang/String;I)I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x42c80000    # 100.0f

    div-float/2addr v0, v1

    const/high16 v1, 0x3f000000    # 0.5f

    const/high16 v2, 0x3fc00000    # 1.5f

    invoke-static {v0, v1, v2}, Lcom/example/ui/settings/AppPrefs;->clamp(FFF)F

    move-result v0

    return v0
.end method
