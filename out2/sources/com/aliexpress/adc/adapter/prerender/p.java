package com.aliexpress.adc.adapter.prerender;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p implements cr.d.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ o a;

    public p(o oVar) {
        this.a = oVar;
    }

    @Override // cr.d.a
    public final void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1370197590")) {
            iSurgeon.surgeon$dispatch("-1370197590", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        o oVar = this.a;
        oVar.c.set(true);
        com.aliexpress.adc.utils.d.p("home launched preRender task:" + z);
        oVar.c();
    }
}
