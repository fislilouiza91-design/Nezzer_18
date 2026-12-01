package com.taobao.monitor.impl.util;

import android.os.SystemClock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TimeUtils {
    public static long currentTimeMillis() {
        return SystemClock.uptimeMillis();
    }

    public static long currentTimeToUptime(long j12) {
        return j12 > 0 ? j12 - (System.currentTimeMillis() - SystemClock.uptimeMillis()) : j12;
    }

    public static long upTimeToCurrentTime(long j12) {
        return j12 > 0 ? (System.currentTimeMillis() - SystemClock.uptimeMillis()) + j12 : j12;
    }
}
