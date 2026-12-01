package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements Parcelable.Creator<InstrumentInfo> {
    @Override // android.os.Parcelable.Creator
    public final InstrumentInfo createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        int iT = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c == 3) {
                strG2 = SafeParcelReader.g(parcel, i);
            } else if (c != 4) {
                SafeParcelReader.y(parcel, i);
            } else {
                iT = SafeParcelReader.t(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new InstrumentInfo(strG, strG2, iT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ InstrumentInfo[] newArray(int i) {
        return new InstrumentInfo[i];
    }
}
