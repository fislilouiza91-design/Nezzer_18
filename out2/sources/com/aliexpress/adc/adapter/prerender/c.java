package com.aliexpress.adc.adapter.prerender;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements rp.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;
    public final /* synthetic */ f.a c;
    public final /* synthetic */ bs.a d;

    public c(int i, e eVar, f.a aVar, bs.a aVar2) {
        this.a = i;
        this.b = eVar;
        this.c = aVar;
        this.d = aVar2;
    }

    @Override // rp.g
    public final void onResult(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687985759")) {
            iSurgeon.surgeon$dispatch("-687985759", new Object[]{this, Boolean.valueOf(z)});
        } else {
            ManifestManager.c.b().f(this.a, this.b);
            this.c.g(this.d, "startGetManifest", "true");
        }
    }
}
