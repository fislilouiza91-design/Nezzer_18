package com.google.android.gms.internal.fido;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class zza implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f43836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43837b;

    public zza(IBinder iBinder, String str) {
        this.f43836a = iBinder;
        this.f43837b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f43836a;
    }

    public final Parcel zza() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f43837b);
        return parcelObtain;
    }

    public final void zzb(int i12, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f43836a.transact(i12, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
