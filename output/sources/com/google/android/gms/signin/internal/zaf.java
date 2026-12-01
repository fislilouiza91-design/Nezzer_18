package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.IAccountAccessor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zaf extends com.google.android.gms.internal.base.zaa implements IInterface {
    public zaf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void zae(int i12) throws RemoteException {
        Parcel parcelZaa = zaa();
        parcelZaa.writeInt(i12);
        zac(7, parcelZaa);
    }

    public final void zaf(IAccountAccessor iAccountAccessor, int i12, boolean z12) throws RemoteException {
        Parcel parcelZaa = zaa();
        mi1.a.d(parcelZaa, iAccountAccessor);
        parcelZaa.writeInt(i12);
        parcelZaa.writeInt(z12 ? 1 : 0);
        zac(9, parcelZaa);
    }

    public final void zag(zai zaiVar, zae zaeVar) throws RemoteException {
        Parcel parcelZaa = zaa();
        mi1.a.c(parcelZaa, zaiVar);
        mi1.a.d(parcelZaa, zaeVar);
        zac(12, parcelZaa);
    }
}
