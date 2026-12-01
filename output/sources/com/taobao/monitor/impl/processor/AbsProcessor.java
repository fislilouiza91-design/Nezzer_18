package com.taobao.monitor.impl.processor;

import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.trace.IDispatcher;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class AbsProcessor implements IProcessor {
    private APMContext apmContext;
    private volatile boolean isStopped;
    private IProcessor.IProcessorLifeCycle lifeCycle;

    public AbsProcessor() {
        this(true);
    }

    public IDispatcher getDispatcher(String str) {
        return APMContext.getDispatcher(str);
    }

    public void postStopProcessor() {
        Global.instance().handler().post(new Runnable() { // from class: com.taobao.monitor.impl.processor.AbsProcessor.1
            @Override // java.lang.Runnable
            public void run() {
                AbsProcessor.this.stopProcessor();
            }
        });
    }

    public void resetFlag() {
        this.isStopped = false;
    }

    public void setLifeCycle(IProcessor.IProcessorLifeCycle iProcessorLifeCycle) {
        this.lifeCycle = iProcessorLifeCycle;
    }

    public void startProcessor(long j12) {
        IProcessor.IProcessorLifeCycle iProcessorLifeCycle = this.lifeCycle;
        if (iProcessorLifeCycle != null) {
            iProcessorLifeCycle.processorOnStart(this);
        }
    }

    public void stopProcessor() {
        if (this.isStopped) {
            return;
        }
        this.isStopped = true;
        IProcessor.IProcessorLifeCycle iProcessorLifeCycle = this.lifeCycle;
        if (iProcessorLifeCycle != null) {
            iProcessorLifeCycle.processorOnEnd(this);
        }
    }

    public AbsProcessor(boolean z12) {
        this.apmContext = APMContext.instance();
        this.isStopped = false;
    }
}
