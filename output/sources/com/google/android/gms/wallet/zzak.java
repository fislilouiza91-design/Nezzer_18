package com.google.android.gms.wallet;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "WebPaymentDataCreator")
@SafeParcelable.Reserved({1})
public final class zzak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzak> CREATOR = new l();

    @SafeParcelable.Field(id = 3)
    private Bundle zzdh;

    @SafeParcelable.Field(id = 2)
    private String zzeo;

    @SafeParcelable.Constructor
    public zzak(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) Bundle bundle) {
        this.zzeo = str;
        this.zzdh = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, this.zzeo, false);
        ai1.a.a(parcel, 3, this.zzdh, false);
        ai1.a.q(parcel, iP);
    }

    private zzak() {
    }
}
