package com.aidc.immortal;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f8372a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile ThreadPoolExecutor f8373b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile ScheduledThreadPoolExecutor f8374c = null;

    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f8375a;

        public a(String str) {
            this.f8375a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f8375a + i.f8372a.incrementAndGet());
            thread.setPriority(10);
            return thread;
        }
    }

    public static ThreadPoolExecutor a() {
        if (f8373b == null) {
            synchronized (i.class) {
                try {
                    if (f8373b == null) {
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        f8373b = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, new SynchronousQueue(), new a("daemon-pool"));
                        f8373b.setKeepAliveTime(10L, timeUnit);
                        f8373b.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f8373b;
    }

    public static void b(Runnable runnable, long j12, TimeUnit timeUnit) {
        try {
            if (f8374c == null) {
                synchronized (i.class) {
                    try {
                        if (f8374c == null) {
                            f8374c = new ScheduledThreadPoolExecutor(1, new a("daemon-schedule"));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            f8374c.schedule(runnable, j12, timeUnit);
        } catch (Throwable th3) {
            KLog.d("KThreadPool", "submitSingleTask", th3, new Object[0]);
        }
    }

    public static void c(Runnable runnable) {
        try {
            a().execute(runnable);
        } catch (Throwable th2) {
            KLog.d("KThreadPool", "submitTask", th2, new Object[0]);
        }
    }
}
