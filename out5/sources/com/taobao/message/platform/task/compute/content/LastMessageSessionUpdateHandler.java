package com.taobao.message.platform.task.compute.content;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.engine.operator.data.NodeChangedData;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.msgboxtree.util.PropertyKey;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LastMessageSessionUpdateHandler extends ActionHandler<EventNodeData<Message>, NodeChangedData, NodeChangedData> implements NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final PropertyKey LOCAL_KEY_LAST_MSG_TIME = new PropertyKey(1, SessionViewMappingKey.LOCAL_KEY_LAST_MSG_TIME);
    public static final PropertyKey LOCAL_KEY_LAST_MSG_SUMMRY = new PropertyKey(1, SessionViewMappingKey.LOCAL_KEY_LAST_MSG_SUMMRY);

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1059411688") ? ((Boolean) iSurgeon.surgeon$dispatch("-1059411688", new Object[]{this, node})).booleanValue() : node.isSessionNode();
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<NodeChangedData, DataInfo> action(Task<EventNodeData<Message>> task, ExecuteStore executeStore, NodeChangedData nodeChangedData, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "415828235")) {
            return (Pair) iSurgeon.surgeon$dispatch("415828235", new Object[]{this, task, executeStore, nodeChangedData, dataInfo, callContext});
        }
        if (nodeChangedData == null || nodeChangedData.getContentNode() == null || task.getData() == null || task.getData().getContentList() == null) {
            return new Pair<>(nodeChangedData, dataInfo);
        }
        ContentNode contentNode = nodeChangedData.getContentNode();
        Message message = null;
        long sendTime = 0;
        for (Message message2 : task.getData().getContentList()) {
            if (message2.getSendTime() >= sendTime) {
                sendTime = message2.getSendTime();
                message = message2;
            }
        }
        int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(callContext.getIdentifier());
        if (TextUtils.equals(ConfigManager.getInstance().getLoginAdapter().getUserId(callContext.getIdentifier()), message.getSenderId()) && accountType == message.getSenderAccountType() && contentNode != null) {
            PropertyKey propertyKey = LOCAL_KEY_LAST_MSG_TIME;
            long j = ContentNodeValueUtil.getLong(contentNode, propertyKey, 0L);
            String summary = message.getSummary() == null ? "" : message.getSummary();
            if (sendTime >= j) {
                ContentNodeValueUtil.putValue(contentNode, propertyKey, String.valueOf(sendTime));
                ContentNodeValueUtil.putValue(contentNode, LOCAL_KEY_LAST_MSG_SUMMRY, summary);
                Map<String, Object> changedMap = nodeChangedData.getChangedRecoder().getChangedMap();
                if (changedMap != null && contentNode.getLocalPropertyMap() != null) {
                    changedMap.put("localData", contentNode.getLocalPropertyMap());
                }
            }
        }
        return new Pair<>(nodeChangedData, dataInfo);
    }
}
