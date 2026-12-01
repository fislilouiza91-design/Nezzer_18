package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f7116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7117b;

    public s(View view, int i12) {
        this.f7116a = view;
        this.f7117b = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96582970")) {
            iSurgeon.surgeon$dispatch("96582970", new Object[]{this});
        } else {
            View view = this.f7116a;
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), this.f7117b, view.getPaddingBottom());
        }
    }
}
