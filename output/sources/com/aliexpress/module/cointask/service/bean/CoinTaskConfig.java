package com.aliexpress.module.cointask.service.bean;

import com.aliexpress.service.utils.e;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CoinTaskConfig {
    private static final String TAG = "CoinTaskConfig";
    private final long endTime;
    private final long startTime;
    private final String taskName;

    public CoinTaskConfig(String str, long j12, long j13) {
        this.taskName = str;
        this.startTime = j12;
        this.endTime = j13;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public boolean isValidTime(long j12) {
        boolean z12 = j12 >= this.startTime && j12 < this.endTime;
        if (z12) {
            l.e(TAG, "isValidTime taskName: " + this.taskName + ", interval: [" + this.startTime + "," + this.endTime + "), current: " + j12, new Object[0]);
            return z12;
        }
        l.c(TAG, "isValidTime taskName: " + this.taskName + ", interval: [" + this.startTime + "," + this.endTime + "), current: " + j12, new Object[0]);
        l.c(TAG, "isValidTime The current time is not in the interval", new Object[0]);
        return z12;
    }

    public String toString() {
        return this.taskName + ": [ " + this.startTime + " , " + this.endTime + " ) # [ " + e.b(this.startTime) + " , " + e.b(this.endTime) + " )";
    }
}
