package com.taobao.message.ripple.db.dbmonitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DBPerformanceMonitor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static boolean isInit = false;

    public static void commitStat(RippleMonitorConstants.CURDType cURDType, String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1713214254")) {
            iSurgeon.surgeon$dispatch("1713214254", new Object[]{cURDType, str, Long.valueOf(j12)});
            return;
        }
        if (!isInit) {
            isInit = true;
            initStat();
        }
        HashMap map = new HashMap();
        map.put(RippleMonitorConstants.DB_CURD_TYPE, cURDType.name());
        map.put(RippleMonitorConstants.DB_CURD_TABLE, str);
        HashMap map2 = new HashMap();
        map2.put(RippleMonitorConstants.DB_TIME_CONSUME, Double.valueOf((System.nanoTime() - j12) / 1000000.0d));
        MsgMonitor.commitStat("im", RippleMonitorConstants.DB_CURD, map, map2);
    }

    private static void initStat() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810202778")) {
            iSurgeon.surgeon$dispatch("1810202778", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(RippleMonitorConstants.DB_CURD_TYPE);
        arrayList.add(RippleMonitorConstants.DB_CURD_TABLE);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(RippleMonitorConstants.DB_TIME_CONSUME);
        MsgMonitor.register("im", RippleMonitorConstants.DB_CURD, arrayList, arrayList2);
    }
}
