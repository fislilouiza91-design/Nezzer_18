package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String[] strArrH = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleB = null;
        int iT = 0;
        int iT2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                strArrH = SafeParcelReader.h(parcel, i12);
            } else if (c12 == 2) {
                cursorWindowArr = (CursorWindow[]) SafeParcelReader.j(parcel, i12, CursorWindow.CREATOR);
            } else if (c12 == 3) {
                iT2 = SafeParcelReader.t(parcel, i12);
            } else if (c12 == 4) {
                bundleB = SafeParcelReader.b(parcel, i12);
            } else if (c12 != 1000) {
                SafeParcelReader.y(parcel, i12);
            } else {
                iT = SafeParcelReader.t(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        DataHolder dataHolder = new DataHolder(iT, strArrH, cursorWindowArr, iT2, bundleB);
        dataHolder.zad();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new DataHolder[i12];
    }
}
