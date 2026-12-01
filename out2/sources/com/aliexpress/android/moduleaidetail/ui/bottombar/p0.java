package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuBuyNowScene;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ q0 a;

    public p0(q0 q0Var) {
        this.a = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1983736792")) {
            iSurgeon.surgeon$dispatch("1983736792", new Object[]{this});
            return;
        }
        q0 q0Var = this.a;
        if (q0Var.g) {
            q0Var.c(AISkuBuyNowScene.SCENE_PDP_PRELOAD);
            q0Var.c.postDelayed(this, q0Var.d);
        }
    }
}
