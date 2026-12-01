package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "ShippingAddressRequirementsCreator")
public final class ShippingAddressRequirements extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ShippingAddressRequirements> CREATOR = new i();

    @SafeParcelable.Field(id = 1)
    ArrayList<String> zzec;

    public final class a {
    }

    @SafeParcelable.Constructor
    public ShippingAddressRequirements(@SafeParcelable.Param(id = 1) ArrayList<String> arrayList) {
        this.zzec = arrayList;
    }

    public static a newBuilder() {
        new ShippingAddressRequirements();
        return new a();
    }

    @Nullable
    public final ArrayList<String> getAllowedCountryCodes() {
        return this.zzec;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.m(parcel, 1, this.zzec);
        ai1.a.q(parcel, iP);
    }

    private ShippingAddressRequirements() {
    }
}
