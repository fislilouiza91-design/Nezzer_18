package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "DeviceMetaDataRequestCreator")
public final class zzaq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaq> CREATOR = new f();

    @SafeParcelable.VersionField(id = 1)
    final int zza;

    @SafeParcelable.Field(id = 2)
    public final String zzb;

    @SafeParcelable.Constructor
    public zzaq(@SafeParcelable.Param(id = 1) int i12, @SafeParcelable.Param(id = 2) String str) {
        this.zza = 1;
        com.google.android.gms.common.internal.g.i(str);
        this.zzb = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int i13 = this.zza;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(i13);
        ai1.a.k(parcel, 2, this.zzb, false);
        ai1.a.q(parcel, iP);
    }

    public zzaq(String str) {
        this(1, str);
    }
}
