package com.taobao.message.platform.task.compute.remind;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.engine.operator.data.NodeChangedData;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.Computed;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.platform.task.compute.ComputeConstant;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindSumChangedCheckHandler extends ActionHandler<EventNodeData<Message>, NodeChangedData, NodeChangedData> implements NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mComputeProperty;

    public RemindSumChangedCheckHandler(String str) {
        this.mComputeProperty = str;
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "674335174")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("674335174", new Object[]{this, node})).booleanValue();
        }
        Computed computed = node.getComputedMap().get(this.mComputeProperty);
        return computed != null && ComputeConstant.COMPUTE_STRATEGY_SUM.equals(computed.getStrategy());
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<NodeChangedData, DataInfo> action(Task<EventNodeData<Message>> task, ExecuteStore executeStore, NodeChangedData nodeChangedData, DataInfo dataInfo, CallContext callContext) {
        List<Node> listListChildNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390248007")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1390248007", new Object[]{this, task, executeStore, nodeChangedData, dataInfo, callContext});
        }
        ContentNode contentNode = nodeChangedData.getContentNode();
        if (contentNode != null && (listListChildNode = task.getTree().listChildNode(contentNode.getNodeCode())) != null) {
            Iterator<Node> it = listListChildNode.iterator();
            while (it.hasNext()) {
                Boolean bool = (Boolean) executeStore.get(it.next().getNodeCode(), RemindValueUpdateHandler.TAG_REMIND_CHANGED);
                if (bool != null && bool.booleanValue()) {
                    executeStore.put(contentNode.getNodeCode(), RemindValueUpdateHandler.TAG_REMIND_CHANGED, Boolean.TRUE);
                    nodeChangedData.setNeedReport(true);
                    break;
                }
            }
        }
        return new Pair<>(nodeChangedData, dataInfo);
    }
}
