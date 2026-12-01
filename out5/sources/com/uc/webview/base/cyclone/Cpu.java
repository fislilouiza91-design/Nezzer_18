package com.uc.webview.base.cyclone;

import com.uc.webview.base.cyclone.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class Cpu {
    public static int resetCpuAffinity() {
        int i = Cyclone.sLibLoadResult;
        return i != -1000 ? i : resetCpuAffinityImpl();
    }

    private static native int resetCpuAffinityImpl();

    public static int setPreferEfficiencyCpu() {
        int i = Cyclone.sLibLoadResult;
        return i != -1000 ? i : setPreferEfficiencyCpuImpl();
    }

    private static native int setPreferEfficiencyCpuImpl();

    public static int setPreferPerformanceCpu() {
        int i = Cyclone.sLibLoadResult;
        return i != -1000 ? i : setPreferPerformanceCpuImpl();
    }

    private static native int setPreferPerformanceCpuImpl();
}
