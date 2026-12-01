package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zza implements Parcelable.Creator<CameraPosition> {
    @Override // android.os.Parcelable.Creator
    public final CameraPosition createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        LatLng latLng = null;
        float fQ = BitmapDescriptorFactory.HUE_RED;
        float fQ2 = BitmapDescriptorFactory.HUE_RED;
        float fQ3 = BitmapDescriptorFactory.HUE_RED;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                latLng = (LatLng) SafeParcelReader.f(parcel, i, LatLng.CREATOR);
            } else if (c == 3) {
                fQ = SafeParcelReader.q(parcel, i);
            } else if (c == 4) {
                fQ2 = SafeParcelReader.q(parcel, i);
            } else if (c != 5) {
                SafeParcelReader.y(parcel, i);
            } else {
                fQ3 = SafeParcelReader.q(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new CameraPosition(latLng, fQ, fQ2, fQ3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CameraPosition[] newArray(int i) {
        return new CameraPosition[i];
    }
}
