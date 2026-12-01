package com.aliexpress.module.launcher.perf;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PerfOptimize {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f32227a = false;

    public static int a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629082432")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-629082432", new Object[]{str})).intValue();
        }
        if (c()) {
            return CpuPerfUtil.a(str);
        }
        return -1;
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686049825")) {
            iSurgeon.surgeon$dispatch("-686049825", new Object[]{Boolean.TRUE});
        } else if (c()) {
            enableLogNative(true);
        }
    }

    public static synchronized boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-242725454")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-242725454", new Object[0])).booleanValue();
        }
        if (!f32227a) {
            synchronized (PerfOptimize.class) {
                try {
                    System.loadLibrary("launcher_perf");
                    f32227a = true;
                } catch (Throwable unused) {
                    f32227a = false;
                }
            }
        }
        return f32227a;
    }

    public static int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "756518512")) {
            return ((Integer) iSurgeon.surgeon$dispatch("756518512", new Object[0])).intValue();
        }
        if (c()) {
            return proxySetStoppedNative();
        }
        return -1;
    }

    private static native int delayGCNative(long j12);

    private static native int delayJITNative(long j12);

    private static native void enableLogNative(boolean z12);

    private static native int proxySetStoppedNative();
}
