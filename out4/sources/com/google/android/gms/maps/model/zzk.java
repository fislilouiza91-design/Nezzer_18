package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzk implements Parcelable.Creator<PolygonOptions> {
    @Override // android.os.Parcelable.Creator
    public final PolygonOptions createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListK = null;
        ArrayList arrayListK2 = null;
        float fQ = BitmapDescriptorFactory.HUE_RED;
        int iT = 0;
        int iT2 = 0;
        float fQ2 = BitmapDescriptorFactory.HUE_RED;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        int iT3 = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    arrayListK = SafeParcelReader.k(parcel, i, LatLng.CREATOR);
                    break;
                case 3:
                    ClassLoader classLoader = zzk.class.getClassLoader();
                    int iX = SafeParcelReader.x(parcel, i);
                    int iDataPosition = parcel.dataPosition();
                    if (iX != 0) {
                        parcel.readList(arrayList, classLoader);
                        parcel.setDataPosition(iDataPosition + iX);
                    }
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
                    zM3 = SafeParcelReader.m(parcel, i);
                    break;
                case 11:
                    iT3 = SafeParcelReader.t(parcel, i);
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
        return new PolygonOptions(arrayListK, arrayList, fQ, iT, iT2, fQ2, zM, zM2, zM3, iT3, arrayListK2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PolygonOptions[] newArray(int i) {
        return new PolygonOptions[i];
    }
}
