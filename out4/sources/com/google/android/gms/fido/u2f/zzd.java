package com.google.android.gms.fido.u2f;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.internal.fido.b1;
import com.google.android.gms.internal.fido.zzu;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzd extends zzu {
    final /* synthetic */ h zza;

    public zzd(a aVar, h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.internal.fido.zzv
    public final void zzb(Status status, PendingIntent pendingIntent) throws RemoteException {
        p.a(status, new b1(), this.zza);
    }
}
