package ru1;

import android.os.Process;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ThreadPoolExecutor f67660a;

    /* JADX INFO: renamed from: ru1.a$a, reason: collision with other inner class name */
    public static class ThreadFactoryC0908a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f67661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f67662b = new AtomicInteger();

        /* JADX INFO: renamed from: ru1.a$a$a, reason: collision with other inner class name */
        public class C0909a extends Thread {
            public C0909a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                Process.setThreadPriority(ThreadFactoryC0908a.this.f67661a);
                super.run();
            }
        }

        public ThreadFactoryC0908a() {
            this.f67661a = 10;
            this.f67661a = 10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new C0909a(runnable, "aus work thread:" + this.f67662b.getAndIncrement());
        }
    }

    public static ThreadPoolExecutor a() {
        if (f67660a == null) {
            synchronized (a.class) {
                try {
                    if (f67660a == null) {
                        f67660a = new ThreadPoolExecutor(2, 4, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactoryC0908a());
                        f67660a.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f67660a;
    }
}
