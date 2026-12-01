package com.ahe.android.hybridengine.view;

import android.annotation.SuppressLint;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends ViewOutlineProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5484a;

    public g(int i10) {
        this.f5484a = i10;
    }

    @Override // android.view.ViewOutlineProvider
    @SuppressLint({"NewApi"})
    public final void getOutline(View view, Outline outline) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247778546")) {
            iSurgeon.surgeon$dispatch("-247778546", new Object[]{this, view, outline});
            return;
        }
        int i10 = this.f5484a;
        outline.setRoundRect(-i10, 0, view.getWidth(), view.getHeight(), i10);
        outline.offset(i10, 0);
    }
}
