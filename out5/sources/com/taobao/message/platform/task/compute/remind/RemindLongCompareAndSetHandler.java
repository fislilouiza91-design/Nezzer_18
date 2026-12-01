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
public class RemindLongCompareAndSetHandler<TD, VALUE> extends ActionHandler<TD, ComputeData<RemindData>, ComputeData<RemindData>> implements NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private PropertyKey mCompareAKey;
    private PropertyKey mCompareBKey;
    private String mComputeProperty;
    private PropertyKey mValueAKey;
    private PropertyKey mValueBKey;

    public RemindLongCompareAndSetHandler(String str, PropertyKey propertyKey, PropertyKey propertyKey2, PropertyKey propertyKey3, PropertyKey propertyKey4) {
        this.mComputeProperty = str;
        this.mCompareAKey = propertyKey;
        this.mCompareBKey = propertyKey3;
        this.mValueAKey = propertyKey2;
        this.mValueBKey = propertyKey4;
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-307231781")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-307231781", new Object[]{this, node})).booleanValue();
        }
        Computed computed = node.getComputedMap().get(this.mComputeProperty);
        boolean zEquals = computed == null ? true : "data".equals(computed.getStrategy());
        boolean zEquals2 = node.getNodeCode().equals(new Code("5"));
        if (node.getNodeCode().equals(new Code("2"))) {
            zEquals2 = true;
        }
        if (node.getNodeCode().equals(new Code(MessageService.MSG_ACCS_READY_REPORT))) {
            zEquals2 = true;
        }
        if (node.getNodeCode().equals(new Code(MessageService.MSG_DB_NOTIFY_DISMISS))) {
            zEquals2 = true;
        }
        return zEquals && zEquals2;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<ComputeData<RemindData>, DataInfo> action(Task<TD> task, ExecuteStore executeStore, ComputeData<RemindData> computeData, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088291264")) {
            return (Pair) iSurgeon.surgeon$dispatch("1088291264", new Object[]{this, task, executeStore, computeData, dataInfo, callContext});
        }
        if (this.mCompareAKey != null && this.mCompareBKey != null && computeData != null) {
            computeData.getData().setValue(ContentNodeValueUtil.getInteger(computeData.getContentNode(), this.mValueAKey));
            computeData.getDataMap().put(computeData.getCode(), computeData.getData());
        }
        return new Pair<>(computeData, dataInfo);
    }
}
