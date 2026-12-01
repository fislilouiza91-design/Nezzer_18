package com.taobao.rxm.schedule;

import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BranchThrottlingScheduler implements ThrottlingScheduler, ScheduledActionListener {
    private int mCurrentRunning;
    private final Scheduler mHostScheduler;
    private int mMaxRunningCount;
    private final Queue<ScheduledAction> mWaitQueue = new LinkedList();

    public BranchThrottlingScheduler(Scheduler scheduler, int i12) {
        this.mHostScheduler = scheduler;
        this.mMaxRunningCount = i12;
    }

    private void checkRunningCount() {
        ScheduledAction scheduledActionPoll;
        ScheduledAction scheduledAction = ScheduledAction.sActionCallerThreadLocal.get();
        while (true) {
            synchronized (this) {
                try {
                    scheduledActionPoll = this.mCurrentRunning < this.mMaxRunningCount ? this.mWaitQueue.poll() : null;
                    if (scheduledActionPoll != null) {
                        this.mCurrentRunning++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (scheduledActionPoll == null) {
                return;
            }
            this.mHostScheduler.schedule(scheduledActionPoll);
            ScheduledAction.sActionCallerThreadLocal.set(scheduledAction);
        }
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public int getQueueSize() {
        return this.mWaitQueue.size();
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public synchronized String getStatus() {
        return this.mHostScheduler.getStatus();
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public synchronized boolean isScheduleMainThread() {
        return this.mHostScheduler.isScheduleMainThread();
    }

    @Override // com.taobao.rxm.schedule.ScheduledActionListener
    public void onActionFinished(ScheduledAction scheduledAction) {
        synchronized (this) {
            this.mCurrentRunning--;
        }
        checkRunningCount();
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public void schedule(ScheduledAction scheduledAction) {
        boolean z12;
        scheduledAction.setBranchActionListener(this);
        synchronized (this) {
            try {
                z12 = this.mCurrentRunning < this.mMaxRunningCount || !this.mWaitQueue.offer(scheduledAction);
                if (z12) {
                    this.mCurrentRunning++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z12) {
            this.mHostScheduler.schedule(scheduledAction);
        }
    }

    @Override // com.taobao.rxm.schedule.ThrottlingScheduler
    public void setMaxRunningCount(int i12) {
        synchronized (this) {
            this.mMaxRunningCount = i12;
        }
        checkRunningCount();
    }
}
