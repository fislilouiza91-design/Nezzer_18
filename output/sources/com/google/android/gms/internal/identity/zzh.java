package com.google.android.gms.internal.identity;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.identity.intents.UserAddressRequest;
import oi1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzh extends zza implements IInterface {
    public zzh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.identity.intents.internal.IAddressService");
    }

    public final void zzc(zzg zzgVar, UserAddressRequest userAddressRequest, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        int i12 = a.f64344a;
        if (zzgVar == null) {
            parcelZza.writeStrongBinder(null);
        } else {
            parcelZza.writeStrongBinder(zzgVar.asBinder());
        }
        if (userAddressRequest == null) {
            parcelZza.writeInt(0);
        } else {
            parcelZza.writeInt(1);
            userAddressRequest.writeToParcel(parcelZza, 0);
        }
        if (bundle == null) {
            parcelZza.writeInt(0);
        } else {
            parcelZza.writeInt(1);
            bundle.writeToParcel(parcelZza, 0);
        }
        zzb(2, parcelZza);
    }
}
