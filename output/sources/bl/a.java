package bl;

import androidx.appcompat.view.menu.c;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ScheduledExecutorService f5958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f5959b = new AtomicInteger();

    /* JADX INFO: renamed from: bl.a$a, reason: collision with other inner class name */
    public static class ThreadFactoryC0067a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5960a;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, c.a(a.f5959b.getAndIncrement(), "RestSend:"));
            thread.setPriority(this.f5960a);
            return thread;
        }
    }
}
