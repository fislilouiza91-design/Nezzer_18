package com.lazada.msg.ui.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MessageListFragment a;

    public f(MessageListFragment messageListFragment) {
        this.a = messageListFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1096497446")) {
            iSurgeon.surgeon$dispatch("1096497446", new Object[]{this});
        } else {
            this.a.c.scrollToBottom(true);
        }
    }
}
