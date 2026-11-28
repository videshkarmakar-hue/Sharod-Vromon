package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@19.1.0 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class zzh extends com.google.android.gms.internal.maps.zzb implements zzi {
    public zzh() {
        super("com.google.android.gms.maps.internal.IInfoWindowAdapter");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                com.google.android.gms.internal.maps.zzaj zzajVarZzb = com.google.android.gms.internal.maps.zzai.zzb(parcel.readStrongBinder());
                com.google.android.gms.internal.maps.zzc.zzd(parcel);
                IObjectWrapper iObjectWrapperZzc = zzc(zzajVarZzb);
                parcel2.writeNoException();
                com.google.android.gms.internal.maps.zzc.zzg(parcel2, iObjectWrapperZzc);
                return true;
            case 2:
                com.google.android.gms.internal.maps.zzaj zzajVarZzb2 = com.google.android.gms.internal.maps.zzai.zzb(parcel.readStrongBinder());
                com.google.android.gms.internal.maps.zzc.zzd(parcel);
                IObjectWrapper iObjectWrapperZzb = zzb(zzajVarZzb2);
                parcel2.writeNoException();
                com.google.android.gms.internal.maps.zzc.zzg(parcel2, iObjectWrapperZzb);
                return true;
            default:
                return false;
        }
    }
}
