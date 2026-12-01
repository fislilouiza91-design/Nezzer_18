package com.iap.ac.android.common.task.threadpool;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ProcessCpuTracker {
    private static int[] SYSTEM_CPU_FORMAT = null;
    private static final String TAG = "ProcessCpuTracker";
    private static final String TOTAL_STAT_FILE = "/proc/stat";
    private static Method readProcFileMethod;
    private long mBaseIdleTime;
    private long mBaseIrqTime;
    private long mBaseSystemTime;
    private long mBaseUserTime;
    private long mRelIdleTime;
    private long mRelIrqTime;
    private long mRelSystemTime;
    private long mRelUserTime;
    private long[] mTotalCpuData = new long[7];

    @Deprecated
    public float getCpuIdlePercent() {
        long j12 = this.mRelUserTime + this.mRelSystemTime + this.mRelIrqTime;
        long j13 = this.mRelIdleTime;
        long j14 = j12 + j13;
        if (j14 > 0) {
            return (j13 * 100.0f) / j14;
        }
        return -1.0f;
    }

    @Deprecated
    public ProcessCpuTracker update() {
        return this;
    }
}
