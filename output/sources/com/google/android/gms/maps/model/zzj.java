package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzj implements Parcelable.Creator<PointOfInterest> {
    @Override // android.os.Parcelable.Creator
    public final PointOfInterest createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        LatLng latLng = null;
        String strG = null;
        String strG2 = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                latLng = (LatLng) SafeParcelReader.f(parcel, i12, LatLng.CREATOR);
            } else if (c12 == 3) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 != 4) {
                SafeParcelReader.y(parcel, i12);
            } else {
                strG2 = SafeParcelReader.g(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new PointOfInterest(latLng, strG, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PointOfInterest[] newArray(int i12) {
        return new PointOfInterest[i12];
    }
}
