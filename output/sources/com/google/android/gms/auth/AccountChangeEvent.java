package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "AccountChangeEventCreator")
public class AccountChangeEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountChangeEvent> CREATOR = new b();

    @SafeParcelable.VersionField(id = 1)
    final int zza;

    @SafeParcelable.Field(id = 2)
    final long zzb;

    @SafeParcelable.Field(id = 3)
    final String zzc;

    @SafeParcelable.Field(id = 4)
    final int zzd;

    @SafeParcelable.Field(id = 5)
    final int zze;

    @SafeParcelable.Field(id = 6)
    final String zzf;

    @SafeParcelable.Constructor
    public AccountChangeEvent(@SafeParcelable.Param(id = 1) int i12, @SafeParcelable.Param(id = 2) long j12, @SafeParcelable.Param(id = 3) String str, @SafeParcelable.Param(id = 4) int i13, @SafeParcelable.Param(id = 5) int i14, @SafeParcelable.Param(id = 6) String str2) {
        this.zza = i12;
        this.zzb = j12;
        com.google.android.gms.common.internal.g.i(str);
        this.zzc = str;
        this.zzd = i13;
        this.zze = i14;
        this.zzf = str2;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof AccountChangeEvent)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        AccountChangeEvent accountChangeEvent = (AccountChangeEvent) obj;
        return this.zza == accountChangeEvent.zza && this.zzb == accountChangeEvent.zzb && com.google.android.gms.common.internal.f.a(this.zzc, accountChangeEvent.zzc) && this.zzd == accountChangeEvent.zzd && this.zze == accountChangeEvent.zze && com.google.android.gms.common.internal.f.a(this.zzf, accountChangeEvent.zzf);
    }

    @NonNull
    public String getAccountName() {
        return this.zzc;
    }

    @NonNull
    public String getChangeData() {
        return this.zzf;
    }

    public int getChangeType() {
        return this.zzd;
    }

    public int getEventIndex() {
        return this.zze;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.zza), Long.valueOf(this.zzb), this.zzc, Integer.valueOf(this.zzd), Integer.valueOf(this.zze), this.zzf});
    }

    @NonNull
    public String toString() {
        String str;
        int i12 = this.zzd;
        if (i12 == 1) {
            str = "ADDED";
        } else if (i12 == 2) {
            str = "REMOVED";
        } else if (i12 != 3) {
            str = i12 != 4 ? GrsBaseInfo.CountryCodeSource.UNKNOWN : "RENAMED_TO";
        } else {
            str = "RENAMED_FROM";
        }
        String str2 = this.zzc;
        String str3 = this.zzf;
        int i13 = this.zze;
        StringBuilder sbC = ag0.i.c("AccountChangeEvent {accountName = ", str2, ", changeType = ", str, ", changeData = ");
        sbC.append(str3);
        sbC.append(", eventIndex = ");
        sbC.append(i13);
        sbC.append("}");
        return sbC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int i13 = this.zza;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(i13);
        long j12 = this.zzb;
        ai1.a.r(parcel, 2, 8);
        parcel.writeLong(j12);
        ai1.a.k(parcel, 3, this.zzc, false);
        int i14 = this.zzd;
        ai1.a.r(parcel, 4, 4);
        parcel.writeInt(i14);
        int i15 = this.zze;
        ai1.a.r(parcel, 5, 4);
        parcel.writeInt(i15);
        ai1.a.k(parcel, 6, this.zzf, false);
        ai1.a.q(parcel, iP);
    }

    public AccountChangeEvent(long j12, @NonNull String str, int i12, int i13, @NonNull String str2) {
        this.zza = 1;
        this.zzb = j12;
        com.google.android.gms.common.internal.g.i(str);
        this.zzc = str;
        this.zzd = i12;
        this.zze = i13;
        this.zzf = str2;
    }
}
