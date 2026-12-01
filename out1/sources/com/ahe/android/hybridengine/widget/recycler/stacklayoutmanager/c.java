package com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StackLayoutManager.ScrollOrientation f6045a = StackLayoutManager.ScrollOrientation.LEFT;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6046b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6047c = 50.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6048d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6051g;

    public final c a(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759888124")) {
            return (c) iSurgeon.surgeon$dispatch("-759888124", new Object[]{this, Boolean.valueOf(z10)});
        }
        this.f6049e = z10;
        return this;
    }

    public final void b(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765007096")) {
        } else {
            this.f6051g = f10;
        }
    }

    public final c c(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711335924")) {
            return (c) iSurgeon.surgeon$dispatch("1711335924", new Object[]{this, Float.valueOf(f10)});
        }
        this.f6050f = f10;
        return this;
    }

    public final c d(StackLayoutManager.ScrollOrientation scrollOrientation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "92436270")) {
            return (c) iSurgeon.surgeon$dispatch("92436270", new Object[]{this, scrollOrientation});
        }
        this.f6045a = scrollOrientation;
        return this;
    }

    public final c e(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-667935934")) {
            return (c) iSurgeon.surgeon$dispatch("-667935934", new Object[]{this, Boolean.valueOf(z10)});
        }
        this.f6048d = z10;
        return this;
    }

    public final c f(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566457644")) {
            return (c) iSurgeon.surgeon$dispatch("-1566457644", new Object[]{this, Float.valueOf(f10)});
        }
        this.f6047c = f10;
        return this;
    }

    public final c g(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337315036")) {
            return (c) iSurgeon.surgeon$dispatch("1337315036", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f6046b = i10;
        return this;
    }
}
