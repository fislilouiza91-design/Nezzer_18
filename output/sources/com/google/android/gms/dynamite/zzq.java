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
public final class zzq extends zza implements IInterface {
    public zzq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int zze() throws RemoteException {
        Parcel parcelZzB = zzB(6, zza());
        int i12 = parcelZzB.readInt();
        parcelZzB.recycle();
        return i12;
    }

    public final int zzf(IObjectWrapper iObjectWrapper, String str, boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        f.d(parcelZza, iObjectWrapper);
        parcelZza.writeString(str);
        parcelZza.writeInt(z12 ? 1 : 0);
        Parcel parcelZzB = zzB(3, parcelZza);
        int i12 = parcelZzB.readInt();
        parcelZzB.recycle();
        return i12;
    }

    public final int zzg(IObjectWrapper iObjectWrapper, String str, boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        f.d(parcelZza, iObjectWrapper);
        parcelZza.writeString(str);
        parcelZza.writeInt(z12 ? 1 : 0);
        Parcel parcelZzB = zzB(5, parcelZza);
        int i12 = parcelZzB.readInt();
        parcelZzB.recycle();
        return i12;
    }

    public final IObjectWrapper zzh(IObjectWrapper iObjectWrapper, String str, int i12) throws RemoteException {
        Parcel parcelZza = zza();
        f.d(parcelZza, iObjectWrapper);
        parcelZza.writeString(str);
        parcelZza.writeInt(i12);
        return t.a(zzB(2, parcelZza));
    }

    public final IObjectWrapper zzi(IObjectWrapper iObjectWrapper, String str, int i12, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelZza = zza();
        f.d(parcelZza, iObjectWrapper);
        parcelZza.writeString(str);
        parcelZza.writeInt(i12);
        f.d(parcelZza, iObjectWrapper2);
        return t.a(zzB(8, parcelZza));
    }

    public final IObjectWrapper zzj(IObjectWrapper iObjectWrapper, String str, int i12) throws RemoteException {
        Parcel parcelZza = zza();
        f.d(parcelZza, iObjectWrapper);
        parcelZza.writeString(str);
        parcelZza.writeInt(i12);
        return t.a(zzB(4, parcelZza));
    }

    public final IObjectWrapper zzk(IObjectWrapper iObjectWrapper, String str, boolean z12, long j12) throws RemoteException {
        Parcel parcelZza = zza();
        f.d(parcelZza, iObjectWrapper);
        parcelZza.writeString(str);
        parcelZza.writeInt(z12 ? 1 : 0);
        parcelZza.writeLong(j12);
        return t.a(zzB(7, parcelZza));
    }
}
