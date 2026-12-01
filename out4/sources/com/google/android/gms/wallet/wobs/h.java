package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements Parcelable.Creator<UriData> {
    @Override // android.os.Parcelable.Creator
    public final UriData createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c != 3) {
                SafeParcelReader.y(parcel, i);
            } else {
                strG2 = SafeParcelReader.g(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new UriData(strG, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ UriData[] newArray(int i) {
        return new UriData[i];
    }
}
