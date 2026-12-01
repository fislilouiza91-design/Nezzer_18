package com.taobao.message.platform.eventlistener;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.SaturativeExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionSyncCoordinate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static volatile ExecutorService singlePool;

    public static void doBackGroundTask(BaseMsgRunnable baseMsgRunnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914279986")) {
            iSurgeon.surgeon$dispatch("914279986", new Object[]{baseMsgRunnable});
            return;
        }
        if (singlePool == null) {
            synchronized (SaturativeExecutor.class) {
                try {
                    if (singlePool == null) {
                        singlePool = new SaturativeExecutor(1, 1);
                        ((ThreadPoolExecutor) singlePool).allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        singlePool.execute(baseMsgRunnable);
    }
}
