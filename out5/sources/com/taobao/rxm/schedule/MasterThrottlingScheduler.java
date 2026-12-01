package com.taobao.rxm.schedule;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MasterThrottlingScheduler implements ThrottlingScheduler, ExecutorStateInspector, ScheduledActionListener {
    private int mCurrentRunning;
    private final Scheduler mHostScheduler;
    private int mMaxRunningCount;
    private final CentralSchedulerQueue mScheduleQueue;

    public MasterThrottlingScheduler(Scheduler scheduler, int i, int i2, int i3) {
        this.mHostScheduler = scheduler;
        this.mMaxRunningCount = i;
        this.mScheduleQueue = new CentralSchedulerQueue(this, i2, i3);
    }

    private void checkRunningCount() {
        ScheduledAction scheduledAction;
        ScheduledAction scheduledAction2 = ScheduledAction.sActionCallerThreadLocal.get();
        while (true) {
            synchronized (this) {
                try {
                    scheduledAction = (this.mCurrentRunning < this.mMaxRunningCount || this.mScheduleQueue.reachPatienceCapacity()) ? (ScheduledAction) this.mScheduleQueue.poll() : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (scheduledAction == null) {
                return;
            }
            scheduleInner(scheduledAction, false);
            ScheduledAction.sActionCallerThreadLocal.set(scheduledAction2);
        }
    }

    private void handleReject(ScheduledAction scheduledAction) {
        scheduledAction.run();
    }

    private void scheduleInner(ScheduledAction scheduledAction, boolean z) {
        int iMoveIn;
        synchronized (this) {
            try {
                iMoveIn = this.mScheduleQueue.moveIn(scheduledAction, z);
                if (iMoveIn != 3) {
                    this.mCurrentRunning++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iMoveIn == 1) {
            this.mHostScheduler.schedule(scheduledAction);
        } else if (iMoveIn == 2) {
            handleReject(scheduledAction);
        }
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public int getQueueSize() {
        return this.mScheduleQueue.size();
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public synchronized String getStatus() {
        return "MasterThrottling[running=" + this.mCurrentRunning + ", max=" + this.mMaxRunningCount + "]," + this.mHostScheduler.getStatus();
    }

    @Override // com.taobao.rxm.schedule.ExecutorStateInspector
    public synchronized boolean isNotFull() {
        return this.mCurrentRunning < this.mMaxRunningCount;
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
        scheduledAction.setMasterActionListener(this);
        scheduleInner(scheduledAction, true);
    }

    @Override // com.taobao.rxm.schedule.ThrottlingScheduler
    public void setMaxRunningCount(int i) {
        synchronized (this) {
            this.mMaxRunningCount = i;
        }
        checkRunningCount();
    }
}
