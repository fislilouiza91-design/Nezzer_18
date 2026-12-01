package com.huawei.hms.hatool;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static p0 f47316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static p0 f47317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p0 f47318d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f47319a = new ThreadPoolExecutor(0, 1, 60000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(5000), new b());

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Runnable f47320a;

        public a(Runnable runnable) {
            this.f47320a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f47320a;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Exception unused) {
                    z.e("hmsSdk", "InnerTask : Exception has happened,From internal operations!");
                }
            }
        }
    }

    public static class b implements ThreadFactory {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final AtomicInteger f47321d = new AtomicInteger(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadGroup f47322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f47323b = new AtomicInteger(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f47324c;

        public b() {
            SecurityManager securityManager = System.getSecurityManager();
            this.f47322a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.f47324c = a8.a.c(f47321d, new StringBuilder("FormalHASDK-base-"));
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.f47322a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f47324c);
            return new Thread(threadGroup, runnable, a8.a.c(this.f47323b, sb2), 0L);
        }
    }

    static {
        new p0();
        new p0();
        f47316b = new p0();
        f47317c = new p0();
        f47318d = new p0();
    }

    public static p0 a() {
        return f47318d;
    }

    public static p0 b() {
        return f47317c;
    }

    public static p0 c() {
        return f47316b;
    }

    public void a(o0 o0Var) {
        try {
            this.f47319a.execute(new a(o0Var));
        } catch (RejectedExecutionException unused) {
            z.e("hmsSdk", "addToQueue() Exception has happened!Form rejected execution");
        }
    }
}
