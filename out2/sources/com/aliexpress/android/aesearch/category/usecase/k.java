package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public Map<String, String> a;

    public final void a(@Nullable JSONObject jSONObject) {
        Map<String, String> linkedHashMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1981209941")) {
            iSurgeon.surgeon$dispatch("1981209941", new Object[]{this, jSONObject});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "930604490")) {
            linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("930604490", new Object[]{this, jSONObject});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-526115249")) {
                jSONObject = (JSONObject) iSurgeon3.surgeon$dispatch("-526115249", new Object[]{this, jSONObject});
            } else if (jSONObject == null) {
                jSONObject = null;
            } else {
                JSONObject jSONObject2 = jSONObject.getJSONObject("body");
                if (jSONObject2 != null) {
                    jSONObject = jSONObject2;
                }
                JSONArray jSONArray = jSONObject.getJSONArray("result");
                if (jSONArray != null && !jSONArray.isEmpty()) {
                    jSONObject = jSONArray.getJSONObject(0);
                }
            }
            JSONObject jSONObject3 = jSONObject != null ? jSONObject.getJSONObject("extInfo") : null;
            if (jSONObject3 == null) {
                linkedHashMap = kotlin.collections.i0.e();
            } else {
                linkedHashMap = new LinkedHashMap<>();
                for (String str : jSONObject3.keySet()) {
                    String string = jSONObject3.getString(str);
                    if (string != null) {
                        kotlin.jvm.internal.i.e(str, "key");
                        linkedHashMap.put(str, string);
                    }
                }
            }
        }
        this.a = linkedHashMap;
    }

    @NotNull
    public final Map b(int i, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-847017508")) {
            return (Map) iSurgeon.surgeon$dispatch("-847017508", new Object[]{this, map, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(map, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(this.a);
        linkedHashMap.put("cardCount", String.valueOf(i));
        return linkedHashMap;
    }
}
