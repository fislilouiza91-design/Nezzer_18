package com.alibaba.aliexpress.painter.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-439857277")) {
            iSurgeon.surgeon$dispatch("-439857277", new Object[]{str, str2, objArr});
        }
    }

    public static void b(Exception exc, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1376453409")) {
            iSurgeon.surgeon$dispatch("-1376453409", new Object[]{"Painter.OnTrackImageInfoImpl", exc, objArr});
        }
    }

    public static void c(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159507388")) {
            iSurgeon.surgeon$dispatch("-159507388", new Object[]{str, str2, objArr});
        }
    }
}
