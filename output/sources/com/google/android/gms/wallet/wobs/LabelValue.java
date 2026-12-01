package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "LabelValueCreator")
@SafeParcelable.Reserved({1})
public final class LabelValue extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LabelValue> CREATOR = new b();

    @SafeParcelable.Field(id = 2)
    private String label;

    @SafeParcelable.Field(id = 3)
    private String value;

    @SafeParcelable.Constructor
    public LabelValue(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2) {
        this.label = str;
        this.value = str2;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, this.label, false);
        ai1.a.k(parcel, 3, this.value, false);
        ai1.a.q(parcel, iP);
    }

    public LabelValue() {
    }
}
