package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements Parcelable.Creator<CardInfo> {
    @Override // android.os.Parcelable.Creator
    public final CardInfo createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        UserAddress userAddress = null;
        int iT = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c == 2) {
                strG2 = SafeParcelReader.g(parcel, i);
            } else if (c == 3) {
                strG3 = SafeParcelReader.g(parcel, i);
            } else if (c == 4) {
                iT = SafeParcelReader.t(parcel, i);
            } else if (c != 5) {
                SafeParcelReader.y(parcel, i);
            } else {
                userAddress = (UserAddress) SafeParcelReader.f(parcel, i, UserAddress.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new CardInfo(strG, strG2, strG3, iT, userAddress);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CardInfo[] newArray(int i) {
        return new CardInfo[i];
    }
}
