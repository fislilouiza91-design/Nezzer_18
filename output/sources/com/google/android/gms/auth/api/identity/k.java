package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        byte[] bArrC = null;
        String strG = null;
        boolean zM = false;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                zM = SafeParcelReader.m(parcel, i12);
            } else if (c12 == 2) {
                bArrC = SafeParcelReader.c(parcel, i12);
            } else if (c12 != 3) {
                SafeParcelReader.y(parcel, i12);
            } else {
                strG = SafeParcelReader.g(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new BeginSignInRequest.PasskeysRequestOptions(zM, bArrC, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new BeginSignInRequest.PasskeysRequestOptions[i12];
    }
}
