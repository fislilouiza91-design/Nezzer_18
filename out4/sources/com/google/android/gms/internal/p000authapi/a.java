package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.common.api.internal.m;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements m {
    public final /* synthetic */ c a;
    public final /* synthetic */ SavePasswordRequest b;

    public /* synthetic */ a(c cVar, SavePasswordRequest savePasswordRequest) {
        this.a = cVar;
        this.b = savePasswordRequest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.m
    public final void a(com.google.android.gms.common.api.a.b bVar, h hVar) throws RemoteException {
        ((zbm) ((o) bVar).s()).zbd(new zbae(this.a, hVar), this.b);
    }
}
