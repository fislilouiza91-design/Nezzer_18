package com.taobao.message.kit.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TimeStamp {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static long getCurrentTimeStamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1899205475") ? ((Long) iSurgeon.surgeon$dispatch("1899205475", new Object[0])).longValue() : ConfigManager.getInstance().getTimeProvider().getCurrentTimeStamp();
    }
}
