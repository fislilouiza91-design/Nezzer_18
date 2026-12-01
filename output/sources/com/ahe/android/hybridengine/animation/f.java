package com.ahe.android.hybridengine.animation;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f7062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7063b;

    public f(View view, int i12) {
        this.f7062a = view;
        this.f7063b = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461932881")) {
            iSurgeon.surgeon$dispatch("-1461932881", new Object[]{this});
            return;
        }
        View view = this.f7062a;
        Drawable background = view.getBackground();
        int i12 = this.f7063b;
        if (background == null) {
            view.setBackgroundColor(i12);
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background).setColor(i12);
        }
    }
}
