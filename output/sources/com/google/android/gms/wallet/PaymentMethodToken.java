package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "PaymentMethodTokenCreator")
@SafeParcelable.Reserved({1})
public final class PaymentMethodToken extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PaymentMethodToken> CREATOR = new a0();

    @SafeParcelable.Field(id = 2)
    private int zzds;

    @SafeParcelable.Field(id = 3)
    private String zzdt;

    @SafeParcelable.Constructor
    public PaymentMethodToken(@SafeParcelable.Param(id = 2) int i12, @SafeParcelable.Param(id = 3) String str) {
        this.zzds = i12;
        this.zzdt = str;
    }

    public final int getPaymentMethodTokenizationType() {
        return this.zzds;
    }

    public final String getToken() {
        return this.zzdt;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int i13 = this.zzds;
        ai1.a.r(parcel, 2, 4);
        parcel.writeInt(i13);
        ai1.a.k(parcel, 3, this.zzdt, false);
        ai1.a.q(parcel, iP);
    }

    private PaymentMethodToken() {
    }
}
