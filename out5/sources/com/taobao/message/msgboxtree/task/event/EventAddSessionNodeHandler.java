package com.taobao.message.msgboxtree.task.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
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
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EventAddSessionNodeHandler implements TaskHandler<EventNodeData<Session>, List<ContentNode>>, TaskCheckable<EventNodeData>, NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "EventAddSessionNodeHandler";

    @Override // com.taobao.message.msgboxtree.engine.check.TaskCheckable
    public boolean check(Task<EventNodeData> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576089033")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1576089033", new Object[]{this, task})).booleanValue();
        }
        return task.getData().getType() == 1;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<EventNodeData<Session>> task, TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ContentNode contentNodeAssembleContent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567576981")) {
            iSurgeon.surgeon$dispatch("-1567576981", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<Session> contentList = task.getData().getContentList();
        Node node = task.getTree().getNode(task.getTarget());
        if (node != null) {
            for (Session session : contentList) {
                if (session.getSessionCode().equals(node.getDataCode()) && (contentNodeAssembleContent = ContentNodeBuilder.assembleContent(node, session)) != null) {
                    arrayList.add(contentNodeAssembleContent);
                }
            }
            if (Env.isDebug()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ContentNode contentNode = (ContentNode) arrayList.get(i);
                    if (contentNode.getEntityData() != contentList.get(i)) {
                        MessageLog.d(TAG, contentNode.getEntityData().hashCode() + "|" + contentList.get(i).hashCode() + "|" + contentNode.toString() + "|" + contentList.get(i).toString());
                        throw new RuntimeException("NodeData changed");
                    }
                }
            }
        }
        if (taskObserver != null) {
            if (!arrayList.isEmpty()) {
                taskObserver.onData(arrayList, new DataInfo());
            }
            if (Env.isDebug()) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((ContentNode) arrayList.get(i2)).getEntityData() != contentList.get(i2)) {
                        throw new RuntimeException("NodeData changed");
                    }
                }
            }
            taskObserver.onCompleted();
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-620962506") ? ((Boolean) iSurgeon.surgeon$dispatch("-620962506", new Object[]{this, node})).booleanValue() : node.isSessionNode();
    }
}
