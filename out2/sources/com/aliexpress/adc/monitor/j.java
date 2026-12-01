package com.aliexpress.adc.monitor;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ HashMap b;

    public j(HashMap map) {
        this.b = map;
    }

    @Override // com.aliexpress.adc.monitor.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372110017")) {
            iSurgeon.surgeon$dispatch("1372110017", new Object[]{this});
            return;
        }
        boolean zF = com.aliexpress.adc.utils.j.a.f();
        HashMap map = this.b;
        if (zF) {
            com.aliexpress.adc.utils.d.z("reportJSError: " + JSON.toJSONString(map));
        }
        ke.i.v("JSBridgeError", "container_pha", map);
    }
}
