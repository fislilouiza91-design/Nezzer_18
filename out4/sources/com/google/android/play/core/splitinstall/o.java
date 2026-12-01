package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.splitinstall.internal.a1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o extends a1 {
    public final /* synthetic */ xi1.h b;
    public final /* synthetic */ q c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, xi1.h hVar, xi1.h hVar2) {
        super(hVar);
        this.c = qVar;
        this.b = hVar2;
    }

    @Override // com.google.android.play.core.splitinstall.internal.a1
    public final void a() {
        xi1.h hVar = this.b;
        try {
            q qVar = this.c;
            qVar.b.m.zzi(qVar.a, new zzaz(qVar, hVar));
        } catch (RemoteException e) {
            q.c.c(e, "getSessionStates", new Object[0]);
            hVar.c(new RuntimeException(e));
        }
    }
}
