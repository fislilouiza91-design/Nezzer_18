package anetwork.channel.entity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService[] f4308a = new ExecutorService[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f4309b = new AtomicInteger(0);

    public static class a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("RepeaterThread:%d", Integer.valueOf(f.f4309b.getAndIncrement())));
        }
    }

    static {
        for (int i10 = 0; i10 < 2; i10++) {
            f4308a[i10] = Executors.newSingleThreadExecutor(new a());
        }
    }
}
