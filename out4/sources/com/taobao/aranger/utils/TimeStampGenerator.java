package com.taobao.aranger.utils;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class TimeStampGenerator {
    private static final AtomicLong sTimeStamp = new AtomicLong();

    private TimeStampGenerator() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static String getTimeStamp() {
        return System.currentTimeMillis() + "." + sTimeStamp.incrementAndGet();
    }

    public static String getTimeStamp(String str) {
        return str.hashCode() + "." + System.currentTimeMillis() + "." + sTimeStamp.incrementAndGet();
    }
}
