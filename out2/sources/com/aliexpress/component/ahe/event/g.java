package com.aliexpress.component.ahe.event;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;

    public g(Activity activity, String str) {
        this.a = activity;
        this.b = str;
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1031622932")) {
            iSurgeon.surgeon$dispatch("1031622932", new Object[]{this});
        }
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705407655")) {
            iSurgeon.surgeon$dispatch("-705407655", new Object[]{this});
        } else {
            Nav.d(this.a).z(this.b);
        }
    }
}
