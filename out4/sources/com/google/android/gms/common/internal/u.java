package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        long jV = 0;
        long jV2 = 0;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        int iT4 = 0;
        int iT5 = -1;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 2:
                    iT2 = SafeParcelReader.t(parcel, i);
                    break;
                case 3:
                    iT3 = SafeParcelReader.t(parcel, i);
                    break;
                case 4:
                    jV = SafeParcelReader.v(parcel, i);
                    break;
                case 5:
                    jV2 = SafeParcelReader.v(parcel, i);
                    break;
                case 6:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 7:
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case '\b':
                    iT4 = SafeParcelReader.t(parcel, i);
                    break;
                case '\t':
                    iT5 = SafeParcelReader.t(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new MethodInvocation(iT, iT2, iT3, jV, jV2, strG, strG2, iT4, iT5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new MethodInvocation[i];
    }
}
