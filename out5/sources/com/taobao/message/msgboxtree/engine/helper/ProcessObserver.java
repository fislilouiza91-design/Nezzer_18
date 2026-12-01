package com.taobao.message.msgboxtree.engine.helper;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProcessObserver<T> extends SafeTaskObserver<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private CallContext callContext;
    private ExecuteContext executeContext;
    private Task task;

    public ProcessObserver(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
        super(taskObserver);
        this.task = task;
        this.executeContext = executeContext;
        this.callContext = callContext;
    }

    public CallContext getCallContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1032209760") ? (CallContext) iSurgeon.surgeon$dispatch("-1032209760", new Object[]{this}) : this.callContext;
    }

    public ExecuteContext getExecuteContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "759220273") ? (ExecuteContext) iSurgeon.surgeon$dispatch("759220273", new Object[]{this}) : this.executeContext;
    }

    public Task getTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1838598491") ? (Task) iSurgeon.surgeon$dispatch("1838598491", new Object[]{this}) : this.task;
    }
}
