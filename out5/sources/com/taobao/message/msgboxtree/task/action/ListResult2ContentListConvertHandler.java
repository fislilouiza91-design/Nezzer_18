package com.taobao.message.msgboxtree.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.task.action.data.ListResult;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ListResult2ContentListConvertHandler extends ActionHandler<Object, List<ContentNode>, ListResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<List<ContentNode>, DataInfo> action(Task<Object> task, ExecuteStore executeStore, ListResult listResult, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-19321371") ? (Pair) iSurgeon.surgeon$dispatch("-19321371", new Object[]{this, task, executeStore, listResult, dataInfo, callContext}) : new Pair<>(listResult.getContentNode(), dataInfo);
    }
}
