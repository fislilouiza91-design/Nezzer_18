package com.taobao.message.kit.eventbus;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import tu1.c;
import tu1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MsgEventBus {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static c EVENT_BUS = null;
    public static final int PRIORITY_HIGHEST = 100;

    public static c obtain() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372042722")) {
            return (c) iSurgeon.surgeon$dispatch("1372042722", new Object[0]);
        }
        if (EVENT_BUS == null) {
            synchronized (MsgEventBus.class) {
                try {
                    if (EVENT_BUS == null) {
                        c cVar = c.f69767n;
                        d dVar = new d();
                        dVar.f69789a = false;
                        EVENT_BUS = new c(dVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return EVENT_BUS;
    }
}
