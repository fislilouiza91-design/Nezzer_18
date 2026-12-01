package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q0 extends o {
    public final /* synthetic */ o.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(o.a aVar, Feature[] featureArr, boolean z, int i) {
        super(featureArr, z, i);
        this.d = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.o
    public final void b(com.google.android.gms.common.api.a.b bVar, xi1.h hVar) throws RemoteException {
        this.d.a.a(bVar, hVar);
    }
}
