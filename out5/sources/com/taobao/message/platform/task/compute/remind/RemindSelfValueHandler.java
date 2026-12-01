package com.taobao.message.platform.task.compute.remind;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.tree.Computed;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.platform.task.compute.data.ComputeData;
import com.taobao.message.platform.task.compute.remind.data.RemindData;
import com.taobao.message.platform.task.compute.remind.data.SelfValueData;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindSelfValueHandler extends ActionHandler<Object, ComputeData<RemindData>, ComputeData<RemindData>> implements NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mComputeProperty;
    private String mDefaultTypeKey;
    private String mDefaultValueKey;

    public RemindSelfValueHandler(String str, String str2, String str3) {
        this.mComputeProperty = str;
        this.mDefaultTypeKey = str2;
        this.mDefaultValueKey = str3;
    }

    private Pair<Integer, Integer> loadConfigValue(ContentNode contentNode) {
        int integer;
        SelfValueData selfValueData;
        int integer2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235279552")) {
            return (Pair) iSurgeon.surgeon$dispatch("1235279552", new Object[]{this, contentNode});
        }
        String typeKey = this.mDefaultTypeKey;
        String valueKey = this.mDefaultValueKey;
        Computed computed = contentNode.getComputedMap().get(this.mComputeProperty);
        if (computed != null) {
            if (computed.getData() != null) {
                try {
                    selfValueData = (SelfValueData) JSON.parseObject(computed.getData(), SelfValueData.class);
                } catch (Exception unused) {
                    selfValueData = null;
                }
            } else {
                selfValueData = null;
            }
            if (selfValueData != null) {
                typeKey = selfValueData.getTypeKey();
                valueKey = selfValueData.getValueKey();
            }
        }
        Map<String, String> propertyMap = contentNode.getPropertyMap();
        if (propertyMap != null) {
            try {
                integer = ValueUtil.getInteger(propertyMap, valueKey, 0);
                try {
                    integer2 = ValueUtil.getInteger(propertyMap, typeKey, 0);
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                integer = 0;
            }
        } else {
            integer = 0;
        }
        return new Pair<>(Integer.valueOf(integer2), Integer.valueOf(integer));
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "896216044")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("896216044", new Object[]{this, node})).booleanValue();
        }
        Computed computed = node.getComputedMap().get(this.mComputeProperty);
        if (computed == null) {
            return true;
        }
        return "data".equals(computed.getStrategy());
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<ComputeData<RemindData>, DataInfo> action(Task<Object> task, ExecuteStore executeStore, ComputeData<RemindData> computeData, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1451603343")) {
            return (Pair) iSurgeon.surgeon$dispatch("1451603343", new Object[]{this, task, executeStore, computeData, dataInfo, callContext});
        }
        if (computeData == null) {
            return new Pair<>(new ComputeData(), dataInfo);
        }
        ContentNode contentNode = computeData.getContentNode();
        if (contentNode == null) {
            return new Pair<>(new ComputeData(), dataInfo);
        }
        Pair<Integer, Integer> pairLoadConfigValue = loadConfigValue(contentNode);
        int iIntValue = pairLoadConfigValue.first.intValue();
        int iIntValue2 = pairLoadConfigValue.second.intValue();
        ComputeData computeData2 = new ComputeData();
        computeData2.setContentNode(contentNode);
        RemindData remindData = new RemindData();
        remindData.setValue(iIntValue2);
        remindData.setTransitiveType(iIntValue);
        computeData2.setCode(contentNode.getNodeCode());
        computeData2.setData(remindData);
        computeData2.getDataMap().put(contentNode.getNodeCode(), remindData);
        return new Pair<>(computeData2, dataInfo);
    }
}
