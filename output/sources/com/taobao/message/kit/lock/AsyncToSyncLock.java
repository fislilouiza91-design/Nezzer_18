package com.taobao.message.kit.lock;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AsyncToSyncLock {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private CountDownLatch mCountDownLatch = new CountDownLatch(1);
    private volatile boolean mFlag = false;

    public void tryNotify() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771036818")) {
            iSurgeon.surgeon$dispatch("-1771036818", new Object[]{this});
        } else {
            this.mFlag = true;
            this.mCountDownLatch.countDown();
        }
    }

    public void tryWait() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505448894")) {
            iSurgeon.surgeon$dispatch("-505448894", new Object[]{this});
        } else {
            tryWait(10L);
        }
    }

    public void tryWait(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1510983874")) {
            iSurgeon.surgeon$dispatch("1510983874", new Object[]{this, Long.valueOf(j12)});
            return;
        }
        if (this.mFlag) {
            return;
        }
        try {
            if (j12 <= 0) {
                this.mCountDownLatch.await();
            } else {
                this.mCountDownLatch.await(j12, TimeUnit.SECONDS);
            }
        } catch (InterruptedException e12) {
            e12.printStackTrace();
        }
    }
}
