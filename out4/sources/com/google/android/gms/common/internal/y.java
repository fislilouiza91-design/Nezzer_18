package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        IBinder iBinderS = null;
        ConnectionResult connectionResult = null;
        int iT = 0;
        boolean zM = false;
        boolean zM2 = false;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iT = SafeParcelReader.t(parcel, i);
            } else if (c == 2) {
                iBinderS = SafeParcelReader.s(parcel, i);
            } else if (c == 3) {
                connectionResult = (ConnectionResult) SafeParcelReader.f(parcel, i, ConnectionResult.CREATOR);
            } else if (c == 4) {
                zM = SafeParcelReader.m(parcel, i);
            } else if (c != 5) {
                SafeParcelReader.y(parcel, i);
            } else {
                zM2 = SafeParcelReader.m(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zav(iT, iBinderS, connectionResult, zM, zM2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zav[i];
    }
}
