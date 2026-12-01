package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "LoyaltyPointsCreator")
@SafeParcelable.Reserved({1, 4})
public final class LoyaltyPoints extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LoyaltyPoints> CREATOR = new d();

    @SafeParcelable.Field(id = 2)
    String label;

    @SafeParcelable.Field(id = 5)
    @Deprecated
    TimeInterval zzcp;

    @SafeParcelable.Field(id = 3)
    LoyaltyPointsBalance zzfu;

    public final class a {
    }

    @SafeParcelable.Constructor
    public LoyaltyPoints(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) LoyaltyPointsBalance loyaltyPointsBalance, @SafeParcelable.Param(id = 5) TimeInterval timeInterval) {
        this.label = str;
        this.zzfu = loyaltyPointsBalance;
        this.zzcp = timeInterval;
    }

    public static a newBuilder() {
        new LoyaltyPoints();
        return new a();
    }

    public final LoyaltyPointsBalance getBalance() {
        return this.zzfu;
    }

    public final String getLabel() {
        return this.label;
    }

    @Deprecated
    public final String getType() {
        return null;
    }

    @Deprecated
    public final TimeInterval getValidTimeInterval() {
        return this.zzcp;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, this.label, false);
        ai1.a.j(parcel, 3, this.zzfu, i12, false);
        ai1.a.j(parcel, 5, this.zzcp, i12, false);
        ai1.a.q(parcel, iP);
    }

    public LoyaltyPoints() {
    }
}
