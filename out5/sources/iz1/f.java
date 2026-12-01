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
    public static volatile ScheduledThreadPoolExecutor a;
    public static final AtomicInteger b = new AtomicInteger();
    public static final ThreadPoolExecutor c;

    public static class a implements ThreadFactory {
        public final String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.a + f.b.getAndIncrement());
            thread.setPriority(5);
            return thread;
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("tnet-thread"));
        c = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static void a(Runnable runnable) {
        try {
            b().execute(runnable);
        } catch (Throwable th) {
            spduLog.Tloge("adapter.ThreadPoolExecutorFactory", "execute fail", th.toString(), new Object[0]);
        }
    }

    public static ScheduledThreadPoolExecutor b() {
        if (a == null) {
            synchronized (f.class) {
                try {
                    if (a == null) {
                        a = new ScheduledThreadPoolExecutor(1, new a("TNET"));
                        a.setKeepAliveTime(3L, TimeUnit.SECONDS);
                        a.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }
}
