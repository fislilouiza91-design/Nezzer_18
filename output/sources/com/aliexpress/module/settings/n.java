package com.aliexpress.module.settings;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class n implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // bg0.c
    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502066846")) {
            iSurgeon.surgeon$dispatch("1502066846", new Object[]{this});
        }
    }

    @Override // bg0.c
    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "993451791")) {
            iSurgeon.surgeon$dispatch("993451791", new Object[]{this});
        }
    }
}
