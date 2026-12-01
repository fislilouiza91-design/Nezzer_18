package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.taobao.accs.connection.ConnectionServiceManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "ConnectionInfoCreator")
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new m0();

    @SafeParcelable.Field(id = 1)
    Bundle zza;

    @SafeParcelable.Field(id = 2)
    Feature[] zzb;

    @SafeParcelable.Field(defaultValue = ConnectionServiceManager.TYPE_NONE, id = 3)
    int zzc;

    @Nullable
    @SafeParcelable.Field(id = 4)
    ConnectionTelemetryConfiguration zzd;

    @SafeParcelable.Constructor
    public zzk(@SafeParcelable.Param(id = 1) Bundle bundle, @SafeParcelable.Param(id = 2) Feature[] featureArr, @SafeParcelable.Param(id = 3) int i, @Nullable @SafeParcelable.Param(id = 4) ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.zza = bundle;
        this.zzb = featureArr;
        this.zzc = i;
        this.zzd = connectionTelemetryConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.a(parcel, 1, this.zza, false);
        ai1.a.n(parcel, 2, this.zzb, i);
        int i2 = this.zzc;
        ai1.a.r(parcel, 3, 4);
        parcel.writeInt(i2);
        ai1.a.j(parcel, 4, this.zzd, i, false);
        ai1.a.q(parcel, iP);
    }

    public zzk() {
    }
}
