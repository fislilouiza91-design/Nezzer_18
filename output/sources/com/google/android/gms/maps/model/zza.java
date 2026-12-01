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
        float fQ = 0.0f;
        float fQ2 = 0.0f;
        float fQ3 = 0.0f;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                latLng = (LatLng) SafeParcelReader.f(parcel, i12, LatLng.CREATOR);
            } else if (c12 == 3) {
                fQ = SafeParcelReader.q(parcel, i12);
            } else if (c12 == 4) {
                fQ2 = SafeParcelReader.q(parcel, i12);
            } else if (c12 != 5) {
                SafeParcelReader.y(parcel, i12);
            } else {
                fQ3 = SafeParcelReader.q(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new CameraPosition(latLng, fQ, fQ2, fQ3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CameraPosition[] newArray(int i12) {
        return new CameraPosition[i12];
    }
}
