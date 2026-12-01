package com.uc.webview.base.task;

import com.uc.webview.base.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q extends ITaskExecutor {
    public final ScheduledThreadPoolExecutor b;
    public final AtomicInteger a = new AtomicInteger(0);
    public final m c = new m();

    public q() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(3, new n(this), new o());
        this.b = scheduledThreadPoolExecutor;
        try {
            scheduledThreadPoolExecutor.setMaximumPoolSize(5);
            scheduledThreadPoolExecutor.setKeepAliveTime(35L, TimeUnit.SECONDS);
            scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            Log.w("Task.pl", "config executor failed", th);
        }
    }

    @Override // com.uc.webview.base.task.ITaskExecutor
    public final void execute(Runnable runnable) {
        this.b.execute(runnable);
    }

    @Override // com.uc.webview.base.task.ITaskExecutor
    public final void schedule(Runnable runnable, long j) {
        this.b.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }
}
