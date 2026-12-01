package com.aliexpress.app;

import com.aliexpress.module.launcher.perf.PerfOptimize;
import pp.h;
import t90.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24982a;

    public /* synthetic */ a(int i12) {
        this.f24982a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24982a) {
            case 0:
                AEApp aEApp = AEApp.f24978p;
                PerfOptimize.b();
                m.a(com.aidc.immortal.a.f8351a);
                break;
            default:
                h.a();
                break;
        }
    }
}
