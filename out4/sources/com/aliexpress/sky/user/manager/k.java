package com.aliexpress.sky.user.manager;

import com.aliexpress.module.windvane.plugin.AEWVNavigationBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                r.h((m61.i) this.b);
                break;
            case 1:
                AEWVNavigationBar.c((Runnable) this.b);
                break;
            case 2:
                pg1.e eVar = (pg1.e) this.b;
                if (!dh1.a.b(pg1.e.class)) {
                    try {
                        kotlin.jvm.internal.i.f(eVar, "this$0");
                        eVar.b();
                    } catch (Throwable th) {
                        dh1.a.a(pg1.e.class, th);
                        return;
                    }
                    break;
                }
                break;
            default:
                vp0.a.a((vp0.a) this.b);
                break;
        }
    }
}
