package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f7050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f7051b;

    public d0(View view, double d12) {
        this.f7050a = view;
        this.f7051b = d12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913189198")) {
            iSurgeon.surgeon$dispatch("-913189198", new Object[]{this});
        } else {
            this.f7050a.setTranslationY((float) this.f7051b);
        }
    }
}
