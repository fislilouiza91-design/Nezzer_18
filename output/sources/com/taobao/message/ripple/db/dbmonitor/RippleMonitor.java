package com.taobao.message.ripple.db.dbmonitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RippleMonitor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550596984")) {
            iSurgeon.surgeon$dispatch("-1550596984", new Object[0]);
            return;
        }
        MessageLog.w("RippleMonitor", "开始注册魔兔埋点");
        ArrayList arrayList = new ArrayList();
        arrayList.add("type");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT);
        arrayList2.add("timeCost");
        MsgMonitor.register("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, arrayList, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(RippleMonitorConstants.MONITOR_DIMENSION_SEND_MESSAGE_COST_MESSAGETYPE);
        arrayList3.add(RippleMonitorConstants.MONITOR_DIMENSION_SEND_MESSAGE_COST_ATTACHMENT_SIZE);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add("timeCost");
        arrayList4.add(RippleMonitorConstants.MONITOR_MEASURE_SEND_MESSAGE_COST_ATTACHMENT_TIME_COST);
        MsgMonitor.register("im", RippleMonitorConstants.MONITOR_POINT_SEND_MESSAGE_COST, arrayList3, arrayList4);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(RippleMonitorConstants.DB_CURD_TYPE);
        arrayList5.add(RippleMonitorConstants.DB_CURD_TABLE);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(RippleMonitorConstants.DB_TIME_CONSUME);
        MsgMonitor.register("im", RippleMonitorConstants.DB_CURD, arrayList5, arrayList6);
        MessageLog.w("RippleMonitor", "魔兔埋点注册完成");
    }
}
