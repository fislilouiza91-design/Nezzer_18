package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class zba implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f43597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43598b;

    public zba(IBinder iBinder, String str) {
        this.f43597a = iBinder;
        this.f43598b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f43597a;
    }

    public final Parcel zba() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f43598b);
        return parcelObtain;
    }

    public final void zbb(int i12, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f43597a.transact(i12, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
