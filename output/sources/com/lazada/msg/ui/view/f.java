package com.lazada.msg.ui.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f48430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f48431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f48432h;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "288919399")) {
            return ((Integer) iSurgeon.surgeon$dispatch("288919399", new Object[]{this})).intValue();
        }
        return this.f48431g ? this.f48425a : this.f48426b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2030572167") ? ((Integer) iSurgeon.surgeon$dispatch("2030572167", new Object[]{this})).intValue() : this.f48425a;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-334988282") ? ((Integer) iSurgeon.surgeon$dispatch("-334988282", new Object[]{this})).intValue() : this.f48426b;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877079040")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1877079040", new Object[]{this})).intValue();
        }
        return this.f48431g ? this.f48426b : this.f48425a;
    }

    public final void e(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2035026424")) {
            iSurgeon.surgeon$dispatch("2035026424", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.f48432h = false;
        if (i12 != Integer.MIN_VALUE) {
            this.f48429e = i12;
            this.f48425a = i12;
        }
        if (i13 != Integer.MIN_VALUE) {
            this.f48430f = i13;
            this.f48426b = i13;
        }
    }

    public final void f(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1952708488")) {
            iSurgeon.surgeon$dispatch("-1952708488", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (z12 == this.f48431g) {
            return;
        }
        this.f48431g = z12;
        if (!this.f48432h) {
            this.f48425a = this.f48429e;
            this.f48426b = this.f48430f;
            return;
        }
        if (z12) {
            int i12 = this.f48428d;
            if (i12 == Integer.MIN_VALUE) {
                i12 = this.f48429e;
            }
            this.f48425a = i12;
            int i13 = this.f48427c;
            if (i13 == Integer.MIN_VALUE) {
                i13 = this.f48430f;
            }
            this.f48426b = i13;
            return;
        }
        int i14 = this.f48427c;
        if (i14 == Integer.MIN_VALUE) {
            i14 = this.f48429e;
        }
        this.f48425a = i14;
        int i15 = this.f48428d;
        if (i15 == Integer.MIN_VALUE) {
            i15 = this.f48430f;
        }
        this.f48426b = i15;
    }

    public final void g(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "640756163")) {
            iSurgeon.surgeon$dispatch("640756163", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.f48427c = i12;
        this.f48428d = i13;
        this.f48432h = true;
        if (this.f48431g) {
            if (i13 != Integer.MIN_VALUE) {
                this.f48425a = i13;
            }
            if (i12 != Integer.MIN_VALUE) {
                this.f48426b = i12;
                return;
            }
            return;
        }
        if (i12 != Integer.MIN_VALUE) {
            this.f48425a = i12;
        }
        if (i13 != Integer.MIN_VALUE) {
            this.f48426b = i13;
        }
    }
}
