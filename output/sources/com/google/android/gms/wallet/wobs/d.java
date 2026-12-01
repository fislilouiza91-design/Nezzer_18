package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Parcelable.Creator<LoyaltyPoints> {
    @Override // android.os.Parcelable.Creator
    public final LoyaltyPoints createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        LoyaltyPointsBalance loyaltyPointsBalance = null;
        TimeInterval timeInterval = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 == 3) {
                loyaltyPointsBalance = (LoyaltyPointsBalance) SafeParcelReader.f(parcel, i12, LoyaltyPointsBalance.CREATOR);
            } else if (c12 != 5) {
                SafeParcelReader.y(parcel, i12);
            } else {
                timeInterval = (TimeInterval) SafeParcelReader.f(parcel, i12, TimeInterval.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new LoyaltyPoints(strG, loyaltyPointsBalance, timeInterval);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LoyaltyPoints[] newArray(int i12) {
        return new LoyaltyPoints[i12];
    }
}
