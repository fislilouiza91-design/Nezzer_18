package com.alibaba.aliexpresshd.home.manager;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142067573")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2142067573", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
