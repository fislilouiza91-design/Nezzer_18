package com.taobao.message.kit.provider;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.TimeScheduler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DefaultTimeOutScheduleProvider implements TimeOutScheduleProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.kit.provider.TimeOutScheduleProvider
    public TimeScheduler getOutTimeScheduler() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473032574")) {
            return (TimeScheduler) iSurgeon.surgeon$dispatch("-473032574", new Object[]{this});
        }
        return null;
    }
}
