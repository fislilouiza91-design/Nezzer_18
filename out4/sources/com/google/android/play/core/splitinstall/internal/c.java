package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends a1 {
    public final /* synthetic */ IBinder b;
    public final /* synthetic */ e c;

    public c(e eVar, IBinder iBinder) {
        this.c = eVar;
        this.b = iBinder;
    }

    @Override // com.google.android.play.core.splitinstall.internal.a1
    public final void a() {
        e eVar = this.c;
        zzbo zzboVarZzb = zzbn.zzb(this.b);
        f fVar = eVar.a;
        fVar.m = zzboVarZzb;
        fVar.b.d("linkToDeath", new Object[0]);
        try {
            fVar.m.asBinder().linkToDeath(fVar.j, 0);
        } catch (RemoteException e) {
            fVar.b.c(e, "linkToDeath failed", new Object[0]);
        }
        fVar.g = false;
        Iterator it = fVar.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        fVar.d.clear();
    }
}
