package com.taobao.message.msgboxtree.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.check.TaskCheckable;
import com.taobao.message.msgboxtree.engine.helper.NodeHelper;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.task.action.data.ListData;
import com.taobao.message.msgboxtree.task.action.data.ListResult;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MixTimePullPagingOnlySplitHandler extends ActionHandler<ListData, ListResult, ListResult> implements TaskCheckable<ListData>, NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private NodeHelper mNodeHelper = new NodeHelper();

    @Override // com.taobao.message.msgboxtree.engine.check.TaskCheckable
    public boolean check(Task<ListData> task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340572422")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("340572422", new Object[]{this, task})).booleanValue();
        }
        return task.getData().getPagingMode() == 1;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<ListResult, DataInfo> action(Task<ListData> task, ExecuteStore executeStore, ListResult listResult, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-155280658")) {
            return (Pair) iSurgeon.surgeon$dispatch("-155280658", new Object[]{this, task, executeStore, listResult, dataInfo, callContext});
        }
        Node node = task.getTree().getNode(task.getTarget());
        if (dataInfo.getSource() == 2) {
            return new Pair<>(listResult, dataInfo);
        }
        if (listResult != null && listResult.getContentNode() != null && listResult.getType() == 1 && listResult.getContentNode().size() <= task.getData().getPageSize()) {
            return new Pair<>(listResult, dataInfo);
        }
        int size = listResult.getContentNode().size() - task.getData().getPageSize();
        if (size > 0) {
            this.mNodeHelper.sort(node, listResult.getContentNode());
            listResult.setContentNode(this.mNodeHelper.filter(listResult.getContentNode(), listResult.getContentNode().get(size).getSortKey(), FetchType.FetchTypeOld));
        } else {
            listResult.setContentNode(this.mNodeHelper.filter(listResult.getContentNode(), task.getData().getPagingNodeType()));
        }
        return new Pair<>(listResult, dataInfo);
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "909521861")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("909521861", new Object[]{this, node})).booleanValue();
        }
        return node.getSyncMode() == 0;
    }
}
