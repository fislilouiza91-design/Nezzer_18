package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.zav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        ConnectionResult connectionResult = null;
        zav zavVar = null;
        int iT = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iT = SafeParcelReader.t(parcel, i);
            } else if (c == 2) {
                connectionResult = (ConnectionResult) SafeParcelReader.f(parcel, i, ConnectionResult.CREATOR);
            } else if (c != 3) {
                SafeParcelReader.y(parcel, i);
            } else {
                zavVar = (zav) SafeParcelReader.f(parcel, i, zav.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zak(iT, connectionResult, zavVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zak[i];
    }
}
