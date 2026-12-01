package yk;

import androidx.appcompat.view.menu.c;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ScheduledExecutorService f74288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f74289b = new AtomicInteger();

    /* JADX INFO: renamed from: yk.a$a, reason: collision with other inner class name */
    public static class ThreadFactoryC1090a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f74290a;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, c.a(a.f74289b.getAndIncrement(), "CrashReporterAdapter:"));
            thread.setPriority(this.f74290a);
            return thread;
        }
    }
}
