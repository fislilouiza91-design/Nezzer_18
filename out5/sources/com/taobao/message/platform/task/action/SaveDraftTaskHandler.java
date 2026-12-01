package com.taobao.message.platform.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.engine.operator.data.NodeChangedData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.msgboxtree.util.PropertyKey;
import com.taobao.message.platform.task.action.data.SaveDraftData;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SaveDraftTaskHandler extends ActionHandler<SaveDraftData, NodeChangedData, NodeChangedData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<NodeChangedData, DataInfo> action(Task<SaveDraftData> task, ExecuteStore executeStore, NodeChangedData nodeChangedData, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-851048318")) {
            return (Pair) iSurgeon.surgeon$dispatch("-851048318", new Object[]{this, task, executeStore, nodeChangedData, dataInfo, callContext});
        }
        ContentNode contentNode = nodeChangedData.getContentNode();
        String draft = task.getData().getDraft();
        if (contentNode != null && draft != null) {
            ContentNodeValueUtil.putValue(contentNode, new PropertyKey(1, "localDraft"), draft);
            Map<String, Object> changedMap = nodeChangedData.getChangedRecoder().getChangedMap();
            if (changedMap != null && contentNode.getLocalPropertyMap() != null) {
                changedMap.put("localData", contentNode.getLocalPropertyMap());
            }
        }
        return new Pair<>(nodeChangedData, dataInfo);
    }
}
