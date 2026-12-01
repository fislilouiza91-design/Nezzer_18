package com.google.android.gms.internal.fido;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class zzf extends zzb implements zzg {
    public zzf() {
        super("com.google.android.gms.fido.fido2.api.ICredentialListCallback");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            ArrayList arrayList = parcel.readArrayList(s.a);
            s.b(parcel);
            zzb(arrayList);
        } else {
            if (i != 2) {
                return false;
            }
            Status status = (Status) s.a(parcel, Status.CREATOR);
            s.b(parcel);
            zzc(status);
        }
        parcel2.writeNoException();
        return true;
    }
}
