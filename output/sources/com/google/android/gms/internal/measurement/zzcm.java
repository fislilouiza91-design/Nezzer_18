package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzcm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        Bundle bundleB = null;
        String strG4 = null;
        long jV = 0;
        long jV2 = 0;
        boolean zM = false;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 1:
                    jV = SafeParcelReader.v(parcel, i12);
                    break;
                case 2:
                    jV2 = SafeParcelReader.v(parcel, i12);
                    break;
                case 3:
                    zM = SafeParcelReader.m(parcel, i12);
                    break;
                case 4:
                    strG = SafeParcelReader.g(parcel, i12);
                    break;
                case 5:
                    strG2 = SafeParcelReader.g(parcel, i12);
                    break;
                case 6:
                    strG3 = SafeParcelReader.g(parcel, i12);
                    break;
                case 7:
                    bundleB = SafeParcelReader.b(parcel, i12);
                    break;
                case '\b':
                    strG4 = SafeParcelReader.g(parcel, i12);
                    break;
                default:
                    SafeParcelReader.y(parcel, i12);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zzcl(jV, jV2, zM, strG, strG2, strG3, bundleB, strG4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new zzcl[i12];
    }
}
