package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static w f25286b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f25287a;

    public w() {
        t tVar = new t();
        tVar.f25283a = new v();
        this.f25287a = tVar;
    }

    public static w b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-599840483")) {
            return (w) iSurgeon.surgeon$dispatch("-599840483", new Object[0]);
        }
        if (f25286b == null) {
            synchronized (w.class) {
                try {
                    if (f25286b == null) {
                        f25286b = new w();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f25286b;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "21952461") ? (String) iSurgeon.surgeon$dispatch("21952461", new Object[]{this}) : this.f25287a.a();
    }
}
