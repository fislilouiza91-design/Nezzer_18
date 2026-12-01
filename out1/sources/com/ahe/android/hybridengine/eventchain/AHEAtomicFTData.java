package com.ahe.android.hybridengine.eventchain;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHEAtomicFTData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONObject f5065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5066e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FTAction {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0036  */
    public AHEAtomicFTData(JSONObject jSONObject) {
        String str = "start";
        this.f5063b = jSONObject.getString("scene");
        String string = jSONObject.getString("action");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162271226")) {
            str = (String) iSurgeon.surgeon$dispatch("-1162271226", new Object[]{this, string});
        } else if (string == null) {
            str = "none";
        } else if (string.equals("finish")) {
            str = "finish";
        } else if (!string.equals("start")) {
            str = "none";
        }
        this.f5062a = str;
        this.f5064c = jSONObject.getString("stage");
        this.f5066e = "true".equals(jSONObject.getString("forceParamsLog"));
        this.f5065d = jSONObject;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1245725592") ? (String) iSurgeon.surgeon$dispatch("1245725592", new Object[]{this}) : this.f5062a;
    }

    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2020745881") ? (JSONObject) iSurgeon.surgeon$dispatch("2020745881", new Object[]{this}) : this.f5065d;
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "139481824") ? (String) iSurgeon.surgeon$dispatch("139481824", new Object[]{this}) : this.f5063b;
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-302231470") ? (String) iSurgeon.surgeon$dispatch("-302231470", new Object[]{this}) : this.f5064c;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1952419523") ? ((Boolean) iSurgeon.surgeon$dispatch("-1952419523", new Object[]{this})).booleanValue() : this.f5066e;
    }
}
