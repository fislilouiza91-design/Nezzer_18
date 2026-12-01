package oy;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final JSONObject f65252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<JSONObject> f65253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<JSONObject> f65254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f65256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f65257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final JSONObject f65258g;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull JSONObject jSONObject, @NotNull List<? extends JSONObject> models, @NotNull List<? extends JSONObject> cells, boolean z12, @NotNull String str, @NotNull Map<String, String> extInfo, @Nullable JSONObject jSONObject2) {
        kotlin.jvm.internal.i.f(models, "models");
        kotlin.jvm.internal.i.f(cells, "cells");
        kotlin.jvm.internal.i.f(extInfo, "extInfo");
        this.f65252a = jSONObject;
        this.f65253b = models;
        this.f65254c = cells;
        this.f65255d = z12;
        this.f65256e = str;
        this.f65257f = extInfo;
        this.f65258g = jSONObject2;
    }

    @NotNull
    public final List<JSONObject> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-70678281") ? (List) iSurgeon.surgeon$dispatch("-70678281", new Object[]{this}) : this.f65254c;
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-228222169") ? (Map) iSurgeon.surgeon$dispatch("-228222169", new Object[]{this}) : this.f65257f;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2105034282") ? ((Boolean) iSurgeon.surgeon$dispatch("-2105034282", new Object[]{this})).booleanValue() : this.f65255d;
    }

    @NotNull
    public final List<JSONObject> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-546545944") ? (List) iSurgeon.surgeon$dispatch("-546545944", new Object[]{this}) : this.f65253b;
    }

    @NotNull
    public final JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-458968775") ? (JSONObject) iSurgeon.surgeon$dispatch("-458968775", new Object[]{this}) : this.f65252a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1512947980")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1512947980", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.i.a(this.f65252a, eVar.f65252a) && kotlin.jvm.internal.i.a(this.f65253b, eVar.f65253b) && kotlin.jvm.internal.i.a(this.f65254c, eVar.f65254c) && this.f65255d == eVar.f65255d && kotlin.jvm.internal.i.a(this.f65256e, eVar.f65256e) && kotlin.jvm.internal.i.a(this.f65257f, eVar.f65257f) && kotlin.jvm.internal.i.a(this.f65258g, eVar.f65258g);
    }

    @Nullable
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2008268673") ? (JSONObject) iSurgeon.surgeon$dispatch("-2008268673", new Object[]{this}) : this.f65258g;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1616171329") ? (String) iSurgeon.surgeon$dispatch("-1616171329", new Object[]{this}) : this.f65256e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1117080771")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1117080771", new Object[]{this})).intValue();
        }
        int iB = android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.f65252a.hashCode() * 31, 31, this.f65253b), 31, this.f65254c);
        boolean z12 = this.f65255d;
        int iB2 = com.alibaba.aliexpresshd.home.ui.j.b(d1.a((iB + (z12 ? 1 : z12)) * 31, 31, this.f65256e), 31, this.f65257f);
        JSONObject jSONObject = this.f65258g;
        return iB2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "768423329")) {
            return (String) iSurgeon.surgeon$dispatch("768423329", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CommonRecommendParsedPage(raw=");
        sb2.append(this.f65252a);
        sb2.append(", models=");
        sb2.append(this.f65253b);
        sb2.append(", cells=");
        sb2.append(this.f65254c);
        sb2.append(", hasMore=");
        sb2.append(this.f65255d);
        sb2.append(", traceId=");
        sb2.append(this.f65256e);
        sb2.append(", extInfo=");
        sb2.append(this.f65257f);
        sb2.append(", titleMod=");
        return android.taobao.windvane.webview.c.b(sb2, this.f65258g, ')');
    }
}
