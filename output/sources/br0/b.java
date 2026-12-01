package br0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final jg1.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1985588719") ? (jg1.a) iSurgeon.surgeon$dispatch("-1985588719", new Object[]{this, "imgsearch"}) : new com.aliexpress.module.imagesearch.adpater.a();
    }
}
