package com.taobao.message.msgboxtree.engine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Config {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean onlyFirst;

    public Config() {
    }

    public boolean isOnlyFirst() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-145279854") ? ((Boolean) iSurgeon.surgeon$dispatch("-145279854", new Object[]{this})).booleanValue() : this.onlyFirst;
    }

    public Config(boolean z12) {
        this.onlyFirst = z12;
    }
}
