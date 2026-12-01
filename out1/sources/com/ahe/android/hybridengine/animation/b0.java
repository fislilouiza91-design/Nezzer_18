package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f4937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f4938c;

    public b0(View view, double d10, double d11) {
        this.f4936a = view;
        this.f4937b = d10;
        this.f4938c = d11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2056069961")) {
            iSurgeon.surgeon$dispatch("-2056069961", new Object[]{this});
            return;
        }
        float f10 = (float) this.f4937b;
        View view = this.f4936a;
        view.setTranslationX(f10);
        view.setTranslationY((float) this.f4938c);
    }
}
