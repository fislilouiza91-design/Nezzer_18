package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements Parcelable.Creator<TimeInterval> {
    @Override // android.os.Parcelable.Creator
    public final TimeInterval createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        long jV = 0;
        long jV2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                jV = SafeParcelReader.v(parcel, i12);
            } else if (c12 != 3) {
                SafeParcelReader.y(parcel, i12);
            } else {
                jV2 = SafeParcelReader.v(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new TimeInterval(jV, jV2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ TimeInterval[] newArray(int i12) {
        return new TimeInterval[i12];
    }
}
