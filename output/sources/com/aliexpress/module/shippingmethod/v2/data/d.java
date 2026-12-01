package com.aliexpress.module.shippingmethod.v2.data;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final lt.c f37095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final JSONObject f37096b;

    public d(@Nullable JSONObject jSONObject, @Nullable lt.c cVar) {
        this.f37095a = cVar;
        this.f37096b = jSONObject;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "194877512") ? (JSONObject) iSurgeon.surgeon$dispatch("194877512", new Object[]{this}) : this.f37096b;
    }

    @Nullable
    public final lt.c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1627052214") ? (lt.c) iSurgeon.surgeon$dispatch("1627052214", new Object[]{this}) : this.f37095a;
    }
}
