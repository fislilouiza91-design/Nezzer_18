package com.lazada.msg.ui.component.translationpanel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResultListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p.a f48045a;

    public o(p.a aVar) {
        this.f48045a = aVar;
    }

    @Override // com.taobao.message.kit.network.IResultListener
    public final void onResult(int i12, Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827198624")) {
            iSurgeon.surgeon$dispatch("-1827198624", new Object[]{this, Integer.valueOf(i12), map});
            return;
        }
        p.a aVar = this.f48045a;
        if (200 == i12) {
            aVar.onSuccess();
        } else {
            aVar.onError();
        }
    }
}
