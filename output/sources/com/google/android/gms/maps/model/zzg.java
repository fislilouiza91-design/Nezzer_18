package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzg implements Parcelable.Creator<MapStyleOptions> {
    @Override // android.os.Parcelable.Creator
    public final MapStyleOptions createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            if (((char) i12) != 2) {
                SafeParcelReader.y(parcel, i12);
            } else {
                strG = SafeParcelReader.g(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new MapStyleOptions(strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MapStyleOptions[] newArray(int i12) {
        return new MapStyleOptions[i12];
    }
}
