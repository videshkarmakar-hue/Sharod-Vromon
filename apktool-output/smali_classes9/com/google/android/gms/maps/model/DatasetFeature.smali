.class public final Lcom/google/android/gms/maps/model/DatasetFeature;
.super Lcom/google/android/gms/maps/model/Feature;
.source "com.google.android.gms:play-services-maps@@19.1.0"


# instance fields
.field private final zza:Lcom/google/android/gms/internal/maps/zzr;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/maps/zzr;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/gms/maps/model/Feature;-><init>(Lcom/google/android/gms/internal/maps/zzr;)V

    iput-object p1, p0, Lcom/google/android/gms/maps/model/DatasetFeature;->zza:Lcom/google/android/gms/internal/maps/zzr;

    return-void
.end method


# virtual methods
.method public getDatasetAttributes()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/DatasetFeature;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/DatasetFeature;->zza:Lcom/google/android/gms/internal/maps/zzr;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzr;->zzh()Ljava/util/Map;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-static {v0}, Lcom/google/android/gms/internal/maps/zzbn;->zzc(Ljava/lang/Iterable;)Lcom/google/android/gms/internal/maps/zzbn;

    move-result-object v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 3
    return-object v0

    .line 2
    :catch_0
    move-exception v0

    new-instance v1, Lcom/google/android/gms/maps/model/RuntimeRemoteException;

    .line 3
    invoke-direct {v1, v0}, Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V

    throw v1
.end method

.method public getDatasetId()Ljava/lang/String;
    .locals 2

    .line 1
    nop

    .end local p0    # "this":Lcom/google/android/gms/maps/model/DatasetFeature;
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/maps/model/DatasetFeature;->zza:Lcom/google/android/gms/internal/maps/zzr;

    invoke-interface {v0}, Lcom/google/android/gms/internal/maps/zzr;->zze()Ljava/lang/String;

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
