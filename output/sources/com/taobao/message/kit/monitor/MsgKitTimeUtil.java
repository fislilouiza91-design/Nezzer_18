package com.taobao.message.kit.monitor;

import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MsgKitTimeUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static long getCurrentTimeStamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1375954897") ? ((Long) iSurgeon.surgeon$dispatch("1375954897", new Object[0])).longValue() : SystemClock.elapsedRealtime();
    }
}
