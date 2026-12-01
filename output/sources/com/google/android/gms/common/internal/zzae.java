package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.zzo;
import com.google.android.gms.common.zzq;
import com.google.android.gms.common.zzs;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzae extends zza implements zzag {
    public zzae(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final zzq zze(zzo zzoVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.common.f.c(parcelZza, zzoVar);
        Parcel parcelZzB = zzB(6, parcelZza);
        zzq zzqVar = (zzq) com.google.android.gms.internal.common.f.a(parcelZzB, zzq.CREATOR);
        parcelZzB.recycle();
        return zzqVar;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final zzq zzf(zzo zzoVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.common.f.c(parcelZza, zzoVar);
        Parcel parcelZzB = zzB(8, parcelZza);
        zzq zzqVar = (zzq) com.google.android.gms.internal.common.f.a(parcelZzB, zzq.CREATOR);
        parcelZzB.recycle();
        return zzqVar;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final boolean zzg() throws RemoteException {
        Parcel parcelZzB = zzB(9, zza());
        boolean zE = com.google.android.gms.internal.common.f.e(parcelZzB);
        parcelZzB.recycle();
        return zE;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final boolean zzh(zzs zzsVar, IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.common.f.c(parcelZza, zzsVar);
        com.google.android.gms.internal.common.f.d(parcelZza, iObjectWrapper);
        Parcel parcelZzB = zzB(5, parcelZza);
        boolean zE = com.google.android.gms.internal.common.f.e(parcelZzB);
        parcelZzB.recycle();
        return zE;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final boolean zzi() throws RemoteException {
        Parcel parcelZzB = zzB(7, zza());
        boolean zE = com.google.android.gms.internal.common.f.e(parcelZzB);
        parcelZzB.recycle();
        return zE;
    }
}
