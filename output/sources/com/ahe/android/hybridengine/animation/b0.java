package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f7039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f7040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f7041c;

    public b0(View view, double d12, double d13) {
        this.f7039a = view;
        this.f7040b = d12;
        this.f7041c = d13;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2056069961")) {
            iSurgeon.surgeon$dispatch("-2056069961", new Object[]{this});
            return;
        }
        float f12 = (float) this.f7040b;
        View view = this.f7039a;
        view.setTranslationX(f12);
        view.setTranslationY((float) this.f7041c);
    }
}
