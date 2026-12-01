package iz1;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.spdy.spduLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ScheduledThreadPoolExecutor f56761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f56762b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadPoolExecutor f56763c;

    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f56764a;

        public a(String str) {
            this.f56764a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f56764a + f.f56762b.getAndIncrement());
            thread.setPriority(5);
            return thread;
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("tnet-thread"));
        f56763c = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static void a(Runnable runnable) {
        try {
            b().execute(runnable);
        } catch (Throwable th2) {
            spduLog.Tloge("adapter.ThreadPoolExecutorFactory", "execute fail", th2.toString(), new Object[0]);
        }
    }

    public static ScheduledThreadPoolExecutor b() {
        if (f56761a == null) {
            synchronized (f.class) {
                try {
                    if (f56761a == null) {
                        f56761a = new ScheduledThreadPoolExecutor(1, new a("TNET"));
                        f56761a.setKeepAliveTime(3L, TimeUnit.SECONDS);
                        f56761a.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f56761a;
    }
}
