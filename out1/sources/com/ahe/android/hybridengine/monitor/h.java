package com.ahe.android.hybridengine.monitor;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, String> f5280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f5283d;

    public final void a(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401767240")) {
            iSurgeon.surgeon$dispatch("1401767240", new Object[]{this, map});
        } else {
            this.f5280a = map;
        }
    }

    public final void b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912917173")) {
            iSurgeon.surgeon$dispatch("-1912917173", new Object[]{this, jSONObject});
        }
    }

    public final void c(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2129044606")) {
            iSurgeon.surgeon$dispatch("2129044606", new Object[]{this, jSONObject});
        }
    }

    public final void d(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351010134")) {
            iSurgeon.surgeon$dispatch("-351010134", new Object[]{this, obj});
        } else {
            this.f5282c = obj;
        }
    }

    public final void e(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "105450171")) {
            iSurgeon.surgeon$dispatch("105450171", new Object[]{this, obj});
        } else {
            this.f5281b = obj;
        }
    }

    public final void f(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1186292771")) {
            iSurgeon.surgeon$dispatch("-1186292771", new Object[]{this, iVar});
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "681201481")) {
            iSurgeon.surgeon$dispatch("681201481", new Object[]{this, str});
        }
    }

    public final void h(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1504083671")) {
            iSurgeon.surgeon$dispatch("1504083671", new Object[]{this, jSONObject});
        }
    }

    public final void i(com.ahe.android.hybridengine.eventchain.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "228729779")) {
            iSurgeon.surgeon$dispatch("228729779", new Object[]{this, hVar});
        }
    }

    public final void j(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043153991")) {
            iSurgeon.surgeon$dispatch("1043153991", new Object[]{this, jSONObject});
        }
    }

    public final void k(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388350775")) {
            iSurgeon.surgeon$dispatch("-1388350775", new Object[]{this, obj});
        } else {
            this.f5283d = obj;
        }
    }
}
