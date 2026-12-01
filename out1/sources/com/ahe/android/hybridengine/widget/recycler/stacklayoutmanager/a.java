package com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6033c;

    public a(float f10, float f11, int i10) {
        this.f6031a = f10;
        this.f6032b = f11;
        this.f6033c = i10;
    }

    public final void a(int i10, View view, float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493489450")) {
            iSurgeon.surgeon$dispatch("1493489450", new Object[]{this, Float.valueOf(f10), view, Integer.valueOf(i10)});
            return;
        }
        float fA = 1.0f;
        if (i10 == this.f6033c) {
            if (f10 == 0.0f) {
                fA = 0.0f;
            } else {
                float f11 = this.f6032b;
                fA = androidx.appcompat.graphics.drawable.a.a(1.0f, f11, f10, f11);
            }
        }
        float fB = b(f10, i10);
        view.setScaleY(fB);
        view.setScaleX(fB);
        view.setAlpha(fA);
    }

    public final float b(float f10, int i10) {
        int i11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1063593559")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1063593559", new Object[]{this, Float.valueOf(f10), Integer.valueOf(i10)})).floatValue();
        }
        if (i10 == 0 || (i11 = this.f6033c) == 0) {
            return 1.0f;
        }
        float f11 = (1.0f - this.f6031a) / i11;
        float f12 = 1.0f - (i10 * f11);
        return (((1.0f - (f11 * (i10 - 1))) - f12) * f10) + f12;
    }
}
