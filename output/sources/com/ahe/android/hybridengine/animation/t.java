package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f7118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7119b;

    public t(View view, int i12) {
        this.f7118a = view;
        this.f7119b = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1710871493")) {
            iSurgeon.surgeon$dispatch("-1710871493", new Object[]{this});
        } else {
            View view = this.f7118a;
            view.setPadding(view.getPaddingLeft(), this.f7119b, view.getPaddingRight(), view.getPaddingBottom());
        }
    }
}
