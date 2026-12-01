package com.taobao.message.platform.eventlistener.session;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.platform.eventlistener.BaseSyncHandlerTask;
import com.taobao.message.platform.eventlistener.MessageSyncScheduler;
import com.taobao.message.platform.eventlistener.SessionSyncScheduler;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.sync.common.TaskContext;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionSyncHandlerTask extends BaseSyncHandlerTask<Session> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String identifier;

    public SessionSyncHandlerTask(Event<?> event, String str) {
        super(event);
        this.identifier = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eventUpdateSession(CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142007058")) {
            iSurgeon.surgeon$dispatch("2142007058", new Object[]{this, callContext});
            return;
        }
        EventNodeData eventNodeData = new EventNodeData();
        eventNodeData.setType(1);
        eventNodeData.setContentList(this.mergedData);
        ((TreeEngine) Module.getInstance().get(TreeEngine.class, this.identifier)).execute(Task.obtain(NodeTaskType.EVENT_UPDATE_DATA, NodeConstant.ROOT_NODE_CODE, eventNodeData), (TaskObserver) null, new SessionSyncScheduler(), callContext);
    }

    private void handle(final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "463203687")) {
            iSurgeon.surgeon$dispatch("463203687", new Object[]{this, callContext});
            return;
        }
        EventNodeData eventNodeData = new EventNodeData();
        eventNodeData.setType(1);
        eventNodeData.setContentList(this.mergedData);
        ((TreeEngine) Module.getInstance().get(TreeEngine.class, this.identifier)).execute(Task.obtain(7, NodeConstant.IM_NODE_CODE, eventNodeData), new TaskObserver<Object>() { // from class: com.taobao.message.platform.eventlistener.session.SessionSyncHandlerTask.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-539223554")) {
                    iSurgeon2.surgeon$dispatch("-539223554", new Object[]{this});
                } else {
                    SessionSyncHandlerTask.this.eventUpdateSession(callContext);
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(Object obj, DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1595164913")) {
                    iSurgeon2.surgeon$dispatch("1595164913", new Object[]{this, obj, dataInfo});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1601107887")) {
                    iSurgeon2.surgeon$dispatch("-1601107887", new Object[]{this, str, str2, obj});
                } else {
                    SessionSyncHandlerTask.this.eventUpdateSession(callContext);
                }
            }
        }, new MessageSyncScheduler(), callContext);
    }

    @Override // com.taobao.message.platform.eventlistener.BaseSyncHandlerTask
    public void execute(TaskContext taskContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296242840")) {
            iSurgeon.surgeon$dispatch("1296242840", new Object[]{this, taskContext});
            return;
        }
        MessageLog.d("BaseSyncHandlerTask", "sessionSync, size = " + this.mergedData.size());
        handle(CallContext.obtain(this.identifier));
        taskContext.onComplete();
    }

    @Override // com.taobao.message.platform.eventlistener.BaseSyncHandlerTask
    public List<Session> getData(Event<?> event) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1661651918")) {
            return (List) iSurgeon.surgeon$dispatch("-1661651918", new Object[]{this, event});
        }
        if (TextUtils.equals(event.type, EventType.SessionChangedTypeUpdate.name()) && TextUtils.equals(event.name, "updateSessionFromSync") && (obj = event.content) != null && (obj instanceof List)) {
            return (List) obj;
        }
        return null;
    }
}
