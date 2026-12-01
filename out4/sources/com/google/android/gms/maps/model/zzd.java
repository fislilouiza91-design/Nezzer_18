package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzd implements Parcelable.Creator<GroundOverlayOptions> {
    @Override // android.os.Parcelable.Creator
    public final GroundOverlayOptions createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        IBinder iBinderS = null;
        LatLng latLng = null;
        LatLngBounds latLngBounds = null;
        float fQ = BitmapDescriptorFactory.HUE_RED;
        float fQ2 = BitmapDescriptorFactory.HUE_RED;
        float fQ3 = BitmapDescriptorFactory.HUE_RED;
        float fQ4 = BitmapDescriptorFactory.HUE_RED;
        boolean zM = false;
        float fQ5 = BitmapDescriptorFactory.HUE_RED;
        float fQ6 = BitmapDescriptorFactory.HUE_RED;
        float fQ7 = BitmapDescriptorFactory.HUE_RED;
        boolean zM2 = false;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    iBinderS = SafeParcelReader.s(parcel, i);
                    break;
                case 3:
                    latLng = (LatLng) SafeParcelReader.f(parcel, i, LatLng.CREATOR);
                    break;
                case 4:
                    fQ = SafeParcelReader.q(parcel, i);
                    break;
                case 5:
                    fQ2 = SafeParcelReader.q(parcel, i);
                    break;
                case 6:
                    latLngBounds = (LatLngBounds) SafeParcelReader.f(parcel, i, LatLngBounds.CREATOR);
                    break;
                case 7:
                    fQ3 = SafeParcelReader.q(parcel, i);
                    break;
                case '\b':
                    fQ4 = SafeParcelReader.q(parcel, i);
                    break;
                case '\t':
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case '\n':
                    fQ5 = SafeParcelReader.q(parcel, i);
                    break;
                case 11:
                    fQ6 = SafeParcelReader.q(parcel, i);
                    break;
                case '\f':
                    fQ7 = SafeParcelReader.q(parcel, i);
                    break;
                case '\r':
                    zM2 = SafeParcelReader.m(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new GroundOverlayOptions(iBinderS, latLng, fQ, fQ2, latLngBounds, fQ3, fQ4, zM, fQ5, fQ6, fQ7, zM2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GroundOverlayOptions[] newArray(int i) {
        return new GroundOverlayOptions[i];
    }
}
