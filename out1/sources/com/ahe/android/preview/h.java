package com.ahe.android.preview;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AHERootView f6229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f6230b;

    public h(f fVar, AHERootView aHERootView) {
        this.f6230b = fVar;
        this.f6229a = aHERootView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119367800")) {
            iSurgeon.surgeon$dispatch("-1119367800", new Object[]{this});
        } else {
            f.q(this.f6230b, this.f6229a);
        }
    }
}
