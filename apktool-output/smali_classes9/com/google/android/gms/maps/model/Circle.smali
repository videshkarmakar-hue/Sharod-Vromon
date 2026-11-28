.class public final Lcom/google/android/gms/maps/model/Circle;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-maps@@19.1.0"


# instance fields
.field private final zza:Lcom/google/android/gms/internal/maps/zzn;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/maps/zzn;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/google/android/gms/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/internal/maps/zzn;

    iput-object p1, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/google/android/gms/maps/model/Circle;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    check-cast p1, Lcom/google/android/gms/maps/model/Circle;

    iget-object p1, p1, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/maps/zzn;->zzy(Lcom/google/android/gms/internal/maps/zzn;)Z

    move-result p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return p1

    .line 1
    :catch_0
    move-exception p1

    new-instance v0, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v0, p1}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v0
.end method

.method public getCenter()Lcom/google/android/gms/maps/model/LatLng;
    .locals 2

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzk()Lcom/google/android/gms/maps/model/LatLng;

    move-result-object v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return-object v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public getFillColor()I
    .locals 2

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzg()I

    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public getId()Ljava/lang/String;
    .locals 2

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzl()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return-object v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public getRadius()D
    .locals 2

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzd()D

    move-result-wide v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return-wide v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public getStrokeColor()I
    .locals 2

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzh()I

    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public getStrokePattern()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/android/gms/maps/model/PatternItem;",
            ">;"
        }
    .end annotation

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzm()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lcom/google/android/gms/maps/model/PatternItem;->zza(Ljava/util/List;)Ljava/util/List;

    move-result-object v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return-object v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public getStrokeWidth()F
    .locals 2

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zze()F

    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public getTag()Ljava/lang/Object;
    .locals 2

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzj()Lcom/google/android/gms/dynamic/IObjectWrapper;

    move-result-object v0

    invoke-static {v0}, Lcom/google/android/gms/dynamic/ObjectWrapper;->unwrap(Lcom/google/android/gms/dynamic/IObjectWrapper;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return-object v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public getZIndex()F
    .locals 2

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzf()F

    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzi()I

    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public isClickable()Z
    .locals 2

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzz()Z

    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public isVisible()Z
    .locals 2

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzA()Z

    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    return v0

    .line 1
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 2
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public remove()V
    .locals 2

    .line 2
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    .line 1
    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzn;->zzn()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 2
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public setCenter(Lcom/google/android/gms/maps/model/LatLng;)V
    .locals 1
    .param p1, "center"    # Lcom/google/android/gms/maps/model/LatLng;

    .line 3
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    .end local p1    # "center":Lcom/google/android/gms/maps/model/LatLng;
    :try_start_0
    const-string v0, "center must not be null."

    .line 1
    invoke-static {p1, v0}, Lcom/google/android/gms/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    .line 2
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/maps/zzn;->zzo(Lcom/google/android/gms/maps/model/LatLng;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 3
    :catch_0
    move-exception p1

    new-instance v0, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    invoke-direct {v0, p1}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v0
.end method

.method public setClickable(Z)V
    .locals 1
    .param p1, "clickable"    # Z

    .line 2
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    .end local p1    # "clickable":Z
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    .line 1
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/maps/zzn;->zzp(Z)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 2
    :catch_0
    move-exception p1

    new-instance v0, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    invoke-direct {v0, p1}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v0
.end method

.method public setFillColor(I)V
    .locals 1
    .param p1, "color"    # I

    .line 2
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    .end local p1    # "color":I
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    .line 1
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/maps/zzn;->zzq(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 2
    :catch_0
    move-exception p1

    new-instance v0, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    invoke-direct {v0, p1}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v0
.end method

.method public setRadius(D)V
    .locals 1
    .param p1, "radius"    # D

    .line 2
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    .end local p1    # "radius":D
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    .line 1
    invoke-interface {v0, p1, p2}, Lcom/google/android/gms/internal/maps/zzn;->zzr(D)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 2
    :catch_0
    move-exception p1

    new-instance p2, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    invoke-direct {p2, p1}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw p2
.end method

.method public setStrokeColor(I)V
    .locals 1
    .param p1, "color"    # I

    .line 2
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    .end local p1    # "color":I
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    .line 1
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/maps/zzn;->zzs(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 2
    :catch_0
    move-exception p1

    new-instance v0, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    invoke-direct {v0, p1}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v0
.end method

.method public setStrokePattern(Ljava/util/List;)V
    .locals 1
    .param p1, "pattern"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/gms/maps/model/PatternItem;",
            ">;)V"
        }
    .end annotation

    .line 2
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    .end local p1    # "pattern":Ljava/util/List;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    .line 1
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/maps/zzn;->zzt(Ljava/util/List;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 2
    :catch_0
    move-exception p1

    new-instance v0, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    invoke-direct {v0, p1}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v0
.end method

.method public setStrokeWidth(F)V
    .locals 1
    .param p1, "width"    # F

    .line 2
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    .end local p1    # "width":F
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    .line 1
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/maps/zzn;->zzu(F)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 2
    :catch_0
    move-exception p1

    new-instance v0, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    invoke-direct {v0, p1}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v0
.end method

.method public setTag(Ljava/lang/Object;)V
    .locals 1
    .param p1, "tag"    # Ljava/lang/Object;

    .line 2
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    .end local p1    # "tag":Ljava/lang/Object;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/dynamic/ObjectWrapper;->wrap(Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/maps/zzn;->zzv(Lcom/google/android/gms/dynamic/IObjectWrapper;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 2
    :catch_0
    move-exception p1

    new-instance v0, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    invoke-direct {v0, p1}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v0
.end method

.method public setVisible(Z)V
    .locals 1
    .param p1, "visible"    # Z

    .line 2
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    .end local p1    # "visible":Z
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    .line 1
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/maps/zzn;->zzw(Z)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 2
    :catch_0
    move-exception p1

    new-instance v0, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    invoke-direct {v0, p1}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v0
.end method

.method public setZIndex(F)V
    .locals 1
    .param p1, "zIndex"    # F

    .line 2
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/Circle;
    .end local p1    # "zIndex":F
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/Circle;->zza:Lcom/google/android/gms/internal/maps/zzn;

    .line 1
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/maps/zzn;->zzx(F)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 2
    :catch_0
    move-exception p1

    new-instance v0, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    invoke-direct {v0, p1}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v0
.end method
