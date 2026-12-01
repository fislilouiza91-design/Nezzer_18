package com.lazada.msg.ui.component.messageflow.message.ahe;

import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseMsgRunnable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends BaseMsgRunnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Handler a;
    public final /* synthetic */ mn1.e b;

    public a(Handler handler, mn1.e eVar) {
        this.a = handler;
        this.b = eVar;
    }

    public final void execute() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274724571")) {
            iSurgeon.surgeon$dispatch("274724571", new Object[]{this});
        } else if (b.b()) {
            this.a.post(this.b);
        }
    }
}
