package com.ahe.android.hybridengine.animation;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f7114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7115b;

    public r(View view, int i12) {
        this.f7114a = view;
        this.f7115b = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904037433")) {
            iSurgeon.surgeon$dispatch("1904037433", new Object[]{this});
        } else {
            View view = this.f7114a;
            view.setPadding(this.f7115b, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
        }
    }
}
