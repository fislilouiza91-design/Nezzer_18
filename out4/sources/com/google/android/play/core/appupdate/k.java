package com.google.android.play.core.appupdate;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k extends tj1.j {
    public final /* synthetic */ String b;
    public final /* synthetic */ xi1.h c;
    public final /* synthetic */ m d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, String str, xi1.h hVar, xi1.h hVar2) {
        super(hVar);
        this.d = mVar;
        this.b = str;
        this.c = hVar2;
    }

    @Override // tj1.j
    public final void a() {
        xi1.h hVar = this.c;
        m mVar = this.d;
        String str = this.b;
        try {
            mVar.a.m.zzd(mVar.b, m.a(mVar, str), new zzq(mVar, hVar, str));
        } catch (RemoteException e) {
            m.e.b(e, "requestUpdateInfo(%s)", str);
            hVar.c(new RuntimeException(e));
        }
    }
}
