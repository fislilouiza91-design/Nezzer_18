package io.reactivex.internal.schedulers;

import io.reactivex.internal.functions.Functions;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements Callable<Void>, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FutureTask<Void> f56369f = new FutureTask<>(Functions.f56071b, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f56370a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f56373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Thread f56374e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<Future<?>> f56372c = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<Future<?>> f56371b = new AtomicReference<>();

    public b(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        this.f56370a = runnable;
        this.f56373d = scheduledExecutorService;
    }

    public final void a(Future<?> future) {
        while (true) {
            AtomicReference<Future<?>> atomicReference = this.f56372c;
            Future<?> future2 = atomicReference.get();
            if (future2 == f56369f) {
                future.cancel(this.f56374e != Thread.currentThread());
                return;
            } else {
                while (!atomicReference.compareAndSet(future2, future)) {
                    if (atomicReference.get() != future2) {
                    }
                }
                return;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final Void call() throws Exception {
        this.f56374e = Thread.currentThread();
        try {
            this.f56370a.run();
            Future<?> futureSubmit = this.f56373d.submit(this);
            loop0: while (true) {
                AtomicReference<Future<?>> atomicReference = this.f56371b;
                Future<?> future = atomicReference.get();
                if (future == f56369f) {
                    futureSubmit.cancel(this.f56374e != Thread.currentThread());
                    break;
                }
                do {
                    if (atomicReference.compareAndSet(future, futureSubmit)) {
                        break loop0;
                    }
                } while (atomicReference.get() == future);
            }
            this.f56374e = null;
            return null;
        } catch (Throwable th2) {
            this.f56374e = null;
            bv1.a.b(th2);
            return null;
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        AtomicReference<Future<?>> atomicReference = this.f56372c;
        FutureTask<Void> futureTask = f56369f;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        if (andSet != null && andSet != futureTask) {
            andSet.cancel(this.f56374e != Thread.currentThread());
        }
        Future<?> andSet2 = this.f56371b.getAndSet(futureTask);
        if (andSet2 == null || andSet2 == futureTask) {
            return;
        }
        andSet2.cancel(this.f56374e != Thread.currentThread());
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f56372c.get() == f56369f;
    }
}
