package com.lazada.msg.ui.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ MessageListFragment.a b;

    public e(MessageListFragment.a aVar, String str) {
        this.b = aVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "825618415")) {
            iSurgeon.surgeon$dispatch("825618415", new Object[]{this});
            return;
        }
        MessageListFragment.a aVar = this.b;
        MessageListFragment.this.a.setInputText(this.a);
        MessageListFragment.this.a.getInputPanel().showSoftInputFromWindow(MessageListFragment.this.getActivity());
    }
}
