package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "LoyaltyPointsBalanceCreator")
@SafeParcelable.Reserved({1})
public final class LoyaltyPointsBalance extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LoyaltyPointsBalance> CREATOR = new e();

    @SafeParcelable.Field(id = 5)
    String zzbr;

    @SafeParcelable.Field(id = 2)
    int zzfw;

    @SafeParcelable.Field(id = 3)
    String zzfx;

    @SafeParcelable.Field(id = 4)
    double zzfy;

    @SafeParcelable.Field(id = 6)
    long zzfz;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.wallet.wobs.LoyaltyPointsBalance.Type.UNDEFINED", id = 7)
    int zzga;

    public final class a {
    }

    @SafeParcelable.Constructor
    public LoyaltyPointsBalance(@SafeParcelable.Param(id = 2) int i12, @SafeParcelable.Param(id = 3) String str, @SafeParcelable.Param(id = 4) double d12, @SafeParcelable.Param(id = 5) String str2, @SafeParcelable.Param(id = 6) long j12, @SafeParcelable.Param(id = 7) int i13) {
        this.zzfw = i12;
        this.zzfx = str;
        this.zzfy = d12;
        this.zzbr = str2;
        this.zzfz = j12;
        this.zzga = i13;
    }

    public static a newBuilder() {
        new LoyaltyPointsBalance();
        return new a();
    }

    public final String getCurrencyCode() {
        return this.zzbr;
    }

    public final long getCurrencyMicros() {
        return this.zzfz;
    }

    public final double getDouble() {
        return this.zzfy;
    }

    public final int getInt() {
        return this.zzfw;
    }

    public final String getString() {
        return this.zzfx;
    }

    public final int getType() {
        return this.zzga;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int i13 = this.zzfw;
        ai1.a.r(parcel, 2, 4);
        parcel.writeInt(i13);
        ai1.a.k(parcel, 3, this.zzfx, false);
        double d12 = this.zzfy;
        ai1.a.r(parcel, 4, 8);
        parcel.writeDouble(d12);
        ai1.a.k(parcel, 5, this.zzbr, false);
        long j12 = this.zzfz;
        ai1.a.r(parcel, 6, 8);
        parcel.writeLong(j12);
        int i14 = this.zzga;
        ai1.a.r(parcel, 7, 4);
        parcel.writeInt(i14);
        ai1.a.q(parcel, iP);
    }

    public LoyaltyPointsBalance() {
        this.zzga = -1;
        this.zzfw = -1;
        this.zzfy = -1.0d;
    }
}
