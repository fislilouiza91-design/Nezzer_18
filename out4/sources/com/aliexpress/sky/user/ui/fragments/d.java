package com.aliexpress.sky.user.ui.fragments;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements SkyBusinessFragment.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2 b;

    public d(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2, String str) {
        this.b = skySnsEmailExistLoginFragmentV2;
        this.a = str;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-688560096")) {
            iSurgeon.surgeon$dispatch("-688560096", new Object[]{this});
        } else {
            this.b.H2(this.a);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1184335772")) {
            iSurgeon.surgeon$dispatch("-1184335772", new Object[]{this});
        }
    }
}
