package ru1;

import android.os.Process;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static volatile ThreadPoolExecutor a;

    /* JADX INFO: renamed from: ru1.a$a, reason: collision with other inner class name */
    public static class ThreadFactoryC0151a implements ThreadFactory {
        public final int a;
        public final AtomicInteger b = new AtomicInteger();

        /* JADX INFO: renamed from: ru1.a$a$a, reason: collision with other inner class name */
        public class C0152a extends Thread {
            public C0152a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                Process.setThreadPriority(ThreadFactoryC0151a.this.a);
                super.run();
            }
        }

        public ThreadFactoryC0151a() {
            this.a = 10;
            this.a = 10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new C0152a(runnable, "aus work thread:" + this.b.getAndIncrement());
        }
    }

    public static ThreadPoolExecutor a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new ThreadPoolExecutor(2, 4, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactoryC0151a());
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
