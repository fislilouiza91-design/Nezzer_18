package com.taobao.metrickit;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface LowMemoryListener {
    public static final int JAVA_USAGE_PEAK = 1;
    public static final int NATIVE_USAGE_PEAK = 2;

    @Target({ElementType.PARAMETER})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface LowMemoryType {
    }

    void onLowMemory(int i12, long j12, long j13);
}
