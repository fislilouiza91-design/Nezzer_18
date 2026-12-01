package com.ahe.android.hybridengine.view;

import android.annotation.SuppressLint;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends ViewOutlineProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7588a;

    public h(int i12) {
        this.f7588a = i12;
    }

    @Override // android.view.ViewOutlineProvider
    @SuppressLint({"NewApi"})
    public final void getOutline(View view, Outline outline) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414474865")) {
            iSurgeon.surgeon$dispatch("-1414474865", new Object[]{this, view, outline});
            return;
        }
        int width = view.getWidth();
        int i12 = this.f7588a;
        outline.setRoundRect(0, 0, width + i12, view.getHeight(), i12);
        outline.offset(-i12, 0);
    }
}
