package com.taobao.message.msgboxtree.engine.operator;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseChangedListStoreHandler<TD, CD, SITEM> implements TaskHandler<TD, CD> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public final void execute(Task<TD> task, final TaskObserver<CD> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189710431")) {
            iSurgeon.surgeon$dispatch("-1189710431", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<CD>() { // from class: com.taobao.message.msgboxtree.engine.operator.BaseChangedListStoreHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1837080345")) {
                        iSurgeon2.surgeon$dispatch("-1837080345", new Object[]{this});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(CD cd, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2025311962")) {
                        iSurgeon2.surgeon$dispatch("2025311962", new Object[]{this, cd, dataInfo});
                        return;
                    }
                    List<SITEM> listTransform = BaseChangedListStoreHandler.this.transform(cd, dataInfo);
                    if (listTransform != null && !listTransform.isEmpty()) {
                        BaseChangedListStoreHandler.this.store(listTransform);
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onData(cd, dataInfo);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1710613242")) {
                        iSurgeon2.surgeon$dispatch("1710613242", new Object[]{this, str, str2, obj});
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

    public abstract void store(List<SITEM> list);

    public abstract List<SITEM> transform(CD cd, DataInfo dataInfo);
}
