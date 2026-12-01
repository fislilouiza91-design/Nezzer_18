package com.ta.audid.utils;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import pr1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaskExecutor {
    private static TaskExecutor instance;
    private static a mHandler2Executor;

    public static synchronized TaskExecutor getInstance() {
        try {
            if (instance == null) {
                a aVar = new a();
                aVar.a = null;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
                aVar.a = scheduledThreadPoolExecutor;
                scheduledThreadPoolExecutor.setKeepAliveTime(3000L, TimeUnit.MILLISECONDS);
                scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
                mHandler2Executor = aVar;
                instance = new TaskExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public final ScheduledFuture schedule(ScheduledFuture scheduledFuture, Runnable runnable, long j) {
        if (scheduledFuture != null) {
            try {
                if (!scheduledFuture.isDone()) {
                    scheduledFuture.cancel(true);
                }
            } catch (Exception unused) {
                return scheduledFuture;
            }
        }
        return mHandler2Executor.a.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }
}
