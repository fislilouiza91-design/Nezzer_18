package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.aesearch.category.module.content.floor.lv3.h a;

    public x(@NotNull com.aliexpress.android.aesearch.category.module.content.floor.lv3.h hVar) {
        this.a = hVar;
    }

    public final void a(@NotNull hx.g gVar) {
        Map<String, String> mapE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "654507135")) {
            ((Boolean) iSurgeon.surgeon$dispatch("654507135", new Object[]{this, gVar})).getClass();
            return;
        }
        if (gVar.g().length() == 0) {
            return;
        }
        String strG = gVar.g();
        JSONObject jSONObjectF = gVar.f();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-594183430")) {
            mapE = (Map) iSurgeon2.surgeon$dispatch("-594183430", new Object[]{this, jSONObjectF});
        } else {
            JSONObject jSONObject = jSONObjectF != null ? jSONObjectF.getJSONObject("utLogMap") : null;
            if (jSONObject == null) {
                mapE = kotlin.collections.i0.e();
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : jSONObject.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    String string = value != null ? value.toString() : null;
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap.put(str, string);
                }
                mapE = linkedHashMap;
            }
        }
        this.a.a(strG, mapE);
    }

    public final void b(@NotNull hx.f fVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1860970270")) {
            iSurgeon.surgeon$dispatch("-1860970270", new Object[]{this, fVar, str});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "model");
        kotlin.jvm.internal.i.f(str, "tabId");
        if (str.length() == 0) {
            str = fVar.f();
        }
        this.a.b(kotlin.collections.i0.h(new Pair[]{new Pair("selectedTab", str), new Pair("tabId", str), new Pair("themeTab", str), new Pair("categoryName", fVar.g()), new Pair("id", fVar.d()), new Pair("expInfo", fVar.b())}));
    }
}
