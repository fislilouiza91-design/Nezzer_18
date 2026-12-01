package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.auth.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class zza extends com.google.android.gms.internal.auth.zzb implements zzb {
    public zza() {
        super("com.google.android.gms.auth.account.IWorkAccountCallback");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    public final boolean zza(int i12, Parcel parcel, Parcel parcel2, int i13) throws RemoteException {
        if (i12 != 1) {
            if (i12 != 2) {
                return false;
            }
            int i14 = r.f43704a;
            int i15 = parcel.readInt();
            r.b(parcel);
            zzc(i15 != 0);
        } else {
            Account account = (Account) r.a(parcel, Account.CREATOR);
            r.b(parcel);
            zzb(account);
        }
        return true;
    }
}
