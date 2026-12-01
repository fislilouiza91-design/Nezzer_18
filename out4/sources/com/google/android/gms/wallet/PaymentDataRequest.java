package com.google.android.gms.wallet;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "PaymentDataRequestCreator")
public final class PaymentDataRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PaymentDataRequest> CREATOR = new z();

    @SafeParcelable.Field(id = 6)
    ArrayList<Integer> zzca;

    @SafeParcelable.Field(id = 10)
    String zzcc;

    @SafeParcelable.Field(id = 11)
    private Bundle zzdh;

    @SafeParcelable.Field(id = 1)
    boolean zzdj;

    @SafeParcelable.Field(id = 2)
    boolean zzdk;

    @SafeParcelable.Field(id = 3)
    CardRequirements zzdl;

    @SafeParcelable.Field(id = 4)
    boolean zzdm;

    @SafeParcelable.Field(id = 5)
    ShippingAddressRequirements zzdn;

    @SafeParcelable.Field(id = 7)
    PaymentMethodTokenizationParameters zzdo;

    @SafeParcelable.Field(id = 8)
    TransactionInfo zzdp;

    @SafeParcelable.Field(defaultValue = "true", id = 9)
    boolean zzdq;

    @Deprecated
    public final class a {
        public a() {
        }
    }

    @SafeParcelable.Constructor
    public PaymentDataRequest(@SafeParcelable.Param(id = 1) boolean z, @SafeParcelable.Param(id = 2) boolean z2, @SafeParcelable.Param(id = 3) CardRequirements cardRequirements, @SafeParcelable.Param(id = 4) boolean z3, @SafeParcelable.Param(id = 5) ShippingAddressRequirements shippingAddressRequirements, @SafeParcelable.Param(id = 6) ArrayList<Integer> arrayList, @SafeParcelable.Param(id = 7) PaymentMethodTokenizationParameters paymentMethodTokenizationParameters, @SafeParcelable.Param(id = 8) TransactionInfo transactionInfo, @SafeParcelable.Param(id = 9) boolean z4, @SafeParcelable.Param(id = 10) String str, @SafeParcelable.Param(id = 11) Bundle bundle) {
        this.zzdj = z;
        this.zzdk = z2;
        this.zzdl = cardRequirements;
        this.zzdm = z3;
        this.zzdn = shippingAddressRequirements;
        this.zzca = arrayList;
        this.zzdo = paymentMethodTokenizationParameters;
        this.zzdp = transactionInfo;
        this.zzdq = z4;
        this.zzcc = str;
        this.zzdh = bundle;
    }

    public static PaymentDataRequest fromJson(String str) {
        a aVarNewBuilder = newBuilder();
        com.google.android.gms.common.internal.g.j(str, "paymentDataRequestJson cannot be null!");
        PaymentDataRequest paymentDataRequest = PaymentDataRequest.this;
        paymentDataRequest.zzcc = str;
        return paymentDataRequest;
    }

    @Deprecated
    public static a newBuilder() {
        return new PaymentDataRequest().new a();
    }

    @Deprecated
    public final ArrayList<Integer> getAllowedPaymentMethods() {
        return this.zzca;
    }

    @Nullable
    @Deprecated
    public final CardRequirements getCardRequirements() {
        return this.zzdl;
    }

    @Deprecated
    public final PaymentMethodTokenizationParameters getPaymentMethodTokenizationParameters() {
        return this.zzdo;
    }

    @Nullable
    public final Bundle getSavedState() {
        return this.zzdh;
    }

    @Nullable
    @Deprecated
    public final ShippingAddressRequirements getShippingAddressRequirements() {
        return this.zzdn;
    }

    @Deprecated
    public final TransactionInfo getTransactionInfo() {
        return this.zzdp;
    }

    @Deprecated
    public final boolean isEmailRequired() {
        return this.zzdj;
    }

    @Deprecated
    public final boolean isPhoneNumberRequired() {
        return this.zzdk;
    }

    @Deprecated
    public final boolean isShippingAddressRequired() {
        return this.zzdm;
    }

    @Deprecated
    public final boolean isUiRequired() {
        return this.zzdq;
    }

    public final String toJson() {
        return this.zzcc;
    }

    public final PaymentDataRequest withSavedState(@Nullable Bundle bundle) {
        this.zzdh = bundle;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        boolean z = this.zzdj;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.zzdk;
        ai1.a.r(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        ai1.a.j(parcel, 3, this.zzdl, i, false);
        boolean z3 = this.zzdm;
        ai1.a.r(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        ai1.a.j(parcel, 5, this.zzdn, i, false);
        ai1.a.g(parcel, 6, this.zzca);
        ai1.a.j(parcel, 7, this.zzdo, i, false);
        ai1.a.j(parcel, 8, this.zzdp, i, false);
        boolean z4 = this.zzdq;
        ai1.a.r(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        ai1.a.k(parcel, 10, this.zzcc, false);
        ai1.a.a(parcel, 11, this.zzdh, false);
        ai1.a.q(parcel, iP);
    }

    private PaymentDataRequest() {
        this.zzdq = true;
    }
}
