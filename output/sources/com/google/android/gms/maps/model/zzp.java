package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzp implements Parcelable.Creator<StreetViewPanoramaOrientation> {
    @Override // android.os.Parcelable.Creator
    public final StreetViewPanoramaOrientation createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        float fQ = 0.0f;
        float fQ2 = 0.0f;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                fQ = SafeParcelReader.q(parcel, i12);
            } else if (c12 != 3) {
                SafeParcelReader.y(parcel, i12);
            } else {
                fQ2 = SafeParcelReader.q(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new StreetViewPanoramaOrientation(fQ, fQ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StreetViewPanoramaOrientation[] newArray(int i12) {
        return new StreetViewPanoramaOrientation[i12];
    }
}
