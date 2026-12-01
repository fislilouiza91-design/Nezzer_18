package com.aliexpress.android.moduleaisku.util;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public final Map a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, boolean z, boolean z2, boolean z3, @Nullable String str12, @Nullable String str13, boolean z4, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855228988")) {
            return (Map) iSurgeon.surgeon$dispatch("-855228988", new Object[]{this, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), null, str12, str13, Boolean.valueOf(z4), str14, str15, str16, str17, str18, str19});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("pdp_ext_f", str);
        }
        try {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("fromPdp", "true");
            z zVar = z.a;
            linkedHashMap2.put("skuOptimize", String.valueOf(zVar.h1()));
            linkedHashMap2.put("newPdp", String.valueOf(zVar.O0(str6)));
            if (str19 != null) {
                linkedHashMap2.put("galaxyDetail", str19);
            }
            if (zVar.d()) {
                linkedHashMap2.put("newBottomBar", "1");
            }
            linkedHashMap2.put("longImageExp", String.valueOf(kotlin.jvm.internal.i.a(zVar.D0(), "true")));
            linkedHashMap2.put("wideAspectRatioDevice", String.valueOf(v.c()));
            String jSONString = JSON.toJSONString(linkedHashMap2);
            kotlin.jvm.internal.i.e(jSONString, "toJSONString(extMap)");
            if (!TextUtils.isEmpty(jSONString)) {
                linkedHashMap.put(LoginRefererHolder.EXT_PARAM, jSONString);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        linkedHashMap.put("productId", str3);
        if (str12 != null) {
            linkedHashMap.put("selectedSkuIds", str12);
        }
        if (str13 != null) {
            linkedHashMap.put("selectedDeliveryOptionCode", str13);
        }
        if (str4 != null) {
            linkedHashMap.put("quantity", str4);
        }
        if (str5 != null) {
            linkedHashMap.put("promotionId", str5);
        }
        if (str6 != null) {
            linkedHashMap.put("sourceType", str6);
        }
        if (str7 != null) {
            linkedHashMap.put("channel", str7);
        }
        if (str8 != null) {
            linkedHashMap.put("currentVehicleId", str8);
        }
        if (str2 != null) {
            linkedHashMap.put("pdpNPI", str2);
        }
        if (str9 != null) {
            linkedHashMap.put("preselectLogisticsCompany", str9);
        }
        if (str10 != null) {
            linkedHashMap.put("preselectLogisticsGroup", str10);
        }
        linkedHashMap.put("clientType", "android");
        if (str11 != null) {
            linkedHashMap.put("bottomBarType", str11);
        }
        if (!TextUtils.isEmpty(null)) {
            linkedHashMap.put("fromType", null);
        }
        try {
            linkedHashMap.put("hideQuantity", String.valueOf(z));
            linkedHashMap.put("disableAddWhenInvalid", String.valueOf(z2));
            linkedHashMap.put("hideShipping", String.valueOf(z3));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        linkedHashMap.put("timeZone", ug0.j.f());
        String strN = ib0.a.c().n("outside_original_url", InitSecurityBridge.BLANK_STRING);
        if (!TextUtils.isEmpty(strN)) {
            linkedHashMap.put("originalUrl", strN);
        }
        linkedHashMap.put("isTrafficSessionValid", String.valueOf(gg0.h.c()));
        linkedHashMap.put("remindMeForClient", String.valueOf(z4));
        if (str17 != null) {
            linkedHashMap.put("localSelectedSkuId", str17);
        }
        if (str15 != null) {
            linkedHashMap.put("_kr_coin_update_time", str15);
        }
        linkedHashMap.putAll(b(str14, str16, str18));
        return linkedHashMap;
    }

    @NotNull
    public final Map<String, String> b(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057205698")) {
            return (Map) iSurgeon.surgeon$dispatch("-2057205698", new Object[]{this, str, str2, str3});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("sizeCountryCodeNotConsume", str);
        }
        if (str2 != null) {
            linkedHashMap.put("placeOrderParam", str2);
        }
        if (str3 != null) {
            linkedHashMap.put("currentTabForClient", str3);
        }
        return linkedHashMap;
    }
}
