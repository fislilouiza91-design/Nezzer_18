package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zze implements Parcelable.Creator<LatLngBounds> {
    @Override // android.os.Parcelable.Creator
    public final LatLngBounds createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        LatLng latLng = null;
        LatLng latLng2 = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                latLng = (LatLng) SafeParcelReader.f(parcel, i12, LatLng.CREATOR);
            } else if (c12 != 3) {
                SafeParcelReader.y(parcel, i12);
            } else {
                latLng2 = (LatLng) SafeParcelReader.f(parcel, i12, LatLng.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new LatLngBounds(latLng, latLng2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LatLngBounds[] newArray(int i12) {
        return new LatLngBounds[i12];
    }
}
