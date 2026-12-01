package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        boolean zM = false;
        String strG = null;
        IBinder iBinderS = null;
        boolean zM2 = false;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 == 2) {
                iBinderS = SafeParcelReader.s(parcel, i12);
            } else if (c12 == 3) {
                zM = SafeParcelReader.m(parcel, i12);
            } else if (c12 != 4) {
                SafeParcelReader.y(parcel, i12);
            } else {
                zM2 = SafeParcelReader.m(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zzs(strG, iBinderS, zM, zM2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new zzs[i12];
    }
}
