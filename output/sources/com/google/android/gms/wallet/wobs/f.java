package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Parcelable.Creator<TextModuleData> {
    @Override // android.os.Parcelable.Creator
    public final TextModuleData createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 != 3) {
                SafeParcelReader.y(parcel, i12);
            } else {
                strG2 = SafeParcelReader.g(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new TextModuleData(strG, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ TextModuleData[] newArray(int i12) {
        return new TextModuleData[i12];
    }
}
