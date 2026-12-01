package com.aliexpress.adc.sre.white;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements as.j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ WhiteScreenDetectorV2 a;

    public j(WhiteScreenDetectorV2 whiteScreenDetectorV2) {
        this.a = whiteScreenDetectorV2;
    }

    @Override // as.j
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418141312")) {
            iSurgeon.surgeon$dispatch("418141312", new Object[]{this});
        } else {
            this.a.e(DetectTiming.TIME_ON_USR_INTERACT);
        }
    }
}
