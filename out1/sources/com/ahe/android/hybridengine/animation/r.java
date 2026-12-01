package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f5011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5012b;

    public r(View view, int i10) {
        this.f5011a = view;
        this.f5012b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904037433")) {
            iSurgeon.surgeon$dispatch("1904037433", new Object[]{this});
        } else {
            View view = this.f5011a;
            view.setPadding(this.f5012b, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
        }
    }
}
