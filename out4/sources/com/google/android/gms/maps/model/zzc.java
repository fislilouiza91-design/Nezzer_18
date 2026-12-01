package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzc implements Parcelable.Creator<CircleOptions> {
    @Override // android.os.Parcelable.Creator
    public final CircleOptions createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        LatLng latLng = null;
        ArrayList arrayListK = null;
        double dO = 0.0d;
        float fQ = BitmapDescriptorFactory.HUE_RED;
        int iT = 0;
        int iT2 = 0;
        float fQ2 = BitmapDescriptorFactory.HUE_RED;
        boolean zM = false;
        boolean zM2 = false;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    latLng = (LatLng) SafeParcelReader.f(parcel, i, LatLng.CREATOR);
                    break;
                case 3:
                    dO = SafeParcelReader.o(parcel, i);
                    break;
                case 4:
                    fQ = SafeParcelReader.q(parcel, i);
                    break;
                case 5:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 6:
                    iT2 = SafeParcelReader.t(parcel, i);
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
                    arrayListK = SafeParcelReader.k(parcel, i, PatternItem.CREATOR);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new CircleOptions(latLng, dO, fQ, iT, iT2, fQ2, zM, zM2, arrayListK);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CircleOptions[] newArray(int i) {
        return new CircleOptions[i];
    }
}
