package com.taobao.message.platform.task.action;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.engine.operator.data.NodeChangedData;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.msgboxtree.util.PropertyKey;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.MessageQueryResult;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.udm.DirectionEnum;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemoveMessageLastMessageUpdateHandler extends ActionHandler<EventNodeData<Message>, NodeChangedData, NodeChangedData> implements NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "RemoveMessage";

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316170691")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1316170691", new Object[]{this, node})).booleanValue();
        }
        String messageId = MessageCodeConverter.getMessageId(node.getNodeCode());
        return (TextUtils.equals(messageId, MessageService.MSG_ACCS_NOTIFY_DISMISS) || TextUtils.equals(messageId, AgooConstants.ACK_REMOVE_PACKAGE) || TextUtils.equals(messageId, AgooConstants.ACK_BODY_NULL)) ? false : true;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<NodeChangedData, DataInfo> action(Task<EventNodeData<Message>> task, ExecuteStore executeStore, NodeChangedData nodeChangedData, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1142338864")) {
            return (Pair) iSurgeon.surgeon$dispatch("1142338864", new Object[]{this, task, executeStore, nodeChangedData, dataInfo, callContext});
        }
        if (nodeChangedData == null || nodeChangedData.getContentNode() == null || nodeChangedData.getContentNode().getEntityData() == null || !(nodeChangedData.getContentNode().getEntityData() instanceof Session) || task.getData() == null || task.getData().getContentList() == null) {
            return new Pair<>(nodeChangedData, dataInfo);
        }
        Session session = (Session) nodeChangedData.getContentNode().getEntityData();
        task.getData().getContentList();
        Message message = new Message();
        message.setSendTime(-1L);
        MessageQueryResult messages = ((MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, callContext.getIdentifier())).getMessages(session.getSessionCode(), message, DirectionEnum.NEW, 1, callContext);
        MessageLog.e(TAG, messages.toString());
        if (messages.getMessages() != null && messages.getMessages().size() == 1) {
            long sendTime = messages.getMessages().get(0).getSendTime();
            String summary = messages.getMessages().get(0).getSummary();
            PropertyKey propertyKey = new PropertyKey(1, SessionViewMappingKey.LOCAL_KEY_LAST_MSG_TIME);
            PropertyKey propertyKey2 = new PropertyKey(1, SessionViewMappingKey.LOCAL_KEY_LAST_MSG_SUMMRY);
            ContentNodeValueUtil.putValue(nodeChangedData.getContentNode(), propertyKey, String.valueOf(sendTime));
            ContentNodeValueUtil.putValue(nodeChangedData.getContentNode(), propertyKey2, summary);
            Map<String, Object> changedMap = nodeChangedData.getChangedRecoder().getChangedMap();
            if (changedMap != null && nodeChangedData.getContentNode().getLocalPropertyMap() != null) {
                changedMap.put("localData", nodeChangedData.getContentNode().getLocalPropertyMap());
            }
        }
        return new Pair<>(nodeChangedData, dataInfo);
    }
}
