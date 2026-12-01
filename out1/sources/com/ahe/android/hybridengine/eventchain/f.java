package com.ahe.android.hybridengine.eventchain;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f5101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f5102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f5104d;

    public final AKAbilityRuntimeContext a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "559824185") ? (AKAbilityRuntimeContext) iSurgeon.surgeon$dispatch("559824185", new Object[]{this}) : this.f5101a;
    }

    public final Object b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "980778025") ? iSurgeon.surgeon$dispatch("980778025", new Object[]{this}) : this.f5103c;
    }

    public final Object c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "433596383") ? iSurgeon.surgeon$dispatch("433596383", new Object[]{this}) : this.f5104d;
    }

    public final Object d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "549025208") ? iSurgeon.surgeon$dispatch("549025208", new Object[]{this}) : this.f5102b;
    }

    public final void e(j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1990964609")) {
            iSurgeon.surgeon$dispatch("-1990964609", new Object[]{this, jVar});
        } else {
            this.f5101a = jVar;
        }
    }

    public final void f(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626439993")) {
            iSurgeon.surgeon$dispatch("1626439993", new Object[]{this, obj});
        } else {
            this.f5103c = obj;
        }
    }

    public final void g(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659492901")) {
            iSurgeon.surgeon$dispatch("-1659492901", new Object[]{this, obj});
        } else {
            this.f5104d = obj;
        }
    }

    public final void h(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "361783434")) {
            iSurgeon.surgeon$dispatch("361783434", new Object[]{this, jSONObject});
        } else {
            this.f5102b = jSONObject;
        }
    }
}
