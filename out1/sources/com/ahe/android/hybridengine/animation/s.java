package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f5013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5014b;

    public s(View view, int i10) {
        this.f5013a = view;
        this.f5014b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96582970")) {
            iSurgeon.surgeon$dispatch("96582970", new Object[]{this});
        } else {
            View view = this.f5013a;
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), this.f5014b, view.getPaddingBottom());
        }
    }
}
