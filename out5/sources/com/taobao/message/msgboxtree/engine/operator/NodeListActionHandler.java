package com.taobao.message.msgboxtree.engine.operator;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class NodeListActionHandler<TD, CD> extends ActionHandler<TD, CD, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract Pair<CD, DataInfo> nodeListAction(Task<TD> task, ExecuteStore executeStore, List<ContentNode> list, DataInfo dataInfo);

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public final Pair<CD, DataInfo> action(Task<TD> task, ExecuteStore executeStore, List<ContentNode> list, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "151520972") ? (Pair) iSurgeon.surgeon$dispatch("151520972", new Object[]{this, task, executeStore, list, dataInfo, callContext}) : nodeListAction(task, executeStore, list, dataInfo);
    }
}
