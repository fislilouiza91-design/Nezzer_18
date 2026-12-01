package com.taobao.message.platform.task.action;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LocalMessageLocalDataUpdateTaskHandler implements NodeCheckable, TaskHandler<EventNodeData<Message>, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1195645939") ? ((Boolean) iSurgeon.surgeon$dispatch("-1195645939", new Object[]{this, node})).booleanValue() : node.isSessionNode();
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<EventNodeData<Message>> task, TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "769565108")) {
            iSurgeon.surgeon$dispatch("769565108", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        EventNodeData<Message> data = task.getData();
        if (data.getType() == 2) {
            List<Message> contentList = data.getContentList();
            if (contentList == null || contentList.isEmpty()) {
                taskObserver.onCompleted();
                return;
            }
            ArrayList arrayList = new ArrayList(contentList.size());
            for (Message message : contentList) {
                ChangedRecoder changedRecoder = new ChangedRecoder();
                changedRecoder.setEntryCode(message.getMessageCode());
                HashMap map = new HashMap();
                map.put("localData", JSON.toJSONString(message.getLocalData()));
                changedRecoder.setChangedMap(map);
                arrayList.add(changedRecoder);
            }
            ((MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, callContext.getIdentifier())).updateMessagesLocalData(arrayList, callContext);
            taskObserver.onData(ContentNodeBuilder.assembleMessageList(contentList), new DataInfo(0));
        }
        taskObserver.onCompleted();
    }
}
