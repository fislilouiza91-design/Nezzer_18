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

    public void zzb(int i12, Bundle bundle) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        q.f46345c.d("onCancelInstall(%d)", Integer.valueOf(i12));
    }

    public void zzc(Bundle bundle) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        q.f46345c.d("onDeferredInstall", new Object[0]);
    }

    public void zzd(Bundle bundle) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        q.f46345c.d("onDeferredLanguageInstall", new Object[0]);
    }

    public void zze(Bundle bundle) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        q.f46345c.d("onDeferredLanguageUninstall", new Object[0]);
    }

    public void zzf(Bundle bundle) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        q.f46345c.d("onDeferredUninstall", new Object[0]);
    }

    public void zzg(int i12, Bundle bundle) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        q.f46345c.d("onGetSession(%d)", Integer.valueOf(i12));
    }

    public void zzh(List list) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        q.f46345c.d("onGetSessionStates", new Object[0]);
    }

    public void zzi(int i12, Bundle bundle) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        q.f46345c.d("onStartInstall(%d)", Integer.valueOf(i12));
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzj(int i12, Bundle bundle) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        q.f46345c.d("onCompleteInstall(%d)", Integer.valueOf(i12));
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzk(Bundle bundle) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        q.f46345c.d("onCompleteInstallForAppUpdate", new Object[0]);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzl(Bundle bundle) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        int i12 = bundle.getInt("error_code");
        q.f46345c.b("onError(%d)", Integer.valueOf(i12));
        this.zza.c(new SplitInstallException(i12));
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzm(Bundle bundle) throws RemoteException {
        this.zzb.f46348b.d(this.zza);
        q.f46345c.d("onGetSplitsForAppUpdate", new Object[0]);
    }
}
