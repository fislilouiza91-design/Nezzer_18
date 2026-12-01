package com.taobao.message.msgboxtree.task.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.TaskCheckable;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EventUpdateMessageHandler implements TaskHandler<EventNodeData<Message>, List<ContentNode>>, TaskCheckable<EventNodeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.check.TaskCheckable
    public boolean check(Task<EventNodeData> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284779412")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-284779412", new Object[]{this, task})).booleanValue();
        }
        return task.getData().getType() == 2;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(final Task<EventNodeData<Message>> task, final TaskObserver<List<ContentNode>> taskObserver, final ExecuteContext executeContext, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1221273770")) {
            iSurgeon.surgeon$dispatch("-1221273770", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new SafeTaskObserver<List<ContentNode>>(taskObserver) { // from class: com.taobao.message.msgboxtree.task.event.EventUpdateMessageHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-294469732")) {
                        iSurgeon2.surgeon$dispatch("-294469732", new Object[]{this});
                    } else {
                        executeContext.invoke(Task.obtain(NodeTaskType.EVENT_UPDATE_MESSAGE_ITEM, task.getTree(), task.getTarget(), task.getData()), new SafeTaskObserver(taskObserver) { // from class: com.taobao.message.msgboxtree.task.event.EventUpdateMessageHandler.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onData(Object obj, DataInfo dataInfo) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-733260388")) {
                                    iSurgeon3.surgeon$dispatch("-733260388", new Object[]{this, obj, dataInfo});
                                }
                            }
                        }, callContext);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-139408785")) {
                        iSurgeon2.surgeon$dispatch("-139408785", new Object[]{this, str, str2, obj});
                    } else {
                        super.onError(str, str2, obj);
                    }
                }
            });
        }
    }
}
