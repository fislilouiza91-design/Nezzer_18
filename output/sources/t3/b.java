package t3;

import anet.channel.util.ALog;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ScheduledThreadPoolExecutor f68827a = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC0945b("AWCN Scheduler"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f68828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ThreadPoolExecutor f68829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t3.a f68830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadPoolExecutor f68831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadPoolExecutor f68832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static ThreadPoolExecutor f68833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ThreadPoolExecutor f68834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ThreadPoolExecutor f68835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ThreadPoolExecutor f68836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ThreadPoolExecutor f68837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ThreadPoolExecutor f68838l;

    public static class a implements Runnable, Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Runnable f68839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f68840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f68841c;

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            a aVar2 = aVar;
            int i12 = aVar2.f68840b;
            int i13 = this.f68840b;
            return i13 != i12 ? i13 - i12 : (int) (aVar2.f68841c - this.f68841c);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f68839a.run();
        }
    }

    /* JADX INFO: renamed from: t3.b$b, reason: collision with other inner class name */
    public static class ThreadFactoryC0945b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f68842a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f68843b;

        public ThreadFactoryC0945b(String str) {
            this.f68843b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f68843b + this.f68842a.incrementAndGet());
            ALog.f("awcn.ThreadPoolExecutorFactory", "thread created!", null, "name", thread.getName());
            thread.setPriority(5);
            return thread;
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0945b("AWCN Worker(H)"));
        f68828b = threadPoolExecutor;
        t3.a aVar = new t3.a(16, 16, 60L, timeUnit, new PriorityBlockingQueue(), new ThreadFactoryC0945b("AWCN Worker(M)"));
        f68830d = aVar;
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(2, 2, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0945b("AWCN Worker(L)"));
        f68831e = threadPoolExecutor2;
        ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(32, 32, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0945b("AWCN Worker(Backup)"));
        f68832f = threadPoolExecutor3;
        ThreadPoolExecutor threadPoolExecutor4 = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0945b("AWCN HR"));
        f68834h = threadPoolExecutor4;
        ThreadPoolExecutor threadPoolExecutor5 = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0945b("AWCN Cookie"));
        f68835i = threadPoolExecutor5;
        ThreadPoolExecutor threadPoolExecutor6 = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0945b("AWCN Monitor"));
        f68836j = threadPoolExecutor6;
        ThreadPoolExecutor threadPoolExecutor7 = new ThreadPoolExecutor(1, 1, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0945b("AWCN Callback"));
        f68837k = threadPoolExecutor7;
        ThreadPoolExecutor threadPoolExecutor8 = new ThreadPoolExecutor(1, 1, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0945b("AWCN Log"));
        f68838l = threadPoolExecutor8;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        aVar.allowCoreThreadTimeOut(true);
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
        threadPoolExecutor3.allowCoreThreadTimeOut(true);
        threadPoolExecutor4.allowCoreThreadTimeOut(true);
        threadPoolExecutor5.allowCoreThreadTimeOut(true);
        threadPoolExecutor6.allowCoreThreadTimeOut(true);
        threadPoolExecutor7.allowCoreThreadTimeOut(true);
        threadPoolExecutor8.allowCoreThreadTimeOut(true);
    }

    public static synchronized void a() {
        try {
            if (f68833g != null) {
                return;
            }
            if (anet.channel.b.Y()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, new ThreadFactoryC0945b("AWCN Detector"));
                f68833g = scheduledThreadPoolExecutor;
                scheduledThreadPoolExecutor.setKeepAliveTime(30L, TimeUnit.SECONDS);
                f68833g.allowCoreThreadTimeOut(true);
                ALog.f("awcn.ThreadPoolExecutorFactory", "initDetectExecutor use ScheduledThreadPoolExecutor", null, new Object[0]);
            } else {
                f68833g = new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0945b("AWCN Detector"));
                ALog.f("awcn.ThreadPoolExecutorFactory", "initDetectExecutor use ThreadPoolExecutor", null, new Object[0]);
            }
        } catch (Throwable th2) {
            ALog.d("awcn.ThreadPoolExecutorFactory", "initDetectExecutor error!", null, th2, new Object[0]);
            if (f68833g == null) {
                f68833g = new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0945b("AWCN Detector"));
            }
        }
    }

    public static synchronized void b(int i12) {
        if (i12 < 6) {
            i12 = 6;
        }
        t3.a aVar = f68830d;
        aVar.setCorePoolSize(i12);
        aVar.setMaximumPoolSize(i12);
    }

    public static void c(Runnable runnable) {
        a();
        f68833g.submit(runnable);
    }

    public static void d(Runnable runnable) {
        f68838l.submit(runnable);
    }

    public static Future<?> e(Runnable runnable) {
        synchronized (b.class) {
            try {
                if (f68829c == null) {
                    f68829c = new ThreadPoolExecutor(4, 4, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0945b("AWCN Worker(Pic)"));
                    ALog.e("awcn.ThreadPoolExecutorFactory", "initPicExecutor!", null, "picReqExecutorCount", 4);
                }
            } catch (Throwable th2) {
                ALog.e("awcn.ThreadPoolExecutorFactory", "initPicExecutor error!", null, "error", th2);
            }
        }
        ALog.f("awcn.ThreadPoolExecutorFactory", "submit pic task", null, "activeCnt", Integer.valueOf(f68829c.getActiveCount()), "queueSize", Integer.valueOf(f68829c.getQueue().size()));
        return f68829c.submit(runnable);
    }

    public static Future f(int i12, Runnable runnable) {
        ALog.f("awcn.ThreadPoolExecutorFactory", "submit priority task", null, "priority", Integer.valueOf(i12));
        if (i12 < 0 || i12 > 9) {
            i12 = 9;
        }
        if (i12 == 0) {
            ThreadPoolExecutor threadPoolExecutor = f68828b;
            ALog.f("awcn.ThreadPoolExecutorFactory", "highExecutor", null, "activeCnt", Integer.valueOf(threadPoolExecutor.getActiveCount()), "queueSize", Integer.valueOf(threadPoolExecutor.getQueue().size()));
            return threadPoolExecutor.submit(runnable);
        }
        if (i12 == 9) {
            ThreadPoolExecutor threadPoolExecutor2 = f68831e;
            ALog.f("awcn.ThreadPoolExecutorFactory", "lowExecutor", null, "activeCnt", Integer.valueOf(threadPoolExecutor2.getActiveCount()), "queueSize", Integer.valueOf(threadPoolExecutor2.getQueue().size()));
            return threadPoolExecutor2.submit(runnable);
        }
        t3.a aVar = f68830d;
        ALog.f("awcn.ThreadPoolExecutorFactory", "midExecutor", null, "activeCnt", Integer.valueOf(aVar.getActiveCount()), "queueSize", Integer.valueOf(aVar.getQueue().size()));
        a aVar2 = new a();
        aVar2.f68839a = null;
        aVar2.f68840b = 0;
        aVar2.f68841c = System.currentTimeMillis();
        aVar2.f68839a = runnable;
        aVar2.f68840b = i12;
        aVar2.f68841c = System.currentTimeMillis();
        return aVar.submit(aVar2);
    }

    public static void g(Runnable runnable) {
        f68827a.submit(runnable);
    }

    public static void h(Runnable runnable, long j12, TimeUnit timeUnit) {
        f68827a.schedule(runnable, j12, timeUnit);
    }
}
