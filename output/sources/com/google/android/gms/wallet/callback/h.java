package com.google.android.gms.wallet.callback;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements Parcelable.Creator<CallbackOutput> {
    @Override // android.os.Parcelable.Creator
    public final CallbackOutput createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        int iT = 0;
        byte[] bArrC = null;
        String strG = null;
        int iT2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                iT = SafeParcelReader.t(parcel, i12);
            } else if (c12 == 2) {
                iT2 = SafeParcelReader.t(parcel, i12);
            } else if (c12 == 3) {
                bArrC = SafeParcelReader.c(parcel, i12);
            } else if (c12 != 4) {
                SafeParcelReader.y(parcel, i12);
            } else {
                strG = SafeParcelReader.g(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new CallbackOutput(iT, iT2, bArrC, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CallbackOutput[] newArray(int i12) {
        return new CallbackOutput[i12];
    }
}
