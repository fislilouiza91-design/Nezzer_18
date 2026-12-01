package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements Parcelable.Creator<StreetViewPanoramaOptions> {
    @Override // android.os.Parcelable.Creator
    public final StreetViewPanoramaOptions createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        StreetViewPanoramaCamera streetViewPanoramaCamera = null;
        String strG = null;
        LatLng latLng = null;
        Integer numU = null;
        StreetViewSource streetViewSource = null;
        byte bN = 0;
        byte bN2 = 0;
        byte bN3 = 0;
        byte bN4 = 0;
        byte bN5 = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    streetViewPanoramaCamera = (StreetViewPanoramaCamera) SafeParcelReader.f(parcel, i, StreetViewPanoramaCamera.CREATOR);
                    break;
                case 3:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 4:
                    latLng = (LatLng) SafeParcelReader.f(parcel, i, LatLng.CREATOR);
                    break;
                case 5:
                    numU = SafeParcelReader.u(parcel, i);
                    break;
                case 6:
                    bN = SafeParcelReader.n(parcel, i);
                    break;
                case 7:
                    bN2 = SafeParcelReader.n(parcel, i);
                    break;
                case '\b':
                    bN3 = SafeParcelReader.n(parcel, i);
                    break;
                case '\t':
                    bN4 = SafeParcelReader.n(parcel, i);
                    break;
                case '\n':
                    bN5 = SafeParcelReader.n(parcel, i);
                    break;
                case 11:
                    streetViewSource = (StreetViewSource) SafeParcelReader.f(parcel, i, StreetViewSource.CREATOR);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new StreetViewPanoramaOptions(streetViewPanoramaCamera, strG, latLng, numU, bN, bN2, bN3, bN4, bN5, streetViewSource);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StreetViewPanoramaOptions[] newArray(int i) {
        return new StreetViewPanoramaOptions[i];
    }
}
