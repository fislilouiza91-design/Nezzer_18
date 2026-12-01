package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f5017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f5018b;

    public u(View view, float f10) {
        this.f5017a = view;
        this.f5018b = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1962593434")) {
            iSurgeon.surgeon$dispatch("1962593434", new Object[]{this});
        } else {
            this.f5017a.setAlpha(this.f5018b);
        }
    }
}
