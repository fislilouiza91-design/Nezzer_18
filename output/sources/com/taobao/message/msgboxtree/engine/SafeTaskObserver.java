package com.taobao.message.msgboxtree.engine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.kit.util.Env;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SafeTaskObserver<T> implements TaskObserverV2<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected long endTime;
    private volatile boolean finishFlag = false;
    private volatile boolean needCheckFinish = true;
    private TaskObserver observer;
    protected long startTime;

    public SafeTaskObserver() {
    }

    public void enableCheckFinish(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1143220738")) {
            iSurgeon.surgeon$dispatch("-1143220738", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.needCheckFinish = z12;
        }
    }

    public TaskObserver<T> getObserver() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-774298761") ? (TaskObserver) iSurgeon.surgeon$dispatch("-774298761", new Object[]{this}) : this.observer;
    }

    public long getTimeConsumes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1745604712") ? ((Long) iSurgeon.surgeon$dispatch("1745604712", new Object[]{this})).longValue() : this.endTime - this.startTime;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
    public void onCompleted() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955120926")) {
            iSurgeon.surgeon$dispatch("-1955120926", new Object[]{this});
            return;
        }
        this.endTime = System.currentTimeMillis();
        if (this.finishFlag) {
            if (this.needCheckFinish && Env.isDebug()) {
                throw new RuntimeException("finish!!!");
            }
        } else {
            this.finishFlag = true;
            TaskObserver taskObserver = this.observer;
            if (taskObserver != null) {
                taskObserver.onCompleted();
            }
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
    public void onData(T t7, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1822743595")) {
            iSurgeon.surgeon$dispatch("-1822743595", new Object[]{this, t7, dataInfo});
            return;
        }
        if (this.finishFlag) {
            if (this.needCheckFinish && Env.isDebug()) {
                throw new RuntimeException("finish!!! onData");
            }
        } else {
            TaskObserver taskObserver = this.observer;
            if (taskObserver != null) {
                taskObserver.onData(t7, dataInfo);
            }
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskObserver
    public void onError(String str, String str2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "80684597")) {
            iSurgeon.surgeon$dispatch("80684597", new Object[]{this, str, str2, obj});
            return;
        }
        this.endTime = System.currentTimeMillis();
        if (this.finishFlag) {
            if (this.needCheckFinish && Env.isDebug()) {
                throw new RuntimeException("finish!!!");
            }
        } else {
            this.finishFlag = true;
            TaskObserver taskObserver = this.observer;
            if (taskObserver != null) {
                taskObserver.onError(str, str2, obj);
            }
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskObserverV2
    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153084267")) {
            iSurgeon.surgeon$dispatch("1153084267", new Object[]{this});
            return;
        }
        this.startTime = System.currentTimeMillis();
        TaskObserver taskObserver = this.observer;
        if (taskObserver instanceof TaskObserverV2) {
            ((TaskObserverV2) taskObserver).onStart();
        }
    }

    public SafeTaskObserver(TaskObserver taskObserver) {
        this.observer = taskObserver;
    }
}
