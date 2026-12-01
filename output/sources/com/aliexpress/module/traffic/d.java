package com.aliexpress.module.traffic;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f38593a;

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1338793257")) {
            return (String) iSurgeon.surgeon$dispatch("-1338793257", new Object[]{this});
        }
        String str = this.f38593a;
        return str == null ? "" : str;
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-852869249")) {
            iSurgeon.surgeon$dispatch("-852869249", new Object[]{this, str});
        } else {
            this.f38593a = str;
        }
    }
}
