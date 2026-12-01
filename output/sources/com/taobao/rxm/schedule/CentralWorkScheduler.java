package com.taobao.rxm.schedule;

import com.taobao.rxm.common.Constant;
import com.taobao.tcommon.core.Preconditions;
import com.taobao.tcommon.log.FLog;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CentralWorkScheduler implements Scheduler, ExecutorStateInspector {
    private final CentralSchedulerQueue mCentralQueue;
    private final ThreadPoolExecutor mExecutor;
    private final String mName;
    private final AtomicInteger mThreadNumber;

    public CentralWorkScheduler(String str, int i12, int i13, int i14, int i15) {
        this(str, i12, i13, i14, i15, 1500);
    }

    public String getName() {
        return this.mName;
    }

    public int getPoolSize() {
        return this.mExecutor.getPoolSize();
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public int getQueueSize() {
        return this.mCentralQueue.size();
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public String getStatus() {
        return this.mName + " status: queue=" + this.mCentralQueue.size() + " active=" + this.mExecutor.getActiveCount() + " pool=" + this.mExecutor.getPoolSize() + " largest=" + this.mExecutor.getLargestPoolSize();
    }

    @Override // com.taobao.rxm.schedule.ExecutorStateInspector
    public boolean isNotFull() {
        return this.mExecutor.getPoolSize() < this.mExecutor.getMaximumPoolSize();
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public boolean isScheduleMainThread() {
        return false;
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public void schedule(ScheduledAction scheduledAction) {
        if (FLog.isLoggable(3)) {
            FLog.d(Constant.RX_LOG, getStatus(), new Object[0]);
        }
        this.mExecutor.execute(scheduledAction);
    }

    public CentralWorkScheduler(String str, int i12, int i13, int i14, int i15, int i16) {
        this.mThreadNumber = new AtomicInteger(1);
        Preconditions.checkArgument(i12 >= 0, "corePoolSize must be >=0");
        Preconditions.checkArgument(i13 >= i12, "maxPoolSize shouldn't be less than corePoolSize");
        this.mName = str;
        CentralSchedulerQueue centralSchedulerQueue = new CentralSchedulerQueue(this, i15, i16);
        this.mCentralQueue = centralSchedulerQueue;
        this.mExecutor = new ThreadPoolExecutor(i12, i13, i14, TimeUnit.SECONDS, centralSchedulerQueue, new ThreadFactory() { // from class: com.taobao.rxm.schedule.CentralWorkScheduler.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, CentralWorkScheduler.this.mName + CentralWorkScheduler.this.mThreadNumber.getAndIncrement());
                if (thread.isDaemon()) {
                    thread.setDaemon(false);
                }
                if (thread.getPriority() != 5) {
                    thread.setPriority(5);
                }
                return thread;
            }
        }, new RejectedExecutionHandler() { // from class: com.taobao.rxm.schedule.CentralWorkScheduler.2
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                FLog.d(Constant.RX_LOG, "queue is full and no more available thread, directly run in thread(%s)", Thread.currentThread().getName());
                if (threadPoolExecutor.isShutdown()) {
                    return;
                }
                runnable.run();
            }
        });
    }
}
