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

    public PairingThrottlingScheduler(Scheduler scheduler, int i12, int i13) {
        this.mHostScheduler = scheduler;
        this.mMaxRunningCount = i12;
        this.mExpiredNanos = ((long) i13) * 1000000;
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
                } catch (Throwable th2) {
                    throw th2;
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
            for (int i12 = 0; i12 < size; i12++) {
                Long lValueAt = this.mProduceTimeMap.valueAt(i12);
                if (lValueAt != null && jNanoTime2 - lValueAt.longValue() >= this.mExpiredNanos) {
                    this.mTempExpiredList.add(Integer.valueOf(this.mProduceTimeMap.keyAt(i12)));
                }
            }
            int size2 = this.mTempExpiredList.size();
            boolean z12 = false;
            for (int i13 = 0; i13 < size2; i13++) {
                Integer num = this.mTempExpiredList.get(i13);
                int iIntValue = num.intValue();
                FLog.i(Constant.RX_LOG, "[PairingThrottling] remove expired pair, id=%d", num);
                z12 = updateRunningStatus(iIntValue) || z12;
            }
            int i14 = this.mExpiredTotal;
            if (i14 < 3) {
                int i15 = i14 + size2;
                this.mExpiredTotal = i15;
                if (i15 >= 3) {
                    this.mMaxRunningCount = Integer.MAX_VALUE;
                    FLog.w(Constant.RX_LOG, "[PairingThrottling] auto degrade to unlimited scheduler, expired total=%d", Integer.valueOf(i15));
                    DegradationListener degradationListener = this.mDegradationListener;
                    if (degradationListener != null) {
                        degradationListener.onDegrade2Unlimited();
                    }
                }
            }
            if (z12) {
                checkRunningCount();
            }
        } catch (Throwable th2) {
            throw th2;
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
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private boolean isValidConsumeAction(ScheduledAction scheduledAction) {
        return scheduledAction.getContextId() > 0 && !scheduledAction.isProduceAction() && scheduledAction.isConsumeAction();
    }

    private boolean updateRunningStatus(int i12) {
        synchronized (this) {
            try {
                if (i12 <= 0) {
                    this.mCurrentRunning--;
                    return true;
                }
                if (this.mProduceTimeMap.get(i12) == null) {
                    return false;
                }
                this.mProduceTimeMap.remove(i12);
                this.mCurrentRunning--;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void completePairActions(int i12) {
        if (updateRunningStatus(i12)) {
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
                } catch (Throwable th2) {
                    throw th2;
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
        boolean z12;
        scheduledAction.setBranchActionListener(this);
        boolean zIsValidConsumeAction = isValidConsumeAction(scheduledAction);
        synchronized (this) {
            try {
                if (scheduledAction.isProduceAction()) {
                    clearExpiredPairs();
                }
                z12 = zIsValidConsumeAction || this.mCurrentRunning < this.mMaxRunningCount || !this.mWaitProduceActions.offer(scheduledAction);
                if (z12) {
                    countBeforeScheduling(scheduledAction);
                } else {
                    scheduledAction.registerCancelListener(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z12) {
            this.mHostScheduler.schedule(scheduledAction);
        }
    }

    public void setDegradationListener(DegradationListener degradationListener) {
        this.mDegradationListener = degradationListener;
    }

    @Override // com.taobao.rxm.schedule.ThrottlingScheduler
    public synchronized void setMaxRunningCount(int i12) {
        boolean z12;
        synchronized (this) {
            try {
                z12 = this.mExpiredTotal < 3 && i12 != this.mMaxRunningCount;
                if (z12) {
                    this.mMaxRunningCount = i12;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z12) {
            checkRunningCount();
        }
    }
}
