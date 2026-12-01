package com.google.android.gms.wallet.callback;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "PaymentAuthorizationResultCreator")
public class PaymentAuthorizationResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PaymentAuthorizationResult> CREATOR = new j();

    @SafeParcelable.Field(id = 2)
    private Bundle zzdh;

    @SafeParcelable.Field(id = 1)
    private String zzfe;

    @SafeParcelable.Constructor
    public PaymentAuthorizationResult(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) Bundle bundle) {
        this.zzfe = str;
        this.zzdh = bundle;
    }

    public static PaymentAuthorizationResult fromJson(String str) {
        com.google.android.gms.common.internal.g.j(str, "JSON cannot be null!");
        return new PaymentAuthorizationResult(str, null);
    }

    @Nullable
    public Bundle getUpdatedSavedState() {
        return this.zzdh;
    }

    public String toJson() {
        return this.zzfe;
    }

    public PaymentAuthorizationResult withUpdatedSavedState(@Nullable Bundle bundle) {
        this.zzdh = bundle;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 1, this.zzfe, false);
        ai1.a.a(parcel, 2, this.zzdh, false);
        ai1.a.q(parcel, iP);
    }
}
