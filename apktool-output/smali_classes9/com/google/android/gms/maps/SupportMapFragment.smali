.class public Lcom/google/android/gms/maps/SupportMapFragment;
.super Landroidx/fragment/app/Fragment;
.source "com.google.android.gms:play-services-maps@@19.1.0"


# instance fields
.field private final zza:Lcom/google/android/gms/maps/zzaw;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    new-instance v0, Lcom/google/android/gms/maps/zzaw;

    invoke-direct {v0, p0}, Lcom/google/android/gms/maps/zzaw;-><init>(Landroidx/fragment/app/Fragment;)V

    iput-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    return-void
.end method

.method public static newInstance()Lcom/google/android/gms/maps/SupportMapFragment;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/maps/SupportMapFragment;

    invoke-direct {v0}, Lcom/google/android/gms/maps/SupportMapFragment;-><init>()V

    return-object v0
.end method

.method public static newInstance(Lcom/google/android/gms/maps/GoogleMapOptions;)Lcom/google/android/gms/maps/SupportMapFragment;
    .locals 3
    .param p0, "options"    # Lcom/google/android/gms/maps/GoogleMapOptions;

    .line 2
    new-instance v0, Lcom/google/android/gms/maps/SupportMapFragment;

    .end local p0    # "options":Lcom/google/android/gms/maps/GoogleMapOptions;
    invoke-direct {v0}, Lcom/google/android/gms/maps/SupportMapFragment;-><init>()V

    new-instance v1, Landroid/os/Bundle;

    .line 3
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 4
    const-string v2, "MapOptions"

    invoke-virtual {v1, v2, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/android/gms/maps/SupportMapFragment;->setArguments(Landroid/os/Bundle;)V

    return-object v0
.end method


# virtual methods
.method public getMapAsync(Lcom/google/android/gms/maps/OnMapReadyCallback;)V
    .locals 1
    .param p1, "callback"    # Lcom/google/android/gms/maps/OnMapReadyCallback;

    .line 1
    const-string v0, "getMapAsync must be called on the main thread."

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    .end local p1    # "callback":Lcom/google/android/gms/maps/OnMapReadyCallback;
    invoke-static {v0}, Lcom/google/android/gms/common/internal/Preconditions;->checkMainThread(Ljava/lang/String;)V

    .line 2
    const-string v0, "callback must not be null."

    invoke-static {p1, v0}, Lcom/google/android/gms/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/gms/maps/zzaw;->zzb(Lcom/google/android/gms/maps/OnMapReadyCallback;)V

    return-void
.end method

.method public onActivityCreated(Landroid/os/Bundle;)V
    .locals 1
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 1
    const-class v0, Lcom/google/android/gms/maps/SupportMapFragment;

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    .end local p1    # "savedInstanceState":Landroid/os/Bundle;
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    if-eqz p1, :cond_0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 3
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onActivityCreated(Landroid/os/Bundle;)V

    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 1
    .param p1, "activity"    # Landroid/app/Activity;

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    .end local p1    # "activity":Landroid/app/Activity;
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    .line 2
    invoke-static {v0, p1}, Lcom/google/android/gms/maps/zzaw;->zza(Lcom/google/android/gms/maps/zzaw;Landroid/app/Activity;)V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 1
    invoke-static {}, Landroid/os/StrictMode;->getThreadPolicy()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v0

    .line 2
    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    .end local p1    # "savedInstanceState":Landroid/os/Bundle;
    new-instance v1, Landroid/os/StrictMode$ThreadPolicy$Builder;

    invoke-direct {v1, v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;-><init>(Landroid/os/StrictMode$ThreadPolicy;)V

    invoke-virtual {v1}, Landroid/os/StrictMode$ThreadPolicy$Builder;->permitAll()Landroid/os/StrictMode$ThreadPolicy$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/StrictMode$ThreadPolicy$Builder;->build()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v1

    .line 3
    invoke-static {v1}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 4
    :try_start_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    iget-object v1, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    .line 5
    invoke-virtual {v1, p1}, Lcom/google/android/gms/maps/zzaw;->onCreate(Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    return-void

    .line 5
    :catchall_0
    move-exception p1

    .line 6
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 7
    throw p1
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
    .param p1, "inflater"    # Landroid/view/LayoutInflater;
    .param p2, "container"    # Landroid/view/ViewGroup;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    .end local p1    # "inflater":Landroid/view/LayoutInflater;
    .end local p2    # "container":Landroid/view/ViewGroup;
    .end local p3    # "savedInstanceState":Landroid/os/Bundle;
    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    invoke-virtual {v0, p1, p2, p3}, Lcom/google/android/gms/maps/zzaw;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    move-result-object p1

    .line 2
    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Landroid/view/View;->setClickable(Z)V

    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzaw;->onDestroy()V

    .line 2
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    return-void
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzaw;->onDestroyView()V

    .line 2
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    return-void
.end method

.method public final onEnterAmbient(Landroid/os/Bundle;)V
    .locals 2
    .param p1, "ambientDetails"    # Landroid/os/Bundle;

    .line 1
    const-string/jumbo v0, "onEnterAmbient must be called on the main thread."

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    .end local p1    # "ambientDetails":Landroid/os/Bundle;
    invoke-static {v0}, Lcom/google/android/gms/common/internal/Preconditions;->checkMainThread(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    .line 2
    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzaw;->getDelegate()Lcom/google/android/gms/dynamic/LifecycleDelegate;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzaw;->getDelegate()Lcom/google/android/gms/dynamic/LifecycleDelegate;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/maps/zzav;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/maps/zzav;->zza(Landroid/os/Bundle;)V

    :cond_0
    return-void
.end method

.method public final onExitAmbient()V
    .locals 2

    .line 1
    const-string/jumbo v0, "onExitAmbient must be called on the main thread."

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    invoke-static {v0}, Lcom/google/android/gms/common/internal/Preconditions;->checkMainThread(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    .line 2
    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzaw;->getDelegate()Lcom/google/android/gms/dynamic/LifecycleDelegate;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzaw;->getDelegate()Lcom/google/android/gms/dynamic/LifecycleDelegate;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/maps/zzav;

    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzav;->zzb()V

    :cond_0
    return-void
.end method

.method public onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V
    .locals 3
    .param p1, "activity"    # Landroid/app/Activity;
    .param p2, "attrs"    # Landroid/util/AttributeSet;
    .param p3, "savedInstanceState"    # Landroid/os/Bundle;

    .line 1
    invoke-static {}, Landroid/os/StrictMode;->getThreadPolicy()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v0

    .line 2
    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    .end local p1    # "activity":Landroid/app/Activity;
    .end local p2    # "attrs":Landroid/util/AttributeSet;
    .end local p3    # "savedInstanceState":Landroid/os/Bundle;
    new-instance v1, Landroid/os/StrictMode$ThreadPolicy$Builder;

    invoke-direct {v1, v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;-><init>(Landroid/os/StrictMode$ThreadPolicy;)V

    invoke-virtual {v1}, Landroid/os/StrictMode$ThreadPolicy$Builder;->permitAll()Landroid/os/StrictMode$ThreadPolicy$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/StrictMode$ThreadPolicy$Builder;->build()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v1

    .line 3
    invoke-static {v1}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 4
    :try_start_0
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V

    iget-object v1, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    .line 5
    invoke-static {v1, p1}, Lcom/google/android/gms/maps/zzaw;->zza(Lcom/google/android/gms/maps/zzaw;Landroid/app/Activity;)V

    .line 6
    invoke-static {p1, p2}, Lcom/google/android/gms/maps/GoogleMapOptions;->createFromAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/google/android/gms/maps/GoogleMapOptions;

    move-result-object p2

    new-instance v1, Landroid/os/Bundle;

    .line 7
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v2, "MapOptions"

    .line 8
    invoke-virtual {v1, v2, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    iget-object p2, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    .line 9
    invoke-virtual {p2, p1, v1, p3}, Lcom/google/android/gms/maps/zzaw;->onInflate(Landroid/app/Activity;Landroid/os/Bundle;Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 11
    throw p1
.end method

.method public onLowMemory()V
    .locals 1

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzaw;->onLowMemory()V

    .line 2
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onLowMemory()V

    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzaw;->onPause()V

    .line 2
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    .line 2
    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzaw;->onResume()V

    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1
    .param p1, "outState"    # Landroid/os/Bundle;

    .line 1
    const-class v0, Lcom/google/android/gms/maps/SupportMapFragment;

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    .end local p1    # "outState":Landroid/os/Bundle;
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    if-eqz p1, :cond_0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 3
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    .line 4
    invoke-virtual {v0, p1}, Lcom/google/android/gms/maps/zzaw;->onSaveInstanceState(Landroid/os/Bundle;)V

    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    .line 2
    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzaw;->onStart()V

    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    iget-object v0, p0, Lcom/google/android/gms/maps/SupportMapFragment;->zza:Lcom/google/android/gms/maps/zzaw;

    invoke-virtual {v0}, Lcom/google/android/gms/maps/zzaw;->onStop()V

    .line 2
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    return-void
.end method

.method public setArguments(Landroid/os/Bundle;)V
    .locals 0
    .param p1, "args"    # Landroid/os/Bundle;

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/SupportMapFragment;
    .end local p1    # "args":Landroid/os/Bundle;
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    return-void
.end method
