package com.taobao.message.platform.task.action;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.ripple.datasource.dataobject.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EventRemoveItemTaskHandler implements TaskHandler<EventNodeData<Message>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(final Task<EventNodeData<Message>> task, final TaskObserver<Object> taskObserver, final ExecuteContext executeContext, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "384859205")) {
            iSurgeon.surgeon$dispatch("384859205", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserver<Object>() { // from class: com.taobao.message.platform.task.action.EventRemoveItemTaskHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "302164875")) {
                        iSurgeon2.surgeon$dispatch("302164875", new Object[]{this});
                        return;
                    }
                    EventNodeData eventNodeData = new EventNodeData();
                    eventNodeData.setType(2);
                    eventNodeData.setContentList(((EventNodeData) task.getData()).getContentList());
                    Task taskObtain = Task.obtain(NodeTaskType.EVENT_REMOVE_ITEM, task.getTree(), task.getTarget(), eventNodeData);
                    taskObtain.setTaskId(task.getTaskId());
                    if (!TextUtils.isEmpty(task.getTaskId())) {
                        executeContext.invoke(taskObtain, taskObserver, callContext);
                        return;
                    }
                    executeContext.invoke(taskObtain, new SafeTaskObserver(null), callContext);
                    TaskObserver taskObserver2 = taskObserver;
                    if (taskObserver2 != null) {
                        taskObserver2.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(Object obj, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "983569790")) {
                        iSurgeon2.surgeon$dispatch("983569790", new Object[]{this, obj, dataInfo});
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
                    if (InstrumentAPI.support(iSurgeon2, "-1129268066")) {
                        iSurgeon2.surgeon$dispatch("-1129268066", new Object[]{this, str, str2, obj});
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
