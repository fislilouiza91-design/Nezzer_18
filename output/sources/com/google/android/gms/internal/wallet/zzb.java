package com.google.android.gms.internal.wallet;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class zzb implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f43847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43848b;

    public zzb(IBinder iBinder, String str) {
        this.f43847a = iBinder;
        this.f43848b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f43847a;
    }

    public final Parcel obtainAndWriteInterfaceToken() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f43848b);
        return parcelObtain;
    }

    public final void zza(int i12, Parcel parcel) throws RemoteException {
        try {
            this.f43847a.transact(i12, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
