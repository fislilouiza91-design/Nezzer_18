package com.aliexpress.sky.user.ui.fragments;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2.a.C0005a a;

    public e(SkySnsEmailExistLoginFragmentV2.a.C0005a c0005a) {
        this.a = c0005a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193719178")) {
            iSurgeon.surgeon$dispatch("-1193719178", new Object[]{this});
            return;
        }
        SkySnsEmailExistLoginFragmentV2.a.C0005a c0005a = this.a;
        SkySnsEmailExistLoginFragmentV2.a aVar = SkySnsEmailExistLoginFragmentV2.a.this;
        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = SkySnsEmailExistLoginFragmentV2.this;
        skySnsEmailExistLoginFragmentV2.J.e(skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.y, aVar.a, skySnsEmailExistLoginFragmentV2.getPage());
        SkySnsEmailExistLoginFragmentV2.a aVar2 = SkySnsEmailExistLoginFragmentV2.a.this;
        if (SkySnsEmailExistLoginFragmentV2.this.getContext() != null && SkySnsEmailExistLoginFragmentV2.this.isAlive()) {
            SkySnsEmailExistLoginFragmentV2.X2(SkySnsEmailExistLoginFragmentV2.this);
        }
    }
}
