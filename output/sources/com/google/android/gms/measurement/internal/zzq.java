package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "AppMetadataCreator")
@SafeParcelable.Reserved({1, 17, 20})
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new x9();

    @Nullable
    @SafeParcelable.Field(id = 2)
    public final String zza;

    @Nullable
    @SafeParcelable.Field(id = 3)
    public final String zzb;

    @Nullable
    @SafeParcelable.Field(id = 4)
    public final String zzc;

    @Nullable
    @SafeParcelable.Field(id = 5)
    public final String zzd;

    @SafeParcelable.Field(id = 6)
    public final long zze;

    @SafeParcelable.Field(id = 7)
    public final long zzf;

    @Nullable
    @SafeParcelable.Field(id = 8)
    public final String zzg;

    @SafeParcelable.Field(defaultValue = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, id = 9)
    public final boolean zzh;

    @SafeParcelable.Field(id = 10)
    public final boolean zzi;

    @SafeParcelable.Field(defaultValueUnchecked = "Integer.MIN_VALUE", id = 11)
    public final long zzj;

    @Nullable
    @SafeParcelable.Field(id = 12)
    public final String zzk;

    @SafeParcelable.Field(id = 13)
    @Deprecated
    public final long zzl;

    @SafeParcelable.Field(id = 14)
    public final long zzm;

    @SafeParcelable.Field(id = 15)
    public final int zzn;

    @SafeParcelable.Field(defaultValue = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, id = 16)
    public final boolean zzo;

    @SafeParcelable.Field(id = 18)
    public final boolean zzp;

    @Nullable
    @SafeParcelable.Field(id = 19)
    public final String zzq;

    @Nullable
    @SafeParcelable.Field(id = 21)
    public final Boolean zzr;

    @SafeParcelable.Field(id = 22)
    public final long zzs;

    @Nullable
    @SafeParcelable.Field(id = 23)
    public final List zzt;

    @Nullable
    @SafeParcelable.Field(id = 24)
    public final String zzu;

    @SafeParcelable.Field(defaultValue = "", id = 25)
    public final String zzv;

    @SafeParcelable.Field(defaultValue = "", id = 26)
    public final String zzw;

    @Nullable
    @SafeParcelable.Field(id = 27)
    public final String zzx;

    @SafeParcelable.Field(defaultValue = "false", id = 28)
    public final boolean zzy;

    @SafeParcelable.Field(id = 29)
    public final long zzz;

    public zzq(@Nullable String str, @Nullable String str2, @Nullable String str3, long j12, @Nullable String str4, long j13, long j14, @Nullable String str5, boolean z12, boolean z13, @Nullable String str6, long j15, long j16, int i12, boolean z14, boolean z15, @Nullable String str7, @Nullable Boolean bool, long j17, @Nullable List list, @Nullable String str8, String str9, String str10, @Nullable String str11, boolean z16, long j18) {
        com.google.android.gms.common.internal.g.e(str);
        this.zza = str;
        this.zzb = true == TextUtils.isEmpty(str2) ? null : str2;
        this.zzc = str3;
        this.zzj = j12;
        this.zzd = str4;
        this.zze = j13;
        this.zzf = j14;
        this.zzg = str5;
        this.zzh = z12;
        this.zzi = z13;
        this.zzk = str6;
        this.zzl = 0L;
        this.zzm = j16;
        this.zzn = i12;
        this.zzo = z14;
        this.zzp = z15;
        this.zzq = str7;
        this.zzr = bool;
        this.zzs = j17;
        this.zzt = list;
        this.zzu = null;
        this.zzv = str9;
        this.zzw = str10;
        this.zzx = str11;
        this.zzy = z16;
        this.zzz = j18;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, this.zza, false);
        ai1.a.k(parcel, 3, this.zzb, false);
        ai1.a.k(parcel, 4, this.zzc, false);
        ai1.a.k(parcel, 5, this.zzd, false);
        long j12 = this.zze;
        ai1.a.r(parcel, 6, 8);
        parcel.writeLong(j12);
        long j13 = this.zzf;
        ai1.a.r(parcel, 7, 8);
        parcel.writeLong(j13);
        ai1.a.k(parcel, 8, this.zzg, false);
        boolean z12 = this.zzh;
        ai1.a.r(parcel, 9, 4);
        parcel.writeInt(z12 ? 1 : 0);
        boolean z13 = this.zzi;
        ai1.a.r(parcel, 10, 4);
        parcel.writeInt(z13 ? 1 : 0);
        long j14 = this.zzj;
        ai1.a.r(parcel, 11, 8);
        parcel.writeLong(j14);
        ai1.a.k(parcel, 12, this.zzk, false);
        long j15 = this.zzl;
        ai1.a.r(parcel, 13, 8);
        parcel.writeLong(j15);
        long j16 = this.zzm;
        ai1.a.r(parcel, 14, 8);
        parcel.writeLong(j16);
        int i13 = this.zzn;
        ai1.a.r(parcel, 15, 4);
        parcel.writeInt(i13);
        boolean z14 = this.zzo;
        ai1.a.r(parcel, 16, 4);
        parcel.writeInt(z14 ? 1 : 0);
        boolean z15 = this.zzp;
        ai1.a.r(parcel, 18, 4);
        parcel.writeInt(z15 ? 1 : 0);
        ai1.a.k(parcel, 19, this.zzq, false);
        Boolean bool = this.zzr;
        if (bool != null) {
            ai1.a.r(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        long j17 = this.zzs;
        ai1.a.r(parcel, 22, 8);
        parcel.writeLong(j17);
        ai1.a.m(parcel, 23, this.zzt);
        ai1.a.k(parcel, 24, this.zzu, false);
        ai1.a.k(parcel, 25, this.zzv, false);
        ai1.a.k(parcel, 26, this.zzw, false);
        ai1.a.k(parcel, 27, this.zzx, false);
        boolean z16 = this.zzy;
        ai1.a.r(parcel, 28, 4);
        parcel.writeInt(z16 ? 1 : 0);
        long j18 = this.zzz;
        ai1.a.r(parcel, 29, 8);
        parcel.writeLong(j18);
        ai1.a.q(parcel, iP);
    }

    @SafeParcelable.Constructor
    public zzq(@Nullable @SafeParcelable.Param(id = 2) String str, @Nullable @SafeParcelable.Param(id = 3) String str2, @Nullable @SafeParcelable.Param(id = 4) String str3, @Nullable @SafeParcelable.Param(id = 5) String str4, @SafeParcelable.Param(id = 6) long j12, @SafeParcelable.Param(id = 7) long j13, @Nullable @SafeParcelable.Param(id = 8) String str5, @SafeParcelable.Param(id = 9) boolean z12, @SafeParcelable.Param(id = 10) boolean z13, @SafeParcelable.Param(id = 11) long j14, @Nullable @SafeParcelable.Param(id = 12) String str6, @SafeParcelable.Param(id = 13) long j15, @SafeParcelable.Param(id = 14) long j16, @SafeParcelable.Param(id = 15) int i12, @SafeParcelable.Param(id = 16) boolean z14, @SafeParcelable.Param(id = 18) boolean z15, @Nullable @SafeParcelable.Param(id = 19) String str7, @Nullable @SafeParcelable.Param(id = 21) Boolean bool, @SafeParcelable.Param(id = 22) long j17, @Nullable @SafeParcelable.Param(id = 23) List list, @Nullable @SafeParcelable.Param(id = 24) String str8, @SafeParcelable.Param(id = 25) String str9, @SafeParcelable.Param(id = 26) String str10, @SafeParcelable.Param(id = 27) String str11, @SafeParcelable.Param(id = 28) boolean z16, @SafeParcelable.Param(id = 29) long j18) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzj = j14;
        this.zzd = str4;
        this.zze = j12;
        this.zzf = j13;
        this.zzg = str5;
        this.zzh = z12;
        this.zzi = z13;
        this.zzk = str6;
        this.zzl = j15;
        this.zzm = j16;
        this.zzn = i12;
        this.zzo = z14;
        this.zzp = z15;
        this.zzq = str7;
        this.zzr = bool;
        this.zzs = j17;
        this.zzt = list;
        this.zzu = str8;
        this.zzv = str9;
        this.zzw = str10;
        this.zzx = str11;
        this.zzy = z16;
        this.zzz = j18;
    }
}
