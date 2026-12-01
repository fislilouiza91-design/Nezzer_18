package com.taobao.message.platform.task.compute.remind;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.operator.ValueDispatchMergeHandler;
import com.taobao.message.msgboxtree.tree.Computed;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.platform.task.compute.ComputeConstant;
import com.taobao.message.platform.task.compute.data.ComputeData;
import com.taobao.message.platform.task.compute.remind.data.RemindData;
import com.taobao.message.platform.task.compute.remind.data.SumData;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindSumHandler extends ValueDispatchMergeHandler<Object, ComputeData<RemindData>, ComputeData<RemindData>> implements NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "RemindSumHandler";
    private String mComputeProperty;
    private String mDefaultTypeKey;

    public RemindSumHandler(String str, String str2) {
        this.mComputeProperty = str;
        this.mDefaultTypeKey = str2;
    }

    private int loadConfigValue(ContentNode contentNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656664439")) {
            return ((Integer) iSurgeon.surgeon$dispatch("656664439", new Object[]{this, contentNode})).intValue();
        }
        String typeKey = this.mDefaultTypeKey;
        SumData sumData = null;
        Computed computed = contentNode != null ? contentNode.getComputedMap().get(this.mComputeProperty) : null;
        if (computed != null) {
            if (computed.getData() != null) {
                try {
                    sumData = (SumData) JSON.parseObject(computed.getData(), SumData.class);
                } catch (Exception unused) {
                }
            }
            if (sumData != null) {
                typeKey = sumData.getTypeKey();
            }
        }
        Map<String, String> propertyMap = contentNode.getPropertyMap();
        if (propertyMap == null) {
            return 0;
        }
        try {
            return ValueUtil.getInteger(propertyMap, typeKey, 0);
        } catch (Exception unused2) {
            return 0;
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719115250")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1719115250", new Object[]{this, node})).booleanValue();
        }
        Computed computed = node.getComputedMap().get(this.mComputeProperty);
        return computed != null && ComputeConstant.COMPUTE_STRATEGY_SUM.equals(computed.getStrategy());
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ValueDispatchMergeHandler
    public Task dispatch(Task<Object> task, Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-249343098") ? (Task) iSurgeon.surgeon$dispatch("-249343098", new Object[]{this, task, node}) : Task.obtain(task.getType(), task.getTree(), node.getNodeCode(), null);
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ValueDispatchMergeHandler
    public Pair<ComputeData<RemindData>, DataInfo> merge(ComputeData<RemindData> computeData, @Nullable Object obj, DataInfo dataInfo, ComputeData<RemindData> computeData2, DataInfo dataInfo2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "38705526")) {
            return (Pair) iSurgeon.surgeon$dispatch("38705526", new Object[]{this, computeData, obj, dataInfo, computeData2, dataInfo2});
        }
        if (computeData == null) {
            return new Pair<>(null, dataInfo);
        }
        ContentNode contentNode = computeData.getContentNode();
        if (obj instanceof ComputeData) {
            ComputeData computeData3 = (ComputeData) obj;
            if (((RemindData) computeData3.getData()) == null) {
                MessageLog.d(TAG, "Code: " + contentNode.getNodeCode() + " child: null");
            }
            if (computeData2 == null) {
                computeData2 = new ComputeData<>();
                RemindData remindData = new RemindData();
                computeData2.setCode(contentNode.getNodeCode());
                computeData2.setData(remindData);
                computeData2.getDataMap().put(contentNode.getNodeCode(), remindData);
                remindData.setValue(0);
            }
            if (computeData3.getDataMap() != null) {
                computeData2.getDataMap().putAll(computeData3.getDataMap());
            }
        }
        return new Pair<>(computeData2, new DataInfo());
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ValueDispatchMergeHandler
    public Pair<ComputeData<RemindData>, DataInfo> mergeFinishAction(Task<Object> task, ComputeData<RemindData> computeData, ComputeData<RemindData> computeData2, DataInfo dataInfo) {
        int i;
        int value;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596558866")) {
            return (Pair) iSurgeon.surgeon$dispatch("596558866", new Object[]{this, task, computeData, computeData2, dataInfo});
        }
        if (computeData2 == null) {
            return new Pair<>(null, dataInfo);
        }
        ContentNode contentNode = computeData.getContentNode();
        List<Node> listListLogicChildNode = task.getTree().listLogicChildNode(contentNode.getNodeCode());
        int iLoadConfigValue = loadConfigValue(contentNode);
        boolean zEquals = NodeConstant.ROOT_NODE_CODE.equals(contentNode.getNodeCode());
        if (listListLogicChildNode != null) {
            value = 0;
            int value2 = 0;
            for (Node node : listListLogicChildNode) {
                if (!zEquals || !NodeConstant.IM_NODE_CODE.equals(node.getNodeCode()) || listListLogicChildNode.size() <= 1) {
                    RemindData remindData = computeData2.getDataMap() == null ? null : computeData2.getDataMap().get(node.getNodeCode());
                    if (remindData != null && remindData.getTransitiveType() == 0) {
                        value = remindData.getValue() + value;
                    }
                    if (remindData != null) {
                        value2 = remindData.getValue() + value2;
                    }
                }
            }
            i = value2;
        } else {
            i = 0;
            value = 0;
        }
        if (iLoadConfigValue == 0 && value == 0 && i > 0) {
            iLoadConfigValue = 1;
        }
        if (computeData2.getData() == null) {
            computeData2.setData(new RemindData());
        }
        computeData2.getData().setTransitiveType(iLoadConfigValue);
        if (iLoadConfigValue == 0) {
            computeData2.getData().setValue(value);
        } else {
            computeData2.getData().setValue(i);
        }
        computeData2.setContentNode(contentNode);
        MessageLog.d(TAG, new Object[]{"Code: ", contentNode.getNodeCode(), "value: ", computeData2.getData().getValue() + " transitiveType: ", Integer.valueOf(computeData2.getData().getTransitiveType())});
        return new Pair<>(computeData2, dataInfo);
    }
}
