package com.google.android.gms.internal.auth;

import android.os.RemoteException;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzbm extends zzbd {
    final /* synthetic */ xi1.h zza;

    public zzbm(n nVar, xi1.h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.zzbg
    public final void zzb(ProxyResponse proxyResponse) throws RemoteException {
        com.google.android.gms.common.api.internal.p.a(new Status(proxyResponse.googlePlayServicesStatusCode), proxyResponse, this.zza);
    }
}
