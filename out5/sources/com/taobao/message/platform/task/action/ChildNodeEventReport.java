package com.taobao.message.platform.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ChildNodeEventReport extends ActionHandler<Object, List<ContentNode>, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;

    public ChildNodeEventReport(String str) {
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<List<ContentNode>, DataInfo> action(Task<Object> task, ExecuteStore executeStore, List<ContentNode> list, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "676748950")) {
            return (Pair) iSurgeon.surgeon$dispatch("676748950", new Object[]{this, task, executeStore, list, dataInfo, callContext});
        }
        if (list == null) {
            return new Pair<>(list, dataInfo);
        }
        for (ContentNode contentNode : list) {
        }
        return new Pair<>(list, dataInfo);
    }
}
