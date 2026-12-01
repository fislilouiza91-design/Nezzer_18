package com.alipay.android.phone.mobilesdk.socketcraft.platform.threadpool;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface SCNetworkAsyncTaskExecutor {
    void execute(Runnable runnable);

    void executeIO(Runnable runnable);

    void executeLazy(Runnable runnable);

    void executeLowPri(Runnable runnable);

    void executeSerial(Runnable runnable);

    ScheduledFuture<?> schedule(Runnable runnable, long j12, TimeUnit timeUnit);

    <V> ScheduledFuture<V> schedule(Callable<V> callable, long j12, TimeUnit timeUnit);

    ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j12, long j13, TimeUnit timeUnit);

    ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j12, long j13, TimeUnit timeUnit);

    Future<?> submit(Runnable runnable);

    <T> Future<T> submit(Callable<T> callable);

    Future<?> submitLazy(Runnable runnable);

    Future<?> submitSerial(Runnable runnable);
}
