package com.taobao.message.platform.task.mapping;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.NodeListActionHandler;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.msgboxtree.util.PropertyKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CompareLongMappingHandler<TD> extends NodeListActionHandler<TD, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private PropertyKey mDistKey;
    private List<PropertyKey> mPriorityKeyList;

    public CompareLongMappingHandler(PropertyKey propertyKey, PropertyKey propertyKey2) {
        this.mDistKey = propertyKey;
        ArrayList arrayList = new ArrayList();
        this.mPriorityKeyList = arrayList;
        arrayList.add(propertyKey2);
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.NodeListActionHandler
    public Pair<List<ContentNode>, DataInfo> nodeListAction(Task<TD> task, ExecuteStore executeStore, List<ContentNode> list, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1092472521")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1092472521", new Object[]{this, task, executeStore, list, dataInfo});
        }
        if (list != null) {
            for (ContentNode contentNode : list) {
                Iterator<PropertyKey> it = this.mPriorityKeyList.iterator();
                long jMax = Long.MIN_VALUE;
                while (it.hasNext()) {
                    long j = ContentNodeValueUtil.getLong(contentNode, it.next(), Long.MIN_VALUE);
                    if (j > jMax) {
                        jMax = j;
                    }
                }
                if (jMax != Long.MIN_VALUE) {
                    long j2 = ContentNodeValueUtil.getLong(contentNode, this.mDistKey, Long.MIN_VALUE);
                    if (j2 != Long.MIN_VALUE && j2 != Long.MAX_VALUE) {
                        jMax = Math.max(jMax, j2);
                    }
                    ContentNodeValueUtil.putValue(contentNode, this.mDistKey, String.valueOf(jMax));
                }
            }
        }
        return new Pair<>(list, dataInfo);
    }

    public CompareLongMappingHandler(PropertyKey propertyKey, List<PropertyKey> list) {
        this.mDistKey = propertyKey;
        this.mPriorityKeyList = list;
    }
}
