package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzu implements Parcelable.Creator<TileOverlayOptions> {
    @Override // android.os.Parcelable.Creator
    public final TileOverlayOptions createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        IBinder iBinderS = null;
        boolean zM = false;
        float fQ = 0.0f;
        boolean zM2 = true;
        float fQ2 = 0.0f;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                iBinderS = SafeParcelReader.s(parcel, i12);
            } else if (c12 == 3) {
                zM = SafeParcelReader.m(parcel, i12);
            } else if (c12 == 4) {
                fQ = SafeParcelReader.q(parcel, i12);
            } else if (c12 == 5) {
                zM2 = SafeParcelReader.m(parcel, i12);
            } else if (c12 != 6) {
                SafeParcelReader.y(parcel, i12);
            } else {
                fQ2 = SafeParcelReader.q(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new TileOverlayOptions(iBinderS, zM, fQ, zM2, fQ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ TileOverlayOptions[] newArray(int i12) {
        return new TileOverlayOptions[i12];
    }
}
