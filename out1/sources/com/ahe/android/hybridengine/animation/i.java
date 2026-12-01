package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f4980b;

    public i(View view, double d10) {
        this.f4979a = view;
        this.f4980b = d10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1513797583")) {
            iSurgeon.surgeon$dispatch("-1513797583", new Object[]{this});
        } else {
            this.f4979a.setScrollX((int) this.f4980b);
        }
    }
}
