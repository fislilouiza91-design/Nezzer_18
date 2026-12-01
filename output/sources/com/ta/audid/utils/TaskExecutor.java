package com.ta.audid.utils;

import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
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
                aVar.f65950a = null;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
                aVar.f65950a = scheduledThreadPoolExecutor;
                scheduledThreadPoolExecutor.setKeepAliveTime(OrderTotalData.PriceReminder.DEFAULT_DURATION_MS, TimeUnit.MILLISECONDS);
                scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
                mHandler2Executor = aVar;
                instance = new TaskExecutor();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return instance;
    }

    public final ScheduledFuture schedule(ScheduledFuture scheduledFuture, Runnable runnable, long j12) {
        if (scheduledFuture != null) {
            try {
                if (!scheduledFuture.isDone()) {
                    scheduledFuture.cancel(true);
                }
            } catch (Exception unused) {
                return scheduledFuture;
            }
        }
        return mHandler2Executor.f65950a.schedule(runnable, j12, TimeUnit.MILLISECONDS);
    }
}
