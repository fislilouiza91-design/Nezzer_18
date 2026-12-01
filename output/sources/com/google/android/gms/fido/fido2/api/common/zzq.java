package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import ki1.d0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "CableAuthenticationDataCreator")
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new d0();

    @SafeParcelable.Field(getter = "getVersion", id = 1)
    private final long zza;

    @NonNull
    @SafeParcelable.Field(getter = "getClientEid", id = 2)
    private final byte[] zzb;

    @NonNull
    @SafeParcelable.Field(getter = "getAuthenticatorEid", id = 3)
    private final byte[] zzc;

    @NonNull
    @SafeParcelable.Field(getter = "getSessionPreKey", id = 4)
    private final byte[] zzd;

    @SafeParcelable.Constructor
    public zzq(@SafeParcelable.Param(id = 1) long j12, @NonNull @SafeParcelable.Param(id = 2) byte[] bArr, @NonNull @SafeParcelable.Param(id = 3) byte[] bArr2, @NonNull @SafeParcelable.Param(id = 4) byte[] bArr3) {
        this.zza = j12;
        com.google.android.gms.common.internal.g.i(bArr);
        this.zzb = bArr;
        com.google.android.gms.common.internal.g.i(bArr2);
        this.zzc = bArr2;
        com.google.android.gms.common.internal.g.i(bArr3);
        this.zzd = bArr3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.zza == zzqVar.zza && Arrays.equals(this.zzb, zzqVar.zzb) && Arrays.equals(this.zzc, zzqVar.zzc) && Arrays.equals(this.zzd, zzqVar.zzd);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.zza), this.zzb, this.zzc, this.zzd});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        long j12 = this.zza;
        ai1.a.r(parcel, 1, 8);
        parcel.writeLong(j12);
        ai1.a.b(parcel, 2, this.zzb, false);
        ai1.a.b(parcel, 3, this.zzc, false);
        ai1.a.b(parcel, 4, this.zzd, false);
        ai1.a.q(parcel, iP);
    }
}
