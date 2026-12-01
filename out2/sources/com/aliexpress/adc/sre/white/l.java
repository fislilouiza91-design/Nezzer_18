package com.aliexpress.adc.sre.white;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.v;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ WhiteScreenDetectorV2 a;

    public l(WhiteScreenDetectorV2 whiteScreenDetectorV2) {
        this.a = whiteScreenDetectorV2;
    }

    public final void onInVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2100744619")) {
            iSurgeon.surgeon$dispatch("2100744619", new Object[]{this, aVar});
            return;
        }
        WhiteScreenDetectorV2 whiteScreenDetectorV2 = this.a;
        whiteScreenDetectorV2.g = false;
        Long lA = v.a();
        whiteScreenDetectorV2.h().add("0:" + lA);
        kotlin.jvm.internal.i.e(lA, "currentTime");
        whiteScreenDetectorV2.d(lA.longValue());
        whiteScreenDetectorV2.e(DetectTiming.TIME_ON_PAGE_DISAPPEAR);
    }

    public final void onVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243357850")) {
            iSurgeon.surgeon$dispatch("-1243357850", new Object[]{this, aVar});
            return;
        }
        WhiteScreenDetectorV2 whiteScreenDetectorV2 = this.a;
        whiteScreenDetectorV2.g = true;
        Long lA = v.a();
        kotlin.jvm.internal.i.e(lA, "currentTime");
        whiteScreenDetectorV2.o = lA.longValue();
        whiteScreenDetectorV2.h().add("1:" + lA);
    }
}
