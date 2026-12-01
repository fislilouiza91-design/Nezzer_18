package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements Parcelable.Creator<WalletObjectMessage> {
    @Override // android.os.Parcelable.Creator
    public final WalletObjectMessage createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        TimeInterval timeInterval = null;
        UriData uriData = null;
        UriData uriData2 = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 == 3) {
                strG2 = SafeParcelReader.g(parcel, i12);
            } else if (c12 == 4) {
                timeInterval = (TimeInterval) SafeParcelReader.f(parcel, i12, TimeInterval.CREATOR);
            } else if (c12 == 5) {
                uriData = (UriData) SafeParcelReader.f(parcel, i12, UriData.CREATOR);
            } else if (c12 != 6) {
                SafeParcelReader.y(parcel, i12);
            } else {
                uriData2 = (UriData) SafeParcelReader.f(parcel, i12, UriData.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new WalletObjectMessage(strG, strG2, timeInterval, uriData, uriData2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ WalletObjectMessage[] newArray(int i12) {
        return new WalletObjectMessage[i12];
    }
}
