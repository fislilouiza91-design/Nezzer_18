package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x0 implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIProductDetailFragment a;
    public final /* synthetic */ Object b;

    public x0(AIProductDetailFragment aIProductDetailFragment, Object obj) {
        this.a = aIProductDetailFragment;
        this.b = obj;
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460340960")) {
            iSurgeon.surgeon$dispatch("1460340960", new Object[]{this});
        }
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300050675")) {
            iSurgeon.surgeon$dispatch("-300050675", new Object[]{this});
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        if (aIProductDetailFragment.isAdded()) {
            aIProductDetailFragment.F3(this.b);
        }
    }
}
