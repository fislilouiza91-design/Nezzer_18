package com.bumptech.glide.manager;

import android.util.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q.e f41830a;

    public t(q.e eVar) {
        this.f41830a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z12 = this.f41830a.f41822d;
        q.e eVar = this.f41830a;
        eVar.f41822d = eVar.a();
        if (z12 != this.f41830a.f41822d) {
            if (Log.isLoggable("ConnectivityMonitor", 3)) {
                boolean z13 = this.f41830a.f41822d;
            }
            q.e eVar2 = this.f41830a;
            uf1.m.j(new u(eVar2, eVar2.f41822d));
        }
    }
}
