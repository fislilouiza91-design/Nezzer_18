package com.google.android.gms.wallet;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends com.google.android.gms.common.api.internal.o<com.google.android.gms.internal.wallet.a, Boolean> {
    public final /* synthetic */ IsReadyToPayRequest d;

    public f(IsReadyToPayRequest isReadyToPayRequest) {
        this.d = isReadyToPayRequest;
    }

    @Override // com.google.android.gms.common.api.internal.o
    public final /* synthetic */ void b(com.google.android.gms.common.api.a.b bVar, xi1.h<Boolean> hVar) throws RemoteException {
        ((com.google.android.gms.internal.wallet.a) bVar).B(this.d, hVar);
    }
}
