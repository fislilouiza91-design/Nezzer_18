package com.aliexpress.android.moduleaisku.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.taobao.tao.log.TLog;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final r a = new r();

    @NotNull
    public final String a(@Nullable String str, @NotNull GalaxySKUInfo galaxySKUInfo, @Nullable SelectedShippingInfo selectedShippingInfo, @Nullable String str2, @Nullable String str3) {
        String utParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1983682523")) {
            return (String) iSurgeon.surgeon$dispatch("-1983682523", new Object[]{this, str, galaxySKUInfo, selectedShippingInfo, str2, str3});
        }
        kotlin.jvm.internal.i.f(galaxySKUInfo, "skuInfo");
        HashMap map = new HashMap();
        map.put("productId", str);
        map.put("skuId", String.valueOf(galaxySKUInfo.getSkuId()));
        if (selectedShippingInfo != null && (utParams = selectedShippingInfo.getUtParams()) != null) {
            try {
                map.putAll(JSON.parseObject(utParams));
            } catch (Throwable th) {
                TLog.loge("ShippingTrackUtil", "parse utParams error", th);
            }
        }
        if (str3 != null) {
            map.put("buriedData", str3);
        }
        map.put("fromPage", "pdp-sku");
        String jSONString = JSON.toJSONString(map);
        kotlin.jvm.internal.i.e(jSONString, "toJSONString(detailShippingInfo)");
        return jSONString;
    }
}
