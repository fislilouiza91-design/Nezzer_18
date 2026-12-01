package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Parcelable.Creator<LoyaltyPointsBalance> {
    @Override // android.os.Parcelable.Creator
    public final LoyaltyPointsBalance createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        double dO = 0.0d;
        long jV = 0;
        int iT = 0;
        int iT2 = -1;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 3:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 4:
                    dO = SafeParcelReader.o(parcel, i);
                    break;
                case 5:
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case 6:
                    jV = SafeParcelReader.v(parcel, i);
                    break;
                case 7:
                    iT2 = SafeParcelReader.t(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new LoyaltyPointsBalance(iT, strG, dO, strG2, jV, iT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LoyaltyPointsBalance[] newArray(int i) {
        return new LoyaltyPointsBalance[i];
    }
}
