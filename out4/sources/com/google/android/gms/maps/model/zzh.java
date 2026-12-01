package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzh implements Parcelable.Creator<MarkerOptions> {
    @Override // android.os.Parcelable.Creator
    public final MarkerOptions createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        LatLng latLng = null;
        String strG = null;
        String strG2 = null;
        IBinder iBinderS = null;
        float fQ = BitmapDescriptorFactory.HUE_RED;
        float fQ2 = BitmapDescriptorFactory.HUE_RED;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        float fQ3 = BitmapDescriptorFactory.HUE_RED;
        float fQ4 = 0.5f;
        float fQ5 = BitmapDescriptorFactory.HUE_RED;
        float fQ6 = 1.0f;
        float fQ7 = BitmapDescriptorFactory.HUE_RED;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    latLng = (LatLng) SafeParcelReader.f(parcel, i, LatLng.CREATOR);
                    break;
                case 3:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 4:
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case 5:
                    iBinderS = SafeParcelReader.s(parcel, i);
                    break;
                case 6:
                    fQ = SafeParcelReader.q(parcel, i);
                    break;
                case 7:
                    fQ2 = SafeParcelReader.q(parcel, i);
                    break;
                case '\b':
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case '\t':
                    zM2 = SafeParcelReader.m(parcel, i);
                    break;
                case '\n':
                    zM3 = SafeParcelReader.m(parcel, i);
                    break;
                case 11:
                    fQ3 = SafeParcelReader.q(parcel, i);
                    break;
                case '\f':
                    fQ4 = SafeParcelReader.q(parcel, i);
                    break;
                case '\r':
                    fQ5 = SafeParcelReader.q(parcel, i);
                    break;
                case 14:
                    fQ6 = SafeParcelReader.q(parcel, i);
                    break;
                case 15:
                    fQ7 = SafeParcelReader.q(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new MarkerOptions(latLng, strG, strG2, iBinderS, fQ, fQ2, zM, zM2, zM3, fQ3, fQ4, fQ5, fQ6, fQ7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MarkerOptions[] newArray(int i) {
        return new MarkerOptions[i];
    }
}
