package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "TimeIntervalCreator")
@SafeParcelable.Reserved({1})
public final class TimeInterval extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TimeInterval> CREATOR = new g();

    @SafeParcelable.Field(id = 2)
    private long zzge;

    @SafeParcelable.Field(id = 3)
    private long zzgf;

    @SafeParcelable.Constructor
    public TimeInterval(@SafeParcelable.Param(id = 2) long j12, @SafeParcelable.Param(id = 3) long j13) {
        this.zzge = j12;
        this.zzgf = j13;
    }

    public final long getEndTimestamp() {
        return this.zzgf;
    }

    public final long getStartTimestamp() {
        return this.zzge;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        long j12 = this.zzge;
        ai1.a.r(parcel, 2, 8);
        parcel.writeLong(j12);
        long j13 = this.zzgf;
        ai1.a.r(parcel, 3, 8);
        parcel.writeLong(j13);
        ai1.a.q(parcel, iP);
    }

    public TimeInterval() {
    }
}
