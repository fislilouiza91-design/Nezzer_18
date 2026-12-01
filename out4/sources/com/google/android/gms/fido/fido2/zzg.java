package com.google.android.gms.fido.fido2;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.p;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzg extends com.google.android.gms.internal.fido.zzq {
    final /* synthetic */ h zza;

    public zzg(a aVar, h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.internal.fido.zzr
    public final void zzb(Status status, PendingIntent pendingIntent) throws RemoteException {
        p.a(status, pendingIntent, this.zza);
    }
}
