package com.google.android.gms.internal.maps;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@19.1.0 */
/* JADX INFO: loaded from: classes9.dex */
final class zzbi extends zzbe {
    private final zzbk zza;

    zzbi(zzbk zzbkVar, int i) {
        super(zzbkVar.size(), i);
        this.zza = zzbkVar;
    }

    @Override // com.google.android.gms.internal.maps.zzbe
    protected final Object zza(int i) {
        return this.zza.get(i);
    }
}
