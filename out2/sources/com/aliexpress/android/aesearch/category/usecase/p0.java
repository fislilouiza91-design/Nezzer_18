package com.aliexpress.android.aesearch.category.usecase;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a(@Nullable JSONObject jSONObject, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1352896424")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1352896424", new Object[]{this, jSONObject, str, str2});
        }
        kotlin.jvm.internal.i.f(str, "dxPageName");
        kotlin.jvm.internal.i.f(str2, "dxSpm");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putAll(jSONObject == null ? new JSONObject() : jSONObject);
        jSONObject2.put("__nxType__", IGlobalHouyiService.Constant.TYPE_AHE);
        Object objClone = jSONObject != null ? jSONObject.clone() : null;
        JSONObject jSONObject3 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        jSONObject3.put("dxPageName", str);
        jSONObject3.put("dxSpm", str2);
        jSONObject2.put("model", jSONObject3);
        return jSONObject2;
    }

    @Nullable
    public final AHETemplateItem b(@NotNull hx.j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774454602")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("1774454602", new Object[]{this, jVar});
        }
        if (jVar.b().length() == 0 || jVar.c().length() == 0 || jVar.d() == 0) {
            return null;
        }
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = jVar.b();
        aHETemplateItem.templateUrl = jVar.c();
        aHETemplateItem.version = jVar.d();
        return aHETemplateItem;
    }
}
