package com.aliexpress.android.moduleaidetail.usecase.sku;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599992554")) {
            iSurgeon.surgeon$dispatch("-1599992554", new Object[]{this, jSONObject, jSONObject2});
            return;
        }
        if (!e70.a.a.a() || jSONObject == null || jSONObject2 == null) {
            return;
        }
        for (String str : r.g(new String[]{"pdpBuyParams", "pdpBuySkuParams", "pdpCartSkuParams"})) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject(str);
            if (jSONObject3 != null) {
                if (jSONObject3.isEmpty()) {
                    jSONObject3 = null;
                }
                if (jSONObject3 != null) {
                    jSONObject.put(str, jSONObject3);
                }
            }
        }
        for (String str2 : r.g(new String[]{"appSwitchInfo", "isShareGroupProduct", "shareGroupCard"})) {
            if (jSONObject2.containsKey(str2)) {
                Object obj = jSONObject2.get(str2);
                if (obj == null) {
                    jSONObject.remove(str2);
                } else {
                    jSONObject.put(str2, obj);
                }
            }
        }
    }
}
