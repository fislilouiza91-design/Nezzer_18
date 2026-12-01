package com.ahe.android.hybridengine;

import android.content.Context;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoContainerSpan;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AHELongSparseArray<com.ahe.android.hybridengine.widget.u> f5135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AHELongSparseArray<String> f5136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AHELongSparseArray<v4.a> f5137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AHELongSparseArray<String> f5138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference<AHELongSparseArray<a1>> f5139i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AHELongSparseArray<String> f5140j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public WeakReference<Context> f5141k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference<j6.b> f5142l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference<d0> f5143m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public WeakReference<r> f5144n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public g f5145o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Deprecated
    public Object f5146p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public r0 f5147q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public FalcoContainerSpan f5148r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ConcurrentHashMap f5149s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f5150t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f5151u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public WeakReference<AHERootView> f5152v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a5.a f5153w;

    public g0(g gVar) {
        this.f5145o = gVar;
        AHEEngineConfig aHEEngineConfigD = gVar.d();
        if (aHEEngineConfigD != null) {
            this.f5134d = aHEEngineConfigD.e();
        }
    }

    public final g0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "354907202")) {
            return (g0) iSurgeon.surgeon$dispatch("354907202", new Object[]{this});
        }
        g0 g0Var = new g0(this.f5145o);
        g0Var.f5132b = this.f5132b;
        g0Var.f5131a = this.f5131a;
        g0Var.f5133c = this.f5133c;
        g0Var.f5134d = this.f5134d;
        g0Var.f5135e = this.f5135e;
        g0Var.f5136f = this.f5136f;
        g0Var.f5137g = this.f5137g;
        g0Var.f5138h = this.f5138h;
        g0Var.f5139i = this.f5139i;
        g0Var.f5140j = this.f5140j;
        g0Var.f5141k = this.f5141k;
        g0Var.f5142l = this.f5142l;
        g0Var.f5143m = this.f5143m;
        g0Var.f5144n = this.f5144n;
        g0Var.f5146p = this.f5146p;
        g0Var.f5147q = this.f5147q;
        g0Var.f5148r = this.f5148r;
        g0Var.f5149s = this.f5149s;
        g0Var.f5152v = this.f5152v;
        g0Var.f5153w = this.f5153w;
        return g0Var;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495588095")) {
            iSurgeon.surgeon$dispatch("1495588095", new Object[]{this});
            return;
        }
        this.f5150t = 0L;
        this.f5151u = 0L;
        this.f5149s = null;
    }
}
