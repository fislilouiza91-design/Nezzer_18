package com.ahe.android.hybridengine.view;

import android.annotation.SuppressLint;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends ViewOutlineProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5483a;

    public e(int i10) {
        this.f5483a = i10;
    }

    @Override // android.view.ViewOutlineProvider
    @SuppressLint({"NewApi"})
    public final void getOutline(View view, Outline outline) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918917773")) {
            iSurgeon.surgeon$dispatch("918917773", new Object[]{this, view, outline});
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        int i10 = this.f5483a;
        outline.setRoundRect(0, 0, width, height + i10, i10);
        outline.offset(0, -i10);
    }
}
