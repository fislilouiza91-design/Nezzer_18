package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final i a = new i();

    @Nullable
    public final Map<String, String> a(@Nullable JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1342936403")) {
            return (Map) iSurgeon.surgeon$dispatch("1342936403", new Object[]{this, jSONObject});
        }
        Map jSONObject2 = jSONObject.getJSONObject("param");
        if (jSONObject2 != null) {
            if (jSONObject2.isEmpty()) {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                MapBuilder mapBuilder = new MapBuilder();
                for (Map.Entry entry : jSONObject2.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    kotlin.jvm.internal.i.e(str, "key");
                    if (!kotlin.text.w.E(str) && value != null) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1304331053")) {
                            string = (String) iSurgeon2.surgeon$dispatch("-1304331053", new Object[]{a, value});
                        } else if (value instanceof JSONObject ? true : value instanceof JSONArray) {
                            string = JSON.toJSONString(value);
                            kotlin.jvm.internal.i.e(string, "toJSONString(this)");
                        } else {
                            string = value.toString();
                        }
                        mapBuilder.put(str, string);
                    }
                }
                Map<String, String> mapBuild = mapBuilder.build();
                if (!mapBuild.isEmpty()) {
                    return mapBuild;
                }
            }
        }
        return null;
    }
}
