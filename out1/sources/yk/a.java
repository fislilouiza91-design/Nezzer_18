package yk;

import androidx.appcompat.view.menu.c;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ScheduledExecutorService f17354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f17355b = new AtomicInteger();

    /* JADX INFO: renamed from: yk.a$a, reason: collision with other inner class name */
    public static class ThreadFactoryC0236a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17356a;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, c.a(a.f17355b.getAndIncrement(), "CrashReporterAdapter:"));
            thread.setPriority(this.f17356a);
            return thread;
        }
    }
}
