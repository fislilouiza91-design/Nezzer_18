package com.taobao.message.msgboxtree.engine.operator;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.data.NodeChangedData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeChangedReverseConvertHandler<TD> extends ActionHandler<TD, ContentNode, NodeChangedData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String REPORT_NODE = "report_node";

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<ContentNode, DataInfo> action(Task<TD> task, ExecuteStore executeStore, NodeChangedData nodeChangedData, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585397634")) {
            return (Pair) iSurgeon.surgeon$dispatch("1585397634", new Object[]{this, task, executeStore, nodeChangedData, dataInfo, callContext});
        }
        ContentNode contentNode = nodeChangedData.getContentNode();
        if (nodeChangedData.isNeedReport()) {
            nodeChangedData.getContentNode().getExt().put("report_node", 1);
        }
        return new Pair<>(contentNode, dataInfo);
    }
}
