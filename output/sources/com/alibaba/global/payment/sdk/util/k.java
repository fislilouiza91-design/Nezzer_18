package com.alibaba.global.payment.sdk.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066963579")) {
            iSurgeon.surgeon$dispatch("1066963579", new Object[]{str, str2});
        }
    }

    public static void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1766423718")) {
            iSurgeon.surgeon$dispatch("-1766423718", new Object[]{"SoftKeyboardDetector", str});
        }
    }

    public static void c(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-215071018")) {
            iSurgeon.surgeon$dispatch("-215071018", new Object[]{str, str2});
        }
    }
}
