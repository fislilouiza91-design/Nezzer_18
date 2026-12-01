package com.google.android.play.core.appupdate;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l extends tj1.j {
    public final /* synthetic */ xi1.h b;
    public final /* synthetic */ String c;
    public final /* synthetic */ m d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, String str, xi1.h hVar, xi1.h hVar2) {
        super(hVar);
        this.d = mVar;
        this.b = hVar2;
        this.c = str;
    }

    @Override // tj1.j
    public final void a() {
        xi1.h hVar = this.b;
        m mVar = this.d;
        try {
            mVar.a.m.zzc(mVar.b, m.b(), new zzp(mVar, hVar));
        } catch (RemoteException e) {
            m.e.b(e, "completeUpdate(%s)", this.c);
            hVar.c(new RuntimeException(e));
        }
    }
}
