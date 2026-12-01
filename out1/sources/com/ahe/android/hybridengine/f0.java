package com.ahe.android.hybridengine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f5124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f5125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f5126c;

    /* JADX WARN: Multi-variable type inference failed */
    public f0(AHERootView aHERootView) {
        this.f5124a = aHERootView;
    }

    public final h a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-90524382") ? (h) iSurgeon.surgeon$dispatch("-90524382", new Object[]{this}) : this.f5125b;
    }

    public final t b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971235054")) {
            return (t) iSurgeon.surgeon$dispatch("-971235054", new Object[]{this});
        }
        if (this.f5126c == null) {
            this.f5126c = new t();
        }
        return this.f5126c;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-867209869")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-867209869", new Object[]{this})).booleanValue();
        }
        h hVar = this.f5125b;
        return hVar != null && hVar.f5156c.size() > 0;
    }

    public final void d(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1422396996")) {
            iSurgeon.surgeon$dispatch("1422396996", new Object[]{this, hVar});
        } else {
            this.f5125b = hVar;
        }
    }

    public final void e(t tVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954845810")) {
            iSurgeon.surgeon$dispatch("-954845810", new Object[]{this, tVar});
        } else {
            this.f5126c = tVar;
        }
    }

    public final void f(AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930309878")) {
            iSurgeon.surgeon$dispatch("-930309878", new Object[]{this, aHERootView});
        } else {
            this.f5124a = aHERootView;
        }
    }

    public f0(h hVar) {
        this.f5125b = hVar;
    }

    public f0() {
    }
}
