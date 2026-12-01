package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.aliexpress.android.moduleaisku.ui.t;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.f;
import com.google.android.gms.internal.common.zza;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzr extends zza implements IInterface {
    public zzr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final IObjectWrapper zze(IObjectWrapper iObjectWrapper, String str, int i12, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelZza = zza();
        f.d(parcelZza, iObjectWrapper);
        parcelZza.writeString(str);
        parcelZza.writeInt(i12);
        f.d(parcelZza, iObjectWrapper2);
        return t.a(zzB(2, parcelZza));
    }

    public final IObjectWrapper zzf(IObjectWrapper iObjectWrapper, String str, int i12, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelZza = zza();
        f.d(parcelZza, iObjectWrapper);
        parcelZza.writeString(str);
        parcelZza.writeInt(i12);
        f.d(parcelZza, iObjectWrapper2);
        return t.a(zzB(3, parcelZza));
    }
}
