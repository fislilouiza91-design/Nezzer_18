package com.ahe.android.hybridengine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final Float a(Float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1004290230")) {
            return (Float) iSurgeon.surgeon$dispatch("-1004290230", new Object[]{this, f12});
        }
        throw null;
    }
}
