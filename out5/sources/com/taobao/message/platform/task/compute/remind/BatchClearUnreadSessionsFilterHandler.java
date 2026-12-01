package com.taobao.message.platform.task.compute.remind;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.engine.operator.data.NodeChangedData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.msgboxtree.util.PropertyKey;
import com.taobao.message.orm_common.constant.SessionModelKey;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BatchClearUnreadSessionsFilterHandler extends ActionHandler<Object, List<NodeChangedData>, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private List<NodeChangedData> buildNodeChangeData(int i, List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2147066168")) {
            return (List) iSurgeon.surgeon$dispatch("2147066168", new Object[]{this, Integer.valueOf(i), list});
        }
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            for (ContentNode contentNode : list) {
                NodeChangedData nodeChangedData = new NodeChangedData();
                nodeChangedData.setContentNode(contentNode);
                ChangedRecoder changedRecoder = new ChangedRecoder();
                if (contentNode != null) {
                    changedRecoder.setEntryCode(contentNode.getDataCode());
                }
                changedRecoder.setChangedMap(new HashMap(4));
                changedRecoder.setChangedTime(TimeStamp.getCurrentTimeStamp());
                nodeChangedData.setChangedRecoder(changedRecoder);
                ContentNodeValueUtil.putValue(contentNode, new PropertyKey(i, "nonReadNumber"), String.valueOf(0));
                Map<String, Object> changedMap = changedRecoder.getChangedMap();
                if (i == 1) {
                    if (changedMap != null && contentNode.getLocalPropertyMap() != null) {
                        changedMap.put("localData", contentNode.getLocalPropertyMap());
                    }
                } else if (i == 0) {
                    if (changedMap != null && contentNode.getPropertyMap() != null) {
                        changedMap.put(SessionModelKey.SESSION_DATA, contentNode.getPropertyMap());
                    }
                }
                nodeChangedData.setNeedReport(true);
                arrayList.add(nodeChangedData);
            }
        }
        return arrayList;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<List<NodeChangedData>, DataInfo> action(Task<Object> task, ExecuteStore executeStore, List<ContentNode> list, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "147345229")) {
            return (Pair) iSurgeon.surgeon$dispatch("147345229", new Object[]{this, task, executeStore, list, dataInfo, callContext});
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(list.size());
            ArrayList arrayList3 = new ArrayList(list.size());
            for (ContentNode contentNode : list) {
                int integer = ValueUtil.getInteger(contentNode.getLocalPropertyMap(), "nonReadNumber", Integer.MIN_VALUE);
                if (integer == Integer.MIN_VALUE) {
                    if (ValueUtil.getInteger(contentNode.getPropertyMap(), "nonReadNumber", Integer.MIN_VALUE) > 0) {
                        arrayList3.add(contentNode);
                    }
                } else if (integer > 0) {
                    arrayList2.add(contentNode);
                }
            }
            List<NodeChangedData> listBuildNodeChangeData = buildNodeChangeData(1, arrayList2);
            List<NodeChangedData> listBuildNodeChangeData2 = buildNodeChangeData(0, arrayList3);
            if (listBuildNodeChangeData != null && !listBuildNodeChangeData.isEmpty()) {
                arrayList.addAll(listBuildNodeChangeData);
            }
            if (listBuildNodeChangeData2 != null && !listBuildNodeChangeData2.isEmpty()) {
                arrayList.addAll(listBuildNodeChangeData2);
            }
        }
        return new Pair<>(arrayList, dataInfo);
    }
}
