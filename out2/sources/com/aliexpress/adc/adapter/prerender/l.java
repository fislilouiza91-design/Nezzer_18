package com.aliexpress.adc.adapter.prerender;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l extends android.taobao.windvane.webview.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ o a;

    public l(o oVar) {
        this.a = oVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1712793681")) {
            iSurgeon.surgeon$dispatch("-1712793681", new Object[]{this});
            return;
        }
        o oVar = this.a;
        oVar.b.set(true);
        com.aliexpress.adc.utils.d.p("uc ready preRender task");
        oVar.c();
    }
}
