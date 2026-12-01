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
    public static o f15334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ScheduledExecutorService f15335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicInteger f15336c = new AtomicInteger();

    public static class a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, androidx.appcompat.view.menu.c.a(o.f15336c.getAndIncrement(), "AppMonitor:"));
        }
    }

    public static synchronized ScheduledExecutorService a() {
        try {
            if (f15335b == null) {
                f15335b = Executors.newScheduledThreadPool(4, new a());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15335b;
    }

    public static synchronized o b() {
        try {
            if (f15334a == null) {
                f15334a = new o();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15334a;
    }

    public static ScheduledFuture c(ScheduledFuture scheduledFuture, Runnable runnable, long j10) {
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(true);
        }
        return a().schedule(runnable, j10, TimeUnit.MILLISECONDS);
    }

    public static void d(Runnable runnable) {
        try {
            a().submit(runnable);
        } catch (Throwable unused) {
        }
    }
}
