package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u extends hk.n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f11838f = new t();

    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1058439100")) {
            return (String) iSurgeon.surgeon$dispatch("1058439100", new Object[]{this});
        }
        if (a1().containsKey("openUrl")) {
            return a1().getString("openUrl");
        }
        return null;
    }
}
