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
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 == 2) {
                strG2 = SafeParcelReader.g(parcel, i12);
            } else if (c12 == 3) {
                strG3 = SafeParcelReader.g(parcel, i12);
            } else if (c12 == 4) {
                iT = SafeParcelReader.t(parcel, i12);
            } else if (c12 != 5) {
                SafeParcelReader.y(parcel, i12);
            } else {
                userAddress = (UserAddress) SafeParcelReader.f(parcel, i12, UserAddress.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new CardInfo(strG, strG2, strG3, iT, userAddress);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CardInfo[] newArray(int i12) {
        return new CardInfo[i12];
    }
}
