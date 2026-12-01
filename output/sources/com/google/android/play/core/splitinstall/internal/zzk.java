package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class zzk implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f46316a;

    public zzk(IBinder iBinder, String str) {
        this.f46316a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f46316a;
    }

    public final Parcel zza() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
        return parcelObtain;
    }

    public final void zzb(int i12, Parcel parcel) throws RemoteException {
        try {
            this.f46316a.transact(i12, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
