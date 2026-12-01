package com.taobao.aranger.utils;

import com.taobao.ju.track.impl.TrackImpl;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class TimeStampGenerator {
    private static final AtomicLong sTimeStamp = new AtomicLong();

    private TimeStampGenerator() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static String getTimeStamp() {
        return System.currentTimeMillis() + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + sTimeStamp.incrementAndGet();
    }

    public static String getTimeStamp(String str) {
        return str.hashCode() + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + System.currentTimeMillis() + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + sTimeStamp.incrementAndGet();
    }
}
