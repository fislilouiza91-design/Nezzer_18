package com.taobao.message.sync.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class KeyGenerator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String generate(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-216924297")) {
            return (String) iSurgeon.surgeon$dispatch("-216924297", new Object[]{objArr});
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < objArr.length; i++) {
            sb.append(objArr[i].toString());
            if (i < objArr.length - 1) {
                sb.append("_");
            }
        }
        return sb.toString();
    }
}
