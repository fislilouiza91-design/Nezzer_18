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
        float fQ = BitmapDescriptorFactory.HUE_RED;
        boolean zM2 = true;
        float fQ2 = BitmapDescriptorFactory.HUE_RED;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                iBinderS = SafeParcelReader.s(parcel, i);
            } else if (c == 3) {
                zM = SafeParcelReader.m(parcel, i);
            } else if (c == 4) {
                fQ = SafeParcelReader.q(parcel, i);
            } else if (c == 5) {
                zM2 = SafeParcelReader.m(parcel, i);
            } else if (c != 6) {
                SafeParcelReader.y(parcel, i);
            } else {
                fQ2 = SafeParcelReader.q(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new TileOverlayOptions(iBinderS, zM, fQ, zM2, fQ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ TileOverlayOptions[] newArray(int i) {
        return new TileOverlayOptions[i];
    }
}
