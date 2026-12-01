package com.taobao.message.kit.monitor.trace.impl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.monitor.trace.interf.IMSpan;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Tracer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class Holder {
        private static final Tracer INSTANCE = new Tracer();

        private Holder() {
        }
    }

    public static Tracer getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "946606037") ? (Tracer) iSurgeon.surgeon$dispatch("946606037", new Object[0]) : Holder.INSTANCE;
    }

    public static long nowMicros() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1822936673") ? ((Long) iSurgeon.surgeon$dispatch("1822936673", new Object[0])).longValue() : System.currentTimeMillis();
    }

    public IMSpan buildSpan(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1893815305") ? (IMSpan) iSurgeon.surgeon$dispatch("-1893815305", new Object[]{this, str, str2}) : new IMSpanImpl(this, str, str2, nowMicros());
    }
}
