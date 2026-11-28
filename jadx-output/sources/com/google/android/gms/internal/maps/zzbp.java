package com.google.android.gms.internal.maps;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@19.1.0 */
/* JADX INFO: loaded from: classes9.dex */
final class zzbp extends zzbz {
    private final Object zza;
    private boolean zzb;

    zzbp(Object obj) {
        this.zza = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.zzb;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zzb) {
            throw new NoSuchElementException();
        }
        this.zzb = true;
        return this.zza;
    }
}
