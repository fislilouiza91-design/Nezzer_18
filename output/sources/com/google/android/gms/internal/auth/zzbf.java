package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.proxy.ProxyResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class zzbf extends zzb implements zzbg {
    public zzbf() {
        super("com.google.android.gms.auth.api.internal.IAuthCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    public final boolean zza(int i12, Parcel parcel, Parcel parcel2, int i13) throws RemoteException {
        if (i12 == 1) {
            ProxyResponse proxyResponse = (ProxyResponse) r.a(parcel, ProxyResponse.CREATOR);
            r.b(parcel);
            zzb(proxyResponse);
        } else {
            if (i12 != 2) {
                return false;
            }
            String string = parcel.readString();
            r.b(parcel);
            zzc(string);
        }
        parcel2.writeNoException();
        return true;
    }
}
