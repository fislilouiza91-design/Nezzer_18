package com.taobao.message.msgboxtree.engine.operator;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SingleContentConvertHandler<TD> extends NodeListActionHandler<TD, ContentNode> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.operator.NodeListActionHandler
    public Pair<ContentNode, DataInfo> nodeListAction(Task<TD> task, ExecuteStore executeStore, List<ContentNode> list, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101078112")) {
            return (Pair) iSurgeon.surgeon$dispatch("2101078112", new Object[]{this, task, executeStore, list, dataInfo});
        }
        return list == null ? new Pair<>(null, dataInfo) : new Pair<>(list.get(0), dataInfo);
    }
}
