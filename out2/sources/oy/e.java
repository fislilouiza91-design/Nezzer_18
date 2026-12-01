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

    @NotNull
    public final JSONObject a;

    @NotNull
    public final List<JSONObject> b;

    @NotNull
    public final List<JSONObject> c;
    public final boolean d;

    @NotNull
    public final String e;

    @NotNull
    public final Map<String, String> f;

    @Nullable
    public final JSONObject g;

    public e(@NotNull JSONObject jSONObject, @NotNull List<? extends JSONObject> list, @NotNull List<? extends JSONObject> list2, boolean z, @NotNull String str, @NotNull Map<String, String> map, @Nullable JSONObject jSONObject2) {
        kotlin.jvm.internal.i.f(list, "models");
        kotlin.jvm.internal.i.f(list2, "cells");
        kotlin.jvm.internal.i.f(map, "extInfo");
        this.a = jSONObject;
        this.b = list;
        this.c = list2;
        this.d = z;
        this.e = str;
        this.f = map;
        this.g = jSONObject2;
    }

    @NotNull
    public final List<JSONObject> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-70678281") ? (List) iSurgeon.surgeon$dispatch("-70678281", new Object[]{this}) : this.c;
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-228222169") ? (Map) iSurgeon.surgeon$dispatch("-228222169", new Object[]{this}) : this.f;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2105034282") ? ((Boolean) iSurgeon.surgeon$dispatch("-2105034282", new Object[]{this})).booleanValue() : this.d;
    }

    @NotNull
    public final List<JSONObject> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-546545944") ? (List) iSurgeon.surgeon$dispatch("-546545944", new Object[]{this}) : this.b;
    }

    @NotNull
    public final JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-458968775") ? (JSONObject) iSurgeon.surgeon$dispatch("-458968775", new Object[]{this}) : this.a;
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
        return kotlin.jvm.internal.i.a(this.a, eVar.a) && kotlin.jvm.internal.i.a(this.b, eVar.b) && kotlin.jvm.internal.i.a(this.c, eVar.c) && this.d == eVar.d && kotlin.jvm.internal.i.a(this.e, eVar.e) && kotlin.jvm.internal.i.a(this.f, eVar.f) && kotlin.jvm.internal.i.a(this.g, eVar.g);
    }

    @Nullable
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2008268673") ? (JSONObject) iSurgeon.surgeon$dispatch("-2008268673", new Object[]{this}) : this.g;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1616171329") ? (String) iSurgeon.surgeon$dispatch("-1616171329", new Object[]{this}) : this.e;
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
        int iB = android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        boolean z = this.d;
        int iB2 = com.alibaba.aliexpresshd.home.ui.j.b(d1.a((iB + (z ? 1 : z)) * 31, 31, this.e), 31, this.f);
        JSONObject jSONObject = this.g;
        return iB2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "768423329")) {
            return (String) iSurgeon.surgeon$dispatch("768423329", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CommonRecommendParsedPage(raw=");
        sb.append(this.a);
        sb.append(", models=");
        sb.append(this.b);
        sb.append(", cells=");
        sb.append(this.c);
        sb.append(", hasMore=");
        sb.append(this.d);
        sb.append(", traceId=");
        sb.append(this.e);
        sb.append(", extInfo=");
        sb.append(this.f);
        sb.append(", titleMod=");
        return android.taobao.windvane.webview.c.b(sb, this.g, ')');
    }
}
