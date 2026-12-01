package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean a = false;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27187445")) {
            iSurgeon.surgeon$dispatch("27187445", new Object[]{this});
            return;
        }
        if (a) {
            return;
        }
        synchronized (this) {
            try {
                if (!a) {
                    a = true;
                    d.e("PreInstalledFraudDetector", "start fraud detect thread", new Object[0]);
                    new m("thread_fraud_detector").start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
