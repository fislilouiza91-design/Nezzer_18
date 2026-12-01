package com.taobao.android.job.core.helper;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TimeHelpers {
    public static long between(long j12, long j13) {
        return TimeUnit.MILLISECONDS.toMillis(j13 - j12);
    }

    public static long duration(long j12) {
        return TimeUnit.MILLISECONDS.toMillis(j12);
    }

    public static long since(long j12) {
        return between(j12, System.currentTimeMillis());
    }
}
