package hf1;

import android.os.Process;
import android.os.StrictMode;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements ExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f54953b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile int f54954c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f54955a;

    /* JADX INFO: renamed from: hf1.a$a, reason: collision with other inner class name */
    public static final class ThreadFactoryC0596a implements ThreadFactory {

        /* JADX INFO: renamed from: hf1.a$a$a, reason: collision with other inner class name */
        public class C0597a extends Thread {
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(@NonNull Runnable runnable) {
            return new C0597a(runnable);
        }
    }

    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadFactoryC0596a f54956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f54957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c.C0599a f54958c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f54959d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicInteger f54960e;

        /* JADX INFO: renamed from: hf1.a$b$a, reason: collision with other inner class name */
        public class RunnableC0598a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Runnable f54961a;

            public RunnableC0598a(Runnable runnable) {
                this.f54961a = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                if (bVar.f54959d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f54961a.run();
                } catch (Throwable unused) {
                    bVar.f54958c.getClass();
                }
            }
        }

        public b(ThreadFactoryC0596a threadFactoryC0596a, String str, boolean z12) {
            c.C0599a c0599a = c.f54963a;
            this.f54960e = new AtomicInteger();
            this.f54956a = threadFactoryC0596a;
            this.f54957b = str;
            this.f54958c = c0599a;
            this.f54959d = z12;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(@NonNull Runnable runnable) {
            RunnableC0598a runnableC0598a = new RunnableC0598a(runnable);
            this.f54956a.getClass();
            ThreadFactoryC0596a.C0597a c0597a = new ThreadFactoryC0596a.C0597a(runnableC0598a);
            c0597a.setName("glide-" + this.f54957b + "-thread-" + this.f54960e.getAndIncrement());
            return c0597a;
        }
    }

    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0599a f54963a = new C0599a();

        /* JADX INFO: renamed from: hf1.a$c$a, reason: collision with other inner class name */
        public class C0599a implements c {
        }
    }

    @VisibleForTesting
    public a(ThreadPoolExecutor threadPoolExecutor) {
        this.f54955a = threadPoolExecutor;
    }

    public static int f() {
        if (f54954c == 0) {
            f54954c = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        return f54954c;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j12, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f54955a.awaitTermination(j12, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f54955a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public final <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f54955a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public final <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f54955a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f54955a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f54955a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.f54955a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public final List<Runnable> shutdownNow() {
        return this.f54955a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public final Future<?> submit(@NonNull Runnable runnable) {
        return this.f54955a.submit(runnable);
    }

    public final String toString() {
        return this.f54955a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public final <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j12, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f54955a.invokeAll(collection, j12, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j12, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f54955a.invokeAny(collection, j12, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public final <T> Future<T> submit(@NonNull Runnable runnable, T t7) {
        return this.f54955a.submit(runnable, t7);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f54955a.submit(callable);
    }
}
