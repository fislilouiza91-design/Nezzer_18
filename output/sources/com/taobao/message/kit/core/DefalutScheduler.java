package com.taobao.message.kit.core;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DefalutScheduler implements Scheduler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.kit.core.Scheduler
    public void run(BaseMsgRunnable baseMsgRunnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1398912620")) {
            iSurgeon.surgeon$dispatch("1398912620", new Object[]{this, baseMsgRunnable});
        } else {
            Coordinator.doBackGroundSerialTask(baseMsgRunnable);
        }
    }
}
