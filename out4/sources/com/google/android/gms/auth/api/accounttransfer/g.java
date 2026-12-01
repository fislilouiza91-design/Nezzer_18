package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        HashSet hashSet = new HashSet();
        int iT = 0;
        zzw zzwVar = null;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iT = SafeParcelReader.t(parcel, i);
                hashSet.add(1);
            } else if (c == 2) {
                zzwVar = (zzw) SafeParcelReader.f(parcel, i, zzw.CREATOR);
                hashSet.add(2);
            } else if (c == 3) {
                strG = SafeParcelReader.g(parcel, i);
                hashSet.add(3);
            } else if (c == 4) {
                strG2 = SafeParcelReader.g(parcel, i);
                hashSet.add(4);
            } else if (c != 5) {
                SafeParcelReader.y(parcel, i);
            } else {
                strG3 = SafeParcelReader.g(parcel, i);
                hashSet.add(5);
            }
        }
        if (parcel.dataPosition() == iZ) {
            return new zzu(hashSet, iT, zzwVar, strG, strG2, strG3);
        }
        throw new SafeParcelReader.ParseException(androidx.appcompat.view.menu.c.a(iZ, "Overread allowed size end="), parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzu[i];
    }
}
