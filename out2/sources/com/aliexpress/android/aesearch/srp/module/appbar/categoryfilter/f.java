package com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ExecutorService a;

    public f() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        i.e(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        this.a = executorServiceNewSingleThreadExecutor;
    }

    public static void a(List list, f fVar, Map map) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1720329078")) {
            iSurgeon.surgeon$dispatch("-1720329078", new Object[]{list, fVar, map});
            return;
        }
        i.f(list, "$items");
        i.f(fVar, "this$0");
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            zz.a aVar = (zz.a) obj;
            ke.i.e("Page_ProductList", "refine_service_point_v2", fVar.b(i), fVar.c(aVar, i, i.a(aVar.f(), "true"), map));
            i = i2;
        }
    }

    public final String b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1054650190") ? (String) iSurgeon.surgeon$dispatch("-1054650190", new Object[]{this, Integer.valueOf(i)}) : androidx.appcompat.view.menu.c.a(i, "a1z65.productlist.fastcategory.");
    }

    public final Map<String, String> c(zz.a aVar, int i, boolean z, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1875789497")) {
            return (Map) iSurgeon.surgeon$dispatch("-1875789497", new Object[]{this, aVar, Integer.valueOf(i), Boolean.valueOf(z), map});
        }
        String strB = b(i);
        LinkedHashMap linkedHashMapD = ag0.i.d("spm", strB, "spm-cnt", strB);
        linkedHashMapD.put("position", String.valueOf(i));
        linkedHashMapD.put("selectedStatus", z ? "0" : "1");
        JSONObject jSONObject = new JSONObject();
        Map<String, String> mapD = aVar.d();
        if (mapD != null) {
            for (Map.Entry<String, String> entry : mapD.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        if (map != null) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                jSONObject.put(entry2.getKey(), entry2.getValue());
            }
        }
        String jSONString = jSONObject.toJSONString();
        i.e(jSONString, "utLogMap.toJSONString()");
        linkedHashMapD.put("utLogMap", jSONString);
        return linkedHashMapD;
    }

    public final void d(@NotNull zz.a aVar, int i, boolean z, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068540664")) {
            iSurgeon.surgeon$dispatch("1068540664", new Object[]{this, aVar, Integer.valueOf(i), Boolean.valueOf(z), map});
        } else {
            ke.i.E("Page_ProductList", "refine_service_point_v2", b(i), c(aVar, i, z, map));
        }
    }

    public final void e(@NotNull final List<zz.a> list, @Nullable final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "122372266")) {
            iSurgeon.surgeon$dispatch("122372266", new Object[]{this, list, map});
        } else {
            i.f(list, "items");
            this.a.execute(new Runnable() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.e
                @Override // java.lang.Runnable
                public final void run() {
                    f.a(list, this, map);
                }
            });
        }
    }
}
