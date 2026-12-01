package com.uc.webview.internal.setup;

import com.uc.webview.base.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 {
    public final com.uc.webview.base.g a;
    public final AtomicBoolean b;
    public final AtomicInteger c;
    public final StringBuffer d;

    public a0() {
        com.uc.webview.base.g gVar = new com.uc.webview.base.g();
        this.a = gVar;
        this.b = new AtomicBoolean(false);
        this.c = new AtomicInteger(0);
        this.d = new StringBuffer(String.valueOf(gVar.a));
    }

    public final boolean a(int i) {
        return (i & this.c.get()) != 0;
    }

    public final boolean a(int i, String str, boolean z) {
        StringBuilder sbB = com.aliexpress.module.launcher.biz.task.s.b(i, "**reachStatus(", "):", str, ", total:");
        com.uc.webview.base.g gVar = this.a;
        gVar.getClass();
        String strA = com.facebook.m.a(System.currentTimeMillis(), gVar.a, sbB);
        if (a(i)) {
            if (z) {
                return false;
            }
            Log.w("Setup.st", com.uc.webview.base.io.f.a(strA, ", repeat"), new Throwable());
            return false;
        }
        Log.i("Setup.st", strA);
        AtomicInteger atomicInteger = this.c;
        atomicInteger.set(atomicInteger.get() | i);
        StringBuffer stringBuffer = this.d;
        StringBuilder sbA = androidx.appcompat.view.a.a(", ", str, ":");
        com.uc.webview.base.g gVar2 = this.a;
        gVar2.getClass();
        stringBuffer.append(com.facebook.m.a(System.currentTimeMillis(), gVar2.a, sbA));
        com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("ucbsInitStatus", this.d.toString()));
        if (!this.b.get()) {
            return true;
        }
        y yVar = z.a;
        yVar.getClass();
        com.uc.webview.base.task.l.b("Setup.st", new x(yVar, i));
        return true;
    }
}
