package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.splitinstall.internal.a1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p extends a1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ xi1.h c;
    public final /* synthetic */ q d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, xi1.h hVar, int i, xi1.h hVar2) {
        super(hVar);
        this.d = qVar;
        this.b = i;
        this.c = hVar2;
    }

    @Override // com.google.android.play.core.splitinstall.internal.a1
    public final void a() {
        xi1.h hVar = this.c;
        int i = this.b;
        q qVar = this.d;
        try {
            qVar.b.m.zzc(qVar.a, i, q.c(), new zzat(qVar, hVar));
        } catch (RemoteException e) {
            q.c.c(e, "cancelInstall(%d)", Integer.valueOf(i));
            hVar.c(new RuntimeException(e));
        }
    }
}
