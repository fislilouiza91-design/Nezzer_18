package jl;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    public static final /* synthetic */ int a = 0;

    static {
        new AtomicBoolean(false);
    }

    public static long a(int i) {
        if (i < 0) {
            i = 0;
        }
        return (((long) i) * 1800000) + System.currentTimeMillis();
    }
}
