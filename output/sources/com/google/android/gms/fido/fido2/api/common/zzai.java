package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "PrfExtensionCreator")
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new ki1.f();

    @NonNull
    @SafeParcelable.Field(getter = "getEvaluationPoints", id = 1)
    private final byte[][] zza;

    @SafeParcelable.Constructor
    public zzai(@NonNull @SafeParcelable.Param(id = 1) byte[][] bArr) {
        com.google.android.gms.common.internal.g.b(bArr != null);
        com.google.android.gms.common.internal.g.b(1 == ((bArr.length & 1) ^ 1));
        int i12 = 0;
        while (i12 < bArr.length) {
            com.google.android.gms.common.internal.g.b(i12 == 0 || bArr[i12] != null);
            int i13 = i12 + 1;
            com.google.android.gms.common.internal.g.b(bArr[i13] != null);
            int length = bArr[i13].length;
            com.google.android.gms.common.internal.g.b(length == 32 || length == 64);
            i12 += 2;
        }
        this.zza = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof zzai) {
            return Arrays.deepEquals(this.zza, ((zzai) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (byte[] bArr : this.zza) {
            iHashCode ^= Arrays.hashCode(new Object[]{bArr});
        }
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        byte[][] bArr = this.zza;
        if (bArr != null) {
            int iP2 = ai1.a.p(parcel, 1);
            parcel.writeInt(bArr.length);
            for (byte[] bArr2 : bArr) {
                parcel.writeByteArray(bArr2);
            }
            ai1.a.q(parcel, iP2);
        }
        ai1.a.q(parcel, iP);
    }
}
