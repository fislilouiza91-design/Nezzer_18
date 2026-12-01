package com.uc.webview.internal;

import com.uc.webview.base.Log;
import com.uc.webview.internal.setup.d1;
import com.uc.webview.internal.setup.e1;
import com.uc.webview.internal.setup.s0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements Runnable {
    public final /* synthetic */ k a;

    public j(k kVar) {
        this.a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getClass();
        e1 e1Var = d1.a;
        if (e1Var.b.a(16384, "FIRST_U4WV", false)) {
            com.uc.webview.internal.stats.j.a(false);
        }
        try {
            s0 s0VarB = e1Var.b();
            com.uc.webview.base.io.g gVar = s0VarB != null ? s0VarB.m : null;
            if (gVar != null) {
                gVar.c();
            }
        } catch (Throwable th) {
            Log.d("WebViewStatusMonitor", "markFirstU4WvFin failed", th);
        }
    }
}
