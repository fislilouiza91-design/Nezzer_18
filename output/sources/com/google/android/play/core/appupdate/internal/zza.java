package com.google.android.play.core.appupdate.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class zza implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f46170a;

    public zza(IBinder iBinder, String str) {
        this.f46170a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f46170a;
    }

    public final Parcel zza() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
        return parcelObtain;
    }

    public final void zzb(int i12, Parcel parcel) throws RemoteException {
        try {
            this.f46170a.transact(i12, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
