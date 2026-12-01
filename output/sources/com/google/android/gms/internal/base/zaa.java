package com.google.android.gms.internal.base;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class zaa implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f43771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43772b;

    public zaa(IBinder iBinder, String str) {
        this.f43771a = iBinder;
        this.f43772b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f43771a;
    }

    public final Parcel zaa() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f43772b);
        return parcelObtain;
    }

    public final Parcel zab(int i12, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f43771a.transact(2, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e12) {
                parcelObtain.recycle();
                throw e12;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }

    public final void zac(int i12, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f43771a.transact(i12, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    public final void zad(int i12, Parcel parcel) throws RemoteException {
        try {
            this.f43771a.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
