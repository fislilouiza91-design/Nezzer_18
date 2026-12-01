package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static w b;
    public final t a;

    public w() {
        t tVar = new t();
        tVar.a = new v();
        this.a = tVar;
    }

    public static w b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-599840483")) {
            return (w) iSurgeon.surgeon$dispatch("-599840483", new Object[0]);
        }
        if (b == null) {
            synchronized (w.class) {
                try {
                    if (b == null) {
                        b = new w();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "21952461") ? (String) iSurgeon.surgeon$dispatch("21952461", new Object[]{this}) : this.a.a();
    }
}
