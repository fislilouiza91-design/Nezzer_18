package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        Account account = null;
        int iT = 0;
        int iT2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iT = SafeParcelReader.t(parcel, i);
            } else if (c == 2) {
                iT2 = SafeParcelReader.t(parcel, i);
            } else if (c == 3) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c != 4) {
                SafeParcelReader.y(parcel, i);
            } else {
                account = (Account) SafeParcelReader.f(parcel, i, Account.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new AccountChangeEventsRequest(iT, iT2, strG, account);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new AccountChangeEventsRequest[i];
    }
}
