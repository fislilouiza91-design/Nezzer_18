package com.aliexpress.android.moduleaisku.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.kerneldata.GalaxyAmount;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final m a = new m();

    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    @NotNull
    public final String a(@Nullable String str, @NotNull GalaxySKUInfo galaxySKUInfo, @Nullable SelectedShippingInfo selectedShippingInfo, @Nullable String str2, @Nullable String str3) {
        Object obj;
        String string;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "16799500")) {
            return (String) iSurgeon.surgeon$dispatch("16799500", new Object[]{this, str, galaxySKUInfo, selectedShippingInfo, str2, null, str3});
        }
        kotlin.jvm.internal.i.f(galaxySKUInfo, "skuInfo");
        HashMap map = new HashMap();
        map.put("productId", str);
        map.put("skuId", String.valueOf(galaxySKUInfo.getSkuId()));
        GalaxyAmount displayPrice = galaxySKUInfo.getDisplayPrice();
        map.put("discountPriceStr", displayPrice != null ? displayPrice.amountCent : null);
        if (selectedShippingInfo != null ? kotlin.jvm.internal.i.a(selectedShippingInfo.getFreeShipping(), Boolean.FALSE) : false) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1851166778")) {
                string = (String) iSurgeon2.surgeon$dispatch("1851166778", new Object[]{this, selectedShippingInfo});
            } else {
                Map<String, Object> bizDataMap = selectedShippingInfo.getBizDataMap();
                if ((bizDataMap != null ? bizDataMap.get("formattedPreAmount") : null) != null) {
                    Map<String, Object> bizDataMap2 = selectedShippingInfo.getBizDataMap();
                    if (bizDataMap2 == null || (obj2 = bizDataMap2.get("formattedPreAmount")) == null) {
                        string = null;
                    } else {
                        string = obj2.toString();
                    }
                } else {
                    Map<String, Object> bizDataMap3 = selectedShippingInfo.getBizDataMap();
                    if (bizDataMap3 == null || (obj = bizDataMap3.get("formattedAmount")) == null) {
                        string = null;
                    } else {
                        string = obj.toString();
                    }
                }
            }
            map.put("shippingFeeStr", string);
        }
        GalaxyAmount displayPrice2 = galaxySKUInfo.getDisplayPrice();
        map.put("currency", displayPrice2 != null ? displayPrice2.currencyCode : null);
        map.put("mainDisplayPriceType", map.get("couponPrice") != null ? "cou" : "dis");
        map.put("currentPageType", "pdp");
        map.put("traceId", str2);
        if (str3 != null) {
            map.put("couponPriceString", str3);
        }
        String jSONString = JSON.toJSONString(map);
        kotlin.jvm.internal.i.e(jSONString, "toJSONString(detailPriceInfo)");
        return jSONString;
    }
}
