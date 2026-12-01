package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zzb;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class zzac extends zzb implements IGmsCallbacks {
    public zzac() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean zza(int i12, Parcel parcel, Parcel parcel2, int i13) throws RemoteException {
        if (i12 == 1) {
            int i14 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) com.google.android.gms.internal.common.f.a(parcel, Bundle.CREATOR);
            com.google.android.gms.internal.common.f.b(parcel);
            onPostInitComplete(i14, strongBinder, bundle);
        } else if (i12 == 2) {
            int i15 = parcel.readInt();
            Bundle bundle2 = (Bundle) com.google.android.gms.internal.common.f.a(parcel, Bundle.CREATOR);
            com.google.android.gms.internal.common.f.b(parcel);
            zzb(i15, bundle2);
        } else {
            if (i12 != 3) {
                return false;
            }
            int i16 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzk zzkVar = (zzk) com.google.android.gms.internal.common.f.a(parcel, zzk.CREATOR);
            com.google.android.gms.internal.common.f.b(parcel);
            zzc(i16, strongBinder2, zzkVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
