package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        IBinder iBinderS = null;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        boolean zM4 = false;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 1:
                    strG = SafeParcelReader.g(parcel, i12);
                    break;
                case 2:
                    zM = SafeParcelReader.m(parcel, i12);
                    break;
                case 3:
                    zM2 = SafeParcelReader.m(parcel, i12);
                    break;
                case 4:
                    iBinderS = SafeParcelReader.s(parcel, i12);
                    break;
                case 5:
                    zM3 = SafeParcelReader.m(parcel, i12);
                    break;
                case 6:
                    zM4 = SafeParcelReader.m(parcel, i12);
                    break;
                default:
                    SafeParcelReader.y(parcel, i12);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zzo(strG, zM, zM2, iBinderS, zM3, zM4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new zzo[i12];
    }
}
