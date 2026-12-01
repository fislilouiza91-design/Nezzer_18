package com.lazada.msg.ui.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.combinepanel.MessagePanel;
import com.taobao.message.common.code.Code;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Code a;
    public final /* synthetic */ k b;

    public j(k kVar, Code code) {
        this.b = kVar;
        this.a = code;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807288904")) {
            iSurgeon.surgeon$dispatch("-807288904", new Object[]{this});
            return;
        }
        MessageListFragment messageListFragment = this.b.a;
        MessagePanel messagePanel = messageListFragment.a;
        Code code = this.a;
        messagePanel.setConversationCodeId(com.lazada.msg.ui.util.h.e(code));
        tm1.a aVar = messageListFragment.b;
        if (aVar != null) {
            aVar.k(com.lazada.msg.ui.util.h.e(code));
        }
    }
}
