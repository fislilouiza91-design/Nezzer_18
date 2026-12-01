package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.appupdate.internal.zzg;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class zzo extends zzg {
    final tj1.i zza;
    final xi1.h zzb;
    final /* synthetic */ m zzc;

    public zzo(m mVar, tj1.i iVar, xi1.h hVar) {
        this.zzc = mVar;
        this.zza = iVar;
        this.zzb = hVar;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzh
    public void zzb(Bundle bundle) throws RemoteException {
        this.zzc.a.c(this.zzb);
        this.zza.c("onCompleteUpdate", new Object[0]);
    }

    @Override // com.google.android.play.core.appupdate.internal.zzh
    public void zzc(Bundle bundle) throws RemoteException {
        this.zzc.a.c(this.zzb);
        this.zza.c("onRequestInfo", new Object[0]);
    }
}
