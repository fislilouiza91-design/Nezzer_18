package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        PendingIntent pendingIntent = null;
        Bundle bundleB = null;
        byte[] bArrC = null;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iT2 = SafeParcelReader.t(parcel, i);
            } else if (c == 2) {
                pendingIntent = (PendingIntent) SafeParcelReader.f(parcel, i, PendingIntent.CREATOR);
            } else if (c == 3) {
                iT3 = SafeParcelReader.t(parcel, i);
            } else if (c == 4) {
                bundleB = SafeParcelReader.b(parcel, i);
            } else if (c == 5) {
                bArrC = SafeParcelReader.c(parcel, i);
            } else if (c != 1000) {
                SafeParcelReader.y(parcel, i);
            } else {
                iT = SafeParcelReader.t(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new ProxyResponse(iT, iT2, pendingIntent, iT3, bundleB, bArrC);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ProxyResponse[i];
    }
}
