package com.aliexpress.sky.user.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyShellActivity a;

    public m(SkyShellActivity skyShellActivity) {
        this.a = skyShellActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-207033410")) {
            iSurgeon.surgeon$dispatch("-207033410", new Object[]{this});
        } else {
            SkyShellActivity.access$200(this.a);
        }
    }
}
