package com.taobao.rxm.consume;

import android.util.Log;
import com.taobao.rxm.common.Constant;
import com.taobao.rxm.request.RequestContext;
import com.taobao.rxm.schedule.ScheduleResultWrapper;
import com.taobao.rxm.schedule.ScheduledAction;
import com.taobao.rxm.schedule.ScheduledActionPool;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.tcommon.core.Preconditions;
import com.taobao.tcommon.core.RuntimeUtil;
import com.taobao.tcommon.log.FLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseConsumer<OUT, CONTEXT extends RequestContext> implements Consumer<OUT, CONTEXT> {
    private final ScheduledActionPool mActionPool;
    final CONTEXT mContext;
    boolean mIsFinished;
    private Scheduler mScheduler;

    public BaseConsumer(CONTEXT context) {
        Preconditions.checkNotNull(context);
        this.mContext = context;
        this.mActionPool = new ScheduledActionPool();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchResultByType(ScheduleResultWrapper<OUT> scheduleResultWrapper) {
        try {
            if (8 != scheduleResultWrapper.consumeType && !this.mContext.isCancelledInMultiplex()) {
                int i = scheduleResultWrapper.consumeType;
                if (i == 1) {
                    onNewResultImpl(scheduleResultWrapper.newResult, scheduleResultWrapper.isLast);
                    return;
                } else if (i == 4) {
                    onProgressUpdateImpl(scheduleResultWrapper.progress);
                    return;
                } else {
                    if (i != 16) {
                        return;
                    }
                    onFailureImpl(scheduleResultWrapper.throwable);
                    return;
                }
            }
            onCancellationImpl();
        } catch (Exception e) {
            onUnhandledException(e);
        }
    }

    private void scheduleConsumingResult(ScheduleResultWrapper<OUT> scheduleResultWrapper) {
        if (!needScheduleAction()) {
            dispatchResultByType(scheduleResultWrapper);
            return;
        }
        ScheduledAction scheduledActionOffer = this.mActionPool.offer();
        if (scheduledActionOffer == null) {
            scheduledActionOffer = new ScheduledAction(getContext().getSchedulePriority(), this, scheduleResultWrapper) { // from class: com.taobao.rxm.consume.BaseConsumer.1
                @Override // com.taobao.rxm.schedule.ScheduledAction
                public void run(Consumer consumer, ScheduleResultWrapper scheduleResultWrapper2) {
                    BaseConsumer.this.dispatchResultByType(scheduleResultWrapper2);
                }
            };
            scheduledActionOffer.setScheduledActionPool(this.mActionPool);
        } else {
            scheduledActionOffer.reset(getContext().getSchedulePriority(), this, scheduleResultWrapper);
        }
        this.mScheduler.schedule(scheduledActionOffer);
    }

    @Override // com.taobao.rxm.consume.Consumer
    public Consumer<OUT, CONTEXT> consumeOn(Scheduler scheduler) {
        this.mScheduler = scheduler;
        return this;
    }

    public Scheduler getScheduler() {
        return this.mScheduler;
    }

    public boolean needScheduleAction() {
        Scheduler scheduler = this.mScheduler;
        if (scheduler != null) {
            return (scheduler.isScheduleMainThread() && RuntimeUtil.isMainThread()) ? false : true;
        }
        return false;
    }

    @Override // com.taobao.rxm.consume.Consumer
    public synchronized void onCancellation() {
        if (this.mIsFinished) {
            return;
        }
        this.mIsFinished = true;
        scheduleConsumingResult(new ScheduleResultWrapper<>(8, true));
    }

    public abstract void onCancellationImpl();

    @Override // com.taobao.rxm.consume.Consumer
    public synchronized void onFailure(Throwable th) {
        if (this.mIsFinished) {
            return;
        }
        if (this.mContext.isCancelledInMultiplex()) {
            onCancellation();
            return;
        }
        this.mIsFinished = true;
        ScheduleResultWrapper<OUT> scheduleResultWrapper = new ScheduleResultWrapper<>(16, true);
        scheduleResultWrapper.throwable = th;
        scheduleConsumingResult(scheduleResultWrapper);
    }

    public abstract void onFailureImpl(Throwable th);

    @Override // com.taobao.rxm.consume.Consumer
    public synchronized void onNewResult(OUT out, boolean z) {
        if (this.mIsFinished) {
            return;
        }
        if (this.mContext.isCancelledInMultiplex()) {
            onCancellation();
            return;
        }
        this.mIsFinished = z;
        ScheduleResultWrapper<OUT> scheduleResultWrapper = new ScheduleResultWrapper<>(1, z);
        scheduleResultWrapper.newResult = out;
        scheduleConsumingResult(scheduleResultWrapper);
    }

    public abstract void onNewResultImpl(OUT out, boolean z);

    @Override // com.taobao.rxm.consume.Consumer
    public synchronized void onProgressUpdate(float f) {
        if (this.mIsFinished) {
            return;
        }
        ScheduleResultWrapper<OUT> scheduleResultWrapper = new ScheduleResultWrapper<>(4, false);
        scheduleResultWrapper.progress = f;
        scheduleConsumingResult(scheduleResultWrapper);
    }

    public void onProgressUpdateImpl(float f) {
    }

    public void onUnhandledException(Exception exc) {
        FLog.e(Constant.RX_LOG, "UnhandledException when BaseConsumer dispatch result: %s", Log.getStackTraceString(exc));
    }

    public String toString() {
        return RuntimeUtil.getClassShortName(getClass()) + "[cxt-id:" + getContext().getId() + "]";
    }

    @Override // com.taobao.rxm.consume.Consumer
    public CONTEXT getContext() {
        return this.mContext;
    }
}
