package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        int iT = 0;
        Parcel parcel2 = null;
        zan zanVar = null;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iT = SafeParcelReader.t(parcel, i);
            } else if (c == 2) {
                int iX = SafeParcelReader.x(parcel, i);
                int iDataPosition = parcel.dataPosition();
                if (iX == 0) {
                    parcel2 = null;
                } else {
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.appendFrom(parcel, iDataPosition, iX);
                    parcel.setDataPosition(iDataPosition + iX);
                    parcel2 = parcelObtain;
                }
            } else if (c != 3) {
                SafeParcelReader.y(parcel, i);
            } else {
                zanVar = (zan) SafeParcelReader.f(parcel, i, zan.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new SafeParcelResponse(iT, parcel2, zanVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SafeParcelResponse[i];
    }
}
