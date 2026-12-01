package com.taobao.message.msgboxtree.task.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.check.TaskCheckable;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EventAddMessageSessionHandler implements TaskHandler<EventNodeData<Message>, List<ContentNode>>, TaskCheckable<EventNodeData>, NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.check.TaskCheckable
    public boolean check(Task<EventNodeData> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910497918")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1910497918", new Object[]{this, task})).booleanValue();
        }
        return task.getData().getType() == 2;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<EventNodeData<Message>> task, TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        List<ContentNode> listAssembleMessageList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1042117764")) {
            iSurgeon.surgeon$dispatch("1042117764", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        if (task.getData() != null && task.getData().getContentList() != null && (listAssembleMessageList = ContentNodeBuilder.assembleMessageList(task.getData().getContentList())) != null && taskObserver != null) {
            taskObserver.onData(listAssembleMessageList, new DataInfo());
        }
        if (taskObserver != null) {
            taskObserver.onCompleted();
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-956998851") ? ((Boolean) iSurgeon.surgeon$dispatch("-956998851", new Object[]{this, node})).booleanValue() : node.isSessionNode();
    }
}
