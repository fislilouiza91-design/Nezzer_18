package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e0 extends hk.n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d0 f11746f = new d0();

    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "461596877")) {
            return (String) iSurgeon.surgeon$dispatch("461596877", new Object[]{this});
        }
        if (a1().containsKey("redirectUrl")) {
            return a1().getString("redirectUrl");
        }
        return null;
    }
}
