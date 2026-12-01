package com.taobao.rxm.consume;

import com.alibaba.fastjson.serializer.b;
import com.taobao.rxm.common.Constant;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.produce.ChainProducer;
import com.taobao.rxm.request.RequestContext;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.tcommon.core.RuntimeUtil;
import com.taobao.tcommon.log.FLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ChainDelegateConsumer<OUT, NEXT_OUT extends Releasable, CONTEXT extends RequestContext> implements Consumer<NEXT_OUT, CONTEXT> {
    private ChainProducer<OUT, NEXT_OUT, CONTEXT> mChainProducer;
    private Consumer<OUT, CONTEXT> mConsumer;
    private Scheduler mScheduler;

    public ChainDelegateConsumer(Consumer<OUT, CONTEXT> consumer, ChainProducer<OUT, NEXT_OUT, CONTEXT> chainProducer) {
        this.mConsumer = consumer;
        this.mChainProducer = chainProducer;
    }

    @Override // com.taobao.rxm.consume.Consumer
    public Consumer<NEXT_OUT, CONTEXT> consumeOn(Scheduler scheduler) {
        this.mScheduler = scheduler;
        return this;
    }

    public void finalize() {
        try {
            DelegateConsumerPool<OUT, NEXT_OUT, CONTEXT> delegateConsumerPool = this.mChainProducer.getDelegateConsumerPool();
            if (delegateConsumerPool == null || delegateConsumerPool.recycle((ChainDelegateConsumer) this)) {
                return;
            }
            super.finalize();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public Consumer<OUT, CONTEXT> getConsumer() {
        return this.mConsumer;
    }

    @Override // com.taobao.rxm.consume.Consumer
    public void onCancellation() {
        if (this.mChainProducer.getConsumeType().activeOn(8)) {
            this.mChainProducer.scheduleCancellation(this.mConsumer);
        } else {
            this.mConsumer.onCancellation();
        }
    }

    @Override // com.taobao.rxm.consume.Consumer
    public void onFailure(Throwable th2) {
        if (this.mChainProducer.getConsumeType().activeOn(16)) {
            this.mChainProducer.scheduleFailure(this.mConsumer, th2);
        } else {
            this.mConsumer.onFailure(th2);
        }
    }

    @Override // com.taobao.rxm.consume.Consumer
    public void onProgressUpdate(float f12) {
        if (this.mChainProducer.getConsumeType().activeOn(4)) {
            this.mChainProducer.scheduleProgressUpdate(this.mConsumer, f12);
        } else {
            this.mConsumer.onProgressUpdate(f12);
        }
    }

    public ChainDelegateConsumer<OUT, NEXT_OUT, CONTEXT> reset() {
        reset(null, null);
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(RuntimeUtil.getClassShortName(getClass()));
        sb2.append("[cxt-id:");
        return b.c(getContext() != null ? getContext().getId() : 0, "]", sb2);
    }

    @Override // com.taobao.rxm.consume.Consumer
    public CONTEXT getContext() {
        Consumer<OUT, CONTEXT> consumer = this.mConsumer;
        if (consumer == null) {
            return null;
        }
        return consumer.getContext();
    }

    @Override // com.taobao.rxm.consume.Consumer
    public void onNewResult(NEXT_OUT next_out, boolean z12) {
        String name = this.mChainProducer.getName();
        if (getContext().isCancelled()) {
            FLog.i(Constant.RX_LOG, "[DelegateConsumer] ID=%d cancelled before receiving new result, producer=%s isLast=%b", Integer.valueOf(getContext().getId()), name, Boolean.valueOf(z12));
            if (next_out != null) {
                next_out.release();
            }
            this.mConsumer.onCancellation();
            return;
        }
        if (this.mChainProducer.getConsumeType().activeOn(1) || (z12 && this.mChainProducer.getConsumeType().activeOn(2))) {
            this.mChainProducer.scheduleNewResult(this.mConsumer, z12, next_out);
        } else {
            this.mConsumer.onNewResult(next_out, z12);
        }
    }

    public ChainDelegateConsumer<OUT, NEXT_OUT, CONTEXT> reset(Consumer<OUT, CONTEXT> consumer, ChainProducer<OUT, NEXT_OUT, CONTEXT> chainProducer) {
        this.mConsumer = consumer;
        this.mChainProducer = chainProducer;
        this.mScheduler = null;
        return this;
    }
}
