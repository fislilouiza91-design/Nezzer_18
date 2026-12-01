package com.ahe.jscore.sdk.pool;

import com.ahe.jscore.sdk.util.RVLogUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class AHESafeRunnable implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.lang.Runnable
    public void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1152504754")) {
            iSurgeon.surgeon$dispatch("-1152504754", new Object[]{this});
            return;
        }
        try {
            safeRun();
        } catch (Throwable th2) {
            th2.printStackTrace();
            RVLogUtil.printWarnLog(RVLogUtil.RVLogType.NativeError, th2.getMessage());
        }
    }

    public abstract void safeRun() throws Throwable;
}
