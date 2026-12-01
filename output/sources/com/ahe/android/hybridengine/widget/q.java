package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7941c;

    public final float a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367146323")) {
            return ((Float) iSurgeon.surgeon$dispatch("367146323", new Object[]{this, Integer.valueOf(i12)})).floatValue();
        }
        return this.f7940b == 2 ? ((this.f7939a * i12) / 100) + this.f7941c : this.f7939a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1901781288")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1901781288", new Object[]{this})).booleanValue();
        }
        return this.f7940b == 2;
    }

    public final void c(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485279738")) {
            iSurgeon.surgeon$dispatch("485279738", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7940b = i12;
        }
    }

    public final void d(float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729296980")) {
            iSurgeon.surgeon$dispatch("-729296980", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)});
        } else {
            this.f7939a = f12;
            this.f7941c = f13;
        }
    }
}
