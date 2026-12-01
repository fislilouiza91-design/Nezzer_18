package com.taobao.message.platform.eventlistener.forward;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.core.Module;
import com.taobao.message.platform.eventlistener.NodeEventChannelSupport;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageChangedTypeNewOnlyCodeForward implements EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;

    public MessageChangedTypeNewOnlyCodeForward(String str) {
        this.mIdentifier = str;
    }

    public void onEvent(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-798474358")) {
            iSurgeon.surgeon$dispatch("-798474358", new Object[]{this, event});
        } else if (EventType.MessageChangedTypeNewOnlyCode.name().equals(event.type)) {
            ((NodeEventChannelSupport) Module.getInstance().get(NodeEventChannelSupport.class, this.mIdentifier)).postEvent((Code) event.content, event);
        }
    }
}
