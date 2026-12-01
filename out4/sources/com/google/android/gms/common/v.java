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
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c == 2) {
                iBinderS = SafeParcelReader.s(parcel, i);
            } else if (c == 3) {
                zM = SafeParcelReader.m(parcel, i);
            } else if (c != 4) {
                SafeParcelReader.y(parcel, i);
            } else {
                zM2 = SafeParcelReader.m(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zzs(strG, iBinderS, zM, zM2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzs[i];
    }
}
