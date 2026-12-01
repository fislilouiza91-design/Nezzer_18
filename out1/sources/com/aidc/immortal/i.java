package com.aidc.immortal;

import androidx.appcompat.widget.ActivityChooserView;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f6268a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile ThreadPoolExecutor f6269b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile ScheduledThreadPoolExecutor f6270c = null;

    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6271a;

        public a(String str) {
            this.f6271a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f6271a + i.f6268a.incrementAndGet());
            thread.setPriority(10);
            return thread;
        }
    }

    public static ThreadPoolExecutor a() {
        if (f6269b == null) {
            synchronized (i.class) {
                try {
                    if (f6269b == null) {
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        f6269b = new ThreadPoolExecutor(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, 60L, timeUnit, new SynchronousQueue(), new a("daemon-pool"));
                        f6269b.setKeepAliveTime(10L, timeUnit);
                        f6269b.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f6269b;
    }

    public static void b(Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            if (f6270c == null) {
                synchronized (i.class) {
                    try {
                        if (f6270c == null) {
                            f6270c = new ScheduledThreadPoolExecutor(1, new a("daemon-schedule"));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            f6270c.schedule(runnable, j10, timeUnit);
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
