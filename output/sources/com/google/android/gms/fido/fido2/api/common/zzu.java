package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import ki1.f0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "DevicePublicKeyExtensionCreator")
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new f0();

    @NonNull
    @SafeParcelable.Field(getter = "getDevicePublicKey", id = 1)
    private final boolean zza;

    @SafeParcelable.Constructor
    public zzu(@NonNull @SafeParcelable.Param(id = 1) boolean z12) {
        this.zza = Boolean.valueOf(z12).booleanValue();
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof zzu) && this.zza == ((zzu) obj).zza;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.zza)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        boolean z12 = this.zza;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(z12 ? 1 : 0);
        ai1.a.q(parcel, iP);
    }
}
