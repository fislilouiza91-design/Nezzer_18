package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public JSONObject f18575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18576b;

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
                this.f18575a = jSONObject;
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
    public final JSONObject c(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1906591518")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1906591518", new Object[]{this, Integer.valueOf(i12)});
        }
        JSONObject jSONObject = this.f18575a;
        boolean z12 = i12 >= 14;
        if (this.f18576b || jSONObject == null || !z12) {
            return null;
        }
        this.f18576b = true;
        return jSONObject;
    }
}
