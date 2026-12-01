package com.google.android.gms.identity.intents;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.identity.intents.model.CountrySpecification;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Parcelable.Creator<UserAddressRequest> {
    @Override // android.os.Parcelable.Creator
    public final UserAddressRequest createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        ArrayList arrayListK = null;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            if (((char) i) != 2) {
                SafeParcelReader.y(parcel, i);
            } else {
                arrayListK = SafeParcelReader.k(parcel, i, CountrySpecification.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new UserAddressRequest(arrayListK);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ UserAddressRequest[] newArray(int i) {
        return new UserAddressRequest[i];
    }
}
