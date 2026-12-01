package com.google.android.gms.internal.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements Parcelable.Creator<zzr> {
    @Override // android.os.Parcelable.Creator
    public final zzr createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String[] strArrH = null;
        int[] iArrD = null;
        RemoteViews remoteViews = null;
        byte[] bArrC = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                strArrH = SafeParcelReader.h(parcel, i12);
            } else if (c12 == 2) {
                iArrD = SafeParcelReader.d(parcel, i12);
            } else if (c12 == 3) {
                remoteViews = (RemoteViews) SafeParcelReader.f(parcel, i12, RemoteViews.CREATOR);
            } else if (c12 != 4) {
                SafeParcelReader.y(parcel, i12);
            } else {
                bArrC = SafeParcelReader.c(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zzr(strArrH, iArrD, remoteViews, bArrC);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr[] newArray(int i12) {
        return new zzr[i12];
    }
}
