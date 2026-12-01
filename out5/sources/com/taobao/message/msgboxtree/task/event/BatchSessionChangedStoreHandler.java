package com.taobao.message.msgboxtree.task.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.operator.BaseChangedListStoreHandler;
import com.taobao.message.msgboxtree.engine.operator.data.NodeChangedData;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BatchSessionChangedStoreHandler extends BaseChangedListStoreHandler<Object, List<NodeChangedData>, ChangedRecoder> implements TaskHandler<Object, List<NodeChangedData>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private SessionRepository mSessionRepository;

    public BatchSessionChangedStoreHandler(SessionRepository sessionRepository) {
        this.mSessionRepository = sessionRepository;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.BaseChangedListStoreHandler
    public void store(List<ChangedRecoder> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148511450")) {
            iSurgeon.surgeon$dispatch("-1148511450", new Object[]{this, list});
        } else {
            if (list == null || list.isEmpty()) {
                return;
            }
            this.mSessionRepository.update(list);
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.BaseChangedListStoreHandler
    public List<ChangedRecoder> transform(List<NodeChangedData> list, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1240115458")) {
            return (List) iSurgeon.surgeon$dispatch("-1240115458", new Object[]{this, list, dataInfo});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (NodeChangedData nodeChangedData : list) {
            if (nodeChangedData != null && nodeChangedData.getChangedRecoder() != null) {
                arrayList.add(nodeChangedData.getChangedRecoder());
            }
        }
        return arrayList;
    }
}
