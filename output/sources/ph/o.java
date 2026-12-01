package ph;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static o f65697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ScheduledExecutorService f65698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicInteger f65699c = new AtomicInteger();

    public static class a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, androidx.appcompat.view.menu.c.a(o.f65699c.getAndIncrement(), "AppMonitor:"));
        }
    }

    public static synchronized ScheduledExecutorService a() {
        try {
            if (f65698b == null) {
                f65698b = Executors.newScheduledThreadPool(4, new a());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f65698b;
    }

    public static synchronized o b() {
        try {
            if (f65697a == null) {
                f65697a = new o();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f65697a;
    }

    public static ScheduledFuture c(ScheduledFuture scheduledFuture, Runnable runnable, long j12) {
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(true);
        }
        return a().schedule(runnable, j12, TimeUnit.MILLISECONDS);
    }

    public static void d(Runnable runnable) {
        try {
            a().submit(runnable);
        } catch (Throwable unused) {
        }
    }
}
