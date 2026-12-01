package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final hx.j a(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object obj;
        hx.j jVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1956464222")) {
            return (hx.j) iSurgeon.surgeon$dispatch("-1956464222", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            try {
                jSONObject2 = jSONObject.getJSONObject("searchPromiseDTO");
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 == null) {
            jVar = new hx.j(0);
        } else {
            JSONObject jSONObject3 = jSONObject2.getJSONObject(AHEWrapperView.DATA);
            JSONObject jSONObject4 = jSONObject2.getJSONObject(AHEWrapperView.TEMPLATE);
            String string = jSONObject4 != null ? jSONObject4.getString("name") : null;
            String str = string == null ? InitSecurityBridge.BLANK_STRING : string;
            String string2 = jSONObject4 != null ? jSONObject4.getString("templateUrl") : null;
            jVar = new hx.j(str, string2 == null ? InitSecurityBridge.BLANK_STRING : string2, jSONObject4 != null ? jSONObject4.getLongValue("version") : 0L, jSONObject3, "true".equals(jSONObject3 != null ? jSONObject3.getString("isStickyTop") : null), kotlin.text.t.t(str, IGlobalHouyiService.Constant.TYPE_AHE, false));
        }
        obj = Result.constructor-impl(jVar);
        hx.j jVar2 = new hx.j(0);
        if (Result.isFailure-impl(obj)) {
            obj = jVar2;
        }
        return (hx.j) obj;
    }
}
