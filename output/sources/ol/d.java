package ol;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {

    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AtomicInteger f64863e = new AtomicInteger(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadGroup f64864a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f64866c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f64865b = new AtomicInteger(1);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f64867d = 5;

        public a() {
            SecurityManager securityManager = System.getSecurityManager();
            this.f64864a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.f64866c = "pool-" + f64863e.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f64866c);
            Thread thread = new Thread(this.f64864a, runnable, a8.a.c(this.f64865b, sb2), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            thread.setPriority(this.f64867d);
            return thread;
        }
    }

    public static ThreadPoolExecutor a(int i12) {
        return new ThreadPoolExecutor(i12, i12, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a());
    }
}
