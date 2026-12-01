package com.iap.ac.android.common.task.threadpool;

import android.os.SystemClock;
import com.iap.ac.android.common.log.ACLog;
import java.util.concurrent.TimeUnit;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaskPoolRunnable implements Runnable {
    private static final String CLASS_NAME = "TaskPoolRunnable";
    private static final long SPEND_TIME_TO_DIAGNOSE;
    private static final long SPEND_TIME_TO_PRINT;
    private static final long WAIT_TIME_TO_DIAGNOSE;
    private static final long WAIT_TIME_TO_PRINT;
    private long mEndElapsed;
    private long mEndUptime;
    private String mMethodName;
    private Runnable mRunnable;
    private long mSpendTime;
    private long mStartElapsed;
    private long mStartUptime;
    private long mSubmitElapsed;
    private long mSubmitUptime;
    private TaskType mTaskType;
    private int mThreadPriority;
    private long mWaitTime;

    public enum TaskType {
        UNKNOWN,
        URGENT_DISPLAY,
        URGENT,
        NORMAL,
        IO,
        RPC,
        MMS_HTTP,
        MMS_DJANGO,
        ORDERED,
        SCHEDULED
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        WAIT_TIME_TO_PRINT = timeUnit.toMillis(20L);
        WAIT_TIME_TO_DIAGNOSE = timeUnit.toMillis(60L);
        SPEND_TIME_TO_PRINT = timeUnit.toMillis(10L);
        SPEND_TIME_TO_DIAGNOSE = timeUnit.toMillis(30L);
    }

    public TaskPoolRunnable(Runnable runnable, TaskType taskType, int i12) {
        if (runnable == null) {
            throw new IllegalArgumentException("runnable is null");
        }
        this.mRunnable = runnable;
        this.mTaskType = taskType;
        this.mThreadPriority = i12;
        this.mMethodName = runnable.getClass().getName();
        this.mSubmitElapsed = System.currentTimeMillis();
        this.mSubmitUptime = SystemClock.uptimeMillis();
    }

    private void diagnoseOnWaitOrSpendLongTime(boolean z12) {
        if (z12 || this.mTaskType != TaskType.SCHEDULED) {
            TaskPoolDiagnose.waitOrSpendLongTime(z12, this.mTaskType, CLASS_NAME, this.mMethodName, this.mWaitTime, this.mSpendTime);
        }
    }

    private void printOnWaitOrSpendLongTime(boolean z12) {
        String str;
        if (z12) {
            this.mEndElapsed = System.currentTimeMillis();
            str = "spendLongTime ";
        } else if (this.mTaskType == TaskType.SCHEDULED) {
            return;
        } else {
            str = "waitLongTime ";
        }
        StringBuilder sbA = b.a(str);
        sbA.append(this.mMethodName);
        sbA.append(", scheduleType: ");
        sbA.append(this.mTaskType);
        sbA.append(", spendTime: ");
        sbA.append(this.mSpendTime);
        sbA.append(", waitTime: ");
        sbA.append(this.mWaitTime);
        sbA.append(", submitTime: ");
        sbA.append(this.mSubmitElapsed);
        sbA.append(", startTime: ");
        sbA.append(this.mStartElapsed);
        sbA.append(", endTime: ");
        sbA.append(this.mEndElapsed);
        ACLog.w("TaskScheduleService", sbA.toString());
    }

    @Override // java.lang.Runnable
    public void run() {
        int i12 = this.mThreadPriority;
        if (1 <= i12 && i12 <= 10) {
            Thread.currentThread().setPriority(this.mThreadPriority);
        }
        this.mStartUptime = SystemClock.uptimeMillis();
        this.mStartElapsed = System.currentTimeMillis();
        long j12 = this.mStartUptime - this.mSubmitUptime;
        this.mWaitTime = j12;
        if (j12 > WAIT_TIME_TO_PRINT) {
            printOnWaitOrSpendLongTime(false);
            if (this.mWaitTime > WAIT_TIME_TO_DIAGNOSE) {
                diagnoseOnWaitOrSpendLongTime(false);
            }
        }
        try {
            this.mRunnable.run();
        } finally {
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.mEndUptime = jUptimeMillis;
            long j13 = jUptimeMillis - this.mStartUptime;
            this.mSpendTime = j13;
            if (j13 > SPEND_TIME_TO_PRINT) {
                printOnWaitOrSpendLongTime(true);
                if (this.mSpendTime > SPEND_TIME_TO_DIAGNOSE) {
                    diagnoseOnWaitOrSpendLongTime(true);
                }
            }
        }
    }
}
