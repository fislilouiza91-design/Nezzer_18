package p50;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.pojo.Amount;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public final String a(@Nullable String str, @NotNull HashMap<String, String> map, @Nullable String str2, @Nullable SelectedShippingInfo selectedShippingInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267118494")) {
            return (String) iSurgeon.surgeon$dispatch("-267118494", new Object[]{this, str, map, str2, selectedShippingInfo});
        }
        i.f(map, "priceInfo");
        HashMap map2 = new HashMap();
        map2.put("productId", str);
        if (!map.isEmpty()) {
            map2.putAll(map);
        }
        if (selectedShippingInfo != null ? i.a(selectedShippingInfo.getFreeShipping(), Boolean.FALSE) : false) {
            map2.put("shippingFeeStr", c(selectedShippingInfo));
        }
        map2.put("currency", str2);
        if (map2.get("mainDisplayPriceType") == null) {
            map2.put("mainDisplayPriceType", "dis");
        }
        map2.put("currentPageType", "pdp");
        map2.put("fromPage", "detail");
        String jSONString = JSON.toJSONString(map2);
        i.e(jSONString, "toJSONString(detailPriceInfo)");
        return jSONString;
    }

    @NotNull
    public final String b(@Nullable JSONObject jSONObject, @Nullable SelectedShippingInfo selectedShippingInfo, @Nullable String str, @Nullable HashMap map) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String string;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1482311183")) {
            return (String) iSurgeon.surgeon$dispatch("-1482311183", new Object[]{this, map, jSONObject, selectedShippingInfo, str});
        }
        HashMap map2 = new HashMap();
        map2.put("productId", (jSONObject == null || (jSONObject7 = jSONObject.getJSONObject("itemInfo")) == null) ? null : jSONObject7.getString("itemId"));
        if (map != null && (!map.isEmpty())) {
            map2.putAll(map);
        }
        if (selectedShippingInfo != null && i.a(selectedShippingInfo.getFreeShipping(), Boolean.FALSE)) {
            map2.put("shippingFeeStr", c(selectedShippingInfo));
        }
        Amount amount = (jSONObject == null || (jSONObject5 = jSONObject.getJSONObject("priceInfo")) == null || (jSONObject6 = jSONObject5.getJSONObject("saleMinPrice")) == null) ? null : (Amount) jSONObject6.toJavaObject(Amount.class);
        map2.put("currency", amount != null ? amount.currency : null);
        if (map2.get("mainDisplayPriceType") == null) {
            map2.put("mainDisplayPriceType", "dis");
        }
        map2.put("currentPageType", "pdp");
        map2.put("itemStatus", (jSONObject == null || (jSONObject4 = jSONObject.getJSONObject("itemInfo")) == null || (string = jSONObject4.getString("itemStatus")) == null) ? null : string.toString());
        if (!TextUtils.isEmpty((jSONObject == null || (jSONObject3 = jSONObject.getJSONObject("buriedLogInfo")) == null) ? null : jSONObject3.getString("priceCenterBuriedData"))) {
            map2.put("extraParam", (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("buriedLogInfo")) == null) ? null : jSONObject2.getString("priceCenterBuriedData"));
        }
        if ((jSONObject != null ? jSONObject.getJSONObject("curPagePriceInfo") : null) != null) {
            JSONObject jSONObject8 = jSONObject.getJSONObject("curPagePriceInfo");
            i.e(jSONObject8, "globalData.getJSONObject(\"curPagePriceInfo\")");
            for (Map.Entry entry : jSONObject8.entrySet()) {
                if (entry.getKey() != null) {
                    Object key = entry.getKey();
                    i.e(key, "it.key");
                    Object value = entry.getValue();
                    map2.put(key, value != null ? value.toString() : null);
                }
            }
        }
        map2.put("loginStatus", String.valueOf(j61.a.b().k()));
        HashMap map3 = new HashMap();
        map3.put("shipTo", e.q().g());
        map3.put("curPagePriceInfo", map2.clone());
        if (str != null) {
            try {
                if (str.length() > 0) {
                    map3.put("lastPagePriceInfo", URLDecoder.decode(URLDecoder.decode(str, "UTF-8"), "UTF-8"));
                }
            } catch (Exception unused) {
            }
        }
        String jSONString = JSON.toJSONString(map3);
        i.e(jSONString, "toJSONString(priceConsistencyInfo)");
        return jSONString;
    }

    public final String c(SelectedShippingInfo selectedShippingInfo) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031046932")) {
            return (String) iSurgeon.surgeon$dispatch("-1031046932", new Object[]{this, selectedShippingInfo});
        }
        Map<String, Object> bizDataMap = selectedShippingInfo.getBizDataMap();
        if ((bizDataMap != null ? bizDataMap.get("formattedPreAmount") : null) != null) {
            Map<String, Object> bizDataMap2 = selectedShippingInfo.getBizDataMap();
            if (bizDataMap2 == null || (obj2 = bizDataMap2.get("formattedPreAmount")) == null) {
                return null;
            }
            return obj2.toString();
        }
        Map<String, Object> bizDataMap3 = selectedShippingInfo.getBizDataMap();
        if (bizDataMap3 == null || (obj = bizDataMap3.get("formattedAmount")) == null) {
            return null;
        }
        return obj.toString();
    }
}
