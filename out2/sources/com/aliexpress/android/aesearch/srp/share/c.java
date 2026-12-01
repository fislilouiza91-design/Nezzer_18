package com.aliexpress.android.aesearch.srp.share;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a;

    @NotNull
    public final com.aliexpress.android.aesearch.common.floor.product.d b;

    @NotNull
    public final String c;
    public final int d;
    public final int e;

    @Nullable
    public final String f;

    public c(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar, @NotNull String str, int i, int i2, @Nullable String str2) {
        kotlin.jvm.internal.i.f(str, "productId");
        this.a = jSONObject;
        this.b = dVar;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = str2;
    }

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1606948280") ? (JSONObject) iSurgeon.surgeon$dispatch("1606948280", new Object[]{this}) : this.a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "527708584") ? ((Integer) iSurgeon.surgeon$dispatch("527708584", new Object[]{this})).intValue() : this.d;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2118882613") ? ((Integer) iSurgeon.surgeon$dispatch("2118882613", new Object[]{this})).intValue() : this.e;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "50694386") ? (String) iSurgeon.surgeon$dispatch("50694386", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-536240057") ? (String) iSurgeon.surgeon$dispatch("-536240057", new Object[]{this}) : this.f;
    }

    @NotNull
    public final com.aliexpress.android.aesearch.common.floor.product.d f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1691639079") ? (com.aliexpress.android.aesearch.common.floor.product.d) iSurgeon.surgeon$dispatch("-1691639079", new Object[]{this}) : this.b;
    }
}
