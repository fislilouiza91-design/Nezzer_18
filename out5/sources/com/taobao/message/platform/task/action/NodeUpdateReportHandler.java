package com.taobao.message.platform.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeUpdateReportHandler extends ActionHandler<Object, List<ContentNode>, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "NodeUpdateReportHandler";
    private boolean mCheckReportFlag;
    private String mIdentifier;

    public NodeUpdateReportHandler(String str, boolean z) {
        this.mIdentifier = str;
        this.mCheckReportFlag = z;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<List<ContentNode>, DataInfo> action(Task<Object> task, ExecuteStore executeStore, List<ContentNode> list, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079087461")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1079087461", new Object[]{this, task, executeStore, list, dataInfo, callContext});
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ContentNode contentNode : list) {
            if (contentNode != null && !contentNode.isVirtual()) {
                if (this.mCheckReportFlag && contentNode.getExt().get("report_node") == null) {
                    MessageLog.d(TAG, "no report");
                } else if (contentNode.isSessionNode()) {
                    arrayList.add(contentNode);
                } else if (contentNode.isFolderNode()) {
                    arrayList2.add(contentNode);
                }
            }
        }
        if (arrayList.size() > 0) {
            ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier)).postEvent(Event.obtain(EventType.NodeChangedTypeUpdate.name(), "updateSession", arrayList));
        }
        if (arrayList2.size() > 0) {
            ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier)).postEvent(Event.obtain(EventType.NodeChangedTypeUpdate.name(), "updateFolder", arrayList2));
        }
        return new Pair<>(list, dataInfo);
    }
}
