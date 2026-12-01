package com.aliexpress.adc.adapter.prerender;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.TaskUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n implements ag0.e.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ o a;

    public static final class a implements pp.h.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ o a;

        public a(o oVar) {
            this.a = oVar;
        }

        public static void b(o oVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-742263775")) {
                iSurgeon.surgeon$dispatch("-742263775", new Object[]{oVar});
                return;
            }
            kotlin.jvm.internal.i.f(oVar, "this$0");
            com.aliexpress.adc.utils.d.p("reset needWaitCookieUpdate");
            oVar.f.set(false);
            oVar.c();
        }

        @Override // pp.h.a
        public final void a(int i, boolean z) {
            int i2 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1449714580")) {
                iSurgeon.surgeon$dispatch("1449714580", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i)});
                return;
            }
            o oVar = this.a;
            if (z) {
                oVar.f.set(true);
                TaskUtil.n("PreRender", new m(oVar, i2), 1500L);
            }
            com.aliexpress.adc.utils.d.p("needDelayPreRender: " + oVar.f);
        }
    }

    public n(o oVar) {
        this.a = oVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-649854727")) {
            iSurgeon.surgeon$dispatch("-649854727", new Object[]{this});
            return;
        }
        com.aliexpress.adc.utils.d.p("onUpdateStart");
        o oVar = this.a;
        pp.h.b bVar = oVar.e;
        if (bVar != null) {
            bVar.a(new a(oVar));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286339232")) {
            iSurgeon.surgeon$dispatch("-286339232", new Object[]{this});
            return;
        }
        com.aliexpress.adc.utils.d.p("onUpdateEnd，execute prerender task");
        o oVar = this.a;
        oVar.f.set(false);
        oVar.c();
    }
}
