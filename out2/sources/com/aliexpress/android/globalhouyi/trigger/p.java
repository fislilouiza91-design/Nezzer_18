package com.aliexpress.android.globalhouyi.trigger;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p extends j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void c(Event event, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353729858")) {
            iSurgeon.surgeon$dispatch("-1353729858", new Object[]{this, event, arrayList});
            return;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        b(event.attachKeyCode, true);
        long jF = PopLayer.m().f();
        long j = Long.MAX_VALUE;
        BaseConfigItem baseConfigItem = null;
        for (int i = 0; i < arrayList.size(); i++) {
            long startTimeStamp = ((BaseConfigItem) arrayList.get(i)).getStartTimeStamp() - jF;
            if (startTimeStamp > 0 && startTimeStamp < j) {
                baseConfigItem = (BaseConfigItem) arrayList.get(i);
                j = startTimeStamp;
            }
        }
        if (baseConfigItem != null) {
            t30.f.f("TriggerTimerMgr.checkTimeAndRescheduleIfNeed.UUID{%s}.timeNotStart.leftTime{%sms}.startLater", baseConfigItem.uuid, Long.valueOf(j));
            a(event, j);
        }
    }
}
