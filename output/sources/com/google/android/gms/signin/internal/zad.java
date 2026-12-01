package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.zab;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class zad extends zab implements zae {
    public zad() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int i12, Parcel parcel, Parcel parcel2, int i13) throws RemoteException {
        switch (i12) {
            case 3:
                mi1.a.b(parcel);
                break;
            case 4:
                mi1.a.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                mi1.a.b(parcel);
                break;
            case 7:
                mi1.a.b(parcel);
                break;
            case 8:
                zak zakVar = (zak) mi1.a.a(parcel, zak.CREATOR);
                mi1.a.b(parcel);
                zab(zakVar);
                break;
            case 9:
                mi1.a.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
