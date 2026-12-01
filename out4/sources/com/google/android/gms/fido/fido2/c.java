package com.google.android.gms.fido.fido2;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.internal.fido.a1;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class c implements m {
    public final /* synthetic */ a a;
    public final /* synthetic */ PublicKeyCredentialCreationOptions b;

    public /* synthetic */ c(a aVar, PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions) {
        this.a = aVar;
        this.b = publicKeyCredentialCreationOptions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.m
    public final void a(com.google.android.gms.common.api.a.b bVar, h hVar) throws RemoteException {
        ((com.google.android.gms.internal.fido.zzs) ((a1) bVar).s()).zzc(new zzf(this.a, hVar), this.b);
    }
}
