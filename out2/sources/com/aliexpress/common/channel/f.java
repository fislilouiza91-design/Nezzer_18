package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Map a;

    public f(Map map) {
        this.a = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "149184843")) {
            iSurgeon.surgeon$dispatch("149184843", new Object[]{this});
            return;
        }
        try {
            ke.i.u("preinstall_event", this.a);
        } catch (Exception e) {
            d.a("ChannelTrackProxy", e, new Object[0]);
        }
    }
}
