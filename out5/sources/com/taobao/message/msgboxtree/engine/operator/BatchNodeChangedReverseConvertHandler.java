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
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BatchNodeChangedReverseConvertHandler extends ActionHandler<Object, List<ContentNode>, List<NodeChangedData>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String REPORT_NODE = "report_node";

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<List<ContentNode>, DataInfo> action(Task<Object> task, ExecuteStore executeStore, List<NodeChangedData> list, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782111935")) {
            return (Pair) iSurgeon.surgeon$dispatch("782111935", new Object[]{this, task, executeStore, list, dataInfo, callContext});
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (NodeChangedData nodeChangedData : list) {
                if (nodeChangedData != null && nodeChangedData.getContentNode() != null) {
                    arrayList.add(nodeChangedData.getContentNode());
                    if (nodeChangedData.isNeedReport()) {
                        nodeChangedData.getContentNode().getExt().put("report_node", 1);
                    }
                }
            }
        }
        return new Pair<>(arrayList, dataInfo);
    }
}
