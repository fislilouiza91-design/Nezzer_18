package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        ArrayList arrayListK = null;
        String strG = null;
        Account account = null;
        String strG2 = null;
        String strG3 = null;
        Bundle bundleB = null;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        boolean zM4 = false;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    arrayListK = SafeParcelReader.k(parcel, i, Scope.CREATOR);
                    break;
                case 2:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 3:
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case 4:
                    zM2 = SafeParcelReader.m(parcel, i);
                    break;
                case 5:
                    account = (Account) SafeParcelReader.f(parcel, i, Account.CREATOR);
                    break;
                case 6:
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case 7:
                    strG3 = SafeParcelReader.g(parcel, i);
                    break;
                case '\b':
                    zM3 = SafeParcelReader.m(parcel, i);
                    break;
                case '\t':
                    bundleB = SafeParcelReader.b(parcel, i);
                    break;
                case '\n':
                    zM4 = SafeParcelReader.m(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new AuthorizationRequest(arrayListK, strG, zM, zM2, account, strG2, strG3, zM3, bundleB, zM4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new AuthorizationRequest[i];
    }
}
