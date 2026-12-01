package com.google.android.gms.internal.auth;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzbn extends zzbd {
    final /* synthetic */ xi1.h zza;

    public zzbn(n nVar, xi1.h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.zzbg
    public final void zzc(String str) throws RemoteException {
        com.google.android.gms.common.api.internal.p.a(str != null ? Status.RESULT_SUCCESS : new Status(3006), str, this.zza);
    }
}
