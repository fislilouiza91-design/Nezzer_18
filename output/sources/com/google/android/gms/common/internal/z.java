package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        Scope[] scopeArr = null;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                iT = SafeParcelReader.t(parcel, i12);
            } else if (c12 == 2) {
                iT2 = SafeParcelReader.t(parcel, i12);
            } else if (c12 == 3) {
                iT3 = SafeParcelReader.t(parcel, i12);
            } else if (c12 != 4) {
                SafeParcelReader.y(parcel, i12);
            } else {
                scopeArr = (Scope[]) SafeParcelReader.j(parcel, i12, Scope.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zax(iT, iT2, iT3, scopeArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new zax[i12];
    }
}
