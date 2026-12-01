package com.google.android.gms.internal.measurement;

import ai1.a;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "InitializationParamsCreator")
public final class zzcl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcl> CREATOR = new zzcm();

    @SafeParcelable.Field(id = 1)
    public final long zza;

    @SafeParcelable.Field(id = 2)
    public final long zzb;

    @SafeParcelable.Field(id = 3)
    public final boolean zzc;

    @Nullable
    @SafeParcelable.Field(id = 4)
    public final String zzd;

    @Nullable
    @SafeParcelable.Field(id = 5)
    public final String zze;

    @Nullable
    @SafeParcelable.Field(id = 6)
    public final String zzf;

    @Nullable
    @SafeParcelable.Field(id = 7)
    public final Bundle zzg;

    @Nullable
    @SafeParcelable.Field(id = 8)
    public final String zzh;

    @SafeParcelable.Constructor
    public zzcl(@SafeParcelable.Param(id = 1) long j12, @SafeParcelable.Param(id = 2) long j13, @SafeParcelable.Param(id = 3) boolean z12, @Nullable @SafeParcelable.Param(id = 4) String str, @Nullable @SafeParcelable.Param(id = 5) String str2, @Nullable @SafeParcelable.Param(id = 6) String str3, @Nullable @SafeParcelable.Param(id = 7) Bundle bundle, @Nullable @SafeParcelable.Param(id = 8) String str4) {
        this.zza = j12;
        this.zzb = j13;
        this.zzc = z12;
        this.zzd = str;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = bundle;
        this.zzh = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = a.p(parcel, 20293);
        long j12 = this.zza;
        a.r(parcel, 1, 8);
        parcel.writeLong(j12);
        long j13 = this.zzb;
        a.r(parcel, 2, 8);
        parcel.writeLong(j13);
        boolean z12 = this.zzc;
        a.r(parcel, 3, 4);
        parcel.writeInt(z12 ? 1 : 0);
        a.k(parcel, 4, this.zzd, false);
        a.k(parcel, 5, this.zze, false);
        a.k(parcel, 6, this.zzf, false);
        a.a(parcel, 7, this.zzg, false);
        a.k(parcel, 8, this.zzh, false);
        a.q(parcel, iP);
    }
}
