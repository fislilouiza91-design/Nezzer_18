package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        Bundle bundleB = null;
        int iT = 0;
        int iT2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                iT = SafeParcelReader.t(parcel, i12);
            } else if (c12 == 2) {
                iT2 = SafeParcelReader.t(parcel, i12);
            } else if (c12 != 3) {
                SafeParcelReader.y(parcel, i12);
            } else {
                bundleB = SafeParcelReader.b(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new GoogleSignInOptionsExtensionParcelable(iT, iT2, bundleB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new GoogleSignInOptionsExtensionParcelable[i12];
    }
}
