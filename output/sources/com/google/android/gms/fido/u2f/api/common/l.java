package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        byte[] bArrC = null;
        String strG = null;
        byte[] bArrC2 = null;
        byte[] bArrC3 = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                bArrC = SafeParcelReader.c(parcel, i12);
            } else if (c12 == 3) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 == 4) {
                bArrC2 = SafeParcelReader.c(parcel, i12);
            } else if (c12 != 5) {
                SafeParcelReader.y(parcel, i12);
            } else {
                bArrC3 = SafeParcelReader.c(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new SignResponseData(bArrC, strG, bArrC2, bArrC3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new SignResponseData[i12];
    }
}
