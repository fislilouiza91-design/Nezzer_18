package com.google.android.gms.auth.api.proxy;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        byte[] bArrC = null;
        Bundle bundleB = null;
        long jV = 0;
        int iT = 0;
        int iT2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c == 2) {
                iT2 = SafeParcelReader.t(parcel, i);
            } else if (c == 3) {
                jV = SafeParcelReader.v(parcel, i);
            } else if (c == 4) {
                bArrC = SafeParcelReader.c(parcel, i);
            } else if (c == 5) {
                bundleB = SafeParcelReader.b(parcel, i);
            } else if (c != 1000) {
                SafeParcelReader.y(parcel, i);
            } else {
                iT = SafeParcelReader.t(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new ProxyRequest(iT, strG, iT2, jV, bArrC, bundleB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ProxyRequest[i];
    }
}
