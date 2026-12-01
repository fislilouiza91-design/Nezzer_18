package com.google.android.gms.wallet;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "PaymentDataCreator")
public final class PaymentData extends AbstractSafeParcelable implements a {
    public static final Parcelable.Creator<PaymentData> CREATOR = new y();

    @SafeParcelable.Field(id = 5)
    private String zzbc;

    @SafeParcelable.Field(id = 1)
    private String zzbf;

    @SafeParcelable.Field(id = 4)
    private PaymentMethodToken zzbm;

    @SafeParcelable.Field(id = 7)
    private String zzcc;

    @SafeParcelable.Field(id = 2)
    private CardInfo zzde;

    @SafeParcelable.Field(id = 3)
    private UserAddress zzdf;

    @SafeParcelable.Field(id = 6)
    private Bundle zzdg;

    @SafeParcelable.Field(id = 8)
    private Bundle zzdh;

    @SafeParcelable.Constructor
    public PaymentData(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) CardInfo cardInfo, @SafeParcelable.Param(id = 3) UserAddress userAddress, @SafeParcelable.Param(id = 4) PaymentMethodToken paymentMethodToken, @SafeParcelable.Param(id = 5) String str2, @SafeParcelable.Param(id = 6) Bundle bundle, @SafeParcelable.Param(id = 7) String str3, @SafeParcelable.Param(id = 8) Bundle bundle2) {
        this.zzbf = str;
        this.zzde = cardInfo;
        this.zzdf = userAddress;
        this.zzbm = paymentMethodToken;
        this.zzbc = str2;
        this.zzdg = bundle;
        this.zzcc = str3;
        this.zzdh = bundle2;
    }

    public static PaymentData fromJson(String str) {
        PaymentData paymentData = new PaymentData();
        com.google.android.gms.common.internal.g.j(str, "paymentDataJson cannot be null!");
        paymentData.zzcc = str;
        return paymentData;
    }

    @Nullable
    public static PaymentData getFromIntent(@NonNull Intent intent) {
        Parcelable.Creator<PaymentData> creator = CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
        return (PaymentData) (byteArrayExtra == null ? null : ai1.b.a(byteArrayExtra, creator));
    }

    @Deprecated
    public final CardInfo getCardInfo() {
        return this.zzde;
    }

    @Nullable
    @Deprecated
    public final String getEmail() {
        return this.zzbf;
    }

    @Nullable
    @Deprecated
    public final Bundle getExtraData() {
        return this.zzdg;
    }

    @Deprecated
    public final String getGoogleTransactionId() {
        return this.zzbc;
    }

    @Nullable
    public final Bundle getLastSavedState() {
        return this.zzdh;
    }

    @Nullable
    @Deprecated
    public final PaymentMethodToken getPaymentMethodToken() {
        return this.zzbm;
    }

    @Nullable
    @Deprecated
    public final UserAddress getShippingAddress() {
        return this.zzdf;
    }

    @Override // com.google.android.gms.wallet.a
    public final void putIntoIntent(@NonNull Intent intent) {
        intent.putExtra("com.google.android.gms.wallet.PaymentData", ai1.b.b(this));
    }

    public final String toJson() {
        return this.zzcc;
    }

    public final PaymentData withLastSavedState(@Nullable Bundle bundle) {
        this.zzdh = bundle;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 1, this.zzbf, false);
        ai1.a.j(parcel, 2, this.zzde, i, false);
        ai1.a.j(parcel, 3, this.zzdf, i, false);
        ai1.a.j(parcel, 4, this.zzbm, i, false);
        ai1.a.k(parcel, 5, this.zzbc, false);
        ai1.a.a(parcel, 6, this.zzdg, false);
        ai1.a.k(parcel, 7, this.zzcc, false);
        ai1.a.a(parcel, 8, this.zzdh, false);
        ai1.a.q(parcel, iP);
    }

    private PaymentData() {
    }
}
