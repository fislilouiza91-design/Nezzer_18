package com.aliexpress.module.traffic;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j0 implements n0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.module.traffic.n0
    public final void a(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372299318")) {
            iSurgeon.surgeon$dispatch("-372299318", new Object[]{this, str, map});
            return;
        }
        try {
            aj1.j.e(str, map);
        } catch (Exception e12) {
            HashMap map2 = new HashMap();
            androidx.core.app.q.d(e12, new StringBuilder(), "", map2, "errorMsg");
            aj1.j.g("TrafficSdk_setTrafficTrackProxy", map2);
            c0.a(e12, new Object[0]);
        }
    }
}
