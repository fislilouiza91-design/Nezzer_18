package com.aliexpress.module.imsdk.init;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.LazadaTimeStampManager;
import com.taobao.message.kit.provider.TimeProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class LazadaTimeProvider implements TimeProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.kit.provider.TimeProvider
    public long getCurrentTimeStamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2087408079") ? ((Long) iSurgeon.surgeon$dispatch("-2087408079", new Object[]{this})).longValue() : LazadaTimeStampManager.c().b();
    }
}
