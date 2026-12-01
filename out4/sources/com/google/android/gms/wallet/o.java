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
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                arrayListE = SafeParcelReader.e(parcel, i);
            } else if (c == 2) {
                zM2 = SafeParcelReader.m(parcel, i);
            } else if (c == 3) {
                zM = SafeParcelReader.m(parcel, i);
            } else if (c != 4) {
                SafeParcelReader.y(parcel, i);
            } else {
                iT = SafeParcelReader.t(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new CardRequirements(arrayListE, zM2, zM, iT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CardRequirements[] newArray(int i) {
        return new CardRequirements[i];
    }
}
