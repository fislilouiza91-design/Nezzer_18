package com.taobao.message.platform.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.OfficialMessageDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LocalOfficialMessageUpdateTaskHandler extends ActionHandler<EventNodeData<Message>, List<Message>, List<ChangedRecoder>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<List<Message>, DataInfo> action(Task<EventNodeData<Message>> task, ExecuteStore executeStore, List<ChangedRecoder> list, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404966757")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1404966757", new Object[]{this, task, executeStore, list, dataInfo, callContext});
        }
        return new Pair<>((task.getData().getType() != 2 || list == null || list.isEmpty()) ? null : ((OfficialMessageDatasource) DataSourceManager.getInstance().get(OfficialMessageDatasource.class, callContext.getIdentifier())).updateMessages(list, callContext), new DataInfo(2, dataInfo));
    }
}
