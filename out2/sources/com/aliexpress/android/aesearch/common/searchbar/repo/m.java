package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a;

    @NotNull
    public final kv1.a<Map<String, String>> b;

    @NotNull
    public final kv1.l<kv1.a<kotlin.l>, kotlin.l> c;

    @NotNull
    public final kv1.l<kv1.a<kotlin.l>, kotlin.l> d;

    @NotNull
    public final AtomicBoolean e;

    public m(int i) {
        e eVar = new e();
        ShadingRepository$1 shadingRepository$1 = new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ShadingRepository$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final Map<String, String> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1625302282") ? (Map) iSurgeon.surgeon$dispatch("1625302282", new Object[]{this}) : ShadingParamProvider.a.b();
            }
        };
        ShadingRepository$2 shadingRepository$2 = ShadingRepository$2.INSTANCE;
        ShadingRepository$3 shadingRepository$3 = ShadingRepository$3.INSTANCE;
        kotlin.jvm.internal.i.f(shadingRepository$1, "commonParams");
        kotlin.jvm.internal.i.f(shadingRepository$2, "executor");
        kotlin.jvm.internal.i.f(shadingRepository$3, "mainPoster");
        this.a = eVar;
        this.b = shadingRepository$1;
        this.c = shadingRepository$2;
        this.d = shadingRepository$3;
        this.e = new AtomicBoolean(false);
    }

    public final boolean a(@NotNull String str, @NotNull Map map, @NotNull hy.c cVar) {
        Map map2;
        Map mapI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693252524")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("693252524", new Object[]{this, str, map, cVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, "osf");
        kotlin.jvm.internal.i.f(map, "extraParams");
        if (!this.e.compareAndSet(false, true)) {
            return false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1107272823")) {
            map2 = (Map) iSurgeon2.surgeon$dispatch("1107272823", new Object[]{this, str, map});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap((Map) this.b.invoke());
            if (!w.E(str)) {
                linkedHashMap.put("osf", str);
            }
            linkedHashMap.putAll(map);
            linkedHashMap.put("needCarousel", "true");
            linkedHashMap.put("availableNativeMap", ShadingParamProvider.a.a());
            map2 = linkedHashMap;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-725805966")) {
            mapI = (Map) iSurgeon3.surgeon$dispatch("-725805966", new Object[]{this, map2});
        } else {
            kotlin.jvm.internal.i.f(map2, "bizParams");
            mapI = i0.i(new Pair[]{new Pair("appId", "31908"), new Pair("params", JSON.toJSONString(map2))});
        }
        this.c.invoke(new ShadingRepository$request$1(this, new p(7, mapI), cVar));
        return true;
    }
}
