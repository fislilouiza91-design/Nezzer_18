package com.taobao.rxm.schedule;

import a50.a;
import android.os.Process;
import androidx.annotation.NonNull;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.request.RequestCancelListener;
import com.taobao.rxm.request.RequestContext;
import com.taobao.tcommon.core.RuntimeUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class ScheduledAction implements Runnable, Comparable<ScheduledAction> {
    private static final int MAX_REJECT_STACK_DEPTH = 10;
    private static final int STATE_READY = 1;
    private static final int STATE_RECYCLING = 3;
    private static final int STATE_RUNNING = 2;
    static ThreadLocal<ScheduledAction> sActionCallerThreadLocal = new ThreadLocal<>();
    private ScheduledActionPool mActionPool;
    private boolean mAllowedDirectRun;
    private ScheduledActionListener mBranchActionListener;
    private Consumer<?, ? extends RequestContext> mConsumer;
    private boolean mIsNotConsumeAction;
    private ScheduledActionListener mMasterActionListener;
    private int mPriority = 1;
    private Integer mRejectedStackDepth;
    private ScheduleResultWrapper mResultWrapper;
    private long mRunningThreadId;
    private int mState;
    private long mTimeStamp;

    public ScheduledAction(int i12, Consumer<?, ? extends RequestContext> consumer, ScheduleResultWrapper scheduleResultWrapper) {
        reset(i12, consumer, scheduleResultWrapper);
    }

    private synchronized RequestContext getRequest() {
        Consumer<?, ? extends RequestContext> consumer = this.mConsumer;
        if (consumer == null || consumer.getContext() == null) {
            return null;
        }
        return this.mConsumer.getContext();
    }

    public boolean canRunDirectly() {
        return (RuntimeUtil.isMainThread() || mayStackOverflowAfterRejected() || !this.mAllowedDirectRun) ? false : true;
    }

    public synchronized void cancelActing() {
        try {
            ScheduleResultWrapper scheduleResultWrapper = this.mResultWrapper;
            if (scheduleResultWrapper != null) {
                OUT out = scheduleResultWrapper.newResult;
                if (out instanceof Releasable) {
                    ((Releasable) out).release();
                }
            }
            Consumer<?, ? extends RequestContext> consumer = this.mConsumer;
            if (consumer != null) {
                consumer.onCancellation();
                ScheduledActionPool scheduledActionPool = this.mActionPool;
                if (scheduledActionPool != null) {
                    scheduledActionPool.recycle(this);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public int getContextId() {
        RequestContext request = getRequest();
        if (request != null) {
            return request.getId();
        }
        return -1;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public Integer getRejectedStackDepth() {
        return this.mRejectedStackDepth;
    }

    public long getRunningThreadId() {
        return this.mRunningThreadId;
    }

    public int getState() {
        return this.mState;
    }

    public long getTimeStamp() {
        return this.mTimeStamp;
    }

    public boolean isConsumeAction() {
        return (this.mIsNotConsumeAction && this.mResultWrapper == null) ? false : true;
    }

    public boolean isProduceAction() {
        return this.mResultWrapper == null;
    }

    public boolean mayStackOverflowAfterRejected() {
        ScheduledAction scheduledAction;
        if (this.mRejectedStackDepth == null) {
            if (RuntimeUtil.isMainThread() || (scheduledAction = sActionCallerThreadLocal.get()) == null || scheduledAction.getState() != 2 || scheduledAction.getRunningThreadId() != Thread.currentThread().getId()) {
                this.mRejectedStackDepth = 0;
            } else {
                this.mRejectedStackDepth = scheduledAction.getRejectedStackDepth();
            }
        }
        Integer num = this.mRejectedStackDepth;
        return num != null && num.intValue() >= 10;
    }

    public void notConsumeAction(boolean z12) {
        this.mIsNotConsumeAction = z12;
    }

    public void registerCancelListener(RequestCancelListener requestCancelListener) {
        RequestContext request = getRequest();
        if (request != null) {
            request.registerCancelListener(requestCancelListener);
        }
    }

    public ScheduledAction reset() {
        reset(1, null, null);
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.mRunningThreadId = Thread.currentThread().getId();
        if (!RuntimeUtil.isMainThread()) {
            try {
                Process.setThreadPriority(10);
            } catch (Throwable unused) {
            }
            ScheduledAction scheduledAction = sActionCallerThreadLocal.get();
            if (scheduledAction != null && scheduledAction.getState() == 2 && scheduledAction.getRunningThreadId() == Thread.currentThread().getId()) {
                Integer num = this.mRejectedStackDepth;
                this.mRejectedStackDepth = Integer.valueOf((num != null ? num.intValue() : 0) + 1);
            } else {
                this.mRejectedStackDepth = 0;
            }
            sActionCallerThreadLocal.set(this);
        }
        this.mState = 2;
        run(this.mConsumer, this.mResultWrapper);
        if (!RuntimeUtil.isMainThread()) {
            sActionCallerThreadLocal.set(this);
        }
        ScheduledActionListener scheduledActionListener = this.mMasterActionListener;
        if (scheduledActionListener != null) {
            scheduledActionListener.onActionFinished(this);
        }
        ScheduledActionListener scheduledActionListener2 = this.mBranchActionListener;
        if (scheduledActionListener2 != null) {
            scheduledActionListener2.onActionFinished(this);
        }
        this.mState = 3;
        synchronized (this) {
            try {
                ScheduledActionPool scheduledActionPool = this.mActionPool;
                if (scheduledActionPool != null) {
                    scheduledActionPool.recycle(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract void run(Consumer consumer, ScheduleResultWrapper scheduleResultWrapper);

    public void setBranchActionListener(ScheduledActionListener scheduledActionListener) {
        this.mBranchActionListener = scheduledActionListener;
    }

    public void setMasterActionListener(ScheduledActionListener scheduledActionListener) {
        this.mMasterActionListener = scheduledActionListener;
    }

    public synchronized void setScheduledActionPool(ScheduledActionPool scheduledActionPool) {
        this.mActionPool = scheduledActionPool;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append("@(");
        Object obj = this.mConsumer;
        if (obj == null) {
            obj = "NullConsumer";
        }
        sb2.append(obj);
        sb2.append(")[");
        sb2.append(this.mPriority);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        return a.d(sb2, this.mTimeStamp, "]");
    }

    public synchronized void unregisterCancelListener(RequestCancelListener requestCancelListener) {
        RequestContext request = getRequest();
        if (request != null) {
            request.unregisterCancelListener(requestCancelListener);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull ScheduledAction scheduledAction) {
        int priority = scheduledAction.getPriority() - getPriority();
        return priority == 0 ? (int) (this.mTimeStamp - scheduledAction.getTimeStamp()) : priority;
    }

    public ScheduledAction reset(int i12, Consumer<?, ? extends RequestContext> consumer, ScheduleResultWrapper scheduleResultWrapper) {
        return reset(i12, consumer, scheduleResultWrapper, true);
    }

    public synchronized ScheduledAction reset(int i12, Consumer<?, ? extends RequestContext> consumer, ScheduleResultWrapper scheduleResultWrapper, boolean z12) {
        this.mTimeStamp = System.nanoTime();
        this.mPriority = i12;
        this.mConsumer = consumer;
        this.mResultWrapper = scheduleResultWrapper;
        this.mAllowedDirectRun = z12;
        this.mRejectedStackDepth = null;
        this.mState = 1;
        this.mRunningThreadId = 0L;
        this.mMasterActionListener = null;
        this.mBranchActionListener = null;
        this.mIsNotConsumeAction = false;
        return this;
    }

    public ScheduledAction(int i12, Consumer<?, ? extends RequestContext> consumer, ScheduleResultWrapper scheduleResultWrapper, boolean z12) {
        reset(i12, consumer, scheduleResultWrapper, z12);
    }
}
