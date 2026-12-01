package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m extends Thread {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1129245840")) {
            iSurgeon.surgeon$dispatch("1129245840", new Object[]{this});
            return;
        }
        super.run();
        d.e("FraudDetectorThread", "doing fraud detect process ...", new Object[0]);
        PreInstalledUtil.b(PreInstalledUtil.GetChannelType.FRAUD_DETECTOR);
    }
}
