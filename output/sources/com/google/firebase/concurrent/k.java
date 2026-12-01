package com.google.firebase.concurrent;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements ScheduledExecutorService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f46458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f46459b;

    public k(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f46458a = executorService;
        this.f46459b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j12, TimeUnit timeUnit) throws InterruptedException {
        return this.f46458a.awaitTermination(j12, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f46458a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f46458a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f46458a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f46458a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f46458a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> schedule(final Runnable runnable, final long j12, final TimeUnit timeUnit) {
        return new l(new l.b() { // from class: com.google.firebase.concurrent.c
            @Override // com.google.firebase.concurrent.l.b
            public final ScheduledFuture a(l.a aVar) {
                k kVar = this.f46427a;
                return kVar.f46459b.schedule(new g(0, kVar, runnable, aVar), j12, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleAtFixedRate(final Runnable runnable, final long j12, final long j13, final TimeUnit timeUnit) {
        return new l(new l.b() { // from class: com.google.firebase.concurrent.d
            @Override // com.google.firebase.concurrent.l.b
            public final ScheduledFuture a(l.a aVar) {
                k kVar = this.f46431a;
                return kVar.f46459b.scheduleAtFixedRate(new com.aliexpress.module.launcher.biz.task.e(2, kVar, runnable, aVar), j12, j13, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleWithFixedDelay(final Runnable runnable, final long j12, final long j13, final TimeUnit timeUnit) {
        return new l(new l.b() { // from class: com.google.firebase.concurrent.e
            @Override // com.google.firebase.concurrent.l.b
            public final ScheduledFuture a(final l.a aVar) {
                final k kVar = this.f46436a;
                final Runnable runnable2 = runnable;
                return kVar.f46459b.scheduleWithFixedDelay(new Runnable() { // from class: com.google.firebase.concurrent.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        k kVar2 = kVar;
                        kVar2.f46458a.execute(new com.alibaba.aliexpress.android.search.core.ahe.holder.g(runnable2, aVar, 5));
                    }
                }, j12, j13, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Callable<T> callable) {
        return this.f46458a.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j12, TimeUnit timeUnit) throws InterruptedException {
        return this.f46458a.invokeAll(collection, j12, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j12, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f46458a.invokeAny(collection, j12, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final <V> ScheduledFuture<V> schedule(final Callable<V> callable, final long j12, final TimeUnit timeUnit) {
        return new l(new l.b() { // from class: com.google.firebase.concurrent.f
            @Override // com.google.firebase.concurrent.l.b
            public final ScheduledFuture a(final l.a aVar) {
                final k kVar = this.f46441a;
                final Callable callable2 = callable;
                return kVar.f46459b.schedule(new Callable() { // from class: com.google.firebase.concurrent.h
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        k kVar2 = kVar;
                        return kVar2.f46458a.submit(new j(callable2, aVar, 0));
                    }
                }, j12, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Runnable runnable, T t7) {
        return this.f46458a.submit(runnable, t7);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable runnable) {
        return this.f46458a.submit(runnable);
    }
}
