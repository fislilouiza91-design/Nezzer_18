package com.taobao.message.platform.task.compute;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.NodeActionHandler;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.platform.task.compute.data.ComputeData;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ComputeConvertHandler<TD> extends NodeActionHandler<TD, ComputeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.operator.NodeActionHandler
    public Pair<ComputeData, DataInfo> nodeAction(Task<TD> task, ExecuteStore executeStore, ContentNode contentNode, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "507917739")) {
            return (Pair) iSurgeon.surgeon$dispatch("507917739", new Object[]{this, task, executeStore, contentNode, dataInfo});
        }
        ComputeData computeData = new ComputeData();
        computeData.setContentNode(contentNode);
        return new Pair<>(computeData, dataInfo);
    }
}
