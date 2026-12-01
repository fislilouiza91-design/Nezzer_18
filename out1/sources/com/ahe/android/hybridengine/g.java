package com.ahe.android.hybridengine;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AHEEngineConfig f5127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference<i> f5128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<s4.b> f5129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference<AHEngine> f5130d;

    public g(AHEEngineConfig aHEEngineConfig) {
        this.f5127a = aHEEngineConfig;
    }

    public final long a() {
        a0 a0VarU;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "599714485")) {
            return ((Long) iSurgeon.surgeon$dispatch("599714485", new Object[]{this})).longValue();
        }
        if (e() == null || (a0VarU = e().u()) == null) {
            return -1L;
        }
        return a0VarU.a();
    }

    public final s4.b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971808660")) {
            return (s4.b) iSurgeon.surgeon$dispatch("-971808660", new Object[]{this});
        }
        WeakReference<s4.b> weakReference = this.f5129c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final i c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1704617184")) {
            return (i) iSurgeon.surgeon$dispatch("1704617184", new Object[]{this});
        }
        WeakReference<i> weakReference = this.f5128b;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final AHEEngineConfig d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1310024412") ? (AHEEngineConfig) iSurgeon.surgeon$dispatch("-1310024412", new Object[]{this}) : this.f5127a;
    }

    public final AHEngine e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782679929")) {
            return (AHEngine) iSurgeon.surgeon$dispatch("-1782679929", new Object[]{this});
        }
        WeakReference<AHEngine> weakReference = this.f5130d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void f(AHERootView aHERootView, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044085786")) {
            iSurgeon.surgeon$dispatch("2044085786", new Object[]{this, aHERootView, jSONObject});
        } else if (e() != null) {
            e().L(aHERootView, jSONObject);
        }
    }

    public final void g(s4.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-775425172")) {
            iSurgeon.surgeon$dispatch("-775425172", new Object[]{this, bVar});
        } else {
            this.f5129c = new WeakReference<>(bVar);
        }
    }

    public final void h(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309089890")) {
            iSurgeon.surgeon$dispatch("-1309089890", new Object[]{this, iVar});
        } else {
            this.f5128b = new WeakReference<>(iVar);
        }
    }

    public final void i(AHEngine aHEngine) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1845306207")) {
            iSurgeon.surgeon$dispatch("-1845306207", new Object[]{this, aHEngine});
        } else {
            this.f5130d = new WeakReference<>(aHEngine);
        }
    }
}
