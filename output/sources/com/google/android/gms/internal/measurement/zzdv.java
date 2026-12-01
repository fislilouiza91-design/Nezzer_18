package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.v9;
import com.google.android.gms.measurement.internal.x5;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzdv extends zzch {
    private final x5 zza;

    public zzdv(x5 x5Var) {
        this.zza = x5Var;
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final int zzd() {
        return System.identityHashCode(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final void zze(String str, String str2, Bundle bundle, long j12) {
        ((v9) this.zza).a(str, str2, bundle, j12);
    }
}
