package com.taobao.message.platform.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.core.Module;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.platform.constant.PlatformEventConstants;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageUpdateReportHandler extends ActionHandler<Object, List<ContentNode>, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String mIdentifier;

    public MessageUpdateReportHandler(String str) {
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<List<ContentNode>, DataInfo> action(Task<Object> task, ExecuteStore executeStore, List<ContentNode> list, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1477806976")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1477806976", new Object[]{this, task, executeStore, list, dataInfo, callContext});
        }
        if (list != null && !list.isEmpty()) {
            ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier)).postEvent(Event.obtain(EventType.MessageChangedTypeUpdate.name(), PlatformEventConstants.MESSAGE_ITEM_UPDATE_EVENT_NAME, list));
        }
        return new Pair<>(list, dataInfo);
    }
}
