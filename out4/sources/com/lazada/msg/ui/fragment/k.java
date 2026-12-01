package com.lazada.msg.ui.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.GetResultListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements GetResultListener<Code, Void> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MessageListFragment a;

    public k(MessageListFragment messageListFragment) {
        this.a = messageListFragment;
    }

    @Override // com.taobao.message.common.inter.service.listener.GetResultListener
    public final void onError(String str, String str2, Void r7) {
        Void r8 = r7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-72044344")) {
            iSurgeon.surgeon$dispatch("-72044344", new Object[]{this, str, str2, r8});
        }
    }

    @Override // com.taobao.message.common.inter.service.listener.GetResultListener
    public final void onSuccess(Code code, Void r6) {
        Code code2 = code;
        Void r7 = r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1009300816")) {
            iSurgeon.surgeon$dispatch("-1009300816", new Object[]{this, code2, r7});
        } else {
            this.a.r.post(new j(this, code2));
        }
    }
}
