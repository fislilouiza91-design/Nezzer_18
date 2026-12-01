package com.bumptech.glide.manager;

import android.util.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements Runnable {
    public final /* synthetic */ q.e a;

    public t(q.e eVar) {
        this.a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.a.d;
        q.e eVar = this.a;
        eVar.d = eVar.a();
        if (z != this.a.d) {
            if (Log.isLoggable("ConnectivityMonitor", 3)) {
                boolean z2 = this.a.d;
            }
            q.e eVar2 = this.a;
            uf1.m.j(new u(eVar2, eVar2.d));
        }
    }
}
