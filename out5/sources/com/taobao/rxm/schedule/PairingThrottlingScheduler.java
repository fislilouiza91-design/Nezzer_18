package com.taobao.rxm.schedule;

import android.util.SparseArray;
import com.taobao.rxm.common.Constant;
import com.taobao.rxm.request.RequestCancelListener;
import com.taobao.rxm.request.RequestContext;
import com.taobao.tcommon.log.FLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PairingThrottlingScheduler implements ThrottlingScheduler, ScheduledActionListener, RequestCancelListener<RequestContext> {
    private static final int AUTO_DEGRADE_EXPIRED_COUNT = 3;
    private int mCurrentRunning;
    private DegradationListener mDegradationListener;
    private final long mExpiredNanos;
    private int mExpiredTotal;
    private final Scheduler mHostScheduler;
    private long mLastClearTime;
    private int mMaxRunningCount;
    private final Queue<ScheduledAction> mWaitProduceActions = new LinkedList();
    private final SparseArray<Long> mProduceTimeMap = new SparseArray<>();
    private final List<Integer> mTempExpiredList = new ArrayList();

    public interface DegradationListener {
        void onDegrade2Unlimited();
    }

    public PairingThrottlingScheduler(Scheduler scheduler, int i, int i2) {
        this.mHostScheduler = scheduler;
        this.mMaxRunningCount = i;
        this.mExpiredNanos = ((long) i2) * 1000000;
    }

    private void checkRunningCount() {
        ScheduledAction scheduledActionPoll;
        ScheduledAction scheduledAction = ScheduledAction.sActionCallerThreadLocal.get();
        while (true) {
            synchronized (this) {
                try {
                    clearExpiredPairs();
                    scheduledActionPoll = this.mCurrentRunning < this.mMaxRunningCount ? this.mWaitProduceActions.poll() : null;
                    if (scheduledActionPoll != null) {
                        countBeforeScheduling(scheduledActionPoll);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (scheduledActionPoll == null) {
                return;
            }
            scheduledActionPoll.unregisterCancelListener(this);
            this.mHostScheduler.schedule(scheduledActionPoll);
            ScheduledAction.sActionCallerThreadLocal.set(scheduledAction);
        }
    }

    private synchronized void clearExpiredPairs() {
        try {
            long jNanoTime = System.nanoTime();
            if (jNanoTime - this.mLastClearTime < 30000000) {
                return;
            }
            this.mLastClearTime = jNanoTime;
            this.mTempExpiredList.clear();
            int size = this.mProduceTimeMap.size();
            long jNanoTime2 = System.nanoTime();
            for (int i = 0; i < size; i++) {
                Long lValueAt = this.mProduceTimeMap.valueAt(i);
                if (lValueAt != null && jNanoTime2 - lValueAt.longValue() >= this.mExpiredNanos) {
                    this.mTempExpiredList.add(Integer.valueOf(this.mProduceTimeMap.keyAt(i)));
                }
            }
            int size2 = this.mTempExpiredList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size2; i2++) {
                Integer num = this.mTempExpiredList.get(i2);
                int iIntValue = num.intValue();
                FLog.i(Constant.RX_LOG, "[PairingThrottling] remove expired pair, id=%d", num);
                z = updateRunningStatus(iIntValue) || z;
            }
            int i3 = this.mExpiredTotal;
            if (i3 < 3) {
                int i4 = i3 + size2;
                this.mExpiredTotal = i4;
                if (i4 >= 3) {
                    this.mMaxRunningCount = Integer.MAX_VALUE;
                    FLog.w(Constant.RX_LOG, "[PairingThrottling] auto degrade to unlimited scheduler, expired total=%d", Integer.valueOf(i4));
                    DegradationListener degradationListener = this.mDegradationListener;
                    if (degradationListener != null) {
                        degradationListener.onDegrade2Unlimited();
                    }
                }
            }
            if (z) {
                checkRunningCount();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void countBeforeScheduling(ScheduledAction scheduledAction) {
        try {
            int contextId = scheduledAction.getContextId();
            if (contextId <= 0) {
                this.mCurrentRunning++;
            } else if (scheduledAction.isProduceAction() && this.mProduceTimeMap.get(contextId) == null) {
                this.mProduceTimeMap.put(contextId, Long.valueOf(System.nanoTime()));
                this.mCurrentRunning++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean isValidConsumeAction(ScheduledAction scheduledAction) {
        return scheduledAction.getContextId() > 0 && !scheduledAction.isProduceAction() && scheduledAction.isConsumeAction();
    }

    private boolean updateRunningStatus(int i) {
        synchronized (this) {
            try {
                if (i <= 0) {
                    this.mCurrentRunning--;
                    return true;
                }
                if (this.mProduceTimeMap.get(i) == null) {
                    return false;
                }
                this.mProduceTimeMap.remove(i);
                this.mCurrentRunning--;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void completePairActions(int i) {
        if (updateRunningStatus(i)) {
            checkRunningCount();
        }
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public synchronized int getQueueSize() {
        return this.mWaitProduceActions.size();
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
        int contextId = scheduledAction.getContextId();
        if ((contextId <= 0 || scheduledAction.isConsumeAction()) && updateRunningStatus(contextId)) {
            checkRunningCount();
        }
    }

    @Override // com.taobao.rxm.request.RequestCancelListener
    public void onCancel(RequestContext requestContext) {
        ScheduledAction next;
        if (requestContext != null) {
            int id = requestContext.getId();
            synchronized (this) {
                try {
                    Iterator<ScheduledAction> it = this.mWaitProduceActions.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (id != next.getContextId());
                    if (next != null) {
                        this.mWaitProduceActions.remove(next);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (next != null) {
                next.cancelActing();
                next.unregisterCancelListener(this);
                FLog.i(Constant.RX_LOG, "[PairingThrottling] ID=%d cancelled before scheduling the action in queue", Integer.valueOf(id));
            }
        }
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public void schedule(ScheduledAction scheduledAction) {
        boolean z;
        scheduledAction.setBranchActionListener(this);
        boolean zIsValidConsumeAction = isValidConsumeAction(scheduledAction);
        synchronized (this) {
            try {
                if (scheduledAction.isProduceAction()) {
                    clearExpiredPairs();
                }
                z = zIsValidConsumeAction || this.mCurrentRunning < this.mMaxRunningCount || !this.mWaitProduceActions.offer(scheduledAction);
                if (z) {
                    countBeforeScheduling(scheduledAction);
                } else {
                    scheduledAction.registerCancelListener(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.mHostScheduler.schedule(scheduledAction);
        }
    }

    public void setDegradationListener(DegradationListener degradationListener) {
        this.mDegradationListener = degradationListener;
    }

    @Override // com.taobao.rxm.schedule.ThrottlingScheduler
    public synchronized void setMaxRunningCount(int i) {
        boolean z;
        synchronized (this) {
            try {
                z = this.mExpiredTotal < 3 && i != this.mMaxRunningCount;
                if (z) {
                    this.mMaxRunningCount = i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            checkRunningCount();
        }
    }
}
