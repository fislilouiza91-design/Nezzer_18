package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f4984b;

    public j(View view, double d10) {
        this.f4983a = view;
        this.f4984b = d10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784097360")) {
            iSurgeon.surgeon$dispatch("1784097360", new Object[]{this});
        } else {
            this.f4983a.setScrollY((int) this.f4984b);
        }
    }
}
