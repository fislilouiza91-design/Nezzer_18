package io.reactivex.internal.schedulers;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class e extends r.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f56395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f56396b;

    public e(RxThreadFactory rxThreadFactory) {
        boolean z12 = f.f56397a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, rxThreadFactory);
        if (f.f56397a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            f.f56400d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.f56395a = scheduledExecutorServiceNewScheduledThreadPool;
    }

    @Override // uu1.r.c
    @NonNull
    public final io.reactivex.disposables.b a(@NonNull Runnable runnable) {
        return b(runnable, 0L, null);
    }

    @Override // uu1.r.c
    @NonNull
    public final io.reactivex.disposables.b b(@NonNull Runnable runnable, long j12, @NonNull TimeUnit timeUnit) {
        return this.f56396b ? EmptyDisposable.INSTANCE : d(runnable, j12, timeUnit, null);
    }

    @NonNull
    public final ScheduledRunnable d(Runnable runnable, long j12, @NonNull TimeUnit timeUnit, @Nullable zu1.a aVar) {
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(runnable, aVar);
        if (aVar == null || aVar.b(scheduledRunnable)) {
            ScheduledExecutorService scheduledExecutorService = this.f56395a;
            try {
                scheduledRunnable.setFuture(j12 <= 0 ? scheduledExecutorService.submit((Callable) scheduledRunnable) : scheduledExecutorService.schedule((Callable) scheduledRunnable, j12, timeUnit));
                return scheduledRunnable;
            } catch (RejectedExecutionException e12) {
                if (aVar != null) {
                    aVar.a(scheduledRunnable);
                }
                bv1.a.b(e12);
            }
        }
        return scheduledRunnable;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f56396b) {
            return;
        }
        this.f56396b = true;
        this.f56395a.shutdownNow();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f56396b;
    }
}
