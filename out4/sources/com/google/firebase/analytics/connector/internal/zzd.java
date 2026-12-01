package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.t0;
import com.google.android.gms.measurement.internal.v5;
import com.google.android.gms.measurement.internal.y5;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzd implements y5 {
    final /* synthetic */ zze zza;

    public zzd(zze zzeVar) {
        this.zza = zzeVar;
    }

    @Override // com.google.android.gms.measurement.internal.y5
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        if (this.zza.zza.contains(str2)) {
            Bundle bundle2 = new Bundle();
            int i = zzc.zza;
            String strA = t0.a(str2, v5.c, v5.a);
            if (strA != null) {
                str2 = strA;
            }
            bundle2.putString(ProtocolConst.KEY_EVENTS, str2);
            this.zza.zzb.onMessageTriggered(2, bundle2);
        }
    }
}
