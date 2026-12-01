package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final s0 a;

    public q0(@NotNull s0 s0Var) {
        kotlin.jvm.internal.i.f(s0Var, "broadcaster");
        this.a = s0Var;
    }

    public final void a(@Nullable JSONObject jSONObject) {
        Object obj;
        JSONObject jSONObject2;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069021161")) {
            iSurgeon.surgeon$dispatch("2069021161", new Object[]{this, jSONObject});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "229954268")) {
            string = (String) iSurgeon2.surgeon$dispatch("229954268", new Object[]{this, jSONObject});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1376846226")) {
                jSONObject = (JSONObject) iSurgeon3.surgeon$dispatch("-1376846226", new Object[]{this, jSONObject});
            } else if (jSONObject == null) {
                jSONObject = null;
            } else {
                Object obj2 = jSONObject.get(AHEWrapperView.DATA);
                if (obj2 instanceof JSONObject) {
                    jSONObject = (JSONObject) obj2;
                } else if (obj2 instanceof String) {
                    try {
                        obj = Result.constructor-impl(JSON.parseObject((String) obj2));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    jSONObject = (JSONObject) obj;
                }
            }
            string = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("pageInfo")) == null) ? null : jSONObject2.getString("streamId");
        }
        if (string == null || string.length() == 0) {
            return;
        }
        this.a.a(string);
    }
}
