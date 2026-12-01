package tz;

import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261699695")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-261699695", new Object[]{this, jSONObject, jSONObject2});
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("__nxType__", IGlobalHouyiService.Constant.TYPE_AHE);
        Object objClone = jSONObject != null ? jSONObject.clone() : null;
        JSONObject jSONObject4 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        if (jSONObject2 != null) {
            jSONObject4.put("pageInfo", jSONObject2);
        }
        jSONObject3.put("model", jSONObject4);
        JSONObject jSONObject5 = jSONObject != null ? jSONObject.getJSONObject(INoCaptchaComponent.status) : null;
        if (jSONObject5 == null) {
            jSONObject5 = new JSONObject();
        }
        jSONObject5.put("pageInfo", jSONObject2);
        jSONObject3.put(INoCaptchaComponent.status, jSONObject5);
        return jSONObject3;
    }

    @Nullable
    public final AHETemplateItem b(@NotNull x0 x0Var, @NotNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1614908897")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("1614908897", new Object[]{this, x0Var, aHETemplateItem});
        }
        i.f(x0Var, "engine");
        AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
        if (aHETemplateItemF != null) {
            return aHETemplateItemF;
        }
        AHEngine aHEngineH = x0Var.h();
        if (aHEngineH != null) {
            return aHEngineH.l(aHETemplateItem);
        }
        return null;
    }
}
