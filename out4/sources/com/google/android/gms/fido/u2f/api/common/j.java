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
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                keyHandle = (KeyHandle) SafeParcelReader.f(parcel, i, KeyHandle.CREATOR);
            } else if (c == 3) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c != 4) {
                SafeParcelReader.y(parcel, i);
            } else {
                strG2 = SafeParcelReader.g(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new RegisteredKey(keyHandle, strG, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new RegisteredKey[i];
    }
}
