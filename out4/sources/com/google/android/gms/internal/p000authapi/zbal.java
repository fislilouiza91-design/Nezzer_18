package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.p;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zbal extends zbk {
    final /* synthetic */ h zba;

    public zbal(i iVar, h hVar) {
        this.zba = hVar;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbl
    public final void zbb(Status status, BeginSignInResult beginSignInResult) throws RemoteException {
        p.a(status, beginSignInResult, this.zba);
    }
}
