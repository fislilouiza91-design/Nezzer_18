package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "TransactionInfoCreator")
public final class TransactionInfo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TransactionInfo> CREATOR = new j();

    @SafeParcelable.Field(id = 1)
    int zzee;

    @SafeParcelable.Field(id = 2)
    String zzef;

    @SafeParcelable.Field(id = 3)
    String zzeg;

    public final class a {
    }

    @SafeParcelable.Constructor
    public TransactionInfo(@SafeParcelable.Param(id = 1) int i12, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2) {
        this.zzee = i12;
        this.zzef = str;
        this.zzeg = str2;
    }

    public static a newBuilder() {
        new TransactionInfo();
        return new a();
    }

    public final String getCurrencyCode() {
        return this.zzeg;
    }

    @Nullable
    public final String getTotalPrice() {
        return this.zzef;
    }

    public final int getTotalPriceStatus() {
        return this.zzee;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int i13 = this.zzee;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(i13);
        ai1.a.k(parcel, 2, this.zzef, false);
        ai1.a.k(parcel, 3, this.zzeg, false);
        ai1.a.q(parcel, iP);
    }

    private TransactionInfo() {
    }
}
