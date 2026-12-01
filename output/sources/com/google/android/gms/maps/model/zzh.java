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
        float fQ = 0.0f;
        float fQ2 = 0.0f;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        float fQ3 = 0.0f;
        float fQ4 = 0.5f;
        float fQ5 = 0.0f;
        float fQ6 = 1.0f;
        float fQ7 = 0.0f;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 2:
                    latLng = (LatLng) SafeParcelReader.f(parcel, i12, LatLng.CREATOR);
                    break;
                case 3:
                    strG = SafeParcelReader.g(parcel, i12);
                    break;
                case 4:
                    strG2 = SafeParcelReader.g(parcel, i12);
                    break;
                case 5:
                    iBinderS = SafeParcelReader.s(parcel, i12);
                    break;
                case 6:
                    fQ = SafeParcelReader.q(parcel, i12);
                    break;
                case 7:
                    fQ2 = SafeParcelReader.q(parcel, i12);
                    break;
                case '\b':
                    zM = SafeParcelReader.m(parcel, i12);
                    break;
                case '\t':
                    zM2 = SafeParcelReader.m(parcel, i12);
                    break;
                case '\n':
                    zM3 = SafeParcelReader.m(parcel, i12);
                    break;
                case 11:
                    fQ3 = SafeParcelReader.q(parcel, i12);
                    break;
                case '\f':
                    fQ4 = SafeParcelReader.q(parcel, i12);
                    break;
                case '\r':
                    fQ5 = SafeParcelReader.q(parcel, i12);
                    break;
                case 14:
                    fQ6 = SafeParcelReader.q(parcel, i12);
                    break;
                case 15:
                    fQ7 = SafeParcelReader.q(parcel, i12);
                    break;
                default:
                    SafeParcelReader.y(parcel, i12);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new MarkerOptions(latLng, strG, strG2, iBinderS, fQ, fQ2, zM, zM2, zM3, fQ3, fQ4, fQ5, fQ6, fQ7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MarkerOptions[] newArray(int i12) {
        return new MarkerOptions[i12];
    }
}
