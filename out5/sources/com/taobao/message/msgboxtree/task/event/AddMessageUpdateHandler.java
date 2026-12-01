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
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.action.data.AddMessageData;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AddMessageUpdateHandler implements TaskHandler<AddMessageData, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(final Task<AddMessageData> task, TaskObserver<List<ContentNode>> taskObserver, final ExecuteContext executeContext, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1639381397")) {
            iSurgeon.surgeon$dispatch("-1639381397", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new SafeTaskObserver<List<ContentNode>>(taskObserver) { // from class: com.taobao.message.msgboxtree.task.event.AddMessageUpdateHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1669286833")) {
                        iSurgeon2.surgeon$dispatch("1669286833", new Object[]{this});
                    } else {
                        super.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "812369732")) {
                        iSurgeon2.surgeon$dispatch("812369732", new Object[]{this, str, str2, obj});
                    } else {
                        super.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(List<ContentNode> list, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "682897519")) {
                        iSurgeon2.surgeon$dispatch("682897519", new Object[]{this, list, dataInfo});
                        return;
                    }
                    super.onData(list, dataInfo);
                    EventNodeData eventNodeData = new EventNodeData();
                    eventNodeData.setType(2);
                    eventNodeData.setContentList(((AddMessageData) task.getData()).getMessages());
                    executeContext.invoke(Task.obtain(NodeTaskType.EVENT_ADD_MESSAGE_ITEM, task.getTree(), task.getTarget(), eventNodeData), new SafeTaskObserver(null), callContext);
                }
            });
        }
    }
}
