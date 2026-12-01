package com.taobao.rxm.schedule;

import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BranchThrottlingScheduler implements ThrottlingScheduler, ScheduledActionListener {
    private int mCurrentRunning;
    private final Scheduler mHostScheduler;
    private int mMaxRunningCount;
    private final Queue<ScheduledAction> mWaitQueue = new LinkedList();

    public BranchThrottlingScheduler(Scheduler scheduler, int i) {
        this.mHostScheduler = scheduler;
        this.mMaxRunningCount = i;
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
                } catch (Throwable th) {
                    throw th;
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
        boolean z;
        scheduledAction.setBranchActionListener(this);
        synchronized (this) {
            try {
                z = this.mCurrentRunning < this.mMaxRunningCount || !this.mWaitQueue.offer(scheduledAction);
                if (z) {
                    this.mCurrentRunning++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.mHostScheduler.schedule(scheduledAction);
        }
    }

    @Override // com.taobao.rxm.schedule.ThrottlingScheduler
    public void setMaxRunningCount(int i) {
        synchronized (this) {
            this.mMaxRunningCount = i;
        }
        checkRunningCount();
    }
}
