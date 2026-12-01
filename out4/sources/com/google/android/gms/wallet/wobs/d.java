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
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c == 3) {
                loyaltyPointsBalance = (LoyaltyPointsBalance) SafeParcelReader.f(parcel, i, LoyaltyPointsBalance.CREATOR);
            } else if (c != 5) {
                SafeParcelReader.y(parcel, i);
            } else {
                timeInterval = (TimeInterval) SafeParcelReader.f(parcel, i, TimeInterval.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new LoyaltyPoints(strG, loyaltyPointsBalance, timeInterval);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LoyaltyPoints[] newArray(int i) {
        return new LoyaltyPoints[i];
    }
}
