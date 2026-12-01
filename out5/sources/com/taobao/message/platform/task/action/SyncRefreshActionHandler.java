package com.taobao.message.platform.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.platform.init.MessageDataInit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncRefreshActionHandler implements TaskHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifity;

    public SyncRefreshActionHandler(String str) {
        this.mIdentifity = str;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495131973")) {
            iSurgeon.surgeon$dispatch("1495131973", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        if (task.getData() != null && (task.getData() instanceof Integer)) {
            ((Integer) task.getData()).intValue();
        }
        MessageDataInit.init(this.mIdentifity, true, 1);
        executeContext.next(taskObserver);
    }
}
