package com.google.android.gms.wallet.callback;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "IntermediatePaymentDataCreator")
public class IntermediatePaymentData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<IntermediatePaymentData> CREATOR = new i();

    @SafeParcelable.Field(id = 2)
    private Bundle zzdh;

    @SafeParcelable.Field(id = 1)
    private String zzfe;

    @SafeParcelable.Constructor
    public IntermediatePaymentData(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) Bundle bundle) {
        this.zzfe = str;
        this.zzdh = bundle;
    }

    public static IntermediatePaymentData fromJson(String str) {
        com.google.android.gms.common.internal.g.j(str, "JSON cannot be null!");
        return new IntermediatePaymentData(str, null);
    }

    @Nullable
    public Bundle getLastSavedState() {
        return this.zzdh;
    }

    public String toJson() {
        return this.zzfe;
    }

    public IntermediatePaymentData withLastSavedState(@Nullable Bundle bundle) {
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
