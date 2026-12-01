package com.taobao.message.platform.task.compute.remind;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.tree.Computed;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.msgboxtree.util.PropertyKey;
import com.taobao.message.platform.task.compute.data.ComputeData;
import com.taobao.message.platform.task.compute.remind.data.RemindData;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindGetAndSetHandler<TD> extends ActionHandler<TD, ComputeData<RemindData>, ComputeData<RemindData>> implements NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mComputeProperty;
    private PropertyKey mKey;

    public RemindGetAndSetHandler(String str, PropertyKey propertyKey) {
        this.mComputeProperty = str;
        this.mKey = propertyKey;
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "158130536")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("158130536", new Object[]{this, node})).booleanValue();
        }
        if (node.getNodeCode().equals(new Code("5")) || node.getNodeCode().equals(new Code("2")) || node.getNodeCode().equals(new Code(MessageService.MSG_ACCS_READY_REPORT)) || node.getNodeCode().equals(new Code(MessageService.MSG_DB_NOTIFY_DISMISS))) {
            return false;
        }
        Computed computed = node.getComputedMap().get(this.mComputeProperty);
        if (computed == null) {
            return true;
        }
        return "data".equals(computed.getStrategy());
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<ComputeData<RemindData>, DataInfo> action(Task<TD> task, ExecuteStore executeStore, ComputeData<RemindData> computeData, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088917139")) {
            return (Pair) iSurgeon.surgeon$dispatch("2088917139", new Object[]{this, task, executeStore, computeData, dataInfo, callContext});
        }
        if (this.mKey != null && computeData != null && ContentNodeValueUtil.containsPriority(computeData.getContentNode(), this.mKey)) {
            computeData.getData().setValue(ContentNodeValueUtil.getInteger(computeData.getContentNode(), this.mKey));
            computeData.getDataMap().put(computeData.getCode(), computeData.getData());
        }
        return new Pair<>(computeData, dataInfo);
    }
}
