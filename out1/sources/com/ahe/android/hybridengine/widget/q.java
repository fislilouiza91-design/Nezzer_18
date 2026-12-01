package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5838c;

    public final float a(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367146323")) {
            return ((Float) iSurgeon.surgeon$dispatch("367146323", new Object[]{this, Integer.valueOf(i10)})).floatValue();
        }
        return this.f5837b == 2 ? ((this.f5836a * i10) / 100) + this.f5838c : this.f5836a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1901781288")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1901781288", new Object[]{this})).booleanValue();
        }
        return this.f5837b == 2;
    }

    public final void c(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485279738")) {
            iSurgeon.surgeon$dispatch("485279738", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5837b = i10;
        }
    }

    public final void d(float f10, float f11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729296980")) {
            iSurgeon.surgeon$dispatch("-729296980", new Object[]{this, Float.valueOf(f10), Float.valueOf(f11)});
        } else {
            this.f5836a = f10;
            this.f5838c = f11;
        }
    }
}
