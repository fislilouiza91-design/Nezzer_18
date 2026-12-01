package com.aliexpress.module.view.im;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.push.service.subscribe.NotificationStatusCallback;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b0 implements NotificationStatusCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.module.push.service.subscribe.NotificationStatusCallback
    public final void onStatusGet(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "764074747")) {
            iSurgeon.surgeon$dispatch("764074747", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        MessageLog.d("ConversationListFragment", "onStatusGet: " + z12);
    }
}
