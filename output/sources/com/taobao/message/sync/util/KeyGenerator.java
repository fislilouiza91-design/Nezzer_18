package com.taobao.message.sync.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.ju.track.param.BaseParamBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class KeyGenerator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String generate(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-216924297")) {
            return (String) iSurgeon.surgeon$dispatch("-216924297", new Object[]{objArr});
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < objArr.length; i12++) {
            sb2.append(objArr[i12].toString());
            if (i12 < objArr.length - 1) {
                sb2.append(BaseParamBuilder.DIVIDER);
            }
        }
        return sb2.toString();
    }
}
