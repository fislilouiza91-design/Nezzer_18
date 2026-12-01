package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f46234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f46235c;

    public c(e eVar, IBinder iBinder) {
        this.f46235c = eVar;
        this.f46234b = iBinder;
    }

    @Override // com.google.android.play.core.splitinstall.internal.a1
    public final void a() {
        e eVar = this.f46235c;
        zzbo zzboVarZzb = zzbn.zzb(this.f46234b);
        f fVar = eVar.f46242a;
        fVar.f46262m = zzboVarZzb;
        fVar.f46251b.d("linkToDeath", new Object[0]);
        try {
            fVar.f46262m.asBinder().linkToDeath(fVar.f46259j, 0);
        } catch (RemoteException e12) {
            fVar.f46251b.c(e12, "linkToDeath failed", new Object[0]);
        }
        fVar.f46256g = false;
        Iterator it = fVar.f46253d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        fVar.f46253d.clear();
    }
}
