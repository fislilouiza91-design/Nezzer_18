package com.lazada.msg.ui.component.translationpanel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResultListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ p.a a;

    public o(p.a aVar) {
        this.a = aVar;
    }

    public final void onResult(int i, Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827198624")) {
            iSurgeon.surgeon$dispatch("-1827198624", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        p.a aVar = this.a;
        if (200 == i) {
            aVar.onSuccess();
        } else {
            aVar.onError();
        }
    }
}
