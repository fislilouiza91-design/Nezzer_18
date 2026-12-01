package oy;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.i0;
import kotlin.collections.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Set<String> h = o.A(new String[]{"spm-url", "extraConfig", "jarvisExpInfo"});

    @NotNull
    public final String a;

    @NotNull
    public final Map<String, String> b;
    public final int c;
    public final int d;

    @NotNull
    public final h e;

    @NotNull
    public final j f;

    @NotNull
    public final d g;

    public g(@NotNull String str, @NotNull Map<String, String> map, int i, int i2, @NotNull h hVar, @NotNull j jVar, @NotNull d dVar) {
        kotlin.jvm.internal.i.f(str, "bizType");
        kotlin.jvm.internal.i.f(map, "params");
        kotlin.jvm.internal.i.f(hVar, "requestContext");
        kotlin.jvm.internal.i.f(jVar, "requestSignals");
        kotlin.jvm.internal.i.f(dVar, "pageContext");
        this.a = str;
        this.b = map;
        this.c = i;
        this.d = i2;
        this.e = hVar;
        this.f = jVar;
        this.g = dVar;
    }

    public final Map<String, String> a(boolean z) {
        Set<String> set;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643361049")) {
            return (Map) iSurgeon.surgeon$dispatch("-1643361049", new Object[]{this, Boolean.valueOf(z)});
        }
        MapBuilder mapBuilder = new MapBuilder();
        h hVar = this.e;
        mapBuilder.putAll(hVar.d());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> it = this.b.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            set = h;
            if (!zHasNext) {
                break;
            }
            Map.Entry<String, String> next = it.next();
            if (!set.contains(next.getKey())) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        mapBuilder.putAll(linkedHashMap);
        d dVar = this.g;
        Map<String, String> mapC = dVar.c();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, String> entry : mapC.entrySet()) {
            if (!set.contains(entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        mapBuilder.putAll(linkedHashMap2);
        j jVar = this.f;
        if (z) {
            String strD = jVar.d();
            if (strD.length() <= 0) {
                strD = null;
            }
            if (strD != null) {
            }
            String strC = jVar.c();
            String str = strC.length() > 0 ? strC : null;
            if (str != null) {
            }
        }
        String jSONString = JSON.toJSONString(i0.m(hVar.b(), z ? jVar.b() : i0.e()));
        kotlin.jvm.internal.i.e(jSONString, "toJSONString(\n          …emptyMap(),\n            )");
        mapBuilder.put("extraConfig", jSONString);
        mapBuilder.put("scenario", this.a);
        mapBuilder.put("page", String.valueOf(this.c));
        mapBuilder.put("pageSize", String.valueOf(this.d));
        mapBuilder.put("cardCount", String.valueOf(dVar.b()));
        return mapBuilder.build();
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2061505175") ? (String) iSurgeon.surgeon$dispatch("-2061505175", new Object[]{this}) : this.a;
    }

    @NotNull
    public final h c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2036523944") ? (h) iSurgeon.surgeon$dispatch("2036523944", new Object[]{this}) : this.e;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "439176048") ? (Map) iSurgeon.surgeon$dispatch("439176048", new Object[]{this}) : a(false);
    }

    @NotNull
    public final Map<String, String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "720190226") ? (Map) iSurgeon.surgeon$dispatch("720190226", new Object[]{this}) : a(true);
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705321809")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-705321809", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.i.a(this.a, gVar.a) && kotlin.jvm.internal.i.a(this.b, gVar.b) && this.c == gVar.c && this.d == gVar.d && kotlin.jvm.internal.i.a(this.e, gVar.e) && kotlin.jvm.internal.i.a(this.f, gVar.f) && kotlin.jvm.internal.i.a(this.g, gVar.g);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1013372518") ? ((Integer) iSurgeon.surgeon$dispatch("1013372518", new Object[]{this})).intValue() : this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((((com.alibaba.aliexpresshd.home.ui.j.b(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + this.d) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721536606")) {
            return (String) iSurgeon.surgeon$dispatch("721536606", new Object[]{this});
        }
        return "CommonRecommendRequest(bizType=" + this.a + ", params=" + this.b + ", page=" + this.c + ", pageSize=" + this.d + ", requestContext=" + this.e + ", requestSignals=" + this.f + ", pageContext=" + this.g + ')';
    }
}
