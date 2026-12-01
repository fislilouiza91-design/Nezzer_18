package com.google.firebase.concurrent;

import com.aliexpress.module.placeorder.biz.components.order_total.data.Dialog;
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
    public final ExecutorService a;
    public final ScheduledExecutorService b;

    public k(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.a = executorService;
        this.b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.a.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> schedule(final Runnable runnable, final long j, final TimeUnit timeUnit) {
        return new l(new l.b() { // from class: com.google.firebase.concurrent.c
            @Override // com.google.firebase.concurrent.l.b
            public final ScheduledFuture a(final l.a aVar) {
                final k kVar = this.a;
                final Runnable runnable2 = runnable;
                final int i = 0;
                return kVar.b.schedule(new Runnable() { // from class: com.google.firebase.concurrent.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                k kVar2 = (k) kVar;
                                kVar2.a.execute(new com.aliexpress.component.webview.whitescreen.f((Runnable) runnable2, (l.a) aVar, 3));
                                break;
                            case 1:
                                rq.e.a((String) kVar, (rq.e) runnable2, (String) aVar);
                                break;
                            default:
                                tv0.a.t((iw0.d) kVar, (tv0.a) runnable2, (Dialog) aVar);
                                break;
                        }
                    }
                }, j, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleAtFixedRate(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new l(new l.b() { // from class: com.google.firebase.concurrent.d
            @Override // com.google.firebase.concurrent.l.b
            public final ScheduledFuture a(l.a aVar) {
                k kVar = this.a;
                return kVar.b.scheduleAtFixedRate(new com.aliexpress.module.launcher.biz.task.e(2, kVar, runnable, aVar), j, j2, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleWithFixedDelay(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new l(new l.b() { // from class: com.google.firebase.concurrent.e
            @Override // com.google.firebase.concurrent.l.b
            public final ScheduledFuture a(final l.a aVar) {
                final k kVar = this.a;
                final Runnable runnable2 = runnable;
                return kVar.b.scheduleWithFixedDelay(new Runnable() { // from class: com.google.firebase.concurrent.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        k kVar2 = kVar;
                        kVar2.a.execute(new com.alibaba.aliexpress.android.search.core.ahe.holder.g(runnable2, aVar, 5));
                    }
                }, j, j2, timeUnit);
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
        return this.a.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
        return this.a.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.a.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final <V> ScheduledFuture<V> schedule(final Callable<V> callable, final long j, final TimeUnit timeUnit) {
        return new l(new l.b() { // from class: com.google.firebase.concurrent.f
            @Override // com.google.firebase.concurrent.l.b
            public final ScheduledFuture a(final l.a aVar) {
                final k kVar = this.a;
                final Callable callable2 = callable;
                return kVar.b.schedule(new Callable() { // from class: com.google.firebase.concurrent.h
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        k kVar2 = kVar;
                        return kVar2.a.submit(new j(callable2, aVar, 0));
                    }
                }, j, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Runnable runnable, T t) {
        return this.a.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable runnable) {
        return this.a.submit(runnable);
    }
}
