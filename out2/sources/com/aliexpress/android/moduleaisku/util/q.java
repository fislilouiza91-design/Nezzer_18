package com.aliexpress.android.moduleaisku.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitGroup;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final q a = new q();

    public final boolean a(@Nullable SelectedShippingInfo selectedShippingInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2046844526")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2046844526", new Object[]{this, selectedShippingInfo})).booleanValue();
        }
        return selectedShippingInfo == null || selectedShippingInfo.getUnreachable();
    }

    public final void b(@Nullable SelectedShippingInfo selectedShippingInfo, @NotNull String str) {
        String shippingFromCountryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172459311")) {
            iSurgeon.surgeon$dispatch("-1172459311", new Object[]{this, selectedShippingInfo, "Page_SKUSelecting", str});
            return;
        }
        HashMap map = new HashMap(9);
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (selectedShippingInfo == null || (shippingFromCountryCode = selectedShippingInfo.getShippingFromCountryCode()) == null) {
            shippingFromCountryCode = InitSecurityBridge.BLANK_STRING;
        }
        map.put("shipfrom", shippingFromCountryCode);
        if (selectedShippingInfo != null) {
            String freightCommitDay = selectedShippingInfo.getFreightCommitDay();
            if (freightCommitDay == null) {
                freightCommitDay = InitSecurityBridge.BLANK_STRING;
            }
            map.put("deliveryDate", freightCommitDay);
        }
        map.put("newshipping", "y");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1271234019")) {
            iSurgeon2.surgeon$dispatch("1271234019", new Object[]{this, map});
        } else {
            String strG = tg0.e.q().g();
            kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
            map.put("shipToCountry", strG);
            Province provinceB = tg0.k.a().b();
            String str3 = provinceB != null ? provinceB.name : null;
            if (str3 == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("shipToState", str3);
            Province provinceB2 = tg0.k.a().b();
            String str4 = provinceB2 != null ? provinceB2.code : null;
            if (str4 == null) {
                str4 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("shipToStateCode", str4);
            City cityA = tg0.b.c().a();
            String str5 = cityA != null ? cityA.name : null;
            if (str5 == null) {
                str5 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("shipToCity", str5);
            City cityA2 = tg0.b.c().a();
            String str6 = cityA2 != null ? cityA2.code : null;
            if (str6 != null) {
                str2 = str6;
            }
            map.put("shipToCityCode", str2);
        }
        ke.i.f("Page_SKUSelecting", str, map);
    }

    public final void c(@Nullable SelectedShippingInfo selectedShippingInfo, @NotNull String str, int i, @Nullable String str2, boolean z) {
        HashMap map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1276660844")) {
            iSurgeon.surgeon$dispatch("-1276660844", new Object[]{this, selectedShippingInfo, "Page_SKUSelecting", str, Integer.valueOf(i), str2, Boolean.valueOf(z)});
            return;
        }
        HashMap map2 = new HashMap();
        if (selectedShippingInfo != null) {
            String utParams = selectedShippingInfo.getUtParams();
            if (utParams == null) {
                utParams = InitSecurityBridge.BLANK_STRING;
            }
            try {
                map = (HashMap) JSON.parseObject(utParams, new TypeReference<HashMap<String, String>>() { // from class: com.aliexpress.android.moduleaisku.util.AISkuShippingTrackHelper$trackShippingInfoV2$utParamsMap$1
                }, new Feature[0]);
            } catch (Exception unused) {
                map = null;
            }
            if (map != null) {
                map2.putAll(map);
            }
        }
        if (str2 != null) {
            map2.put("stock", str2);
        }
        String strConcat = "a1z65.skuselecting.delivery.".concat(z ? ReachLimitGroup.GROUP_TYPE_UNAVAILABLE : "0");
        if (i == 0) {
            ke.i.E("Page_SKUSelecting", str, strConcat, map2);
        } else {
            ke.i.e("Page_SKUSelecting", str, strConcat, map2);
        }
    }
}
