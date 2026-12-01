package com.taobao.message.platform.eventlistener.message;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.platform.eventlistener.MessageSyncScheduler;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NewMessageArriveFromSyncHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "NewMessageArriveFromSyncHandler";
    private Event event;
    private String mIdentifier;

    public NewMessageArriveFromSyncHandler(String str, Event event) {
        this.mIdentifier = str;
        this.event = event;
    }

    public void handle(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735144718")) {
            iSurgeon.surgeon$dispatch("1735144718", new Object[]{this, list});
            return;
        }
        CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        EventNodeData eventNodeData = new EventNodeData();
        eventNodeData.setType(2);
        eventNodeData.setContentList(list);
        ((TreeEngine) Module.getInstance().get(TreeEngine.class, this.mIdentifier)).execute(Task.obtain(10001, NodeConstant.ROOT_NODE_CODE, eventNodeData), new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.eventlistener.message.NewMessageArriveFromSyncHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-416941114")) {
                    iSurgeon2.surgeon$dispatch("-416941114", new Object[]{this});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1836050457")) {
                    iSurgeon2.surgeon$dispatch("1836050457", new Object[]{this, str, str2, obj});
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(final List<ContentNode> list2, DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1437373636")) {
                    iSurgeon2.surgeon$dispatch("1437373636", new Object[]{this, list2, dataInfo});
                } else {
                    if (list2 == null || list2.isEmpty()) {
                        return;
                    }
                    Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.eventlistener.message.NewMessageArriveFromSyncHandler.1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        public void execute() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1402506390")) {
                                iSurgeon3.surgeon$dispatch("-1402506390", new Object[]{this});
                                return;
                            }
                            Event eventObtain = Event.obtain(EventType.MessageChangedTypeNew.name(), "newMessageFromSync", list2);
                            if (NewMessageArriveFromSyncHandler.this.event != null) {
                                eventObtain.arg1 = NewMessageArriveFromSyncHandler.this.event.arg1;
                                eventObtain.arg2 = NewMessageArriveFromSyncHandler.this.event.arg2;
                                eventObtain.arg3 = NewMessageArriveFromSyncHandler.this.event.arg3;
                            }
                            EventChannelSupport eventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, NewMessageArriveFromSyncHandler.this.mIdentifier);
                            if (eventChannelSupport != null) {
                                MessageLog.d("EventChannelSupport", "NewMessageArriveFromSyncHandler-EventChannelSupport hashCode: " + eventChannelSupport.hashCode() + "mIdentifier: " + NewMessageArriveFromSyncHandler.this.mIdentifier);
                            }
                            ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, NewMessageArriveFromSyncHandler.this.mIdentifier)).postEvent(eventObtain);
                        }
                    });
                }
            }
        }, new MessageSyncScheduler(), callContextObtain);
    }
}
