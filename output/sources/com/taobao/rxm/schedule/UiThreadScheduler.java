package com.taobao.rxm.schedule;

import android.os.Handler;
import android.os.Looper;
import com.taobao.rxm.common.RxModel4Phenix;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UiThreadScheduler implements Scheduler, Runnable {
    private static final int MAX_COST_TIME = 8;
    private static final int MAX_RECURSIVE_DEPTH = 10;
    private static final int PRIORITY_QUEUE_CAPACITY = 200;
    private long mCostTime;
    private int mCurrRecursiveDepth;
    private boolean mExecutionInProgress;
    private final PriorityQueue<ScheduledAction> mPriorityQueue = new PriorityQueue<>(200);
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    @Override // com.taobao.rxm.schedule.Scheduler
    public int getQueueSize() {
        return this.mPriorityQueue.size();
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public String getStatus() {
        return "ui thread scheduler status:\nqueue size:" + getQueueSize() + "\nexecuting:" + this.mExecutionInProgress;
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public boolean isScheduleMainThread() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        ScheduledAction scheduledActionPoll;
        int i12 = this.mCurrRecursiveDepth + 1;
        this.mCurrRecursiveDepth = i12;
        if (i12 > 10 || this.mCostTime > 8) {
            this.mCurrRecursiveDepth = 0;
            this.mCostTime = 0L;
            synchronized (this) {
                try {
                    if (this.mPriorityQueue.size() > 0) {
                        this.mHandler.post(this);
                    } else {
                        this.mExecutionInProgress = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        synchronized (this) {
            scheduledActionPoll = this.mPriorityQueue.poll();
        }
        if (scheduledActionPoll == null) {
            synchronized (this) {
                this.mExecutionInProgress = false;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        scheduledActionPoll.run();
        this.mCostTime = (System.currentTimeMillis() - jCurrentTimeMillis) + this.mCostTime;
        run();
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public synchronized void schedule(final ScheduledAction scheduledAction) {
        try {
            if (!RxModel4Phenix.isUseNewThread()) {
                this.mPriorityQueue.add(scheduledAction);
                if (!this.mExecutionInProgress && !this.mPriorityQueue.isEmpty()) {
                    this.mExecutionInProgress = true;
                    this.mHandler.post(this);
                }
                return;
            }
            this.mHandler.post(new Runnable() { // from class: com.taobao.rxm.schedule.UiThreadScheduler.1
                @Override // java.lang.Runnable
                public void run() {
                    scheduledAction.run();
                }
            });
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
