package com.ahe.android.hybridengine.monitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c f7373a;

    static {
        new ConcurrentHashMap(512);
        new ConcurrentHashMap(512);
    }

    public static c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1185865155")) {
            return (c) iSurgeon.surgeon$dispatch("-1185865155", new Object[0]);
        }
        if (f7373a != null) {
            return f7373a;
        }
        synchronized (c.class) {
            try {
                if (f7373a != null) {
                    return f7373a;
                }
                f7373a = new c();
                return f7373a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667835614")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1667835614", new Object[]{this})).intValue();
        }
        return 1;
    }

    public final Double c(Double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "972028895") ? (Double) iSurgeon.surgeon$dispatch("972028895", new Object[]{this, d12}) : d12;
    }

    public final Double d(Double d12, Double d13) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1937901227") ? (Double) iSurgeon.surgeon$dispatch("-1937901227", new Object[]{this, d12, d13}) : c(d12);
    }

    public final Double e(Double d12, Double d13, Double d14, Double d15, Double d16) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1280067767") ? (Double) iSurgeon.surgeon$dispatch("1280067767", new Object[]{this, d12, d13, d14, d15, d16}) : d13;
    }

    public final String f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1175446495") ? (String) iSurgeon.surgeon$dispatch("1175446495", new Object[]{this, str}) : str;
    }

    public final String g(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2127653483") ? (String) iSurgeon.surgeon$dispatch("-2127653483", new Object[]{this, str, str2}) : f(str);
    }

    public final String h(String str, String str2, String str3, String str4, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1514954313") ? (String) iSurgeon.surgeon$dispatch("-1514954313", new Object[]{this, str, str2, str3, str4, str5}) : str2;
    }

    public final void i(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "964659873")) {
            iSurgeon.surgeon$dispatch("964659873", new Object[]{this, Integer.valueOf(i12)});
        }
    }
}
