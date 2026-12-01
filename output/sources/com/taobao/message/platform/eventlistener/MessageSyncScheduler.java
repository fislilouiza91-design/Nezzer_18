package com.taobao.message.platform.eventlistener;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Scheduler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSyncScheduler implements Scheduler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.kit.core.Scheduler
    public void run(BaseMsgRunnable baseMsgRunnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-866310597")) {
            iSurgeon.surgeon$dispatch("-866310597", new Object[]{this, baseMsgRunnable});
        } else {
            MessageSyncCoordinate.doBackGroundTask(baseMsgRunnable);
        }
    }
}
