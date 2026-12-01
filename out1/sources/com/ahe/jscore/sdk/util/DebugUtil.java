package com.ahe.jscore.sdk.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DebugUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static boolean isDebug = false;

    public static boolean isDebuggable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-116532758") ? ((Boolean) iSurgeon.surgeon$dispatch("-116532758", new Object[0])).booleanValue() : isDebug;
    }

    public static void setDebuggable(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-417839208")) {
            iSurgeon.surgeon$dispatch("-417839208", new Object[]{Boolean.valueOf(z10)});
        } else {
            isDebug = z10;
        }
    }
}
