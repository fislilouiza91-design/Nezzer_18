package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements Parcelable.Creator<GoogleMapOptions> {
    @Override // android.os.Parcelable.Creator
    public final GoogleMapOptions createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        CameraPosition cameraPosition = null;
        Float fR = null;
        Float fR2 = null;
        LatLngBounds latLngBounds = null;
        byte bN = -1;
        byte bN2 = -1;
        int iT = 0;
        byte bN3 = -1;
        byte bN4 = -1;
        byte bN5 = -1;
        byte bN6 = -1;
        byte bN7 = -1;
        byte bN8 = -1;
        byte bN9 = -1;
        byte bN10 = -1;
        byte bN11 = -1;
        byte bN12 = -1;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    bN = SafeParcelReader.n(parcel, i);
                    break;
                case 3:
                    bN2 = SafeParcelReader.n(parcel, i);
                    break;
                case 4:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 5:
                    cameraPosition = (CameraPosition) SafeParcelReader.f(parcel, i, CameraPosition.CREATOR);
                    break;
                case 6:
                    bN3 = SafeParcelReader.n(parcel, i);
                    break;
                case 7:
                    bN4 = SafeParcelReader.n(parcel, i);
                    break;
                case '\b':
                    bN5 = SafeParcelReader.n(parcel, i);
                    break;
                case '\t':
                    bN6 = SafeParcelReader.n(parcel, i);
                    break;
                case '\n':
                    bN7 = SafeParcelReader.n(parcel, i);
                    break;
                case 11:
                    bN8 = SafeParcelReader.n(parcel, i);
                    break;
                case '\f':
                    bN9 = SafeParcelReader.n(parcel, i);
                    break;
                case '\r':
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
                case 14:
                    bN10 = SafeParcelReader.n(parcel, i);
                    break;
                case 15:
                    bN11 = SafeParcelReader.n(parcel, i);
                    break;
                case 16:
                    fR = SafeParcelReader.r(parcel, i);
                    break;
                case 17:
                    fR2 = SafeParcelReader.r(parcel, i);
                    break;
                case 18:
                    latLngBounds = (LatLngBounds) SafeParcelReader.f(parcel, i, LatLngBounds.CREATOR);
                    break;
                case 19:
                    bN12 = SafeParcelReader.n(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new GoogleMapOptions(bN, bN2, iT, cameraPosition, bN3, bN4, bN5, bN6, bN7, bN8, bN9, bN10, bN11, fR, fR2, latLngBounds, bN12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleMapOptions[] newArray(int i) {
        return new GoogleMapOptions[i];
    }
}
