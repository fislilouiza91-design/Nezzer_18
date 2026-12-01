package yd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1031944096")) {
            iSurgeon.surgeon$dispatch("1031944096", new Object[]{this});
        } else {
            o.a().c();
        }
    }
}
