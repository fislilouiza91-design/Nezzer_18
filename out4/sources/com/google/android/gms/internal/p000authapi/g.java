package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.m;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class g implements m {
    public final /* synthetic */ i a;
    public final /* synthetic */ GetSignInIntentRequest b;

    public /* synthetic */ g(i iVar, GetSignInIntentRequest getSignInIntentRequest) {
        this.a = iVar;
        this.b = getSignInIntentRequest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.m
    public final void a(a.b bVar, h hVar) throws RemoteException {
        ((zbv) ((j) bVar).s()).zbe(new zban(this.a, hVar), this.b);
    }
}
