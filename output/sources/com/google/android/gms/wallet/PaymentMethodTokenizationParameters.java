package com.google.android.gms.wallet;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "PaymentMethodTokenizationParametersCreator")
@SafeParcelable.Reserved({1})
public final class PaymentMethodTokenizationParameters extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PaymentMethodTokenizationParameters> CREATOR = new b0();

    @SafeParcelable.Field(id = 2)
    int zzds;

    @SafeParcelable.Field(id = 3)
    Bundle zzdu;

    public final class a {
    }

    @SafeParcelable.Constructor
    public PaymentMethodTokenizationParameters(@SafeParcelable.Param(id = 2) int i12, @SafeParcelable.Param(id = 3) Bundle bundle) {
        new Bundle();
        this.zzds = i12;
        this.zzdu = bundle;
    }

    public static a newBuilder() {
        new PaymentMethodTokenizationParameters();
        return new a();
    }

    public final Bundle getParameters() {
        return new Bundle(this.zzdu);
    }

    public final int getPaymentMethodTokenizationType() {
        return this.zzds;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int i13 = this.zzds;
        ai1.a.r(parcel, 2, 4);
        parcel.writeInt(i13);
        ai1.a.a(parcel, 3, this.zzdu, false);
        ai1.a.q(parcel, iP);
    }

    private PaymentMethodTokenizationParameters() {
        this.zzdu = new Bundle();
    }
}
