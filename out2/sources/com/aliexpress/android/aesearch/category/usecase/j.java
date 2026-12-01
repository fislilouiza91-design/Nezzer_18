package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final fx.d a = new fx.d(0);

    @Nullable
    public final String a(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1450176982")) {
            return (String) iSurgeon.surgeon$dispatch("-1450176982", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            if (jSONObject.isEmpty()) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return jSONObject.toJSONString();
            }
        }
        return null;
    }

    @Nullable
    public final String b(@Nullable JSONObject jSONObject) {
        JSONObject jSONObjectE;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "511476199")) {
            return (String) iSurgeon.surgeon$dispatch("511476199", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            fx.g gVarA = this.a.a(0, jSONObject);
            fy.a aVarE = gVarA.e();
            String string = (aVarE == null || (jSONObjectE = aVarE.e()) == null) ? null : jSONObjectE.getString("page");
            if (string != null && !string.equals("1")) {
                z = false;
            }
            if (!gVarA.c().isEmpty() && z) {
                return jSONObject.toJSONString();
            }
        }
        return null;
    }
}
