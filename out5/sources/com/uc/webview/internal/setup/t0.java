package com.uc.webview.internal.setup;

import com.uc.webview.base.timing.StartupTimingKeys;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t0 implements Runnable {
    public final /* synthetic */ u0 a;

    public t0(u0 u0Var) {
        this.a = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.uc.webview.base.io.g gVar;
        u0 u0Var = this.a;
        s0 s0Var = u0Var.c;
        if (s0Var.v && (gVar = s0Var.m) != null) {
            gVar.a();
        }
        String strPath = s0Var.path();
        com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("wk_ucbsRCIBase", s0Var.a()));
        if (strPath == null) {
            strPath = "null";
        }
        com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("ucbsRCIDir", strPath));
        com.uc.webview.base.timing.d.a(s0Var.d ? 1L : 0L, StartupTimingKeys.IS_REUSED);
        com.uc.webview.base.timing.d.a(s0Var.f ? 1L : 0L, StartupTimingKeys.IS_FIRST_USED);
        com.uc.webview.base.timing.d.a(s0Var.c, StartupTimingKeys.INTEGRATION_TYPE);
        com.uc.webview.base.timing.d.a(s0Var.b, StartupTimingKeys.CAPABILITY_TYPE);
        com.uc.webview.base.timing.d.a(s0Var.v ? 0L : 1L, StartupTimingKeys.NEED_VERIFY);
        com.uc.webview.base.timing.d.a(u0Var.d, StartupTimingKeys.DECIDE_RCI_REASON);
    }
}
