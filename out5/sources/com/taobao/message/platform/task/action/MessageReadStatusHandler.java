package com.taobao.message.platform.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.core.Module;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.platform.manager.ChatManager;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageReadStatusHandler extends ActionHandler<Object, List<ContentNode>, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;

    public MessageReadStatusHandler(String str) {
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<List<ContentNode>, DataInfo> action(Task<Object> task, ExecuteStore executeStore, List<ContentNode> list, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483858229")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1483858229", new Object[]{this, task, executeStore, list, dataInfo, callContext});
        }
        if (list != null) {
            for (ContentNode contentNode : list) {
                if (((ChatManager) Module.getInstance().get(ChatManager.class, this.mIdentifier)).isChatting(contentNode.getParentCode()) && contentNode.isMessageNode() && (contentNode instanceof Message)) {
                    Message message = (Message) contentNode.getEntityData();
                    if (message.getBody() instanceof ChatMessageBody) {
                        ((ChatMessageBody) message.getBody()).setReadStatus(1);
                    }
                }
            }
        }
        return new Pair<>(list, dataInfo);
    }
}
