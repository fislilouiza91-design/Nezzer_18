package com.aliexpress.android.globalhouyiadapter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConfigListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements OConfigListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.orange.OConfigListener
    public final void onConfigUpdate(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-840086011")) {
            iSurgeon.surgeon$dispatch("-840086011", new Object[]{this, str, map});
        } else if ("ae_global_houyi".equals(str)) {
            g.f(true);
        }
    }
}
