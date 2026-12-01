package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        long jV = 0;
        long jV2 = 0;
        long jV3 = 0;
        long jV4 = 0;
        long jV5 = 0;
        long jV6 = 0;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        Boolean boolValueOf = null;
        ArrayList<String> arrayListI = null;
        String strG8 = null;
        String strG9 = null;
        String strG10 = "";
        String strG11 = strG10;
        long jV7 = -2147483648L;
        boolean zM = true;
        boolean zM2 = false;
        int iT = 0;
        boolean zM3 = true;
        boolean zM4 = false;
        boolean zM5 = false;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 3:
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case 4:
                    strG3 = SafeParcelReader.g(parcel, i);
                    break;
                case 5:
                    strG4 = SafeParcelReader.g(parcel, i);
                    break;
                case 6:
                    jV = SafeParcelReader.v(parcel, i);
                    break;
                case 7:
                    jV2 = SafeParcelReader.v(parcel, i);
                    break;
                case '\b':
                    strG5 = SafeParcelReader.g(parcel, i);
                    break;
                case '\t':
                    zM = SafeParcelReader.m(parcel, i);
                    break;
                case '\n':
                    zM2 = SafeParcelReader.m(parcel, i);
                    break;
                case 11:
                    jV7 = SafeParcelReader.v(parcel, i);
                    break;
                case '\f':
                    strG6 = SafeParcelReader.g(parcel, i);
                    break;
                case '\r':
                    jV3 = SafeParcelReader.v(parcel, i);
                    break;
                case 14:
                    jV4 = SafeParcelReader.v(parcel, i);
                    break;
                case 15:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 16:
                    zM3 = SafeParcelReader.m(parcel, i);
                    break;
                case 17:
                case 20:
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
                case 18:
                    zM4 = SafeParcelReader.m(parcel, i);
                    break;
                case 19:
                    strG7 = SafeParcelReader.g(parcel, i);
                    break;
                case 21:
                    int iX = SafeParcelReader.x(parcel, i);
                    if (iX != 0) {
                        SafeParcelReader.A(parcel, iX, 4);
                        boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                    } else {
                        boolValueOf = null;
                    }
                    break;
                case 22:
                    jV5 = SafeParcelReader.v(parcel, i);
                    break;
                case 23:
                    arrayListI = SafeParcelReader.i(parcel, i);
                    break;
                case 24:
                    strG8 = SafeParcelReader.g(parcel, i);
                    break;
                case 25:
                    strG10 = SafeParcelReader.g(parcel, i);
                    break;
                case 26:
                    strG11 = SafeParcelReader.g(parcel, i);
                    break;
                case 27:
                    strG9 = SafeParcelReader.g(parcel, i);
                    break;
                case 28:
                    zM5 = SafeParcelReader.m(parcel, i);
                    break;
                case 29:
                    jV6 = SafeParcelReader.v(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zzq(strG, strG2, strG3, strG4, jV, jV2, strG5, zM, zM2, jV7, strG6, jV3, jV4, iT, zM3, zM4, strG7, boolValueOf, jV5, arrayListI, strG8, strG10, strG11, strG9, zM5, jV6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzq[i];
    }
}
