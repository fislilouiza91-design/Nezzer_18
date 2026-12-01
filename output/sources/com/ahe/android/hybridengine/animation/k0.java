package com.ahe.android.hybridengine.animation;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f7090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7092c;

    public k0(JSONObject jSONObject) {
        this.f7091b = jSONObject.getString("expr");
        this.f7092c = jSONObject.getString("prop");
        this.f7090a = jSONObject.getJSONObject(ManifestProperty.FetchType.CONFIG);
    }

    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-730857577") ? (JSONObject) iSurgeon.surgeon$dispatch("-730857577", new Object[]{this}) : this.f7090a;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-294096147") ? (String) iSurgeon.surgeon$dispatch("-294096147", new Object[]{this}) : this.f7091b;
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-231737942") ? (String) iSurgeon.surgeon$dispatch("-231737942", new Object[]{this}) : this.f7092c;
    }
}
