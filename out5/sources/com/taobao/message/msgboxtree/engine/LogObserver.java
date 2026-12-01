package com.taobao.message.msgboxtree.engine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LogObserver<T> extends SafeTaskObserver<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int contextHash;
    private String logTag;
    private Task task;
    private int traceId;

    public LogObserver(String str, int i, int i2, Task task, TaskObserver taskObserver) {
        super(taskObserver);
        this.logTag = str;
        this.task = task;
        this.contextHash = i2;
        this.traceId = i;
    }

    public String getLogTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-792240276") ? (String) iSurgeon.surgeon$dispatch("-792240276", new Object[]{this}) : this.logTag;
    }

    @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
    public void onCompleted() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793584524")) {
            iSurgeon.surgeon$dispatch("-1793584524", new Object[]{this});
            return;
        }
        if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
            MessageLog.d(this.logTag, this.traceId + "|" + this.contextHash + "|" + this.task.hashCode() + "|completed|" + this.task.getTarget().toDisplayName() + "|" + this.task.getType() + "|" + this.task.toString());
        }
        super.onCompleted();
    }

    @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
    public void onData(T t, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1735083161")) {
            iSurgeon.surgeon$dispatch("-1735083161", new Object[]{this, t, dataInfo});
            return;
        }
        if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
            String str = this.logTag;
            StringBuilder sb = new StringBuilder();
            sb.append(this.traceId);
            sb.append("|");
            sb.append(this.contextHash);
            sb.append("|");
            sb.append(this.task.hashCode());
            sb.append("|data|");
            sb.append(this.task.getTarget().toDisplayName());
            sb.append("|");
            sb.append(this.task.getType());
            sb.append("|");
            sb.append(this.task.toString());
            sb.append("|");
            sb.append(t == null ? "null" : t.toString());
            sb.append("|");
            sb.append(dataInfo != null ? dataInfo.toString() : "null");
            MessageLog.d(str, sb.toString());
        }
        super.onData(t, dataInfo);
    }

    @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
    public void onError(String str, String str2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671172793")) {
            iSurgeon.surgeon$dispatch("-671172793", new Object[]{this, str, str2, obj});
            return;
        }
        if (TreeExecutorImpl.TRACE_LOG_SWITCH) {
            MessageLog.d(this.logTag, this.traceId + "|" + this.contextHash + "|" + this.task.hashCode() + "|error|" + this.task.getTarget().toDisplayName() + "|" + this.task.getType() + "|" + this.task.toString() + "|" + str + "|" + str2);
        }
        super.onError(str, str2, obj);
    }
}
