package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        int iT = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            if (((char) i) != 1) {
                SafeParcelReader.y(parcel, i);
            } else {
                iT = SafeParcelReader.t(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new GetPhoneNumberHintIntentRequest(iT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetPhoneNumberHintIntentRequest[i];
    }
}
