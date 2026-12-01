package com.taobao.monitor.performance.thread;

import android.os.Build;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ThreadConverter {
    private static final Field NATIVE_PEER_FIELD;

    static {
        Field declaredField;
        try {
            declaredField = Thread.class.getDeclaredField("nativePeer");
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException unused) {
            declaredField = null;
        }
        NATIVE_PEER_FIELD = declaredField;
    }

    public static long getNativePeer(Thread thread) {
        try {
            return ((Long) NATIVE_PEER_FIELD.get(thread)).longValue();
        } catch (IllegalAccessException unused) {
            return -1L;
        }
    }

    private static int getOffsetOf_tls_32bit_sized_values() {
        int i12 = Build.VERSION.SDK_INT;
        return (i12 == 31 || i12 == 32) ? 12 : 16;
    }
}
