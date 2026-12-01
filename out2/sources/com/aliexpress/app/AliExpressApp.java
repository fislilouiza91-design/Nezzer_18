package com.aliexpress.app;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AliExpressApp extends AEApp {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.app.AEApp
    public void onInitialize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "149374658")) {
            iSurgeon.surgeon$dispatch("149374658", new Object[]{this});
        } else {
            super.onInitialize();
            y51.c.b().a().g().put("SHOW_DEBUG_CONFIGS", Boolean.FALSE);
        }
    }
}
