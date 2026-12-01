package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject a;
    public boolean b;

    public final void a(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1450643622")) {
            iSurgeon.surgeon$dispatch("-1450643622", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject != null) {
            if (jSONObject.isEmpty()) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                this.a = jSONObject;
            }
        }
    }

    public final void b(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647174592")) {
            iSurgeon.surgeon$dispatch("1647174592", new Object[]{this, jSONObject});
        }
    }

    @Nullable
    public final JSONObject c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1906591518")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1906591518", new Object[]{this, Integer.valueOf(i)});
        }
        JSONObject jSONObject = this.a;
        boolean z = i >= 14;
        if (this.b || jSONObject == null || !z) {
            return null;
        }
        this.b = true;
        return jSONObject;
    }
}
