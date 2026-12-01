package com.taobao.message.kit.provider;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DefaultTimeProvider implements TimeProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.kit.provider.TimeProvider
    public long getCurrentTimeStamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2021442789") ? ((Long) iSurgeon.surgeon$dispatch("-2021442789", new Object[]{this})).longValue() : System.currentTimeMillis();
    }
}
