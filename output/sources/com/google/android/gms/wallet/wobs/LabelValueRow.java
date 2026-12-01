package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "LabelValueRowCreator")
@SafeParcelable.Reserved({1})
public final class LabelValueRow extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LabelValueRow> CREATOR = new c();

    @SafeParcelable.Field(id = 2)
    @Deprecated
    String zzfq;

    @SafeParcelable.Field(id = 3)
    @Deprecated
    String zzfr;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 4)
    ArrayList<LabelValue> zzfs;

    public final class a {
    }

    @SafeParcelable.Constructor
    public LabelValueRow(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) ArrayList<LabelValue> arrayList) {
        this.zzfq = str;
        this.zzfr = str2;
        this.zzfs = arrayList;
    }

    public static a newBuilder() {
        new LabelValueRow();
        return new a();
    }

    public final ArrayList<LabelValue> getColumns() {
        return this.zzfs;
    }

    @Deprecated
    public final String getHexBackgroundColor() {
        return this.zzfr;
    }

    @Deprecated
    public final String getHexFontColor() {
        return this.zzfq;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, this.zzfq, false);
        ai1.a.k(parcel, 3, this.zzfr, false);
        ai1.a.o(parcel, 4, this.zzfs, false);
        ai1.a.q(parcel, iP);
    }

    public LabelValueRow() {
        this.zzfs = new ArrayList<>();
    }
}
