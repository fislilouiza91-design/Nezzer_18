package com.taobao.message.sync;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RebaseStatusHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static volatile boolean rebasing = false;

    public static boolean isRebasing() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-254028864") ? ((Boolean) iSurgeon.surgeon$dispatch("-254028864", new Object[0])).booleanValue() : rebasing;
    }

    public static void setRebasing(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-927189900")) {
            iSurgeon.surgeon$dispatch("-927189900", new Object[]{Boolean.valueOf(z12)});
        } else {
            rebasing = z12;
        }
    }
}
