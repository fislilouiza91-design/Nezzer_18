package jl;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f57076a = 0;

    static {
        new AtomicBoolean(false);
    }

    public static long a(int i12) {
        if (i12 < 0) {
            i12 = 0;
        }
        return (((long) i12) * 1800000) + System.currentTimeMillis();
    }
}
