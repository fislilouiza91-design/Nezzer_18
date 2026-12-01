package com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8136c;

    public a(float f12, float f13, int i12) {
        this.f8134a = f12;
        this.f8135b = f13;
        this.f8136c = i12;
    }

    public final void a(int i12, View view, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493489450")) {
            iSurgeon.surgeon$dispatch("1493489450", new Object[]{this, Float.valueOf(f12), view, Integer.valueOf(i12)});
            return;
        }
        float fA = 1.0f;
        if (i12 == this.f8136c) {
            if (f12 == 0.0f) {
                fA = 0.0f;
            } else {
                float f13 = this.f8135b;
                fA = androidx.appcompat.graphics.drawable.a.a(1.0f, f13, f12, f13);
            }
        }
        float fB = b(f12, i12);
        view.setScaleY(fB);
        view.setScaleX(fB);
        view.setAlpha(fA);
    }

    public final float b(float f12, int i12) {
        int i13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1063593559")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1063593559", new Object[]{this, Float.valueOf(f12), Integer.valueOf(i12)})).floatValue();
        }
        if (i12 == 0 || (i13 = this.f8136c) == 0) {
            return 1.0f;
        }
        float f13 = (1.0f - this.f8134a) / i13;
        float f14 = 1.0f - (i12 * f13);
        return (((1.0f - (f13 * (i12 - 1))) - f14) * f12) + f14;
    }
}
