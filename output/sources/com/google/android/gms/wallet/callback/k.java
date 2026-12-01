package com.google.android.gms.wallet.callback;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements Parcelable.Creator<PaymentDataRequestUpdate> {
    @Override // android.os.Parcelable.Creator
    public final PaymentDataRequestUpdate createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        Bundle bundleB = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 != 2) {
                SafeParcelReader.y(parcel, i12);
            } else {
                bundleB = SafeParcelReader.b(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new PaymentDataRequestUpdate(strG, bundleB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PaymentDataRequestUpdate[] newArray(int i12) {
        return new PaymentDataRequestUpdate[i12];
    }
}
