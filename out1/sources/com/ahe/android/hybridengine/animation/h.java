package com.ahe.android.hybridengine.animation;

import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4973b;

    public h(View view, int i10) {
        this.f4972a = view;
        this.f4973b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596751682")) {
            iSurgeon.surgeon$dispatch("596751682", new Object[]{this});
            return;
        }
        View view = this.f4972a;
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(this.f4973b);
        }
    }
}
