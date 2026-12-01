package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f7044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f7045b;

    public c0(View view, double d12) {
        this.f7044a = view;
        this.f7045b = d12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "83883155")) {
            iSurgeon.surgeon$dispatch("83883155", new Object[]{this});
        } else {
            this.f7044a.setTranslationX((float) this.f7045b);
        }
    }
}
