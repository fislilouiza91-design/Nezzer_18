package com.alibaba.surgeon.instrument;

import com.alibaba.surgeon.bridge.ISurgeon;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class InstrumentAPI {
    public static boolean support(ISurgeon iSurgeon, String str) {
        if (iSurgeon == null) {
            return false;
        }
        return iSurgeon.surgeon$support(str);
    }
}
