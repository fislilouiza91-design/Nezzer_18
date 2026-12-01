package com.taobao.message.msgboxtree.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RunOnceTaskHandler implements TaskHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String IS_RUN_ONCE = "isRunOnce";

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task task, final TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "267951285")) {
            iSurgeon.surgeon$dispatch("267951285", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        Boolean bool = (Boolean) executeContext.getStore().get(task.getTarget(), IS_RUN_ONCE);
        if (bool == null || !bool.booleanValue()) {
            executeContext.getStore().put(task.getTarget(), IS_RUN_ONCE, Boolean.TRUE);
            executeContext.next(new TaskObserver<Object>() { // from class: com.taobao.message.msgboxtree.task.action.RunOnceTaskHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-270746629")) {
                        iSurgeon2.surgeon$dispatch("-270746629", new Object[]{this});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(Object obj, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1575012882")) {
                        iSurgeon2.surgeon$dispatch("-1575012882", new Object[]{this, obj, dataInfo});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onData(obj, dataInfo);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-289156850")) {
                        iSurgeon2.surgeon$dispatch("-289156850", new Object[]{this, str, str2, obj});
                        return;
                    }
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onError(str, str2, obj);
                    }
                }
            });
        } else if (taskObserver != null) {
            taskObserver.onCompleted();
        }
    }
}
