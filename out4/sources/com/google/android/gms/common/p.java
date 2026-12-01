package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        long jV = -1;
        int iT = 0;
        String strG = null;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c == 2) {
                iT = SafeParcelReader.t(parcel, i);
            } else if (c != 3) {
                SafeParcelReader.y(parcel, i);
            } else {
                jV = SafeParcelReader.v(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new Feature(strG, iT, jV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new Feature[i];
    }
}
