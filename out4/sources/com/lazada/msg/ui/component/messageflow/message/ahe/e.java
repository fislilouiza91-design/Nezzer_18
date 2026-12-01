package com.lazada.msg.ui.component.messageflow.message.ahe;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.interactioncard.InteractionContent;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends gn1.a<InteractionContent> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gn1.a
    public final void b(Event<MessageVO> event, MessageVO<InteractionContent> messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168963325")) {
            iSurgeon.surgeon$dispatch("168963325", new Object[]{this, event, messageVO});
        } else {
            super.b(event, messageVO);
        }
    }

    @Override // gn1.a
    public final boolean onEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235347028")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-235347028", new Object[]{this, event})).booleanValue();
        }
        String str = event.name;
        str.getClass();
        if (str.equals("message_click_headimg")) {
            d.c();
        }
        return super.onEvent(event);
    }
}
