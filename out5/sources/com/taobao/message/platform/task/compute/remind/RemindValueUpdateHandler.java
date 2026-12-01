package com.taobao.message.platform.task.compute.remind;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.engine.operator.data.NodeChangedData;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.Computed;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.msgboxtree.util.PropertyKey;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindValueUpdateHandler extends ActionHandler<EventNodeData<Message>, NodeChangedData, NodeChangedData> implements NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "RemindValueUpdateHandler";
    public static final String TAG_REMIND_CHANGED = "remind_changed";
    private String mComputeProperty;
    private String mDistLocalKey;
    private String mIdentifity;

    public RemindValueUpdateHandler(String str, String str2, String str3) {
        this.mIdentifity = str;
        this.mComputeProperty = str2;
        this.mDistLocalKey = str3;
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "963472257")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("963472257", new Object[]{this, node})).booleanValue();
        }
        Computed computed = node.getComputedMap().get(this.mComputeProperty);
        if (computed == null) {
            return true;
        }
        return "data".equals(computed.getStrategy());
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<NodeChangedData, DataInfo> action(Task<EventNodeData<Message>> task, ExecuteStore executeStore, NodeChangedData nodeChangedData, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-263831436")) {
            return (Pair) iSurgeon.surgeon$dispatch("-263831436", new Object[]{this, task, executeStore, nodeChangedData, dataInfo, callContext});
        }
        ContentNode contentNode = nodeChangedData.getContentNode();
        Boolean bool = (Boolean) executeStore.get(contentNode.getNodeCode(), TAG_REMIND_CHANGED);
        if (bool != null && bool.booleanValue()) {
            return new Pair<>(nodeChangedData, dataInfo);
        }
        if (task.getData() != null && task.getData().getContentList() != null && ContentNodeValueUtil.containsPriority(contentNode, new PropertyKey(1, this.mDistLocalKey))) {
            Map<String, Object> changedMap = nodeChangedData.getChangedRecoder().getChangedMap();
            if (changedMap != null && contentNode.getLocalPropertyMap() != null) {
                changedMap.put("localData", contentNode.getLocalPropertyMap());
            }
            nodeChangedData.setNeedReport(true);
            executeStore.put(contentNode.getNodeCode(), TAG_REMIND_CHANGED, Boolean.TRUE);
        }
        return new Pair<>(nodeChangedData, dataInfo);
    }
}
