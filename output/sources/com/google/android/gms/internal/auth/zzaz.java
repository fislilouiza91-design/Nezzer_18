package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "SendDataRequestCreator")
public final class zzaz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaz> CREATOR = new i();

    @SafeParcelable.VersionField(id = 1)
    final int zza;

    @SafeParcelable.Field(id = 2)
    public final String zzb;

    @SafeParcelable.Field(id = 3)
    public final byte[] zzc;

    @SafeParcelable.Constructor
    public zzaz(@SafeParcelable.Param(id = 1) int i12, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) byte[] bArr) {
        this.zza = 1;
        com.google.android.gms.common.internal.g.i(str);
        this.zzb = str;
        com.google.android.gms.common.internal.g.i(bArr);
        this.zzc = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int i13 = this.zza;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(i13);
        ai1.a.k(parcel, 2, this.zzb, false);
        ai1.a.b(parcel, 3, this.zzc, false);
        ai1.a.q(parcel, iP);
    }

    public zzaz(String str, byte[] bArr) {
        this(1, str, bArr);
    }
}
