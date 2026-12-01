package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        ArrayList arrayListK = null;
        Account account = null;
        String strG = null;
        String strG2 = null;
        ArrayList arrayListK2 = null;
        String strG3 = null;
        int iT = 0;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 2:
                    arrayListK = SafeParcelReader.k(parcel, i, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) SafeParcelReader.f(parcel, i, Account.CREATOR);
                    break;
                case 4:
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case 5:
                    zM2 = SafeParcelReader.m(parcel, i);
                    break;
                case 6:
                    zM3 = SafeParcelReader.m(parcel, i);
                    break;
                case 7:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case '\b':
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case '\t':
                    arrayListK2 = SafeParcelReader.k(parcel, i, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case '\n':
                    strG3 = SafeParcelReader.g(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new GoogleSignInOptions(iT, arrayListK, account, zM, zM2, zM3, strG, strG2, arrayListK2, strG3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInOptions[i];
    }
}
