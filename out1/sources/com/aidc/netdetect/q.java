package com.aidc.netdetect;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f6386a = new ScheduledThreadPoolExecutor(1, new a("netd scheduled Scheduler"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f6387b = new ThreadPoolExecutor(2, 16, 60, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("netd task executor"));

    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f6388a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f6389b;

        public a(String str) {
            this.f6389b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f6389b + "-" + this.f6388a.incrementAndGet());
            StringBuilder sb2 = new StringBuilder("thread created! name：");
            sb2.append(thread.getName());
            fh.b.c("netd.ThreadPoolExeFactory", sb2.toString());
            thread.setPriority(5);
            return thread;
        }
    }
}
