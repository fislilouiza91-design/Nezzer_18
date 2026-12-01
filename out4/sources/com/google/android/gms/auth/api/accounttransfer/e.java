package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        HashSet hashSet = new HashSet();
        int iT = 0;
        ArrayList arrayListK = null;
        zzs zzsVar = null;
        int iT2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iT = SafeParcelReader.t(parcel, i);
                hashSet.add(1);
            } else if (c == 2) {
                arrayListK = SafeParcelReader.k(parcel, i, zzu.CREATOR);
                hashSet.add(2);
            } else if (c == 3) {
                iT2 = SafeParcelReader.t(parcel, i);
                hashSet.add(3);
            } else if (c != 4) {
                SafeParcelReader.y(parcel, i);
            } else {
                zzsVar = (zzs) SafeParcelReader.f(parcel, i, zzs.CREATOR);
                hashSet.add(4);
            }
        }
        if (parcel.dataPosition() == iZ) {
            return new zzo(hashSet, iT, arrayListK, iT2, zzsVar);
        }
        throw new SafeParcelReader.ParseException(androidx.appcompat.view.menu.c.a(iZ, "Overread allowed size end="), parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzo[i];
    }
}
