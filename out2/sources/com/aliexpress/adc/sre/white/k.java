package com.aliexpress.adc.sre.white;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements as.k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ WhiteScreenDetectorV2 a;

    public k(WhiteScreenDetectorV2 whiteScreenDetectorV2) {
        this.a = whiteScreenDetectorV2;
    }

    @Override // as.k
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "435126544")) {
            iSurgeon.surgeon$dispatch("435126544", new Object[]{this});
        } else {
            this.a.e(DetectTiming.TIME_ON_PAGE_RENDER_END);
        }
    }
}
