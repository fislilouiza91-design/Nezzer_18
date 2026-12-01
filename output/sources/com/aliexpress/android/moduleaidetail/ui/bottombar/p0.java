package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f21182a;

    public p0(q0 q0Var) {
        this.f21182a = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1983736792")) {
            iSurgeon.surgeon$dispatch("1983736792", new Object[]{this});
            return;
        }
        q0 q0Var = this.f21182a;
        if (q0Var.f21190g) {
            q0Var.c("pdp_preload");
            q0Var.f21186c.postDelayed(this, q0Var.f21187d);
        }
    }
}
