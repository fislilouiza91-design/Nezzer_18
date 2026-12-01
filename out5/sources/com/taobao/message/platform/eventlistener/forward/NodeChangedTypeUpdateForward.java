package com.taobao.message.platform.eventlistener.forward;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.core.Module;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.platform.constant.PlatformEventConstants;
import com.taobao.message.platform.eventlistener.NodeEventChannelSupport;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeChangedTypeUpdateForward implements EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;

    public NodeChangedTypeUpdateForward(String str) {
        this.mIdentifier = str;
    }

    public void onEvent(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63131219")) {
            iSurgeon.surgeon$dispatch("-63131219", new Object[]{this, event});
            return;
        }
        if (EventType.NodeChangedTypeUpdate.name().equals(event.type)) {
            for (ContentNode contentNode : (List) event.content) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(contentNode);
                Event eventClone = event.clone();
                eventClone.content = arrayList;
                ((NodeEventChannelSupport) Module.getInstance().get(NodeEventChannelSupport.class, this.mIdentifier)).postEvent(contentNode.getNodeCode(), eventClone);
            }
            return;
        }
        if (EventType.SessionChangedTypeUpdate.name().equals(event.type) && "session_delete".equals(event.name) && PlatformEventConstants.CONVERSATION_DELETE_ITEM.equals(event.arg1)) {
            Object obj = event.content;
            if (obj instanceof List) {
                for (ContentNode contentNode2 : (List) obj) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(contentNode2);
                    Event eventClone2 = event.clone();
                    eventClone2.content = arrayList2;
                    ((NodeEventChannelSupport) Module.getInstance().get(NodeEventChannelSupport.class, this.mIdentifier)).postEvent(contentNode2.getNodeCode(), eventClone2);
                }
            }
        }
    }
}
