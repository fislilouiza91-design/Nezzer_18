package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f7082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f7083b;

    public i(View view, double d12) {
        this.f7082a = view;
        this.f7083b = d12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1513797583")) {
            iSurgeon.surgeon$dispatch("-1513797583", new Object[]{this});
        } else {
            this.f7082a.setScrollX((int) this.f7083b);
        }
    }
}
