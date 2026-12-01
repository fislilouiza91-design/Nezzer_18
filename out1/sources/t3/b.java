package t3;

import android.taobao.windvane.jsbridge.WVPluginManager;
import anet.channel.util.ALog;
import com.alibaba.analytics.core.model.Log;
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
    public static final ScheduledThreadPoolExecutor f16069a = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC0195b("AWCN Scheduler"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f16070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ThreadPoolExecutor f16071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t3.a f16072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadPoolExecutor f16073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadPoolExecutor f16074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static ThreadPoolExecutor f16075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ThreadPoolExecutor f16076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ThreadPoolExecutor f16077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ThreadPoolExecutor f16078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ThreadPoolExecutor f16079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ThreadPoolExecutor f16080l;

    public static class a implements Runnable, Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Runnable f16081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f16083c;

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            a aVar2 = aVar;
            int i10 = aVar2.f16082b;
            int i11 = this.f16082b;
            return i11 != i10 ? i11 - i10 : (int) (aVar2.f16083c - this.f16083c);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f16081a.run();
        }
    }

    /* JADX INFO: renamed from: t3.b$b, reason: collision with other inner class name */
    public static class ThreadFactoryC0195b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f16084a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f16085b;

        public ThreadFactoryC0195b(String str) {
            this.f16085b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f16085b + this.f16084a.incrementAndGet());
            ALog.f("awcn.ThreadPoolExecutorFactory", "thread created!", null, WVPluginManager.KEY_NAME, thread.getName());
            thread.setPriority(5);
            return thread;
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0195b("AWCN Worker(H)"));
        f16070b = threadPoolExecutor;
        t3.a aVar = new t3.a(16, 16, 60L, timeUnit, new PriorityBlockingQueue(), new ThreadFactoryC0195b("AWCN Worker(M)"));
        f16072d = aVar;
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(2, 2, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0195b("AWCN Worker(L)"));
        f16073e = threadPoolExecutor2;
        ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(32, 32, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0195b("AWCN Worker(Backup)"));
        f16074f = threadPoolExecutor3;
        ThreadPoolExecutor threadPoolExecutor4 = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0195b("AWCN HR"));
        f16076h = threadPoolExecutor4;
        ThreadPoolExecutor threadPoolExecutor5 = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0195b("AWCN Cookie"));
        f16077i = threadPoolExecutor5;
        ThreadPoolExecutor threadPoolExecutor6 = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0195b("AWCN Monitor"));
        f16078j = threadPoolExecutor6;
        ThreadPoolExecutor threadPoolExecutor7 = new ThreadPoolExecutor(1, 1, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0195b("AWCN Callback"));
        f16079k = threadPoolExecutor7;
        ThreadPoolExecutor threadPoolExecutor8 = new ThreadPoolExecutor(1, 1, 60L, timeUnit, new LinkedBlockingDeque(), new ThreadFactoryC0195b("AWCN Log"));
        f16080l = threadPoolExecutor8;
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
            if (f16075g != null) {
                return;
            }
            if (anet.channel.b.Y()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, new ThreadFactoryC0195b("AWCN Detector"));
                f16075g = scheduledThreadPoolExecutor;
                scheduledThreadPoolExecutor.setKeepAliveTime(30L, TimeUnit.SECONDS);
                f16075g.allowCoreThreadTimeOut(true);
                ALog.f("awcn.ThreadPoolExecutorFactory", "initDetectExecutor use ScheduledThreadPoolExecutor", null, new Object[0]);
            } else {
                f16075g = new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0195b("AWCN Detector"));
                ALog.f("awcn.ThreadPoolExecutorFactory", "initDetectExecutor use ThreadPoolExecutor", null, new Object[0]);
            }
        } catch (Throwable th2) {
            ALog.d("awcn.ThreadPoolExecutorFactory", "initDetectExecutor error!", null, th2, new Object[0]);
            if (f16075g == null) {
                f16075g = new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0195b("AWCN Detector"));
            }
        }
    }

    public static synchronized void b(int i10) {
        if (i10 < 6) {
            i10 = 6;
        }
        t3.a aVar = f16072d;
        aVar.setCorePoolSize(i10);
        aVar.setMaximumPoolSize(i10);
    }

    public static void c(Runnable runnable) {
        a();
        f16075g.submit(runnable);
    }

    public static void d(Runnable runnable) {
        f16080l.submit(runnable);
    }

    public static Future<?> e(Runnable runnable) {
        synchronized (b.class) {
            try {
                if (f16071c == null) {
                    f16071c = new ThreadPoolExecutor(4, 4, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0195b("AWCN Worker(Pic)"));
                    ALog.e("awcn.ThreadPoolExecutorFactory", "initPicExecutor!", null, "picReqExecutorCount", 4);
                }
            } catch (Throwable th2) {
                ALog.e("awcn.ThreadPoolExecutorFactory", "initPicExecutor error!", null, "error", th2);
            }
        }
        ALog.f("awcn.ThreadPoolExecutorFactory", "submit pic task", null, "activeCnt", Integer.valueOf(f16071c.getActiveCount()), "queueSize", Integer.valueOf(f16071c.getQueue().size()));
        return f16071c.submit(runnable);
    }

    public static Future f(int i10, Runnable runnable) {
        ALog.f("awcn.ThreadPoolExecutorFactory", "submit priority task", null, Log.FIELD_NAME_PRIORITY, Integer.valueOf(i10));
        if (i10 < 0 || i10 > 9) {
            i10 = 9;
        }
        if (i10 == 0) {
            ThreadPoolExecutor threadPoolExecutor = f16070b;
            ALog.f("awcn.ThreadPoolExecutorFactory", "highExecutor", null, "activeCnt", Integer.valueOf(threadPoolExecutor.getActiveCount()), "queueSize", Integer.valueOf(threadPoolExecutor.getQueue().size()));
            return threadPoolExecutor.submit(runnable);
        }
        if (i10 == 9) {
            ThreadPoolExecutor threadPoolExecutor2 = f16073e;
            ALog.f("awcn.ThreadPoolExecutorFactory", "lowExecutor", null, "activeCnt", Integer.valueOf(threadPoolExecutor2.getActiveCount()), "queueSize", Integer.valueOf(threadPoolExecutor2.getQueue().size()));
            return threadPoolExecutor2.submit(runnable);
        }
        t3.a aVar = f16072d;
        ALog.f("awcn.ThreadPoolExecutorFactory", "midExecutor", null, "activeCnt", Integer.valueOf(aVar.getActiveCount()), "queueSize", Integer.valueOf(aVar.getQueue().size()));
        a aVar2 = new a();
        aVar2.f16081a = null;
        aVar2.f16082b = 0;
        aVar2.f16083c = System.currentTimeMillis();
        aVar2.f16081a = runnable;
        aVar2.f16082b = i10;
        aVar2.f16083c = System.currentTimeMillis();
        return aVar.submit(aVar2);
    }

    public static void g(Runnable runnable) {
        f16069a.submit(runnable);
    }

    public static void h(Runnable runnable, long j10, TimeUnit timeUnit) {
        f16069a.schedule(runnable, j10, timeUnit);
    }
}
