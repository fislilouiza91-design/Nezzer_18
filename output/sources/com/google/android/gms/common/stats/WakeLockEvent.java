package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "WakeLockEventCreator")
@Deprecated
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new c();

    @SafeParcelable.VersionField(id = 1)
    final int zza;

    @SafeParcelable.Field(getter = "getTimeMillis", id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getEventType", id = 11)
    private final int zzc;

    @SafeParcelable.Field(getter = "getWakeLockName", id = 4)
    private final String zzd;

    @SafeParcelable.Field(getter = "getSecondaryWakeLockName", id = 10)
    private final String zze;

    @SafeParcelable.Field(getter = "getCodePackage", id = 17)
    private final String zzf;

    @SafeParcelable.Field(getter = "getWakeLockType", id = 5)
    private final int zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getCallingPackages", id = 6)
    private final List zzh;

    @SafeParcelable.Field(getter = "getEventKey", id = 12)
    private final String zzi;

    @SafeParcelable.Field(getter = "getElapsedRealtime", id = 8)
    private final long zzj;

    @SafeParcelable.Field(getter = "getDeviceState", id = 14)
    private final int zzk;

    @SafeParcelable.Field(getter = "getHostPackage", id = 13)
    private final String zzl;

    @SafeParcelable.Field(getter = "getBeginPowerPercentage", id = 15)
    private final float zzm;

    @SafeParcelable.Field(getter = "getTimeout", id = 16)
    private final long zzn;

    @SafeParcelable.Field(getter = "getAcquiredWithTimeout", id = 18)
    private final boolean zzo;

    @SafeParcelable.Constructor
    public WakeLockEvent(@SafeParcelable.Param(id = 1) int i12, @SafeParcelable.Param(id = 2) long j12, @SafeParcelable.Param(id = 11) int i13, @SafeParcelable.Param(id = 4) String str, @SafeParcelable.Param(id = 5) int i14, @SafeParcelable.Param(id = 6) @Nullable List list, @SafeParcelable.Param(id = 12) String str2, @SafeParcelable.Param(id = 8) long j13, @SafeParcelable.Param(id = 14) int i15, @SafeParcelable.Param(id = 10) String str3, @SafeParcelable.Param(id = 13) String str4, @SafeParcelable.Param(id = 15) float f12, @SafeParcelable.Param(id = 16) long j14, @SafeParcelable.Param(id = 17) String str5, @SafeParcelable.Param(id = 18) boolean z12) {
        this.zza = i12;
        this.zzb = j12;
        this.zzc = i13;
        this.zzd = str;
        this.zze = str3;
        this.zzf = str5;
        this.zzg = i14;
        this.zzh = list;
        this.zzi = str2;
        this.zzj = j13;
        this.zzk = i15;
        this.zzl = str4;
        this.zzm = f12;
        this.zzn = j14;
        this.zzo = z12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int i13 = this.zza;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(i13);
        long j12 = this.zzb;
        ai1.a.r(parcel, 2, 8);
        parcel.writeLong(j12);
        ai1.a.k(parcel, 4, this.zzd, false);
        int i14 = this.zzg;
        ai1.a.r(parcel, 5, 4);
        parcel.writeInt(i14);
        ai1.a.m(parcel, 6, this.zzh);
        long j13 = this.zzj;
        ai1.a.r(parcel, 8, 8);
        parcel.writeLong(j13);
        ai1.a.k(parcel, 10, this.zze, false);
        int i15 = this.zzc;
        ai1.a.r(parcel, 11, 4);
        parcel.writeInt(i15);
        ai1.a.k(parcel, 12, this.zzi, false);
        ai1.a.k(parcel, 13, this.zzl, false);
        int i16 = this.zzk;
        ai1.a.r(parcel, 14, 4);
        parcel.writeInt(i16);
        float f12 = this.zzm;
        ai1.a.r(parcel, 15, 4);
        parcel.writeFloat(f12);
        long j14 = this.zzn;
        ai1.a.r(parcel, 16, 8);
        parcel.writeLong(j14);
        ai1.a.k(parcel, 17, this.zzf, false);
        boolean z12 = this.zzo;
        ai1.a.r(parcel, 18, 4);
        parcel.writeInt(z12 ? 1 : 0);
        ai1.a.q(parcel, iP);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    @NonNull
    public final String zzc() {
        List list = this.zzh;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        int i12 = this.zzk;
        String str = this.zze;
        String str2 = this.zzl;
        float f12 = this.zzm;
        String str3 = this.zzf;
        int i13 = this.zzg;
        String str4 = this.zzd;
        boolean z12 = this.zzo;
        StringBuilder sbD = com.aliexpress.framework.pojo.b.d(i13, "\t", str4, "\t", "\t");
        sbD.append(strJoin);
        sbD.append("\t");
        sbD.append(i12);
        sbD.append("\t");
        if (str == null) {
            str = "";
        }
        sbD.append(str);
        sbD.append("\t");
        if (str2 == null) {
            str2 = "";
        }
        sbD.append(str2);
        sbD.append("\t");
        sbD.append(f12);
        sbD.append("\t");
        sbD.append(str3 != null ? str3 : "");
        sbD.append("\t");
        sbD.append(z12);
        return sbD.toString();
    }
}
