package com.google.android.gms.internal.wallet;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.FullWallet;
import com.google.android.gms.wallet.MaskedWallet;
import com.google.android.gms.wallet.PaymentData;
import com.google.android.gms.wallet.zzak;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class zzy extends zza implements zzv {
    public zzy() {
        super("com.google.android.gms.wallet.internal.IWalletServiceCallbacks");
    }

    @Override // com.google.android.gms.internal.wallet.zza
    public final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                zza(parcel.readInt(), (MaskedWallet) b.a(parcel, MaskedWallet.CREATOR), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 2:
                zza(parcel.readInt(), (FullWallet) b.a(parcel, FullWallet.CREATOR), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 3:
                int i3 = parcel.readInt();
                int i4 = b.a;
                zza(i3, parcel.readInt() != 0, (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 4:
                zza(parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 5:
            default:
                return false;
            case 6:
                int i5 = parcel.readInt();
                int i6 = b.a;
                zzb(i5, parcel.readInt() != 0, (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 7:
                zza((Status) b.a(parcel, Status.CREATOR), (zzl) b.a(parcel, zzl.CREATOR), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 8:
                zza((Status) b.a(parcel, Status.CREATOR), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 9:
                zza((Status) b.a(parcel, Status.CREATOR), parcel.readInt() != 0, (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 10:
                zza((Status) b.a(parcel, Status.CREATOR), (zzn) b.a(parcel, zzn.CREATOR), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 11:
                zzb((Status) b.a(parcel, Status.CREATOR), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 12:
                zza((Status) b.a(parcel, Status.CREATOR), (zzak) b.a(parcel, zzak.CREATOR), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 13:
                zzc((Status) b.a(parcel, Status.CREATOR), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 14:
                zza((Status) b.a(parcel, Status.CREATOR), (PaymentData) b.a(parcel, PaymentData.CREATOR), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 15:
                zza((Status) b.a(parcel, Status.CREATOR), (zzr) b.a(parcel, zzr.CREATOR), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
            case 16:
                zza((Status) b.a(parcel, Status.CREATOR), (zzp) b.a(parcel, zzp.CREATOR), (Bundle) b.a(parcel, Bundle.CREATOR));
                return true;
        }
    }
}
