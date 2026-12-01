package com.aliexpress.sky.user.manager;

import com.aliexpress.module.windvane.plugin.AEWVNavigationBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39402b;

    public /* synthetic */ k(Object obj, int i12) {
        this.f39401a = i12;
        this.f39402b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39401a) {
            case 0:
                r.h((m61.i) this.f39402b);
                break;
            case 1:
                AEWVNavigationBar.m136runOnUi$lambda9((Runnable) this.f39402b);
                break;
            case 2:
                pg1.e this$0 = (pg1.e) this.f39402b;
                if (!dh1.a.b(pg1.e.class)) {
                    try {
                        kotlin.jvm.internal.i.f(this$0, "this$0");
                        this$0.b();
                    } catch (Throwable th2) {
                        dh1.a.a(pg1.e.class, th2);
                        return;
                    }
                    break;
                }
                break;
            default:
                vp0.a.a((vp0.a) this.f39402b);
                break;
        }
    }
}
