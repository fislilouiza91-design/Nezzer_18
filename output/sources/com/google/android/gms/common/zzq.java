package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "GoogleCertificatesLookupResponseCreator")
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new u();

    @SafeParcelable.Field(getter = "getResult", id = 1)
    private final boolean zza;

    @Nullable
    @SafeParcelable.Field(getter = "getErrorMessage", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getStatusValue", id = 3)
    private final int zzc;

    @SafeParcelable.Field(getter = "getFirstPartyStatusValue", id = 4)
    private final int zzd;

    @SafeParcelable.Constructor
    public zzq(@SafeParcelable.Param(id = 1) boolean z12, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) int i12, @SafeParcelable.Param(id = 4) int i13) {
        this.zza = z12;
        this.zzb = str;
        this.zzc = ar1.e.c(i12) - 1;
        int i14 = 1;
        int[] iArr = {1, 2, 3};
        for (int i15 = 0; i15 < 3; i15++) {
            int i16 = iArr[i15];
            int i17 = i16 - 1;
            if (i16 == 0) {
                throw null;
            }
            if (i17 == i13) {
                i14 = i16;
                break;
            }
        }
        this.zzd = i14 - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        boolean z12 = this.zza;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(z12 ? 1 : 0);
        ai1.a.k(parcel, 2, this.zzb, false);
        int i13 = this.zzc;
        ai1.a.r(parcel, 3, 4);
        parcel.writeInt(i13);
        int i14 = this.zzd;
        ai1.a.r(parcel, 4, 4);
        parcel.writeInt(i14);
        ai1.a.q(parcel, iP);
    }

    @Nullable
    public final String zza() {
        return this.zzb;
    }

    public final boolean zzb() {
        return this.zza;
    }

    public final int zzc() {
        int i12 = this.zzd;
        int[] iArr = {1, 2, 3};
        for (int i13 = 0; i13 < 3; i13++) {
            int i14 = iArr[i13];
            int i15 = i14 - 1;
            if (i14 == 0) {
                throw null;
            }
            if (i15 == i12) {
                return i14;
            }
        }
        return 1;
    }

    public final int zzd() {
        return ar1.e.c(this.zzc);
    }
}
