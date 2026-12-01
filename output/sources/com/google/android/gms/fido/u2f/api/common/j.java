package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        KeyHandle keyHandle = null;
        String strG = null;
        String strG2 = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                keyHandle = (KeyHandle) SafeParcelReader.f(parcel, i12, KeyHandle.CREATOR);
            } else if (c12 == 3) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 != 4) {
                SafeParcelReader.y(parcel, i12);
            } else {
                strG2 = SafeParcelReader.g(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new RegisteredKey(keyHandle, strG, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new RegisteredKey[i12];
    }
}
