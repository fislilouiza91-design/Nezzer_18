package com.taobao.message.msgboxtree.engine.operator;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ContentListConvertHandler<TD> extends NodeActionHandler<TD, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.operator.NodeActionHandler
    public Pair<List<ContentNode>, DataInfo> nodeAction(Task<TD> task, ExecuteStore executeStore, ContentNode contentNode, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1838468320")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1838468320", new Object[]{this, task, executeStore, contentNode, dataInfo});
        }
        return contentNode == null ? new Pair<>(null, dataInfo) : new Pair<>(Collections.singletonList(contentNode), dataInfo);
    }
}
