package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f1 a(@NotNull xw.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746563556")) {
            return (f1) iSurgeon.surgeon$dispatch("-1746563556", new Object[]{this, aVar});
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        return (aVar.d() || kotlin.jvm.internal.i.a(aVar.b(), "vehicle")) ? new f1.b(b(aVar.c())) : new f1.a(aVar.a(), b(aVar.c()));
    }

    public final Map<String, String> b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1729957728")) {
            return (Map) iSurgeon.surgeon$dispatch("-1729957728", new Object[]{this, jSONObject});
        }
        if (jSONObject == null || jSONObject.isEmpty()) {
            return kotlin.collections.i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : jSONObject.keySet()) {
            Object obj = jSONObject.get(str);
            if (obj != null) {
                kotlin.jvm.internal.i.e(str, "key");
                linkedHashMap.put(str, obj.toString());
            }
        }
        return linkedHashMap;
    }
}
