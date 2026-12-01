package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        long jV = 0;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 1:
                    iT = SafeParcelReader.t(parcel, i12);
                    break;
                case 2:
                    jV = SafeParcelReader.v(parcel, i12);
                    break;
                case 3:
                    strG = SafeParcelReader.g(parcel, i12);
                    break;
                case 4:
                    iT2 = SafeParcelReader.t(parcel, i12);
                    break;
                case 5:
                    iT3 = SafeParcelReader.t(parcel, i12);
                    break;
                case 6:
                    strG2 = SafeParcelReader.g(parcel, i12);
                    break;
                default:
                    SafeParcelReader.y(parcel, i12);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new AccountChangeEvent(iT, jV, strG, iT2, iT3, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new AccountChangeEvent[i12];
    }
}
