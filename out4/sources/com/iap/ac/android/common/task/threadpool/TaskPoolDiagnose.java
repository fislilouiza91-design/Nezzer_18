package com.iap.ac.android.common.task.threadpool;

import android.util.Pair;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.iap.ac.android.common.log.ACLog;
import com.iap.ac.android.common.utils.LoggerUtil;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaskPoolDiagnose {
    private static final String FOOT_PRINT_TYPE = "TaskScheduleService";
    private static final int MAX_REPORTED_COUNT = 5;
    private static int sReportedCount = 1;

    public static void invokerThrowsException(TaskPoolRunnable.TaskType taskType, String str, String str2, Throwable th) {
        String str3 = taskType + ": developer invoked throws exception. " + LoggerUtil.throwableToString(th);
        ACLog.e(FOOT_PRINT_TYPE, str3);
        if (sReportedCount > 5) {
            return;
        }
        HashMap map = new HashMap();
        map.put("taskType", String.valueOf(taskType));
        map.put("className", str);
        map.put("methodName", str2);
        map.put("stackTrace", str3);
        sReportedCount++;
    }

    public static boolean isShutdownCheckInvoker(Pair<String, String> pair) {
        return (pair != null && "finalize".equals(pair.second) && "java.util.concurrent.ThreadPoolExecutor".equals(pair.first)) ? false : true;
    }

    public static void shouldNotBeInvoked(TaskPoolRunnable.TaskType taskType, String str, String str2) {
        String strStackTraceToString = LoggerUtil.stackTraceToString(taskType + ": developer should not invoke this. ");
        ACLog.e(FOOT_PRINT_TYPE, strStackTraceToString);
        if (sReportedCount > 5) {
            return;
        }
        HashMap map = new HashMap();
        map.put("taskType", String.valueOf(taskType));
        map.put("className", str);
        map.put("methodName", str2);
        map.put("stackTrace", strStackTraceToString);
        sReportedCount++;
    }

    public static void taskWasDiscard(TaskPoolRunnable.TaskType taskType, Runnable runnable) {
        if (taskType != null && sReportedCount <= 5) {
            HashMap map = new HashMap();
            map.put("taskType", String.valueOf(taskType));
            if (runnable != null) {
                map.put("runnable", runnable.getClass().getName());
            }
            sReportedCount++;
        }
    }

    public static void waitOrSpendLongTime(boolean z, TaskPoolRunnable.TaskType taskType, String str, String str2, long j, long j2) {
        if (sReportedCount > 5) {
            return;
        }
        HashMap map = new HashMap();
        map.put("taskType", String.valueOf(taskType));
        map.put("className", str);
        map.put("methodName", str2);
        map.put(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME, String.valueOf(j));
        map.put("spendTime", String.valueOf(j2));
        sReportedCount++;
    }
}
