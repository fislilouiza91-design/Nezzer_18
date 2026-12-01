package com.ahe.android.hybridengine.view;

import android.annotation.SuppressLint;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends ViewOutlineProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7584a;

    public b(int i12) {
        this.f7584a = i12;
    }

    @Override // android.view.ViewOutlineProvider
    @SuppressLint({"NewApi"})
    public final void getOutline(View view, Outline outline) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042656885")) {
            iSurgeon.surgeon$dispatch("-1042656885", new Object[]{this, view, outline});
        } else {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Math.min(this.f7584a, Math.min(view.getWidth(), view.getHeight()) / 2));
        }
    }
}
