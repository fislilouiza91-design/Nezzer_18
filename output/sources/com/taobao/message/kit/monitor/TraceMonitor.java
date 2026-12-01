package com.taobao.message.kit.monitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TraceMonitor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String BIZ_ERROR_CODE = "2000";
    public static final String IO_ERROR_CODE = "4000";
    public static final String NET_ERROR_CODE = "1000";
    public static final String RUNTIME_ERROR_CODE = "3000";
    public static final String UNKNOW_ERROR_CODE = "0000";
    private static AtomicInteger autoId = new AtomicInteger();

    public static Trace create(Trace.TraceListener traceListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1745931806")) {
            return (Trace) iSurgeon.surgeon$dispatch("1745931806", new Object[]{traceListener});
        }
        String.valueOf(autoId.getAndAdd(1));
        return new Trace(traceListener);
    }

    public static void main(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "747946607")) {
            iSurgeon.surgeon$dispatch("747946607", new Object[]{strArr});
            return;
        }
        Trace traceCreate = create(null);
        traceCreate.record("2");
        traceCreate.record("3");
        traceCreate.record("4");
        traceCreate.record("5");
        traceCreate.record("6");
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e12) {
            e12.printStackTrace();
        }
        traceCreate.record("7");
        traceCreate.record("8");
        traceCreate.record("9");
    }
}
