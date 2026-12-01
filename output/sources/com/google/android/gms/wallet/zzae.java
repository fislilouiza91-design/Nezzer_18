package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "ProxyCardCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public final class zzae extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzae> CREATOR = new h();

    @SafeParcelable.Field(id = 2)
    private String zzdy;

    @SafeParcelable.Field(id = 3)
    private String zzdz;

    @SafeParcelable.Field(id = 4)
    private int zzea;

    @SafeParcelable.Field(id = 5)
    private int zzeb;

    @SafeParcelable.Constructor
    public zzae(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) int i12, @SafeParcelable.Param(id = 5) int i13) {
        this.zzdy = str;
        this.zzdz = str2;
        this.zzea = i12;
        this.zzeb = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, this.zzdy, false);
        ai1.a.k(parcel, 3, this.zzdz, false);
        int i13 = this.zzea;
        ai1.a.r(parcel, 4, 4);
        parcel.writeInt(i13);
        int i14 = this.zzeb;
        ai1.a.r(parcel, 5, 4);
        parcel.writeInt(i14);
        ai1.a.q(parcel, iP);
    }
}
