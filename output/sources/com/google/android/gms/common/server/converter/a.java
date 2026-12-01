package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        StringToIntConverter stringToIntConverter = null;
        int iT = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                iT = SafeParcelReader.t(parcel, i12);
            } else if (c12 != 2) {
                SafeParcelReader.y(parcel, i12);
            } else {
                stringToIntConverter = (StringToIntConverter) SafeParcelReader.f(parcel, i12, StringToIntConverter.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new zaa(iT, stringToIntConverter);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new zaa[i12];
    }
}
