package com.taobao.message.kit.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.constant.IMMonitorConstant;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MsgKitMonitor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-579506935")) {
            iSurgeon.surgeon$dispatch("-579506935", new Object[0]);
            return;
        }
        MessageLog.w("MsgKitMonitor", "开始注册魔兔埋点");
        ArrayList arrayList = new ArrayList();
        arrayList.add(IMMonitorConstant.IM_MONITOR_DIMEN_IMSDK_INIT);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(IMMonitorConstant.IM_MONITOR_MEASURE_IMSDK_INIT_TIME);
        MsgMonitor.register("im", IMMonitorConstant.IM_MONITOR_POINT_IMSDK_INIT, arrayList, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(IMMonitorConstant.IM_MONITOR_DIMEN_MESSAGE_UI_INIT);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(IMMonitorConstant.IM_MONITOR_MEASURE_MESSAGE_UI_INIT);
        MsgMonitor.register("im", IMMonitorConstant.IM_MONITOR_POINT_MESSAGE_UI_INIT, arrayList3, arrayList4);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(IMMonitorConstant.IM_MONITOR_DIMEN_MESSAGE_PULL);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(IMMonitorConstant.IM_MONITOR_MEASURE_MESSAGE_COST_TIME);
        MsgMonitor.register("im", IMMonitorConstant.IM_MONITOR_POINT_MESSAGE_PULL, arrayList5, arrayList6);
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(IMMonitorConstant.IM_MONITOR_DIMEN_CONVERSATION_UI_INIT);
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(IMMonitorConstant.IM_MONITOR_MEASURE_CONVERSATION_UI_INIT);
        MsgMonitor.register("im", IMMonitorConstant.IM_MONITOR_POINT_CONVERSATION_UI_INIT, arrayList7, arrayList8);
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(IMMonitorConstant.IM_MONITOR_DIMEN_CONVERSATION_REFRESH);
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(IMMonitorConstant.IM_MONITOR_MEASURE_CONVERSATION_REFRESH_ALL);
        MsgMonitor.register("im", IMMonitorConstant.IM_MONITOR_POINT_CONVERSATION_REFRESH, arrayList9, arrayList10);
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(IMMonitorConstant.IM_MONITOR_DIMEN_CONVERSATION_LOADMORE);
        ArrayList arrayList12 = new ArrayList();
        arrayList12.add(IMMonitorConstant.IM_MONITOR_MEASURE_CONVERSATION_LOADMORE_DB);
        arrayList12.add(IMMonitorConstant.IM_MONITOR_MEASURE_CONVERSATION_LOADMORE_ALL);
        MsgMonitor.register("im", IMMonitorConstant.IM_MONITOR_POINT_CONVERSATION_LOADMORE, arrayList11, arrayList12);
        MessageLog.w("MsgKitMonitor", "魔兔埋点注册完成");
    }
}
