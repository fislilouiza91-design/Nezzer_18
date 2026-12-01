package bl;

import androidx.appcompat.view.menu.c;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ScheduledExecutorService f4554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f4555b = new AtomicInteger();

    /* JADX INFO: renamed from: bl.a$a, reason: collision with other inner class name */
    public static class ThreadFactoryC0045a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4556a;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, c.a(a.f4555b.getAndIncrement(), "RestSend:"));
            thread.setPriority(this.f4556a);
            return thread;
        }
    }
}
