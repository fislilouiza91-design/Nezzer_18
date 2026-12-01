package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzp implements Parcelable.Creator<StreetViewPanoramaOrientation> {
    @Override // android.os.Parcelable.Creator
    public final StreetViewPanoramaOrientation createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        float fQ = BitmapDescriptorFactory.HUE_RED;
        float fQ2 = BitmapDescriptorFactory.HUE_RED;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                fQ = SafeParcelReader.q(parcel, i);
            } else if (c != 3) {
                SafeParcelReader.y(parcel, i);
            } else {
                fQ2 = SafeParcelReader.q(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new StreetViewPanoramaOrientation(fQ, fQ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StreetViewPanoramaOrientation[] newArray(int i) {
        return new StreetViewPanoramaOrientation[i];
    }
}
