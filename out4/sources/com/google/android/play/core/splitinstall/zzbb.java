package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.splitinstall.internal.zzbp;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class zzbb extends zzbp {
    final xi1.h zza;
    final /* synthetic */ q zzb;

    public zzbb(q qVar, xi1.h hVar) {
        this.zzb = qVar;
        this.zza = hVar;
    }

    public void zzb(int i, Bundle bundle) throws RemoteException {
        this.zzb.b.d(this.zza);
        q.c.d("onCancelInstall(%d)", Integer.valueOf(i));
    }

    public void zzc(Bundle bundle) throws RemoteException {
        this.zzb.b.d(this.zza);
        q.c.d("onDeferredInstall", new Object[0]);
    }

    public void zzd(Bundle bundle) throws RemoteException {
        this.zzb.b.d(this.zza);
        q.c.d("onDeferredLanguageInstall", new Object[0]);
    }

    public void zze(Bundle bundle) throws RemoteException {
        this.zzb.b.d(this.zza);
        q.c.d("onDeferredLanguageUninstall", new Object[0]);
    }

    public void zzf(Bundle bundle) throws RemoteException {
        this.zzb.b.d(this.zza);
        q.c.d("onDeferredUninstall", new Object[0]);
    }

    public void zzg(int i, Bundle bundle) throws RemoteException {
        this.zzb.b.d(this.zza);
        q.c.d("onGetSession(%d)", Integer.valueOf(i));
    }

    public void zzh(List list) throws RemoteException {
        this.zzb.b.d(this.zza);
        q.c.d("onGetSessionStates", new Object[0]);
    }

    public void zzi(int i, Bundle bundle) throws RemoteException {
        this.zzb.b.d(this.zza);
        q.c.d("onStartInstall(%d)", Integer.valueOf(i));
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzj(int i, Bundle bundle) throws RemoteException {
        this.zzb.b.d(this.zza);
        q.c.d("onCompleteInstall(%d)", Integer.valueOf(i));
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzk(Bundle bundle) throws RemoteException {
        this.zzb.b.d(this.zza);
        q.c.d("onCompleteInstallForAppUpdate", new Object[0]);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzl(Bundle bundle) throws RemoteException {
        this.zzb.b.d(this.zza);
        int i = bundle.getInt("error_code");
        q.c.b("onError(%d)", Integer.valueOf(i));
        this.zza.c(new SplitInstallException(i));
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzm(Bundle bundle) throws RemoteException {
        this.zzb.b.d(this.zza);
        q.c.d("onGetSplitsForAppUpdate", new Object[0]);
    }
}
