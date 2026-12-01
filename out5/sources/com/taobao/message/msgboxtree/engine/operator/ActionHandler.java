package com.taobao.message.msgboxtree.engine.operator;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.util.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class ActionHandler<TD, DIST, SRC> implements TaskHandler<TD, DIST> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract Pair<DIST, DataInfo> action(Task<TD> task, ExecuteStore executeStore, SRC src, DataInfo dataInfo, CallContext callContext);

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(final Task<TD> task, final TaskObserver<DIST> taskObserver, final ExecuteContext executeContext, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113395669")) {
            iSurgeon.surgeon$dispatch("-113395669", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<SRC>() { // from class: com.taobao.message.msgboxtree.engine.operator.ActionHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1835777393")) {
                        iSurgeon2.surgeon$dispatch("1835777393", new Object[]{this});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(SRC src, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-200167068")) {
                        iSurgeon2.surgeon$dispatch("-200167068", new Object[]{this, src, dataInfo});
                    } else if (taskObserver != null) {
                        Pair<DIST, DataInfo> pairAction = ActionHandler.this.action(task, executeContext.getStore(), src, dataInfo, callContext);
                        if (pairAction == null) {
                            throw new IllegalArgumentException("pair: null.");
                        }
                        taskObserver.onData(pairAction.first, pairAction.second);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2010138884")) {
                        iSurgeon2.surgeon$dispatch("2010138884", new Object[]{this, str, str2, obj});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onError(str, str2, obj);
                    }
                }
            });
        }
    }
}
