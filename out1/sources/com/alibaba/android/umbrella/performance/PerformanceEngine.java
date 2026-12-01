package com.alibaba.android.umbrella.performance;

import android.text.TextUtils;
import androidx.annotation.Keep;
import aq0.a0;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class PerformanceEngine {
    public static void commitPerformancePage(PerformanceEntity performanceEntity) {
    }

    public static void commitPerformancePoint(PerformanceEntity performanceEntity) {
        if (di.c.f12958f) {
            return;
        }
        AppMonitor.Alarm.commitSuccess("Page_Umbrella_Performance_Govern", a0.b(new StringBuilder(UmbrellaTracker.PURCHASE_POINT_PRE), performanceEntity.bizName, UmbrellaTracker.PURCHASE_POINT_POST), performanceEntity.toJsonString());
    }

    public static void commitPerformancePage(ProcessEntity processEntity) {
        if (processEntity == null || TextUtils.isEmpty(processEntity.bizName) || di.c.f12959g) {
            return;
        }
        TLog.loge("PerformanceEngine", processEntity.toJsonString());
        AppMonitor.Alarm.commitSuccess("Page_Umbrella_Performance_Govern", "Monitor_Page_Load_Service", processEntity.toJsonString());
    }
}
