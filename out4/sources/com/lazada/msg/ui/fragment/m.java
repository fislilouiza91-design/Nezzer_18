package com.lazada.msg.ui.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ConversationDO a;
    public final /* synthetic */ n b;

    public m(n nVar, ConversationDO conversationDO) {
        this.b = nVar;
        this.a = conversationDO;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-116727430")) {
            iSurgeon.surgeon$dispatch("-116727430", new Object[]{this});
            return;
        }
        MessageListFragment messageListFragment = this.b.a;
        ConversationDO conversationDO = this.a;
        int i = conversationDO.sessionType;
        messageListFragment.z = i;
        messageListFragment.a.setSessionType(i);
        messageListFragment.setConversation(conversationDO);
        messageListFragment.O.setConversationId(com.lazada.msg.ui.util.h.f(conversationDO));
    }
}
