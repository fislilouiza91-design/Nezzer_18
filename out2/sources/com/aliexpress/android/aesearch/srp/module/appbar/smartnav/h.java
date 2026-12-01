package com.aliexpress.android.aesearch.srp.module.appbar.smartnav;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSubType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ExecutorService a;

    public h() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        i.e(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        this.a = executorServiceNewSingleThreadExecutor;
    }

    public static void a(c cVar, h hVar) {
        Map<String, String> mapC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951119246")) {
            iSurgeon.surgeon$dispatch("-1951119246", new Object[]{cVar, hVar});
            return;
        }
        i.f(cVar, "$floorVm");
        i.f(hVar, "this$0");
        int i = 0;
        for (Object obj : cVar.W0()) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            f00.a aVar = (f00.a) obj;
            String strB = hVar.b(cVar, i);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1211912394")) {
                mapC = (Map) iSurgeon2.surgeon$dispatch("-1211912394", new Object[]{hVar, cVar, aVar, Integer.valueOf(i)});
            } else {
                i.f(aVar, "item");
                mapC = hVar.c(cVar, aVar, i, cVar.b1() == SmartNavSubType.SMART_FILTER ? aVar.e() ? "0" : "1" : null);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            ke.i.e("Page_ProductList", InstrumentAPI.support(iSurgeon3, "1214567626") ? (String) iSurgeon3.surgeon$dispatch("1214567626", new Object[]{hVar, cVar}) : cVar.b1() == SmartNavSubType.RESEARCH_NAV ? "Page_ProductList_Page_Barrage_exp" : "refine_service_point_v2", strB, mapC);
            i = i2;
        }
    }

    @NotNull
    public final String b(@NotNull c cVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703411708")) {
            return (String) iSurgeon.surgeon$dispatch("1703411708", new Object[]{this, cVar, Integer.valueOf(i)});
        }
        i.f(cVar, "floorVm");
        return "a1z65.productlist." + (cVar.b1() == SmartNavSubType.RESEARCH_NAV ? "researchNav" : "smartFilter") + '.' + i;
    }

    public final Map<String, String> c(c cVar, f00.a aVar, int i, String str) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "439247354")) {
            return (Map) iSurgeon.surgeon$dispatch("439247354", new Object[]{this, cVar, aVar, Integer.valueOf(i), str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1545184524")) {
            map = (Map) iSurgeon2.surgeon$dispatch("1545184524", new Object[]{this, cVar, aVar, Integer.valueOf(i)});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : cVar.X0().entrySet()) {
                e(entry.getKey(), entry.getValue(), linkedHashMap);
            }
            for (Map.Entry<String, String> entry2 : aVar.i().entrySet()) {
                e(entry2.getKey(), entry2.getValue(), linkedHashMap);
            }
            String strValueOf = String.valueOf(i);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-10502800")) {
                iSurgeon3.surgeon$dispatch("-10502800", new Object[]{this, linkedHashMap, "position", strValueOf});
            } else if (!linkedHashMap.containsKey("position") && strValueOf != null && !w.E(strValueOf)) {
                linkedHashMap.put("position", strValueOf);
            }
            map = linkedHashMap;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(map);
        linkedHashMap3.remove("position");
        linkedHashMap2.put("position", String.valueOf(i));
        if (str != null) {
            linkedHashMap2.put("selectedStatus", str);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putAll(linkedHashMap3);
        String jSONString = jSONObject.toJSONString();
        i.e(jSONString, "JSONObject().apply { put…tLogMap) }.toJSONString()");
        linkedHashMap2.put("utLogMap", jSONString);
        return linkedHashMap2;
    }

    @NotNull
    public final String d(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1712635449")) {
            return (String) iSurgeon.surgeon$dispatch("1712635449", new Object[]{this, cVar});
        }
        i.f(cVar, "floorVm");
        return cVar.b1() == SmartNavSubType.RESEARCH_NAV ? "Page_Barrage_clk" : "refine_service_point_v2";
    }

    public final void e(String str, String str2, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478101417")) {
            iSurgeon.surgeon$dispatch("-478101417", new Object[]{this, linkedHashMap, str, str2});
        } else {
            if (w.E(str) || str2 == null || w.E(str2)) {
                return;
            }
            linkedHashMap.put(str, str2);
        }
    }

    public final void f(@NotNull c cVar, @NotNull f00.a aVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "200156411")) {
            iSurgeon.surgeon$dispatch("200156411", new Object[]{this, cVar, aVar, Integer.valueOf(i)});
            return;
        }
        i.f(cVar, "floorVm");
        String strB = b(cVar, i);
        ISurgeon iSurgeon2 = $surgeonFlag;
        ke.i.E("Page_ProductList", d(cVar), strB, InstrumentAPI.support(iSurgeon2, "-594381229") ? (Map) iSurgeon2.surgeon$dispatch("-594381229", new Object[]{this, cVar, aVar, Integer.valueOf(i)}) : c(cVar, aVar, i, "0"));
    }

    public final void g(@NotNull c cVar, @NotNull f00.a aVar, int i) {
        Map<String, String> mapC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "882619989")) {
            iSurgeon.surgeon$dispatch("882619989", new Object[]{this, cVar, aVar, Integer.valueOf(i)});
            return;
        }
        i.f(cVar, "floorVm");
        String strB = b(cVar, i);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2065536915")) {
            mapC = (Map) iSurgeon2.surgeon$dispatch("-2065536915", new Object[]{this, cVar, aVar, Integer.valueOf(i)});
        } else {
            mapC = c(cVar, aVar, i, aVar.e() ? "0" : "1");
        }
        ke.i.E("Page_ProductList", d(cVar), strB, mapC);
    }

    public final void h(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350569354")) {
            iSurgeon.surgeon$dispatch("350569354", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "floorVm");
        if (cVar.c1()) {
            this.a.execute(new a40.c(cVar, this, 1));
        }
    }
}
