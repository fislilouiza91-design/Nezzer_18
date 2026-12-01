package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements Parcelable.Creator<CardRequirements> {
    @Override // android.os.Parcelable.Creator
    public final CardRequirements createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        ArrayList<Integer> arrayListE = null;
        boolean zM = false;
        int iT = 0;
        boolean zM2 = true;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                arrayListE = SafeParcelReader.e(parcel, i12);
            } else if (c12 == 2) {
                zM2 = SafeParcelReader.m(parcel, i12);
            } else if (c12 == 3) {
                zM = SafeParcelReader.m(parcel, i12);
            } else if (c12 != 4) {
                SafeParcelReader.y(parcel, i12);
            } else {
                iT = SafeParcelReader.t(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new CardRequirements(arrayListE, zM2, zM, iT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CardRequirements[] newArray(int i12) {
        return new CardRequirements[i12];
    }
}
