package com.taobao.message.msgboxtree.engine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.SaturativeExecutor;
import com.taobao.message.kit.core.Scheduler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultScheduler implements Scheduler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static volatile ExecutorService pool;

    @Override // com.taobao.message.kit.core.Scheduler
    public void run(BaseMsgRunnable baseMsgRunnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "363117147")) {
            iSurgeon.surgeon$dispatch("363117147", new Object[]{this, baseMsgRunnable});
            return;
        }
        if (pool == null) {
            synchronized (SaturativeExecutor.class) {
                try {
                    if (pool == null) {
                        pool = new SaturativeExecutor(4, 8);
                        ((ThreadPoolExecutor) pool).allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        pool.execute(baseMsgRunnable);
    }
}
