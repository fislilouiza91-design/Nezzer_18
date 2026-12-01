package com.aliexpress.android.aesearch.recommend.module.marketingfloor;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/marketingfloor/a;", "Lwy/b;", "<init>", "()V", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a extends wy.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String g = "marketingFloorChoice";

    @Override // wy.b, wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1700498121")) {
            iSurgeon.surgeon$dispatch("-1700498121", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        super.P0(jSONObject);
        JSONObject jSONObject2 = jSONObject.getJSONObject("content");
        JSONObject jSONObject3 = null;
        JSONArray jSONArray = jSONObject2 != null ? jSONObject2.getJSONArray("activities") : null;
        if (jSONArray != null && !jSONArray.isEmpty()) {
            jSONObject3 = jSONArray.getJSONObject(0);
        }
        if (jSONObject3 != null) {
            jSONObject3.getString("uuid");
        }
    }

    @Override // wy.b, wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1468161913") ? (String) iSurgeon.surgeon$dispatch("1468161913", new Object[]{this}) : this.g;
    }
}
