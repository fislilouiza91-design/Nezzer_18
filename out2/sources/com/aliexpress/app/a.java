package com.aliexpress.app;

import com.aliexpress.module.launcher.perf.PerfOptimize;
import pp.h;
import t90.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ a(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AEApp aEApp = AEApp.p;
                PerfOptimize.b();
                m.a(com.aidc.immortal.a.a);
                break;
            default:
                h.a();
                break;
        }
    }
}
