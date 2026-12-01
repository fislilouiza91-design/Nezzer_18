package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2026097590") ? (String) iSurgeon.surgeon$dispatch("-2026097590", new Object[]{this}) : "play";
    }
}
