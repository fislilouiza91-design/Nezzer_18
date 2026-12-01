package com.taobao.message.msgboxtree.engine.operator;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class NodeValueHandler<TD, CD> extends NodeActionHandler<TD, CD> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.operator.NodeActionHandler
    public Pair nodeAction(Task task, ExecuteStore executeStore, ContentNode contentNode, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-804629375") ? (Pair) iSurgeon.surgeon$dispatch("-804629375", new Object[]{this, task, executeStore, contentNode, dataInfo}) : value(contentNode, dataInfo);
    }

    public abstract Pair<CD, DataInfo> value(ContentNode contentNode, DataInfo dataInfo);
}
