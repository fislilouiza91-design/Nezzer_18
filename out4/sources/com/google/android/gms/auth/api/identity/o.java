package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        int iT = 0;
        SignInPassword signInPassword = null;
        String strG = null;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                signInPassword = (SignInPassword) SafeParcelReader.f(parcel, i, SignInPassword.CREATOR);
            } else if (c == 2) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c != 3) {
                SafeParcelReader.y(parcel, i);
            } else {
                iT = SafeParcelReader.t(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new SavePasswordRequest(signInPassword, strG, iT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SavePasswordRequest[i];
    }
}
