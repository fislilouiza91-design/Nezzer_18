package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        Long lW = null;
        ArrayList<String> arrayListI = null;
        String strG2 = null;
        int iT = 0;
        boolean zM = false;
        boolean zM2 = false;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 1:
                    iT = SafeParcelReader.t(parcel, i12);
                    break;
                case 2:
                    strG = SafeParcelReader.g(parcel, i12);
                    break;
                case 3:
                    lW = SafeParcelReader.w(parcel, i12);
                    break;
                case 4:
                    zM = SafeParcelReader.m(parcel, i12);
                    break;
                case 5:
                    zM2 = SafeParcelReader.m(parcel, i12);
                    break;
                case 6:
                    arrayListI = SafeParcelReader.i(parcel, i12);
                    break;
                case 7:
                    strG2 = SafeParcelReader.g(parcel, i12);
                    break;
                default:
                    SafeParcelReader.y(parcel, i12);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new TokenData(iT, strG, lW, zM, zM2, arrayListI, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new TokenData[i12];
    }
}
