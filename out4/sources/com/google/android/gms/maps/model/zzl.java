package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzl implements Parcelable.Creator<PolylineOptions> {
    @Override // android.os.Parcelable.Creator
    public final PolylineOptions createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        ArrayList arrayListK = null;
        Cap cap = null;
        Cap cap2 = null;
        ArrayList arrayListK2 = null;
        float fQ = BitmapDescriptorFactory.HUE_RED;
        int iT = 0;
        float fQ2 = BitmapDescriptorFactory.HUE_RED;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        int iT2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    arrayListK = SafeParcelReader.k(parcel, i, LatLng.CREATOR);
                    break;
                case 3:
                    fQ = SafeParcelReader.q(parcel, i);
                    break;
                case 4:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 5:
                    fQ2 = SafeParcelReader.q(parcel, i);
                    break;
                case 6:
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case 7:
                    zM2 = SafeParcelReader.m(parcel, i);
                    break;
                case '\b':
                    zM3 = SafeParcelReader.m(parcel, i);
                    break;
                case '\t':
                    cap = (Cap) SafeParcelReader.f(parcel, i, Cap.CREATOR);
                    break;
                case '\n':
                    cap2 = (Cap) SafeParcelReader.f(parcel, i, Cap.CREATOR);
                    break;
                case 11:
                    iT2 = SafeParcelReader.t(parcel, i);
                    break;
                case '\f':
                    arrayListK2 = SafeParcelReader.k(parcel, i, PatternItem.CREATOR);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new PolylineOptions(arrayListK, fQ, iT, fQ2, zM, zM2, zM3, cap, cap2, iT2, arrayListK2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PolylineOptions[] newArray(int i) {
        return new PolylineOptions[i];
    }
}
