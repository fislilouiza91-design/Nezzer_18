package com.aliexpress.common.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.exception.AkException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(AkException akException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1906441079")) {
            return (String) iSurgeon.surgeon$dispatch("1906441079", new Object[]{akException});
        }
        StringBuilder sb2 = new StringBuilder("");
        sb2.append(akException.toString());
        String property = System.getProperty("line.separator");
        sb2.append(property);
        for (StackTraceElement stackTraceElement : akException.getStackTrace()) {
            sb2.append(stackTraceElement);
            sb2.append(property);
        }
        return sb2.toString();
    }
}
